package com.risnomuffler.risno_muffler_backend.repository;

import com.risnomuffler.risno_muffler_backend.entity.Pesanan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PesananRepository
        extends JpaRepository<Pesanan, Integer> {
}