package com.codeWithJamshed.A6_OrderAPI_FC.repository;


import com.codeWithJamshed.A6_OrderAPI_FC.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Integer> {
}
