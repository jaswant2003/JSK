package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalUrl;
    private String shortCode;
    private int clicks;

    public Long getId() { return id; }

    public String getOriginalUrl() { return originalUrl; }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getShortCode() { return shortCode; }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public int getClicks() { return clicks; }

    public void setClicks(int clicks) {
        this.clicks = clicks;
    }
}