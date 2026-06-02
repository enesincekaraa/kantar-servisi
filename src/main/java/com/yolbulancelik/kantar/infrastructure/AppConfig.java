package com.yolbulancelik.kantar.infrastructure;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${rabbitmq.queue.fatura-cikis}")
    private String faturaKuyruguAdi;

    @Value("${rabbitmq.exchange.kantar}")
    private String exchangeAdi;

    @Value("${rabbitmq.routing-key.kantar-cikis}")
    private String routingKey;

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }




    @Bean
    public Queue faturaKuyrugu(){
        return new Queue(faturaKuyruguAdi);
    }

    @Bean
    public TopicExchange kantarExchange(){
        return new TopicExchange(exchangeAdi);
    }

    @Bean
    public Binding faturaBinding(Queue faturaKuyrugu, TopicExchange kantarExchange) {
        return BindingBuilder.bind(faturaKuyrugu).to(kantarExchange).with(routingKey);
    }






}
