package com.biolab.escola.DTOs;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor @Data
public class AlunoDTO {
    private Long id;
    private String nome;
    @Email
    private String email;
    private String ra;
}
