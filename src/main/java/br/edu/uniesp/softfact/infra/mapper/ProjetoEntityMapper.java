package br.edu.uniesp.softfact.infra.mapper;

import br.edu.uniesp.softfact.domain.projeto.Projeto;
import br.edu.uniesp.softfact.infra.mapper.AlunoEntityMapper;
import br.edu.uniesp.softfact.infra.projeto.ProjetoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProjetoEntityMapper {

    private final AlunoEntityMapper alunoMapper;

    public ProjetoEntity toEntity(Projeto domain) {

        if (domain == null) return null;

        ProjetoEntity entity = ProjetoEntity.builder()
                .id(domain.getId())
                .nome(domain.getNome())
                .descricao(domain.getDescricao())
                .build();

        domain.getAlunos().forEach(a ->
                entity.getAlunos().add(alunoMapper.toEntity(a))
        );

        entity.getStacks().addAll(domain.getStacks());

        return entity;
    }

    public Projeto toDomain(ProjetoEntity entity) {

        if (entity == null) return null;

        Projeto domain = Projeto.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .build();

        entity.getAlunos().forEach(a ->
                domain.getAlunos().add(alunoMapper.toDomain(a))
        );

        domain.getStacks().addAll(entity.getStacks());

        return domain;
    }
}

