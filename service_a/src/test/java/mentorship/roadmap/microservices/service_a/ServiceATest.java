package mentorship.roadmap.microservices.service_a;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ServiceATest {
    @Mock
    private ServiceARepository serviceARepository;
    @Mock
    private MessageMapper messageMapper;
    @Mock
    private ServiceBClient serviceBClient;
    @InjectMocks
    private ServiceA serviceA;

    @Test
    public void saveMessageToMongoDB_Success(){
        String text = "Test";
        Message message = new Message("123", text);
        MessageDto dto = new MessageDto("123", text);
        doAnswer(invocation -> {
            Message arg = invocation.getArgument(0);
            arg.setId("123");
            return null;
        }).when(serviceARepository).save(any(Message.class));
        when(messageMapper.toDto(any(Message.class))).thenReturn(dto);
        when(serviceBClient.processMessage(dto)).thenReturn("OK");
        serviceA.saveMessageToMongoDB(text);
        verify(serviceARepository).save(message);
        verify(serviceBClient, times(1)).processMessage(dto);

    }

    @Test
    void callServiceB_WhenProcessMessageThrowsException_ShouldHandleGracefully() {
        MessageDto dto = new MessageDto("123", "msg");
        doThrow(new RuntimeException("Service B error")).when(serviceBClient).processMessage(dto);
        Assertions.assertThrows(ServiceException.class, () -> serviceA.callServiceB(dto));
        verify(serviceBClient).processMessage(dto);
    }
    @Test
    void saveMessageToMongoDB_WhenSaveThrowsException_ShouldHandleGracefully() {
        String text = "Test error";
        doThrow(new RuntimeException("DB error")).when(serviceARepository).save(any(Message.class));
        Assertions.assertThrows(ServiceException.class, () -> serviceA.saveMessageToMongoDB(text));
        verify(serviceARepository).save(any(Message.class));
        verifyNoInteractions(serviceBClient);
    }
    @Test
    void callServiceB_Success() {

        MessageDto dto = new MessageDto("123", "message");
        when(serviceBClient.processMessage(dto)).thenReturn("response");
        serviceA.callServiceB(dto);
        verify(serviceBClient, times(1)).processMessage(dto);
    }
}
