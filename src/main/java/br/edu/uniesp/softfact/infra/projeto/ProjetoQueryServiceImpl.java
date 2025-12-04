package br.edu.uniesp.softfact.infra.projeto;

import br.edu.uniesp.softfact.application.projeto.ProjetoResponse;
import br.edu.uniesp.softfact.domain.projeto.ProjetoQueryService;
import br.edu.uniesp.softfact.infra.mapper.ProjetoEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjetoQueryServiceImpl implements ProjetoQueryService {

    private final ProjetoRepository repository;
    private final ProjetoEntityMapper mapper;

    @Override
    public ProjetoResponse buscarPorId(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain)
                .map(ProjetoResponse::fromDomain)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));
    }

    @Override
    public Page<ProjetoResponse> listar(String termo, Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toDomain)
                .map(ProjetoResponse::fromDomain);
    }
}
