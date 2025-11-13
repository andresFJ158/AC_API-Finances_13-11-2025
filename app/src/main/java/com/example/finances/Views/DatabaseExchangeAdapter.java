package com.example.finances.Views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finances.Models.Exchange;
import com.example.finances.R;

import java.util.List;

public class DatabaseExchangeAdapter extends RecyclerView.Adapter<DatabaseExchangeAdapter.ViewHolder> {

    private final List<Exchange> exchanges;
    private final OnExchangeActionListener listener;

    public DatabaseExchangeAdapter(List<Exchange> exchanges, OnExchangeActionListener listener) {
        this.exchanges = exchanges;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_database_exchange, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Exchange exchange = exchanges.get(position);
        holder.txtName.setText(exchange.getName());
        holder.txtDetails.setText(holder.itemView.getContext().getString(
                R.string.database_item_details,
                exchange.getId(),
                exchange.getType(),
                exchange.getLocale()
        ));
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(exchange);
            }
        });
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(exchange);
            }
        });
    }

    @Override
    public int getItemCount() {
        return exchanges.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView txtName;
        private final TextView txtDetails;
        private final Button btnEdit;
        private final Button btnDelete;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtDatabaseName);
            txtDetails = itemView.findViewById(R.id.txtDatabaseDetails);
            btnEdit = itemView.findViewById(R.id.btnEditExchange);
            btnDelete = itemView.findViewById(R.id.btnDeleteExchange);
        }
    }

    public interface OnExchangeActionListener {
        void onEdit(Exchange exchange);
        void onDelete(Exchange exchange);
    }
}

