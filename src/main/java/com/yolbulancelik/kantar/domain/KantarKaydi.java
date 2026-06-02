package com.yolbulancelik.kantar.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "kantar_kayitlari")
public class KantarKaydi {

    @Id
    private UUID id;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "plakaDegeri",column = @Column(name = "plaka",nullable = false)
            )
    })
    private Plaka plaka;


    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "miktar", column = @Column(name = "dara_kg", nullable = false))
    })
    private Tonaj dara;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "miktar", column = @Column(name = "brut_kg"))
    })
    private Tonaj brutAgirlik;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KantarDurumu durum;

    protected KantarKaydi() {}

    //Araç kantara girdiğinde çalışacak method
    public KantarKaydi(Plaka plaka,Tonaj dara){
        this.id = UUID.randomUUID();
        this.plaka = plaka;
        this.dara = dara;
        this.durum=KantarDurumu.DARA_ALINDI;
    }

    //Araç fabrikadan çıkarken brüt tartım yapıldığında çalışacak method
    public void tartimiTamamla(Tonaj brutAgirlik){
        if (durum==KantarDurumu.TAMAMLANDI){
            throw new IllegalStateException("Hata: Bu kantar fişi zaten kapatılmış!");
        }

        if (brutAgirlik.getMiktar().compareTo(this.dara.getMiktar())<=0){
            throw new IllegalArgumentException("Hata: Brüt ağırlık (Dolu), Dara ağırlığından (Boş) küçük olamaz!");
        }
        this.brutAgirlik = brutAgirlik;
        this.durum=KantarDurumu.TAMAMLANDI;
    }


    public Tonaj getNetAgirlikHesapla(){
        if (this.durum!=KantarDurumu.TAMAMLANDI){
            throw new IllegalStateException("Net ağırlık hesaplanabilmesi için tartımın tamamlanması gerekir.");
        }
        return new Tonaj(this.brutAgirlik.getMiktar().subtract(this.dara.getMiktar()));
    }

    public UUID getId() { return id; }
    public Plaka getPlaka() { return plaka; }
    public Tonaj getDara() { return dara; }
    public Tonaj getBrutAgirlik() { return brutAgirlik; }
    public KantarDurumu getDurum() { return durum; }

}
