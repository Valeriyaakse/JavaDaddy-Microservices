package mentorship.roadmap.microservices.service_a;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "service-b", url = "http://service-b:8080")
public interface ServiceBClient {
    @PostMapping("/api/process")
    String processMessage(@RequestBody MessageDto message);
}

