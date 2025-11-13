package com.codeWithJamshed.A6_OrderAPI_FC.dummy;

import com.codeWithJamshed.A6_OrderAPI_FC.dto.Payment;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="PAYMENTAPI")
public interface PaymentClient {

    @PostMapping("/payment/v1")
    Payment makePayment(@RequestBody Payment request);

}
