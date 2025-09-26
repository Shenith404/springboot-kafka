package com.example.springKafka.kafka;

import com.example.springKafka.dto.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer
{
    private  static  final Logger logger = LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(topics = "${spring.kafka.topic.name}",
    groupId = "${spring.kafka.consumer.group-id}")
    public void consumeOrder(OrderEvent orderEvent) throws InterruptedException {

        Thread.sleep(2000);
        orderEvent.setStatus("RECEIVED");
        orderEvent.setMessage("Order Received");
        logger.info("Order Received  {}",orderEvent.toString());
    }
}
