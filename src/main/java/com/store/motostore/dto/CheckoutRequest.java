package com.store.motostore.dto;

import lombok.Data;

@Data
public class CheckoutRequest {
    private Integer shippingAddressId;
    private String couponCode;
}
