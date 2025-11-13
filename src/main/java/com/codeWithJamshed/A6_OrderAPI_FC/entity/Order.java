package com.codeWithJamshed.A6_OrderAPI_FC.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name="Order_tb")
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    private String orderId;
    private String paymentMode;

    private String paymentTransaction;
    private String paymentStatus;

}
