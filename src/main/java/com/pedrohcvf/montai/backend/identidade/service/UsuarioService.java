package com.pedrohcvf.montai.backend.identidade.service;

import com.pedrohcvf.montai.backend.compartilhado.cripto.Cifrador;
import com.pedrohcvf.montai.backend.compartilhado.cripto.GeradorHash;
import com.pedrohcvf.montai.backend.compartilhado.erros.custom.ConflitoException;
import com.pedrohcvf.montai.backend.identidade.dto.CadastroUsuarioRequest;
import com.pedrohcvf.montai.backend.identidade.entity.Usuario;
import com.pedrohcvf.montai.backend.identidade.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private static final String TERMOS_VERSAO_ATUAL = "1.0";

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final Cifrador cifrador;
    private final GeradorHash geradorHash;

    @Transactional
    public UUID cadastrar(CadastroUsuarioRequest request){
        String email = request.email().strip().toLowerCase();
        String cpf = request.cpf().replaceAll("\\D", "");
        String cpfHash = geradorHash.gerar(cpf);

        if (usuarioRepository.existsByEmail(email)){
            throw new ConflitoException("Email já cadastrado.");
        }
        if (usuarioRepository.existsByCpfHash(cpfHash)){
            throw new ConflitoException("CPF já cadastrado.");
        }

        Usuario usuario = new Usuario(
                request.nome(),
                email,
                passwordEncoder.encode(request.senha()),
                cifrador.cifrar(cpf),
                cpfHash,
                TERMOS_VERSAO_ATUAL
        );

        return usuarioRepository.save(usuario).getId();
    }
}
