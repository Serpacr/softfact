package br.edu.uniesp.softfact.application.projeto;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class ProjetoResponse {

    private Long id;
    private String nome;
    private String descricao;

    private Set<Long> alunosIds;
    private Set<Long> stacksIds;

    // Converter domain → response
    public static ProjetoResponse fromDomain(br.edu.uniesp.softfact.domain.projeto.Projeto p) {
        return ProjetoResponse.builder()
                .id(p.getId())
                .nome(p.getNome())
                .descricao(p.getDescricao())
                .alunosIds(p.getAlunos().stream().map(a -> a.getId()).collect(java.util.stream.Collectors.toSet()))
                .stacksIds(p.getStacks().stream().map(s -> s.getId()).collect(java.util.stream.Collectors.toSet()))
                .build();
    }
}


