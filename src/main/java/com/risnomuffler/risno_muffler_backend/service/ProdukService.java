package com.risnomuffler.risno_muffler_backend.service;

import com.risnomuffler.risno_muffler_backend.entity.Produk;
import com.risnomuffler.risno_muffler_backend.repository.ProdukRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProdukService {

    private final ProdukRepository produkRepository;

    public ProdukService(ProdukRepository produkRepository) {
        this.produkRepository = produkRepository;
    }

    // READ: Mengambil semua produk
    public List<Produk> getAllProduk() {
        return produkRepository.findAll();
    }

    // READ: Mengambil produk berdasarkan ID
    public Produk getProdukById(Integer id) {
        return produkRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produk tidak ditemukan"));
    }

    // CREATE: Menambahkan produk
    public Produk createProduk(Produk produk) {
        produk.setIdProduk(null);
        return produkRepository.save(produk);
    }

    // UPDATE: Mengubah produk
    public Produk updateProduk(Integer id, Produk dataProduk) {
        Produk produk = getProdukById(id);

        produk.setNamaProduk(dataProduk.getNamaProduk());
        produk.setJenis(dataProduk.getJenis());
        produk.setHarga(dataProduk.getHarga());
        produk.setStok(dataProduk.getStok());

        return produkRepository.save(produk);
    }

    // DELETE: Menghapus produk
    public void deleteProduk(Integer id) {
        Produk produk = getProdukById(id);
        produkRepository.delete(produk);
    }
}
