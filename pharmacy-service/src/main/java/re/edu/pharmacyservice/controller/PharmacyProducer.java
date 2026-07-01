package re.edu.pharmacyservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import re.edu.pharmacyservice.entity.OrderEvent;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

@Component // Service chuan hon
@RequiredArgsConstructor
@Slf4j
public class PharmacyProducer {
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendOrderEvent(
            String orderId,
            String medicineId,
            Long quantity
    ){
      OrderEvent orderEvent = new OrderEvent();
      orderEvent.setOrderId(orderId);
      orderEvent.setMedicineId(medicineId);
      orderEvent.setQuantity(quantity);

      String data = objectMapper.writeValueAsString(orderEvent);
      log.info("Sending order event to Kafka with orderId: {}", medicineId);
      kafkaTemplate.send(
              "medicine-stock-events.",
              orderId,
              data);

      log.info("send data: {} event successfully !",data);
    }
}
