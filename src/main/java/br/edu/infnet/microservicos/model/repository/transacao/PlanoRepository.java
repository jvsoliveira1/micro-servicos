package br.edu.infnet.microservicos.model.repository.transacao;

import br.edu.infnet.microservicos.model.domain.transacao.Plano;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PlanoRepository extends JpaRepository<Plano, UUID> {
}
