package mentorship.roadmap.microservices.service_b;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ServiceBTest {
    @Mock
    private ServiceBRepository serviceBRepository;
    @Mock
    private MessageMapper messageMapper;
    @Mock
    private ServiceCClient serviceCClient;
    @InjectMocks
    private ServiceB serviceB;

    @Test
    public void saveMessageToRedis_Success(){
        MessageDto dto = new MessageDto("123",  "Test");
        Message message = new Message(dto.getId(),  dto.getText(), 300L);
        when(messageMapper.toEntity(dto)).thenReturn(message);
        when(serviceCClient.processMessage(dto)).thenReturn("OK");
        serviceB.saveMessageToRedis(dto);
        verify(serviceBRepository).save(argThat(m ->
                m.getId().equals(dto.getId()) &&
                        m.getText().equals(dto.getText()) &&
                        m.getTtl() == 300L));
        verify(serviceCClient, times(1)).processMessage(dto);

    }

    @Test
    void callServiceC_WhenProcessMessageThrowsException() {
        MessageDto dto = new MessageDto("123", "msg");
        doThrow(new RuntimeException("Service B error")).when(serviceCClient).processMessage(dto);
        Assertions.assertThrows(ServiceException.class, () -> serviceB.callServiceC(dto));
        verify(serviceCClient).processMessage(dto);
    }
    @Test
    void saveMessageToRedis_WhenSaveThrowsException_ShouldHandleGracefully() {
       MessageDto dtoMessage = new MessageDto("123",  "Test");
        when(messageMapper.toEntity(any(MessageDto.class))).thenAnswer(invocation -> {
            MessageDto dto = invocation.getArgument(0);
            return new Message(dto.getId(), dto.getText(), 300L);
        });
        doThrow(new RuntimeException("DB error"))
                .when(serviceBRepository).save(any(Message.class));

        Assertions.assertThrows(ServiceException.class, () -> serviceB.saveMessageToRedis(dtoMessage));
        verify(serviceBRepository).save(any(Message.class));
        verifyNoInteractions(serviceCClient);

    }
    @Test
    void callServiceC_Success() {
        MessageDto dto = new MessageDto("123", "message");
        when(serviceCClient.processMessage(dto)).thenReturn("response");
        serviceB.callServiceC(dto);
        verify(serviceCClient, times(1)).processMessage(dto);
    }
}
