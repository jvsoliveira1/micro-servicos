package br.edu.infnet.microservicos.model.repository.streaming;

import br.edu.infnet.microservicos.model.domain.streaming.Banda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BandaRespository extends JpaRepository<Banda, UUID> {
}
