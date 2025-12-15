package com.omnishop.common.user;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateDTO {

    private String nombre;

    private String numeroDocumento;

    private String tipoDocumento;

    private String email;

}
