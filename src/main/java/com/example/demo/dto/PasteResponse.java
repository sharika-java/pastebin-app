package com.example.demo.dto;

import java.time.Instant;

public class PasteResponse {
    private String content;
    private Integer remainingViews;
    private Instant expiresAt;

    public PasteResponse(String content, Integer remainingViews, Instant expiresAt) {
        this.content = content;
        this.remainingViews = remainingViews;
        this.expiresAt = expiresAt;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getRemainingViews() {
        return remainingViews;
    }

    public void setRemainingViews(Integer remainingViews) {
        this.remainingViews = remainingViews;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }
}
