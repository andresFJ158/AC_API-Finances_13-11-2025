package com.example.finances.Models;

public class Exchange {
    private int id;
    private String type;
    private String asset_class;
    private String locale;
    private String name;
    private String url;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAsset_class() {
        return asset_class;
    }

    public void setAsset_class(String asset_class) {
        this.asset_class = asset_class;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

}
