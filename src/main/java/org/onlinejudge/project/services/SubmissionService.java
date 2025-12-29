package org.onlinejudge.project.services;

import java.io.IOException;
import java.nio.channels.Channel;
import java.util.concurrent.TimeoutException;

import org.onlinejudge.project.configurations.RabbitMQConnector;
import org.onlinejudge.project.models.SubmissionDAO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;

@Service
public class SubmissionService {

  private final RabbitTemplate rabbitTemplate;

  public SubmissionService(RabbitTemplate rabbitTemplate){
    this.rabbitTemplate = rabbitTemplate;
  }

  public void publish(SubmissionDAO submission){
    rabbitTemplate.convertAndSend(RabbitMQConnector.EXCHANGE, RabbitMQConnector.ROUTING_KEY, submission);
  }
  
}
