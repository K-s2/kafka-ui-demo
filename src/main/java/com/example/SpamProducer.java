package com.example;

import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

public class SpamProducer {

    public static void main(String[] args) throws Exception {

        Properties props = new Properties();

        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "kafka:29092");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

        KafkaProducer<String, String> producer = new KafkaProducer<>(props);

        String topic = "demo-topic";

        for (int i = 0; i < 10000; i++) {

            ProducerRecord<String, String> record =
                    new ProducerRecord<>(topic, "key-" + i, "message-" + i);

            producer.send(record);

            if (i % 1000 == 0) {
                System.out.println("sent " + i);
            }
        }

        producer.flush();
        producer.close();

        System.out.println("DONE");
    }
}
