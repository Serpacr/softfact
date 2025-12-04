package br.edu.uniesp.softfact.boundaries.rest.projeto;

import br.edu.uniesp.softfact.application.projeto.ProjetoCreateRequest;
import br.edu.uniesp.softfact.application.projeto.ProjetoUpdateRequest;
import br.edu.uniesp.softfact.domain.projeto.Projeto;

public class ProjetoMapper {

    public static Projeto toDomain(ProjetoCreateRequest req) {
        return Projeto.builder()
                .nome(req.getNome())
                .descricao(req.getDescricao())
                // NÃO lidar com IDs aqui — eles serão resolvidos no service
                .build();
    }

    public static Projeto toDomain(ProjetoUpdateRequest req) {
        return Projeto.builder()
                .nome(req.getNome())
                .descricao(req.getDescricao())
                .build();
    }
}



