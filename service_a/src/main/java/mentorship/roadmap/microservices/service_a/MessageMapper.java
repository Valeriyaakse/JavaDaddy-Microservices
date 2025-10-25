package mentorship.roadmap.microservices.service_a;

import org.springframework.stereotype.Component;

@Component
public class MessageMapper {
    public MessageDto toDto(Message message) {
        if (message == null) return null;

        MessageDto dto = new MessageDto();
        dto.setText(message.getText());
        return dto;
    }

    public Message toEntity(MessageDto dto) {
        if (dto == null) return null;

        Message message = new Message();
        message.setId(dto.getId());
        message.setText(dto.getText());
        return message;
    }
}

