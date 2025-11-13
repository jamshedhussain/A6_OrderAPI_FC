package com.codeWithJamshed.A6_OrderAPI_FC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class A6OrderApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(A6OrderApiApplication.class, args);
	}

}
