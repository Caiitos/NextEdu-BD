package com.example.nextedubd.services.users;

import com.example.nextedubd.dtos.users.*;
import com.example.nextedubd.entities.users.Aluno;
import com.example.nextedubd.exceptions.*;
import com.example.nextedubd.repositories.users.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.nio.charset.StandardCharsets;

@Service
public class AlunoServices {
    private final AlunoRepository repository;
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;

    public AlunoServices(AlunoRepository repository, UsuarioRepository usuarios, PasswordEncoder encoder) {
        this.repository = repository;
        this.usuarios = usuarios;
        this.encoder = encoder;
    }

    @Transactional
    public AlunoResponseDTO cadastrar(AlunoCadastroDTO dto) {
        if (dto.senha().getBytes(StandardCharsets.UTF_8).length > 72)
            throw new BusinessException("A senha não pode ultrapassar 72 bytes em UTF-8 para o BCrypt.");
        String email = email(dto.email());
        if (usuarios.existsByEmailUsuarioIgnoreCase(email))
            throw new BusinessException("Este email já está cadastrado.");
        Aluno a = new Aluno();
        a.setNomeUsuario(dto.nome().trim());
        a.setEmailUsuario(email);
        a.setSenhaUsuario(encoder.encode(dto.senha()));
        return resposta(repository.save(a));
    }

    @Transactional(readOnly = true)
    public List<AlunoResponseDTO> listar() {
        return repository.findAll().stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public AlunoResponseDTO buscar(Long id) {
        return resposta(obter(id));
    }

    @Transactional
    public AlunoResponseDTO atualizar(Long id, AlunoAtualizacaoDTO dto) {
        Aluno a = obter(id);
        String email = email(dto.email());
        if (usuarios.existsByEmailUsuarioIgnoreCaseAndIdUsuarioNot(email, id))
            throw new BusinessException("Este email já está sendo utilizado por outro usuário.");
        a.setNomeUsuario(dto.nome().trim());
        a.setEmailUsuario(email);
        return resposta(repository.save(a));
    }

    @Transactional
    public void desativar(Long id) {
        Aluno a = obter(id);
        a.setAtivo(false);
        repository.save(a);
    }

    private Aluno obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado: " + id));
    }

    private String email(String v) {
        return v.trim().toLowerCase(Locale.ROOT);
    }

    private AlunoResponseDTO resposta(Aluno a) {
        return new AlunoResponseDTO(a.getIdUsuario(), a.getNomeUsuario(), a.getEmailUsuario(), a.getDataCadastro(), a.isAtivo());
    }
}
