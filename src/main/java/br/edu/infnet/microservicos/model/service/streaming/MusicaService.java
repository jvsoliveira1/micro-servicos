package br.edu.infnet.microservicos.model.service.streaming;

import br.edu.infnet.microservicos.model.domain.streaming.Musica;
import br.edu.infnet.microservicos.model.repository.streaming.MusicaRepositoy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class MusicaService {
	@Autowired
	private MusicaRepositoy repositoy;

	public Optional<Musica> getMusica(UUID id) {
		return this.repositoy.findById(id);
	}
}
