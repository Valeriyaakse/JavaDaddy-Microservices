package mentorship.roadmap.microservices.service_c;

public class ServiceException extends RuntimeException {
    public ServiceException(String message, Exception e) {
        super(message, e);
    }
}
