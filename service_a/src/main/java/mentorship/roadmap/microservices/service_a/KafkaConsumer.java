package mentorship.roadmap.microservices.service_a;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class KafkaConsumer {
private  ServiceA serviceA;

    @org.springframework.kafka.annotation.KafkaListener(topics = "in", groupId = "service-a-group")
    public void consume(String message){
       serviceA.saveMessageToMongoDB(message);
    }
}
