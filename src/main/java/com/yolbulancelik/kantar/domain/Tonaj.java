package com.yolbulancelik.kantar.domain;

import jakarta.persistence.Embeddable;

import java.math.BigDecimal;

@Embeddable
public class Tonaj {

    private BigDecimal miktar;

    protected Tonaj() {}

    public Tonaj(BigDecimal miktar) {
        if (miktar == null || miktar.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Tonaj değeri negatif veya boş olamaz.");

        }
        this.miktar = miktar;
    }



    public BigDecimal getMiktar() {
        return miktar;
    }
}
