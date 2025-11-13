package com.example.finances.Models;

import java.util.List;

public class ExchangeResponse {
    private List<Exchange> results;
    private String status;
    private String request_id;
    private int count;

    public List<Exchange> getResults() {
        return results;
    }
}
