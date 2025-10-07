package br.com.acbueno.gramado.producer.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import br.com.acbueno.gramado.producer.config.RabbitConfig;
import br.com.acbueno.gramado.producer.model.Order;

@Service
public class OrderService {
	
	private final RabbitTemplate rabbitTemplate;
	
	private ObjectMapper mapper = new ObjectMapper();

	public OrderService(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}
	
	public String senderOrder(Order order) throws Exception {
		rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE,
				"order.routing.key",
				 mapper.writeValueAsString(order));
		
		return "Enviando " + order.getId();
	}

}
