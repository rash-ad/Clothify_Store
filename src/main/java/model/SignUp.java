package model;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SignUp {
    private String  fullName;
    private String emailAddress;
    private String phoneNumber;
    private String userName;
    private String password;
    private String role;


}

