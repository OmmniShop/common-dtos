package com.omnishop.common.user;

import com.omnishop.common.role.RoleDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {

    private UUID id;

    private String numeroDocumento;

    private String tipoDocumento;

    private String nombre;

    private String cargo;

    private RoleDTO role;

    private String email;
}
