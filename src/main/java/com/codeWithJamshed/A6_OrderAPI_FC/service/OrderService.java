package com.codeWithJamshed.A6_OrderAPI_FC.service;


import com.codeWithJamshed.A6_OrderAPI_FC.dto.TransactionRequest;
import com.codeWithJamshed.A6_OrderAPI_FC.dto.TransactionResponse;
import com.codeWithJamshed.A6_OrderAPI_FC.entity.Order;

public interface OrderService {

    public TransactionResponse placeOrder(TransactionRequest req);
    public Order getOrderDetailsById(int id);

}
