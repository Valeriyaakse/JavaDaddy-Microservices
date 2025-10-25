package mentorship.roadmap.microservices.service_a;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class ServiceAController {
private ServiceA serviceA;

    @Operation(summary = "Сохранение сообщения в MongoDB")
    @KafkaListener(topics = "in", groupId = "service-a-group")
    public ResponseEntity<String> consume(String message){
      serviceA.saveMessageToMongoDB(message);
        return ResponseEntity.ok("Processed in Service A");
    }

}
