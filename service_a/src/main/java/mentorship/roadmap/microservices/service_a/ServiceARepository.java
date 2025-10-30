package mentorship.roadmap.microservices.service_a;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ServiceARepository extends MongoRepository<Message, UUID> {
}



