package mentorship.roadmap.microservices.service_a;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "messages")
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode
public class Message {
   @Id
    private String id;
    private String text;
}
