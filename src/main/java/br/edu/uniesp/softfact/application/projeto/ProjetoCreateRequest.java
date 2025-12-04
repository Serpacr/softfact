package br.edu.uniesp.softfact.application.projeto;

import lombok.Data;

import java.util.Set;

@Data
public class ProjetoCreateRequest {
    private String nome;
    private String descricao;
    private Set<Long> alunosIds;
    private Set<Long> stacksIds;
}


