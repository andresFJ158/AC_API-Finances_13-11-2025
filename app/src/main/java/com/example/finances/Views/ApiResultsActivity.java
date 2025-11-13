package com.example.finances.Views;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finances.Controllers.ApiClient;
import com.example.finances.Controllers.ExchangeController;
import com.example.finances.Models.Exchange;
import com.example.finances.R;
import com.example.finances.Services.ApiService;

import java.util.ArrayList;
import java.util.List;

public class ApiResultsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView emptyView;
    private Button btnRefresh;
    private Button btnSave;

    private ExchangeController controller;
    private ExchangeAdapter adapter;
    private final List<Exchange> apiResults = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api_results);

        recyclerView = findViewById(R.id.recyclerApi);
        progressBar = findViewById(R.id.progressApi);
        emptyView = findViewById(R.id.emptyApi);
        btnRefresh = findViewById(R.id.btnRefreshApi);
        btnSave = findViewById(R.id.btnSaveApi);

        controller = new ExchangeController(this);
        adapter = new ExchangeAdapter(apiResults);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        ApiService apiService = ApiClient.getRetrofit().create(ApiService.class);

        btnRefresh.setOnClickListener(v -> fetchFromApi(apiService));
        btnSave.setOnClickListener(v -> saveResults());

        btnSave.setEnabled(false);
        fetchFromApi(apiService);
    }

    private void fetchFromApi(ApiService apiService) {
        showLoading(true);
        controller.fetchExchanges(apiService, new ExchangeController.FetchCallback() {
            @Override
            public void onSuccess(List<Exchange> exchanges) {
                runOnUiThread(() -> {
                    showLoading(false);
                    apiResults.clear();
                    apiResults.addAll(exchanges);
                    adapter.notifyDataSetChanged();
                    updateEmptyState();
                    btnSave.setEnabled(!apiResults.isEmpty());
                    Toast.makeText(ApiResultsActivity.this, R.string.api_loaded, Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onError(Throwable throwable) {
                runOnUiThread(() -> {
                    showLoading(false);
                    apiResults.clear();
                    adapter.notifyDataSetChanged();
                    updateEmptyState();
                    btnSave.setEnabled(false);
                    Toast.makeText(ApiResultsActivity.this, "Error: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private void saveResults() {
        if (apiResults.isEmpty()) {
            Toast.makeText(this, R.string.api_error_empty, Toast.LENGTH_SHORT).show();
            return;
        }
        controller.saveAll(apiResults);
        Toast.makeText(this, R.string.api_saved, Toast.LENGTH_SHORT).show();
    }

    private void showLoading(boolean loading) {
        progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);
        recyclerView.setVisibility(loading ? View.GONE : View.VISIBLE);
        if (loading) {
            emptyView.setVisibility(View.GONE);
        }
    }

    private void updateEmptyState() {
        if (apiResults.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }
}

