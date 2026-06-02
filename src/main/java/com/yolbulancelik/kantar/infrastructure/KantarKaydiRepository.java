package com.yolbulancelik.kantar.infrastructure;

import com.yolbulancelik.kantar.domain.KantarDurumu;
import com.yolbulancelik.kantar.domain.KantarKaydi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface KantarKaydiRepository extends JpaRepository<KantarKaydi, UUID> {

    Optional<KantarKaydi> findByPlaka_PlakaDegeriAndDurum(String plaka, KantarDurumu durum);
}
