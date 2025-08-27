package com.example.tokobatiknusantara;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class OrderHistoryAdapter extends RecyclerView.Adapter<OrderHistoryAdapter.OrderViewHolder> {

    private Context context;
    private List<Order> orderList;

    public OrderHistoryAdapter(Context context, List<Order> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order_history, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);

        // Trans ID
        holder.tvOrderId.setText("Trans ID : " + order.getOrderId());

        // Tanggal
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        try {
            Date date = inputFormat.parse(order.getDate());
            holder.tvOrderDate.setText(outputFormat.format(date));
        } catch (ParseException e) {
            holder.tvOrderDate.setText(order.getDate());
        }

        // Total Bayar
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        String totalFormatted = formatter.format(order.getTotal()).replace("Rp", "Rp.").replace(",00", "");
        holder.tvOrderTotal.setText("Total Bayar  " + totalFormatted);

        // Metode Pembayaran
        holder.tvOrderMethod.setText(order.getMetode());

        // Status
        String statusText = "";
        int statusColor = R.color.colorGray;
        switch (order.getStatus()) {
            case 0:
                statusText = "Menunggu pembayaran";
                statusColor = R.color.colorWarning;
                break;
            case 1:
                statusText = "Diproses";
                statusColor = R.color.colorPrimary;
                break;
            case 2:
                statusText = "Selesai";
                statusColor = R.color.colorSuccess;
                break;
        }
        holder.tvOrderStatus.setText("Status\n" + statusText);
        holder.tvOrderStatus.setTextColor(ContextCompat.getColor(context, statusColor));

        // Tampilkan tombol Upload Bukti Bayar jika Transfer dan belum dibayar
        if (order.getMetode().equalsIgnoreCase("Transfer")) {
            holder.btnUploadBukti.setVisibility(View.VISIBLE);

            if (order.getStatus() == 0) {
                // Jika belum dibayar, tombol aktif
                holder.btnUploadBukti.setEnabled(true);
                holder.btnUploadBukti.setAlpha(1f); // tombol terlihat normal
                holder.btnUploadBukti.setOnClickListener(v -> {
                    Intent intent = new Intent(context, OrderConfirmation.class);
                    intent.putExtra("order_id", order.getOrderId());
                    intent.putExtra("total_amount", order.getTotal());
                    context.startActivity(intent);
                });
            } else {
                // Jika status selain 0 (misal sudah selesai), nonaktifkan tombol
                holder.btnUploadBukti.setEnabled(false);
                holder.btnUploadBukti.setAlpha(0.5f); // agar terlihat abu dan tidak bisa ditekan
                holder.btnUploadBukti.setOnClickListener(null); // hilangkan aksi klik
            }
        } else {
            holder.btnUploadBukti.setVisibility(View.GONE);
        }


        // Klik item ke detail
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, OrderDetail.class);
            intent.putExtra("order_id", order.getOrderId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public void updateData(List<Order> newOrders) {
        orderList.clear();
        orderList.addAll(newOrders);
        notifyDataSetChanged();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvOrderDate, tvOrderTotal, tvOrderMethod, tvOrderStatus;
        Button btnUploadBukti;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tvOrderId);
            tvOrderDate = itemView.findViewById(R.id.tvOrderDate);
            tvOrderTotal = itemView.findViewById(R.id.tvOrderTotal);
            tvOrderMethod = itemView.findViewById(R.id.tvOrderMethod);
            tvOrderStatus = itemView.findViewById(R.id.tvOrderStatus);
            btnUploadBukti = itemView.findViewById(R.id.btnUploadBukti);
        }
    }
}
