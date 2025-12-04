package br.edu.uniesp.softfact.infra.stack;

import br.edu.uniesp.softfact.zo.old.stack.StackTecnologia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StackRepository extends JpaRepository<StackTecnologia, Long> {

    Optional<StackTecnologia> findByNome(String nome);
}
