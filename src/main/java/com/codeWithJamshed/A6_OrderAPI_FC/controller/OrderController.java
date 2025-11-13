package com.codeWithJamshed.A6_OrderAPI_FC.controller;


import com.codeWithJamshed.A6_OrderAPI_FC.dto.TransactionRequest;
import com.codeWithJamshed.A6_OrderAPI_FC.dto.TransactionResponse;
import com.codeWithJamshed.A6_OrderAPI_FC.entity.Order;
import com.codeWithJamshed.A6_OrderAPI_FC.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/order/v1/")
public class OrderController {

    private static final Logger log= LoggerFactory.getLogger(OrderController.class);

    private OrderService service;

    @Autowired
    public OrderController(OrderService service) {
        this.service = service;
    }

    //placeOrder
    @PostMapping("placeOrder")
    public ResponseEntity<TransactionResponse> placeOrder(@RequestBody TransactionRequest request) {
       log.info("Received request to place order : ",request.getPaymentMode());
        //return ResponseEntity.ok().body(service.placeOrder(request)); or
        //return ResponseEntity.status(HttpStatus.CREATED).body(service.placeOrder(request)); or
        //TransactionResponse res= service.placeOrder(request); return new ResponseEntity<>(res,HttpStatus.CREATED); or
        ResponseEntity<TransactionResponse> response = ResponseEntity.status(HttpStatus.CREATED).body(service.placeOrder(request));
        log.info("Order placed Successfully : orderId={},transactionId={}",
                response.getBody().getOrder().getOrderId(),
                response.getBody().getOrder().getPaymentTransaction());
        return response;
    }
    //displayOrderInfo
    @GetMapping("search/{id}")
    public ResponseEntity<Order> displayById(@PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(service.getOrderDetailsById(id));
    }
}
