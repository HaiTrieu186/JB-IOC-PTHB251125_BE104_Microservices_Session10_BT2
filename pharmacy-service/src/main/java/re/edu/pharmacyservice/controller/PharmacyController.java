package re.edu.pharmacyservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PharmacyController {
    private final PharmacyProducer pharmacyProducer;

    @GetMapping
    public ResponseEntity<String> sendEvent(
        @RequestParam(defaultValue = "ABC") String medicineId
    ){

        pharmacyProducer.sendOrderEvent(
                UUID.randomUUID().toString(),
                medicineId,
                1L
        );

        return  ResponseEntity.ok().body("success");
    }
}
