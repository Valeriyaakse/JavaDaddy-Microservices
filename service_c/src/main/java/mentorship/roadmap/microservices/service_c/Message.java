package mentorship.roadmap.microservices.service_c;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;


@Entity
@Table(name = "messages")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class Message {

    @Id
@GeneratedValue(strategy = GenerationType.UUID)
@Column(columnDefinition = "uuid", updatable = false, nullable = false)
private UUID id;

    @Column(name = "message_text")
    private String text;
}
