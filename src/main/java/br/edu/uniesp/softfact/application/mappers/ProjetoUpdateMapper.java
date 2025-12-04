package br.edu.uniesp.softfact.application.mappers;

import br.edu.uniesp.softfact.application.projeto.ProjetoUpdateRequest;
import br.edu.uniesp.softfact.domain.projeto.Projeto;

public interface ProjetoUpdateMapper {
    Projeto toDomain(Long id, ProjetoUpdateRequest request);
}
