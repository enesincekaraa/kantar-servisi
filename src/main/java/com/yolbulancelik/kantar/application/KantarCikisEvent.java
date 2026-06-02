package com.yolbulancelik.kantar.application;

import java.math.BigDecimal;
import java.util.UUID;

public record KantarCikisEvent(
        UUID kantarFisId,
        String plaka,
        BigDecimal netAgirlikKg
) {
}
