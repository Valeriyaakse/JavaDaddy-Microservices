package mentorship.roadmap.microservices.service_b;

public class ServiceException extends RuntimeException {
    public ServiceException(String message, Exception e) {
        super(message,e);
    }
}
