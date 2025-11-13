package com.codeWithJamshed.A6_OrderAPI_FC.service;


import com.codeWithJamshed.A6_OrderAPI_FC.dto.Payment;
import com.codeWithJamshed.A6_OrderAPI_FC.dto.TransactionRequest;
import com.codeWithJamshed.A6_OrderAPI_FC.dto.TransactionResponse;
import com.codeWithJamshed.A6_OrderAPI_FC.dummy.PaymentClient;
import com.codeWithJamshed.A6_OrderAPI_FC.entity.Order;
import com.codeWithJamshed.A6_OrderAPI_FC.exception.ResourceNotFound;
import com.codeWithJamshed.A6_OrderAPI_FC.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private PaymentClient client;

    @Autowired
    private OrderRepository repository;

    @Override
    public TransactionResponse placeOrder(TransactionRequest req) {
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString().substring(0,6));
        order.setPaymentMode(req.getPaymentMode());
        Payment payment = new Payment();
        payment.setOrderId(order.getOrderId());

        Payment paymentResponse = client.makePayment(payment);
        order.setPaymentTransaction(paymentResponse.getPaymentTransaction());
        order.setPaymentStatus(paymentResponse.getPaymentStatus());
        Order response=repository.save(order);
        return new TransactionResponse(response, "Success");
    }

    @Override
    public Order getOrderDetailsById(int id) {
        Order response = repository.findById(id).orElseThrow(() -> new ResourceNotFound("Order Not Found with id : " + id));
        return response;
    }
}
