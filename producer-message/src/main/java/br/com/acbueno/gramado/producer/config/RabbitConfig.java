package br.com.acbueno.gramado.producer.config;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Binding;

@Configuration
public class RabbitConfig {
	
	public static final String QUEUE = "orders.queue";
	
	public static final String EXCHANGE = "orders.exchange";
	
	@Bean
    public Queue queue() {
        return QueueBuilder.durable(QUEUE).build();
    }
	
	@Bean
	public DirectExchange exchange() {
		return new DirectExchange(EXCHANGE);
	}
	
	@Bean
	public Binding binding(Queue queue, DirectExchange exchange) {
		return BindingBuilder.bind(queue).to(exchange).with("order.routing.key");
	}

}
