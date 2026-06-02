package com.yolbulancelik.kantar.infrastructure;

import com.yolbulancelik.kantar.domain.OutboxMesaji;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class OutboxScheduler {

    private static final Logger log = LoggerFactory.getLogger(OutboxScheduler.class);


    private final OutboxMesajiRepository outboxRepository;
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.kantar}")
    private String exchangeAdi;

    @Value("${rabbitmq.routing-key.kantar-cikis}")
    private String routingKey;



    public OutboxScheduler(OutboxMesajiRepository outboxRepository, RabbitTemplate rabbitTemplate) {
        this.outboxRepository = outboxRepository;
        this.rabbitTemplate = rabbitTemplate;
    }


    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void islenmemisMesajlarıGonder(){
        List<OutboxMesaji> bekleyenMesajlar = outboxRepository.findByIslendiMiOrderByOlusturulmaTarihiAsc(false);

        if (bekleyenMesajlar.isEmpty()) {
            log.warn("İşlenmemiş Outbox mesajı bulunamadı. Bir sonraki kontrol için bekleniyor...");
            return;
        }

        log.info("{} adet işlenmemiş Outbox mesajı bulundu. Gönderim başlıyor...", bekleyenMesajlar.size());


        for (OutboxMesaji mesaj: bekleyenMesajlar) {
            try {
                rabbitTemplate.convertAndSend(exchangeAdi,routingKey,mesaj.getPayload());
                mesaj.isaretleOlarakIletildi();
                outboxRepository.save(mesaj);
                log.info("Mesaj başarıyla RabbitMQ'ya iletildi. Mesaj ID: {}", mesaj.getId());
            }catch (Exception e) {
                log.error("Mesaj RabbitMQ'ya gönderilirken hata oluştu! Mesaj ID: {}, Hata: {}", mesaj.getId(), e.getMessage());
            }
        }
    }






}
