package mentorship.roadmap.microservices.service_a;


import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class ServiceA {

    private final ServiceARepository serviceARepository;
    private static final Logger log = LoggerFactory.getLogger(ServiceA.class);
    private final ServiceBClient serviceBClient;
    private final MessageMapper messageMapper;

    @Transactional
    public void saveMessageToMongoDB(String message){
        try {
            Message msg = new Message();
            msg.setText(message);
            serviceARepository.save(msg);
            callServiceB(messageMapper.toDto(msg));
            log.info("сообщение сохранено в MongoDB c id " + msg.getId());
        } catch (Exception e) {
            log.error("Ошибка при сохранении сообщения в MongoDB", e);
            throw new ServiceException("Ошибка в ServiceA", e);
        }
    }

    public void callServiceB(MessageDto messageDto) {
        try {
            String response = serviceBClient.processMessage(messageDto);
            log.info("Сообщение отправлено сервису B");
        } catch (Exception e){
            log.error("Ошибка при вызове сервиса B", e);
            throw new ServiceException("Ошибка в ServiceBClient", e);
        }
    }
}

