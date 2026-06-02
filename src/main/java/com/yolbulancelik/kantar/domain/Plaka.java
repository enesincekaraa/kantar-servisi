package com.yolbulancelik.kantar.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Plaka {

    private String plakaDegeri;
    protected Plaka() {}

    public Plaka(String plakaDegeri) {
        if (plakaDegeri == null || plakaDegeri.trim().isEmpty()) {
            throw new IllegalArgumentException("Plaka değeri boş olamaz.");
        }
        this.plakaDegeri = plakaDegeri.toUpperCase().replaceAll("\\s+", "");
    }
    public String getPlakaDegeri() {
        return plakaDegeri;
    }


}
