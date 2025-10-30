package mentorship.roadmap.microservices.service_c;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/save")
@AllArgsConstructor
public class ServiceCController {
    private ServiceC serviceC;

    @PostMapping
    @Operation(summary = "Сохранение сообщения в PostgresSQL")
    public ResponseEntity<String> saveMessageToPostgres(@RequestBody MessageDto messageDto){
        serviceC.saveMessageToPostgres(messageDto);
        return ResponseEntity.ok("Processed in Service C");
    }


}
