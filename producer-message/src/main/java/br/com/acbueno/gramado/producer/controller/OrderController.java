package br.com.acbueno.gramado.producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.acbueno.gramado.producer.model.Order;
import br.com.acbueno.gramado.producer.service.OrderService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
	
	@Autowired
    OrderService orderService;
	
	@PostMapping
	public ResponseEntity<String> sendOrder(@RequestBody Order order) throws Exception {
		return ResponseEntity.ok().body(orderService.senderOrder(order));
	}

}
