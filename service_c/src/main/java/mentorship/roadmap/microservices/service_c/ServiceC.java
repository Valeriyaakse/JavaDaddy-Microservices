package mentorship.roadmap.microservices.service_c;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
@AllArgsConstructor
public class ServiceC {
    private final MessageMapper messageMapper;
    private final ServiceCRepository serviceCRepository;
    private static final Logger log = LoggerFactory.getLogger(ServiceC.class);
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Transactional
    public void saveMessageToPostgres(MessageDto messageDto){
       try {
           Message message = messageMapper.toEntity(messageDto);
           serviceCRepository.save(message);
           callKafkaOut(messageDto);
           log.info("Сообщение сохранено в PostgresSQL");
       } catch (Exception e){
           log.error("Ошибка при сохранении сообщения в Postgres", e);
           throw new ServiceException("Ошибка в ServiceC", e);
       }
    }

    public void callKafkaOut(MessageDto messageDto) {
        try {
        kafkaTemplate.send("out", messageDto.getText());
        log.info("Сообщение отправлено в топик out");
        } catch (Exception e){
            log.error("Ошибка при вызове топика out", e);
            throw new ServiceException("Ошибка в callKafkaOut", e);
        }
    }
}
