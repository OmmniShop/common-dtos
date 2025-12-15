package com.omnishop.common.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserLoginDTO {
    private UUID id;
    private String role;
    private String cargo;
    private String nombre;
    private String TipoDocumento;
    private String numeroDocumento;
}
