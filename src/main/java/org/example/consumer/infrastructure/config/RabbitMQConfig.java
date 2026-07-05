package org.example.consumer.infrastructure.config;

import org.example.consumer.adapter.in.messaging.RabbitMQOrderConsumer;
import org.example.consumer.usecase.ProcessOrderUseCase;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "ecommerce.nova.venda";
    public static final String QUEUE_NAME = "cobrar";
    public static final String BINDING_KEY = "cobrar";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(BINDING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public ProcessOrderUseCase processOrderUseCase() {
        return new ProcessOrderUseCase();
    }

    @Bean
    public RabbitMQOrderConsumer rabbitMQOrderConsumer(ProcessOrderUseCase processOrderUseCase) {
        return new RabbitMQOrderConsumer(processOrderUseCase);
    }
}
