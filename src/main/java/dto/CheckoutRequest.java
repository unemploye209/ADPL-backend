package dto;

import java.util.List;

public class CheckoutRequest {

    private Integer idPelanggan;
    private List<CheckoutItemRequest> items;

    public CheckoutRequest() {
    }

    public Integer getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(Integer idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public List<CheckoutItemRequest> getItems() {
        return items;
    }

    public void setItems(List<CheckoutItemRequest> items) {
        this.items = items;
    }
}