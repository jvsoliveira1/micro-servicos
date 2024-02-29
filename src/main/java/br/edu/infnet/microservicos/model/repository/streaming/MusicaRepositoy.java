package br.edu.infnet.microservicos.model.repository.streaming;

import br.edu.infnet.microservicos.model.domain.streaming.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Repository
public interface MusicaRepositoy extends JpaRepository<Musica, UUID> {
}
