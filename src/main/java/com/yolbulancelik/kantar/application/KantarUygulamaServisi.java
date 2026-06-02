package com.yolbulancelik.kantar.application;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yolbulancelik.kantar.domain.*;
import com.yolbulancelik.kantar.infrastructure.KantarKaydiRepository;
import com.yolbulancelik.kantar.infrastructure.OutboxMesajiRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class KantarUygulamaServisi {

    private static final Logger log= LoggerFactory.getLogger(KantarUygulamaServisi.class);

    private final KantarKaydiRepository repository;
    private final OutboxMesajiRepository outboxRepository;
    private final ObjectMapper objectMapper;



    public KantarUygulamaServisi(KantarKaydiRepository repository, OutboxMesajiRepository outboxRepository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.outboxRepository = outboxRepository;
        this.objectMapper = objectMapper;
    }

    // SENARYO 1: Kamyon fabrikaya ilk defa boş giriyor
    @Transactional
    public UUID araciKantaraSok(String plakaMetni, BigDecimal daraKg){

        log.info("Kantara yeni araç girişi başlatıldı. Plaka: {}, Dara: {} kg", plakaMetni, daraKg);

        try {
            Plaka plaka = new Plaka(plakaMetni);
            Tonaj dara = new Tonaj(daraKg);
            KantarKaydi yeniKayit = new KantarKaydi(plaka, dara);
            repository.save(yeniKayit);
            log.info("Araç başarıyla kaydedildi. Fis ID: {}", yeniKayit.getId());
            return yeniKayit.getId();
        }
        catch (Exception e) {
            log.error("Aracı kantara sokarken beklenmeyen bir hata oluştu! Plaka: {}. Hata detayı: {}", plakaMetni, e.getMessage());
            throw e;
        }
    }

    // SENARYO 2: Kamyon fabrikadan yükünü almış çıkıyor
    @Transactional
    public void araciKantardanCikar(String plakaMetni, BigDecimal brutKg){

        log.info("Aracın kantar çıkış işlemi başlatıldı. Plaka: {}", plakaMetni);
        Plaka plaka = new Plaka(plakaMetni);

        Tonaj brut=new Tonaj(brutKg);

        KantarKaydi iceridekiArac = repository.findByPlaka_PlakaDegeriAndDurum(plaka.getPlakaDegeri(), KantarDurumu.DARA_ALINDI).orElseThrow(() -> {
            log.warn("Kantar çıkışı yapılmak istendi ama içeride araç bulunamadı! Plaka: {}", plakaMetni);
            return new IllegalArgumentException("İçeride bu plakaya ait açık bir kayıt yok!");
        });

        iceridekiArac.tartimiTamamla(brut);
        repository.save(iceridekiArac);

        BigDecimal netAgirlik = iceridekiArac.getNetAgirlikHesapla().getMiktar();

        KantarCikisEvent event =new KantarCikisEvent(iceridekiArac.getId(),plaka.getPlakaDegeri(),netAgirlik);

        String payloadJson = payloadJson(event);
        OutboxMesaji outboxMesaji = new OutboxMesaji("KANTAR_CIKIS_TAMAMLANDI", payloadJson);
        outboxRepository.save(outboxMesaji);
        log.info("Kantar çıkışı tamamlandı ve Outbox'a mesaj bırakıldı. Net ağırlık: {} kg", netAgirlik);

    }




    private String payloadJson(Object object){

        try {
            return objectMapper.writeValueAsString(object);
        }catch (JsonProcessingException e){
            log.error("Outbox mesajının JSON'a dönüştürülmesi sırasında kritik hata! İşlem geri alınıyor. Detay: {}", e.getMessage());
            throw new RuntimeException("Event JSON formatına dönüştürülemedi!", e);
        }

    }

}
