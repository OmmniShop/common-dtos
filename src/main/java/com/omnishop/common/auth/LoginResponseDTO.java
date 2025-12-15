package com.omnishop.common.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {

    private String role;

    private String nombre;

    private String cargo;

    private String accessToken;

    private String refreshToken;

    private LocalDateTime accessTokenExpiresAt;


}
