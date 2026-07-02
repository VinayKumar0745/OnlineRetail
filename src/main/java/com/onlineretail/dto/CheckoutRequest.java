package com.onlineretail.dto;

public class CheckoutRequest {

    private Long userId;

    public CheckoutRequest() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}