package mentorship.roadmap.microservices.service_b;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@AllArgsConstructor
@Service
public class ServiceB {
    private final MessageMapper messageMapper;
    private final ServiceBRepository serviceBRepository;
    private static final Logger log = LoggerFactory.getLogger(ServiceB.class);
    private final ServiceCClient serviceBClient;


    @Transactional
    public void saveMessageToRedis(MessageDto messageDto){
        try {
            serviceBRepository.save(messageMapper.toEntity(messageDto));
            callServiceC(messageDto);
            log.info("Сообщение сохранено в Redis");
        } catch (Exception e) {
            log.error("Ошибка при сохранении сообщения в Redis", e);
            throw new ServiceException("Ошибка в ServiceB", e);
        }
    }

    public void callServiceC(MessageDto messageDto) {
        try{
        String response = serviceBClient.processMessage(messageDto);
        log.info("Сообщение отправлено сервису C");
        } catch (Exception e){
            log.error("Ошибка при вызове сервиса C", e);
            throw new ServiceException("Ошибка в ServiceCClient", e);
        }
    }
}
