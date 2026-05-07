package com.example.lab4.strategy;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Component("kafka")
public class KafkaOutputStrategy implements OutputStrategy {

    private final Producer<String, String> producer;
    private final String topic;

    public KafkaOutputStrategy(
            @Value("${kafka.bootstrap:localhost:9092}") String bootstrap,
            @Value("${kafka.topic:lab-topic}") String topic
    ) {
        this.topic = topic;

        Properties props = new Properties();
        props.put("bootstrap.servers", bootstrap);
        props.put("key.serializer","org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer","org.apache.kafka.common.serialization.StringSerializer");

        this.producer = new KafkaProducer<>(props);
    }

    @Override
    public void output(String data) {
        producer.send(new ProducerRecord<>(topic, data));
    }
}
