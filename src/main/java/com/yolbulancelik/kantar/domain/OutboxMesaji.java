package com.yolbulancelik.kantar.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "outbox_mesajlari")
public class OutboxMesaji {
    @Id
    private UUID id;

    @Column(nullable = false)
    private String olayTipi;

    @Column(nullable = false, length = 2000)
    private String payload;

    @Column(nullable = false)
    private LocalDateTime olusturulmaTarihi;

    @Column(nullable = false)
    private boolean islendiMi;

    protected OutboxMesaji() {
    }

    public OutboxMesaji(String olayTipi,String payload){
        this.id = UUID.randomUUID();
        this.olayTipi = olayTipi;
        this.payload = payload;
        this.olusturulmaTarihi = LocalDateTime.now();
        this.islendiMi = false;

    }


    public void isaretleOlarakIletildi(){
        this.islendiMi = true;
    }

    public UUID getId() { return id; }
    public String getOlayTipi() { return olayTipi; }
    public String getPayload() { return payload; }
    public LocalDateTime getOlusturulmaTarihi() { return olusturulmaTarihi; }
    public boolean isIslendiMi() { return islendiMi; }
}
