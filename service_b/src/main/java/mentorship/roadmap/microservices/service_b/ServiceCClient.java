package mentorship.roadmap.microservices.service_b;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "service-c", url = "http://service-c:8080")
public interface ServiceCClient {
    @PostMapping("/api/save")
    String processMessage(@RequestBody MessageDto message);
}
