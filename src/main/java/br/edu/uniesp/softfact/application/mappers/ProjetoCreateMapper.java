package br.edu.uniesp.softfact.application.mappers;

import br.edu.uniesp.softfact.application.projeto.ProjetoCreateRequest;
import br.edu.uniesp.softfact.domain.projeto.Projeto;

public interface ProjetoCreateMapper {
    Projeto toDomain(ProjetoCreateRequest request);
}
