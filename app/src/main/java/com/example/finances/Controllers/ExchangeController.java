package com.example.finances.Controllers;

import android.content.Context;
import android.util.Log;

import com.example.finances.Models.DatabaseHelper;
import com.example.finances.Models.Exchange;
import com.example.finances.Models.ExchangeResponse;
import com.example.finances.Services.ApiService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ExchangeController {

    private DatabaseHelper db;

    public ExchangeController(Context context) {
        db = new DatabaseHelper(context);
    }
    public void fetchAndSaveExchanges(ApiService api, Runnable onFinished) {

        Call<ExchangeResponse> call = api.getExchanges(
                "crypto",
                "global",
                "KD8L9kqpDlD_GPWB4nEByF8PeplSsugn"
        );

        call.enqueue(new Callback<ExchangeResponse>() {
            @Override
            public void onResponse(Call<ExchangeResponse> call, Response<ExchangeResponse> response) {

                if (response.isSuccessful() && response.body() != null) {
                    for (Exchange ex : response.body().getResults()) {
                        db.insertExchange(ex);
                    }
                }

                onFinished.run();
            }

            @Override
            public void onFailure(Call<ExchangeResponse> call, Throwable t) {
                Log.e("API", t.getMessage());
                onFinished.run();
            }
        });
    }

    public void fetchExchanges(ApiService api, FetchCallback callback) {

        Call<ExchangeResponse> call = api.getExchanges(
                "crypto",
                "global",
                "KD8L9kqpDlD_GPWB4nEByF8PeplSsugn"
        );

        call.enqueue(new Callback<ExchangeResponse>() {
            @Override
            public void onResponse(Call<ExchangeResponse> call, Response<ExchangeResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body().getResults());
                } else {
                    callback.onError(new IllegalStateException("Respuesta vacía o inválida"));
                }
            }

            @Override
            public void onFailure(Call<ExchangeResponse> call, Throwable t) {
                Log.e("API", t.getMessage());
                callback.onError(t);
            }
        });
    }

    public void saveAll(List<Exchange> exchanges) {
        for (Exchange ex : exchanges) {
            db.insertExchange(ex);
        }
    }

    public long create(Exchange ex) {
        return db.insertExchange(ex);
    }

    public List<Exchange> readAll() {
        return db.getAllExchanges();
    }

    public Exchange readOne(int id) {
        return db.getExchangeById(id);
    }

    public int update(Exchange ex) {
        return db.updateExchange(ex);
    }

    public int delete(int id) {
        return db.deleteExchange(id);
    }

    public void clear() {
        db.deleteAll();
    }

    public interface FetchCallback {
        void onSuccess(List<Exchange> exchanges);
        void onError(Throwable throwable);
    }
}