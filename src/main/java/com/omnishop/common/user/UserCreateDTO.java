package com.omnishop.common.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCreateDTO {

    private String numeroDocumento;

    private String tipoDocumento;

    private String nombre;

    private String cargo;

    private String email;

    private String password;

}
