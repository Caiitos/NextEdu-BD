package com.example.nextedubd.services.content;

import com.example.nextedubd.dtos.content.*;
import com.example.nextedubd.entities.content.*;
import com.example.nextedubd.exceptions.*;
import com.example.nextedubd.repositories.content.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AulaServices {
    private final AulaRepository repository;
    private final ModuloRepository modulos;

    public AulaServices(AulaRepository repository, ModuloRepository modulos) {
        this.repository = repository;
        this.modulos = modulos;
    }

    @Transactional
    public AulaResponseDTO cadastrar(AulaCadastroDTO dto) {
        Modulo m = modulo(dto.idModulo());
        if (repository.existsByModulo_IdModuloAndOrdem(dto.idModulo(), dto.ordem()))
            throw new BusinessException("Já existe uma aula com essa ordem neste módulo.");
        Aula a = new Aula();
        preencher(a, dto.titulo(), dto.conteudo(), dto.duracao(), dto.descricao(), dto.urlVideo(), dto.ordem(), m);
        return resposta(repository.save(a));
    }

    @Transactional(readOnly = true)
    public List<AulaResponseDTO> listarPorModulo(Long id) {
        modulo(id);
        return repository.findByModulo_IdModuloOrderByOrdemAsc(id).stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public AulaResponseDTO buscar(Long id) {
        return resposta(obter(id));
    }

    @Transactional
    public AulaResponseDTO atualizar(Long id, AulaAtualizacaoDTO dto) {
        Aula a = obter(id);
        Modulo m = modulo(dto.idModulo());
        if (repository.existsByModulo_IdModuloAndOrdemAndIdAulaNot(dto.idModulo(), dto.ordem(), id))
            throw new BusinessException("Já existe uma aula com essa ordem neste módulo.");
        preencher(a, dto.titulo(), dto.conteudo(), dto.duracao(), dto.descricao(), dto.urlVideo(), dto.ordem(), m);
        return resposta(repository.save(a));
    }

    @Transactional
    public void excluir(Long id) {
        obter(id);
        repository.deleteById(id);
    }

    private void preencher(Aula a, String t, String c, int d, String desc, String url, int o, Modulo m) {
        a.setTitulo(t.trim());
        a.setConteudo(c.trim());
        a.setDuracao(d);
        a.setDescricao(desc);
        a.setUrlVideo(url);
        a.setOrdem(o);
        a.setModulo(m);
    }

    private Aula obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Aula não encontrada: " + id));
    }

    private Modulo modulo(Long id) {
        return modulos.findById(id).orElseThrow(() -> new ResourceNotFoundException("Módulo não encontrado: " + id));
    }

    private AulaResponseDTO resposta(Aula a) {
        return new AulaResponseDTO(a.getIdAula(), a.getTitulo(), a.getConteudo(), a.getDuracao(), a.getDescricao(), a.getUrlVideo(), a.getOrdem(), a.getModulo().getIdModulo());
    }
}
