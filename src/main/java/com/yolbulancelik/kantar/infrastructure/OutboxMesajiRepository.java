package com.yolbulancelik.kantar.infrastructure;

import com.yolbulancelik.kantar.domain.OutboxMesaji;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OutboxMesajiRepository extends JpaRepository<OutboxMesaji, UUID> {
    List<OutboxMesaji> findByIslendiMiOrderByOlusturulmaTarihiAsc(boolean islendiMi);
}
