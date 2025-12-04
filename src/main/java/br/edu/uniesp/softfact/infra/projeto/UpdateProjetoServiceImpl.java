package br.edu.uniesp.softfact.infra.projeto;

import br.edu.uniesp.softfact.application.projeto.ProjetoResponse;
import br.edu.uniesp.softfact.domain.projeto.Projeto;
import br.edu.uniesp.softfact.domain.projeto.UpdateProjetoService;
import br.edu.uniesp.softfact.infra.aluno.AlunoRepository;
import br.edu.uniesp.softfact.infra.mapper.ProjetoEntityMapper;
import br.edu.uniesp.softfact.infra.stack.StackRepository;
import br.edu.uniesp.softfact.zo.old.stack.StackTecnologia;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateProjetoServiceImpl implements UpdateProjetoService {

    private final ProjetoRepository projetoRepository;
    private final AlunoRepository alunoRepository;
    private final StackRepository stackRepository;
    private final ProjetoEntityMapper mapper;

    @Override
    public ProjetoResponse criar(Projeto domain) {

        ProjetoEntity entity = mapper.toEntity(domain);

        // Mapear alunos
        domain.getAlunos().forEach(a ->
                alunoRepository.findById(a.getId())
                        .ifPresent(entity.getAlunos()::add)
        );

        // Mapear stacks
        domain.getStacks().forEach(s ->
                stackRepository.findById(s.getId())
                        .ifPresent(entity.getStacks()::add)
        );

        ProjetoEntity saved = projetoRepository.save(entity);

        return ProjetoResponse.fromDomain(mapper.toDomain(saved));
    }

    @Override
    public ProjetoResponse atualizar(Long id, Projeto domain) {

        domain.setId(id);

        ProjetoEntity entity = mapper.toEntity(domain);

        entity.getAlunos().clear();
        domain.getAlunos().forEach(a ->
                alunoRepository.findById(a.getId()).ifPresent(entity.getAlunos()::add)
        );

        entity.getStacks().clear();
        domain.getStacks().forEach(s ->
                stackRepository.findById(s.getId()).ifPresent(entity.getStacks()::add)
        );

        ProjetoEntity saved = projetoRepository.save(entity);

        return ProjetoResponse.fromDomain(mapper.toDomain(saved));
    }

    @Override
    public void excluir(Long id) {
        projetoRepository.deleteById(id);
    }
}
