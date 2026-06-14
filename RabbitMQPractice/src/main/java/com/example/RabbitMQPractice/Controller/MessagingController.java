package com.example.RabbitMQPractice.Controller;


import com.example.RabbitMQPractice.Publisher.RabbitMQProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app/v1")
public class MessagingController {

@Autowired
    RabbitMQProducer rabbitMQProducer;

    public MessagingController(RabbitMQProducer rabbitMQProducer) {
        this.rabbitMQProducer = rabbitMQProducer;
    }

@GetMapping("/publish")
    public ResponseEntity<String>sendMessage(@RequestParam("Message") String message){


        rabbitMQProducer.sendMessage(message);
       return   ResponseEntity.ok(" Message Sent to RabbitMQ ::: "  );
}


}
