package com.example.nextedubd.services.users;

import com.example.nextedubd.dtos.users.*;
import com.example.nextedubd.entities.users.Professor;
import com.example.nextedubd.exceptions.*;
import com.example.nextedubd.repositories.users.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.nio.charset.StandardCharsets;

@Service
public class ProfessorServices {
    private final ProfessorRepository repository;
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;

    public ProfessorServices(ProfessorRepository repository, UsuarioRepository usuarios, PasswordEncoder encoder) {
        this.repository = repository;
        this.usuarios = usuarios;
        this.encoder = encoder;
    }

    @Transactional
    public ProfessorResponseDTO cadastrar(ProfessorCadastroDTO dto) {
        if (dto.senha().getBytes(StandardCharsets.UTF_8).length > 72)
            throw new BusinessException("A senha não pode ultrapassar 72 bytes em UTF-8 para o BCrypt.");
        String email = email(dto.email());
        if (usuarios.existsByEmailUsuarioIgnoreCase(email))
            throw new BusinessException("Este email já está cadastrado.");
        Professor p = new Professor();
        p.setNomeUsuario(dto.nome().trim());
        p.setEmailUsuario(email);
        p.setSenhaUsuario(encoder.encode(dto.senha()));
        p.setEspecialidade(dto.especialidade().trim());
        p.setDescricao(dto.descricao());
        return resposta(repository.save(p));
    }

    @Transactional(readOnly = true)
    public List<ProfessorResponseDTO> listar() {
        return repository.findAll().stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public ProfessorResponseDTO buscar(Long id) {
        return resposta(obter(id));
    }

    @Transactional
    public ProfessorResponseDTO atualizar(Long id, ProfessorAtualizacaoDTO dto) {
        Professor p = obter(id);
        String email = email(dto.email());
        if (usuarios.existsByEmailUsuarioIgnoreCaseAndIdUsuarioNot(email, id))
            throw new BusinessException("Este email já está sendo utilizado por outro usuário.");
        p.setNomeUsuario(dto.nome().trim());
        p.setEmailUsuario(email);
        p.setEspecialidade(dto.especialidade().trim());
        p.setDescricao(dto.descricao());
        return resposta(repository.save(p));
    }

    @Transactional
    public void desativar(Long id) {
        Professor p = obter(id);
        p.setAtivo(false);
        repository.save(p);
    }

    private Professor obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Professor não encontrado: " + id));
    }

    private String email(String v) {
        return v.trim().toLowerCase(Locale.ROOT);
    }

    private ProfessorResponseDTO resposta(Professor p) {
        return new ProfessorResponseDTO(p.getIdUsuario(), p.getNomeUsuario(), p.getEmailUsuario(), p.getEspecialidade(), p.getDescricao(), p.getDataCadastro(), p.isAtivo());
    }
}
