package mentorship.roadmap.microservices.service_a;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceARepository extends MongoRepository<Message, String> {
}



