package com.pedrohcvf.montai.backend.identidade.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record CadastroUsuarioRequest(
        @NotBlank(message = "O nome do usuário é obrigatório")
        @Size(max = 150, min = 3, message = "O nome deve ter entre 3 e 150 caracteres")
        String nome,

        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Email inválido")
        @Size(max = 255, message = "O email deve ter no máximo 255 caracteres")
        String email,

        @NotBlank(message = "Senha é obrigatória")
        @Size(min = 8,max = 70, message = "A senha deve ter entre 8 e 70 caracteres")
        String senha,

        @NotBlank(message = "CPF é obrigatório")
        @CPF(message = "CPF inválido")
        String cpf,

        @AssertTrue(message = "É preciso aceitar os termos de uso")
        Boolean aceitouTermos
) {}
