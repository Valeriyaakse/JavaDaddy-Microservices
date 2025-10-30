package mentorship.roadmap.microservices.service_b;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MessageMapper {
    public MessageDto toDto(Message message) {
        if (message == null) return null;

        MessageDto dto = new MessageDto();
        dto.setId(message.getId().toString());
        dto.setText(message.getText());
        return dto;
    }

    public Message toEntity(MessageDto dto) {
        if (dto == null) return null;

        Message message = new Message();
        message.setId(UUID.fromString(dto.getId()));
        message.setText(dto.getText());
        message.setTtl(300L);
        return message;
    }
}

