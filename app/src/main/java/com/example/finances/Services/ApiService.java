package com.example.finances.Services;

import com.example.finances.Models.ExchangeResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {

    @GET("reference/exchanges")
    Call<ExchangeResponse> getExchanges(
            @Query("asset_class") String assetClass,
            @Query("locale") String locale,
            @Query("apikey") String apiKey
    );
}