package mentorship.roadmap.microservices.service_c;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MessageMapper {
    public MessageDto toDto(Message message) {
        if (message == null) return null;

        MessageDto dto = new MessageDto();
        dto.setId(message.getId().toString());
        //dto.setId(message.getId() != null ? message.getId().toString() : null);
        dto.setText(message.getText());
        return dto;
    }

    public Message toEntity(MessageDto dto) {
        if (dto == null) return null;

        Message message = new Message();
       // if (dto.getId() != null) {
            message.setId(UUID.fromString(dto.getId()));
       // }
        message.setText(dto.getText());
        return message;
    }
}
