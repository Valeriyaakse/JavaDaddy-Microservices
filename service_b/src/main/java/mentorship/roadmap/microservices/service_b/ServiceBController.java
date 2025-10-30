package mentorship.roadmap.microservices.service_b;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/process")
@AllArgsConstructor
public class ServiceBController {
private ServiceB serviceB;

    @PostMapping
    @Operation(summary = "Сохранение сообщения в Redis")
    public ResponseEntity<String> saveMessageToRedis(@RequestBody MessageDto messageDto) {
        String type = messageDto.getText().contains("important") ? "important" : "normal";

        if ("important".equals(type)) {
        serviceB.saveMessageToRedis(messageDto);
        } else {
            serviceB.callServiceC(messageDto);
        }
        return ResponseEntity.ok("Processed in Service B");
    }

}
