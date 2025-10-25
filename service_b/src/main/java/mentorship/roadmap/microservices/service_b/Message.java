package mentorship.roadmap.microservices.service_b;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;


@RedisHash("messages")
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode
public class Message {
    @Id
    private String id;
    private String text;
    @TimeToLive
    private Long ttl = 300L;

}
