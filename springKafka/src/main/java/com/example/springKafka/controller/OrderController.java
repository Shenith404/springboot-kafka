package com.example.springKafka.controller;

import com.example.springKafka.dto.Order;
import com.example.springKafka.dto.OrderEvent;
import com.example.springKafka.kafka.OrderProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController
{
    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer)
    {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/orders")
    public ResponseEntity<?> createOrder(@RequestBody Order order){
        order.setOrderId(UUID.randomUUID().toString());

        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setOrder(order);
        orderEvent.setStatus("CREATED");
        orderEvent.setMessage("Order Created");

        orderProducer.sendMessage(orderEvent);

        return ResponseEntity.ok("Order Created");


    }

}
