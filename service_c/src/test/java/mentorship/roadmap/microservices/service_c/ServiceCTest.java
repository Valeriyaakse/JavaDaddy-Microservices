package mentorship.roadmap.microservices.service_c;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.kafka.core.KafkaTemplate;


import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
    @ExtendWith(MockitoExtension.class)
    @MockitoSettings(strictness = Strictness.LENIENT)
    public class ServiceCTest {
        @Mock
        private ServiceCRepository serviceCRepository;
        @Mock
        private MessageMapper messageMapper;
        @Mock
        private KafkaTemplate<String,String> kafkaTemplate;

        @InjectMocks
        private ServiceC serviceC;

        @Test
        public void saveMessageToPostgres_Success(){
            MessageDto messageDto = new MessageDto();
             messageDto.setText("test message");

            Message message = new Message();
            message.setText("test message");
            when(messageMapper.toEntity(any())).thenReturn(message);
            when(serviceCRepository.save(any())).thenReturn(message);
            when(kafkaTemplate.send(anyString(), anyString()))
                    .thenReturn(CompletableFuture.completedFuture(null));

            Assertions.assertDoesNotThrow(() -> serviceC.saveMessageToPostgres(messageDto));

            verify(messageMapper).toEntity(messageDto);
            verify(serviceCRepository).save(message);
            verify(kafkaTemplate).send("out", messageDto.getText());
        }
        @Test
        void saveMessageToPostgres_WhenSaveThrowsException_ShouldThrowServiceException() {
            MessageDto dto = new MessageDto("123", "Test message");
            Message message = new Message(UUID.randomUUID(), "Test message");

            when(messageMapper.toEntity(dto)).thenReturn(message);
            doThrow(new RuntimeException("DB error")).when(serviceCRepository).save(message);

            Assertions.assertThrows(ServiceException.class, () -> serviceC.saveMessageToPostgres(dto));
            verify(serviceCRepository).save(message);
            verifyNoInteractions(kafkaTemplate);
        }

        @Test
        void callKafkaOut_success() {
            MessageDto messageDto = new MessageDto();
            messageDto.setText("test message");

            when(kafkaTemplate.send(anyString(), anyString()))
                    .thenReturn(CompletableFuture.completedFuture(null));
            Assertions.assertDoesNotThrow(() -> serviceC.callKafkaOut(messageDto));
            verify(kafkaTemplate).send("out", messageDto.getText());
        }

        @Test
        void callKafkaOut_WhenSendThrowsException_ShouldThrowServiceException() {
            MessageDto dto = new MessageDto("123", "msg");
            doThrow(new RuntimeException("Kafka send error")).when(kafkaTemplate).send(anyString(), anyString());
            Assertions.assertThrows(ServiceException.class, () -> serviceC.callKafkaOut(dto));
            verify(kafkaTemplate).send(anyString(), anyString());
        }

    }


