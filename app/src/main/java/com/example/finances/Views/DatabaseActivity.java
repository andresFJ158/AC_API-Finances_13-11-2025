package com.example.finances.Views;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finances.Controllers.ExchangeController;
import com.example.finances.Models.Exchange;
import com.example.finances.R;

import java.util.ArrayList;
import java.util.List;

public class DatabaseActivity extends AppCompatActivity implements DatabaseExchangeAdapter.OnExchangeActionListener {

    private ExchangeController controller;
    private DatabaseExchangeAdapter adapter;
    private final List<Exchange> exchanges = new ArrayList<>();

    private RecyclerView recyclerView;
    private TextView emptyView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_database);

        controller = new ExchangeController(this);
        recyclerView = findViewById(R.id.recyclerDatabase);
        emptyView = findViewById(R.id.emptyDatabase);

        adapter = new DatabaseExchangeAdapter(exchanges, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        Button btnAdd = findViewById(R.id.btnAddExchange);
        Button btnRefresh = findViewById(R.id.btnRefreshDatabase);

        btnAdd.setOnClickListener(v -> showExchangeDialog(null));
        btnRefresh.setOnClickListener(v -> reloadData());

        reloadData();
    }

    @Override
    public void onEdit(Exchange exchange) {
        showExchangeDialog(exchange);
    }

    @Override
    public void onDelete(Exchange exchange) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.database_delete_title)
                .setMessage(R.string.database_delete_confirm)
                .setNegativeButton(R.string.dialog_cancel, null)
                .setPositiveButton(R.string.database_delete_accept, (dialog, which) -> {
                    controller.delete(exchange.getId());
                    Toast.makeText(this, R.string.database_deleted, Toast.LENGTH_SHORT).show();
                    reloadData();
                })
                .show();
    }

    private void reloadData() {
        exchanges.clear();
        exchanges.addAll(controller.readAll());
        adapter.notifyDataSetChanged();
        updateEmptyState();
    }

    private void updateEmptyState() {
        if (exchanges.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }

    private void showExchangeDialog(@Nullable Exchange existing) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_exchange_form, null);

        EditText inputId = view.findViewById(R.id.inputDialogId);
        EditText inputName = view.findViewById(R.id.inputDialogName);
        EditText inputType = view.findViewById(R.id.inputDialogType);
        EditText inputAsset = view.findViewById(R.id.inputDialogAsset);
        EditText inputLocale = view.findViewById(R.id.inputDialogLocale);
        EditText inputUrl = view.findViewById(R.id.inputDialogUrl);

        if (existing != null) {
            inputId.setText(String.valueOf(existing.getId()));
            inputId.setEnabled(false);
            inputName.setText(existing.getName());
            inputType.setText(existing.getType());
            inputAsset.setText(existing.getAsset_class());
            inputLocale.setText(existing.getLocale());
            inputUrl.setText(existing.getUrl());
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(existing == null ? R.string.dialog_title_new : R.string.dialog_title_edit)
                .setView(view)
                .setPositiveButton(R.string.dialog_save, null)
                .setNegativeButton(R.string.dialog_cancel, (d, which) -> d.dismiss())
                .create();

        dialog.setOnShowListener(dlg -> {
            Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            positive.setOnClickListener(v -> {
                if (validateForm(existing == null, inputId, inputName, inputType, inputAsset, inputLocale, inputUrl)) {
                    Exchange exchange = new Exchange();
                    exchange.setId(Integer.parseInt(inputId.getText().toString()));
                    exchange.setName(inputName.getText().toString().trim());
                    exchange.setType(inputType.getText().toString().trim());
                    exchange.setAsset_class(inputAsset.getText().toString().trim());
                    exchange.setLocale(inputLocale.getText().toString().trim());
                    exchange.setUrl(inputUrl.getText().toString().trim());

                    if (existing == null) {
                        controller.create(exchange);
                        Toast.makeText(this, R.string.database_saved, Toast.LENGTH_SHORT).show();
                    } else {
                        controller.update(exchange);
                        Toast.makeText(this, R.string.database_updated, Toast.LENGTH_SHORT).show();
                    }

                    reloadData();
                    dialog.dismiss();
                }
            });
        });

        dialog.show();
    }

    private boolean validateForm(boolean requireId, EditText inputId, EditText inputName, EditText inputType,
                                 EditText inputAsset, EditText inputLocale, EditText inputUrl) {
        if (requireId && TextUtils.isEmpty(inputId.getText())) {
            inputId.setError(getString(R.string.dialog_id));
            return false;
        }

        if (TextUtils.isEmpty(inputName.getText())) {
            inputName.setError(getString(R.string.dialog_name));
            return false;
        }

        if (TextUtils.isEmpty(inputType.getText())) {
            inputType.setError(getString(R.string.dialog_type));
            return false;
        }

        if (TextUtils.isEmpty(inputAsset.getText())) {
            inputAsset.setError(getString(R.string.dialog_asset_class));
            return false;
        }

        if (TextUtils.isEmpty(inputLocale.getText())) {
            inputLocale.setError(getString(R.string.dialog_locale));
            return false;
        }

        if (TextUtils.isEmpty(inputUrl.getText())) {
            inputUrl.setError(getString(R.string.dialog_url));
            return false;
        }

        return true;
    }
}

