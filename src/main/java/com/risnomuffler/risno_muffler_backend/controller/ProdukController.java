package com.risnomuffler.risno_muffler_backend.controller;

import com.risnomuffler.risno_muffler_backend.entity.Produk;
import com.risnomuffler.risno_muffler_backend.service.ProdukService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/produk")
public class ProdukController {

    private final ProdukService produkService;

    public ProdukController(ProdukService produkService) {
        this.produkService = produkService;
    }

    // READ: Mengambil semua produk
    @GetMapping
    public List<Produk> getAllProduk() {
        return produkService.getAllProduk();
    }

    // READ: Mengambil produk berdasarkan ID
    @GetMapping("/{id}")
    public Produk getProdukById(@PathVariable Integer id) {
        return produkService.getProdukById(id);
    }

    // CREATE: Menambahkan produk
    @PostMapping
    public ResponseEntity<Produk> createProduk(
            @RequestBody Produk produk) {

        Produk produkBaru = produkService.createProduk(produk);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produkBaru);
    }

    // UPDATE: Mengubah produk
    @PutMapping("/{id}")
    public Produk updateProduk(
            @PathVariable Integer id,
            @RequestBody Produk produk) {

        return produkService.updateProduk(id, produk);
    }

    // DELETE: Menghapus produk
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduk(
            @PathVariable Integer id) {

        produkService.deleteProduk(id);

        return ResponseEntity.noContent().build();
    }
}
