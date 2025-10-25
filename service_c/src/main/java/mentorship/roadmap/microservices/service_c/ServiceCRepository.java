package mentorship.roadmap.microservices.service_c;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ServiceCRepository extends JpaRepository<Message, UUID> {
}
