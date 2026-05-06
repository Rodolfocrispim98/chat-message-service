package chat.message.api.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Builder
@Data
@Getter
@Setter
public class User {
    private Long id;
    private String firstName;
    private String lastName;
}
