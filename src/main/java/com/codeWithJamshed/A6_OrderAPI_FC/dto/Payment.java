package com.codeWithJamshed.A6_OrderAPI_FC.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    private int paymentId;
    private String paymentTransaction;
    private String paymentStatus;

    private double productPrice;
    private String orderId;


}
