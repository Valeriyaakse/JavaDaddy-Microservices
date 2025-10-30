package mentorship.roadmap.microservices.service_c;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class MessageDto {
    private String id;
    private String text;
}
