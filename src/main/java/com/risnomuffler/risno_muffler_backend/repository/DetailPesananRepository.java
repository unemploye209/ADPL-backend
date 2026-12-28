package com.risnomuffler.risno_muffler_backend.repository;

import com.risnomuffler.risno_muffler_backend.entity.DetailPesanan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailPesananRepository
        extends JpaRepository<DetailPesanan, Integer> {
}