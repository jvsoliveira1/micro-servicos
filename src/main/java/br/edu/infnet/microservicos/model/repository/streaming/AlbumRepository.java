package br.edu.infnet.microservicos.model.repository.streaming;

import br.edu.infnet.microservicos.model.domain.streaming.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AlbumRepository extends JpaRepository<Album, UUID> {
}
