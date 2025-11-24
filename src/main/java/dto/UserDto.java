package dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import unum.StatusEnum;

import java.time.Instant;
import java.util.UUID;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDto {
    private String userName;
    private String email;
    private String phoneNumber;
    private String firstName;
    private String lastName;
    private String passport;
    private StatusEnum status;
}
