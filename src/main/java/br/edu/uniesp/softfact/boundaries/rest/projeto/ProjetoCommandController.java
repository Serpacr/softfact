package br.edu.uniesp.softfact.boundaries.rest.projeto;

import br.edu.uniesp.softfact.application.projeto.ProjetoCreateRequest;
import br.edu.uniesp.softfact.application.projeto.ProjetoUpdateRequest;
import br.edu.uniesp.softfact.application.projeto.ProjetoResponse;
import br.edu.uniesp.softfact.domain.projeto.UpdateProjetoService;
import br.edu.uniesp.softfact.domain.projeto.Projeto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/projetos")
@RequiredArgsConstructor
public class ProjetoCommandController {

    private final UpdateProjetoService service;

    @PostMapping
    public ProjetoResponse criar(@RequestBody ProjetoCreateRequest request) {
        Projeto p = ProjetoMapper.toDomain(request);
        return service.criar(p);
    }

    @PutMapping("/{id}")
    public ProjetoResponse atualizar(
            @PathVariable Long id,
            @RequestBody ProjetoUpdateRequest request) {

        Projeto p = ProjetoMapper.toDomain(request);
        return service.atualizar(id, p);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
