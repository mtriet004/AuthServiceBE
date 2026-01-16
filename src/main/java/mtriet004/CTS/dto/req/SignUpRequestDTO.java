package mtriet004.CTS.dto.req;

import lombok.Data;

import java.util.Set;

@Data
public class SignUpRequestDTO {
    private String username;
    private String email;
    private String password;
    private Set<String> roles;
}
