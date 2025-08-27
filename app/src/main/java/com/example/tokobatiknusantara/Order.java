package com.example.tokobatiknusantara;

import com.google.gson.annotations.SerializedName;

public class Order {
    @SerializedName("order_id")
    private int orderId;

    @SerializedName("date")
    private String date;

    @SerializedName("total")
    private double total;

    @SerializedName("status")
    private int status;

    @SerializedName("item_count")
    private int itemCount;

    @SerializedName("metodebayar")
    private int metodebayar;  // 0 = COD, 1 = Transfer

    // Constructor
    public Order(int orderId, String date, double total, int status, int itemCount, int metodebayar) {
        this.orderId = orderId;
        this.date = date;
        this.total = total;
        this.status = status;
        this.itemCount = itemCount;
        this.metodebayar = metodebayar;
    }

    // Getters
    public int getOrderId() { return orderId; }
    public String getDate() { return date; }
    public double getTotal() { return total; }
    public int getStatus() { return status; }
    public int getItemCount() { return itemCount; }
    public int getMetodebayar() { return metodebayar; }

    // Konversi metodebayar ke string "COD" atau "Transfer"
    public String getMetode() {
        if (metodebayar == 0) return "COD";
        else if (metodebayar == 1) return "Transfer";
        else return "Tidak diketahui";
    }
}
