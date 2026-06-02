package com.yolbulancelik.kantar.presentation;

import com.yolbulancelik.kantar.application.KantarUygulamaServisi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/kantar")
public class KantarController {

    private final KantarUygulamaServisi kantarServisi;

    public KantarController(KantarUygulamaServisi kantarServisi) {
        this.kantarServisi = kantarServisi;
    }


    // --- 1. ARAÇ GİRİŞ
    @PostMapping("/giris")
    public ResponseEntity<Map<String, Object>> aracGiris(@RequestBody AracGirisDto istek){

        UUID fisId=kantarServisi.araciKantaraSok(istek.plaka(), istek.daraKg());

        return ResponseEntity.ok(Map.of(
                "mesaj","Araç kantar girişi yapildi",
                "biletId",fisId
        ));

    }

    // --- 2. ARAÇ ÇIKIŞ

    @PostMapping("/cikis")
    public ResponseEntity<Map<String, Object>> aracCikis(@RequestBody AracCikisDto istek){
        kantarServisi.araciKantardanCikar(istek.plaka(), istek.brutKg());

        return ResponseEntity.ok(Map.of(
                "mesaj", "Araç çıkışı ve net tartım başarıyla tamamlandı."
        ));
    }

    record AracGirisDto(String plaka, BigDecimal daraKg) {}
    record AracCikisDto(String plaka, BigDecimal brutKg) {}
}
