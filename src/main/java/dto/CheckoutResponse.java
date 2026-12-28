package com.risnomuffler.risno_muffler_backend.dto;

import java.math.BigDecimal;

public class CheckoutResponse {

    private Integer idPesanan;
    private BigDecimal totalHarga;
    private String statusPesanan;

    public CheckoutResponse() {
    }

    public CheckoutResponse(
            Integer idPesanan,
            BigDecimal totalHarga,
            String statusPesanan) {
        this.idPesanan = idPesanan;
        this.totalHarga = totalHarga;
        this.statusPesanan = statusPesanan;
    }

    public Integer getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(Integer idPesanan) {
        this.idPesanan = idPesanan;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(BigDecimal totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String getStatusPesanan() {
        return statusPesanan;
    }

    public void setStatusPesanan(String statusPesanan) {
        this.statusPesanan = statusPesanan;
    }
}