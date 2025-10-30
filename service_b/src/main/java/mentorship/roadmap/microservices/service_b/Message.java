package mentorship.roadmap.microservices.service_b;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;

import java.util.UUID;


@RedisHash("messages")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Message {
    @Id
    private UUID id;
    private String text;
    @TimeToLive
    private Long ttl = 300L;

}
