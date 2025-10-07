package br.com.acbueno.vargina.consumer.listener;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import br.com.acbueno.vargina.consumer.config.RabbitConfig;
import br.com.acbueno.vargina.consumer.util.InstanceInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderListener {

	private final StringRedisTemplate redis;

	private final ObjectMapper mapper = new ObjectMapper();

	@Autowired
	private InstanceInfo instanceInfo;

	@RabbitListener(queues = RabbitConfig.QUEUE)
	public void consume(Message message, Channel channel) throws Exception {

		String body = new String(message.getBody());
		String orderId = mapper.readTree(body).get("id").asText();
		String key = "processed:" + orderId;

		try {
			if (Boolean.TRUE.equals(redis.hasKey(key))) {
				log.info(String.format("Já processado: %s", orderId));
				channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);

				return;
			}
			log.info(String.format("Mensagem consumida pela instância: %s", instanceInfo.getInstanceIndentifier()));
			Thread.sleep(2000);
			redis.opsForValue().set(key, "done");
			log.info(String.format("Pedido conclúido: %s", orderId));
		} catch (Exception e) {
			log.info("Erro no pedido: %s : %s", orderId, e.getMessage());
			channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, true);
		}
	}

}
