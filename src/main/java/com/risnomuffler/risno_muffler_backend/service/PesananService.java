package com.risnomuffler.risno_muffler_backend.service;

import dto.CheckoutItemRequest;
import dto.CheckoutRequest;
import com.risnomuffler.risno_muffler_backend.dto.CheckoutResponse;
import com.risnomuffler.risno_muffler_backend.entity.DetailPesanan;
import com.risnomuffler.risno_muffler_backend.entity.Pesanan;
import com.risnomuffler.risno_muffler_backend.entity.Produk;
import com.risnomuffler.risno_muffler_backend.repository.DetailPesananRepository;
import com.risnomuffler.risno_muffler_backend.repository.PesananRepository;
import com.risnomuffler.risno_muffler_backend.repository.ProdukRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class PesananService {

    private static final Integer ID_PELANGGAN_DEMO = 1;

    private final PesananRepository pesananRepository;
    private final DetailPesananRepository detailPesananRepository;
    private final ProdukRepository produkRepository;

    public PesananService(
            PesananRepository pesananRepository,
            DetailPesananRepository detailPesananRepository,
            ProdukRepository produkRepository) {

        this.pesananRepository = pesananRepository;
        this.detailPesananRepository = detailPesananRepository;
        this.produkRepository = produkRepository;
    }

    @Transactional
    public CheckoutResponse checkout(CheckoutRequest request) {

        if (request == null || request.getItems() == null
                || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Keranjang masih kosong.");
        }

        // Gabungkan produk yang sama agar jumlahnya tidak terhitung terpisah.
        Map<Integer, Integer> daftarProduk = new LinkedHashMap<>();

        for (CheckoutItemRequest item : request.getItems()) {

            if (item == null || item.getIdProduk() == null
                    || item.getJumlah() == null
                    || item.getJumlah() <= 0) {
                throw new IllegalArgumentException(
                        "Data produk atau jumlah pembelian tidak valid.");
            }

            daftarProduk.merge(
                    item.getIdProduk(),
                    item.getJumlah(),
                    Integer::sum
            );
        }

        BigDecimal totalHarga = BigDecimal.ZERO;
        Pesanan pesanan = new Pesanan();

        pesanan.setIdPelanggan(ID_PELANGGAN_DEMO);
        pesanan.setTanggalPesanan(LocalDateTime.now());
        pesanan.setTotalHarga(BigDecimal.ZERO);
        pesanan.setStatusPesanan("Menunggu");

        // Simpan pesanan terlebih dahulu untuk mendapatkan ID.
        pesanan = pesananRepository.save(pesanan);

        for (Map.Entry<Integer, Integer> entry
                : daftarProduk.entrySet()) {

            Integer idProduk = entry.getKey();
            Integer jumlah = entry.getValue();

            Produk produk = produkRepository.findById(idProduk)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Produk dengan ID " + idProduk + " tidak ditemukan."));

            if (produk.getStok() == null || produk.getStok() < jumlah) {
                throw new IllegalArgumentException(
                        "Stok produk " + produk.getNamaProduk()
                        + " tidak mencukupi.");
            }

            BigDecimal hargaSatuan = produk.getHarga();
            BigDecimal subtotal = hargaSatuan.multiply(
                    BigDecimal.valueOf(jumlah));

            totalHarga = totalHarga.add(subtotal);

            DetailPesanan detail = new DetailPesanan();
            detail.setIdPesanan(pesanan.getIdPesanan());
            detail.setIdProduk(idProduk);
            detail.setJumlah(jumlah);
            detail.setHargaSatuan(hargaSatuan);
            detail.setSubtotal(subtotal);

            detailPesananRepository.save(detail);

            // Kurangi stok produk.
            produk.setStok(produk.getStok() - jumlah);
            produkRepository.save(produk);
        }

        // Perbarui total harga pesanan.
        pesanan.setTotalHarga(totalHarga);
        pesananRepository.save(pesanan);

        return new CheckoutResponse(
                pesanan.getIdPesanan(),
                totalHarga,
                pesanan.getStatusPesanan()
        );
    }
}
