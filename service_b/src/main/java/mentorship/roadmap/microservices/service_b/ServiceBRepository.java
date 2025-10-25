package mentorship.roadmap.microservices.service_b;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceBRepository extends CrudRepository<Message, String> {
}
