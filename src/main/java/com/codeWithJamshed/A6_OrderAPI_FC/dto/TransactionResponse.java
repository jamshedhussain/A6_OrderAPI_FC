package com.codeWithJamshed.A6_OrderAPI_FC.dto;

import com.codeWithJamshed.A6_OrderAPI_FC.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private Order order;
    private String msg;
}
