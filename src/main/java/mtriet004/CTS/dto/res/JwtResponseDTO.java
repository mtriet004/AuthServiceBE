package mtriet004.CTS.dto.res;

import lombok.Data;

import java.util.List;

@Data
public class JwtResponseDTO {
    private String token;
    private String type = "Bearer";
    private String refreshToken;

    private Long id;
    private String username;
    private String email;
    private List<String> roles;

    public JwtResponseDTO(String accessToken, String refreshToken, Long id, String username, List<String> roles) {
        this.token = accessToken;
        this.refreshToken = refreshToken;
        this.id = id;
        this.username = username;
        this.roles = roles;
    }

}
