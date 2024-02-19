package br.edu.infnet.microservicos.model.domain.conta;

import br.edu.infnet.microservicos.model.domain.streaming.Musica;
import jakarta.annotation.Nullable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Nullable
public class Playlist {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private UUID id;
	private String nome;
	private boolean publica;
	private List<Musica> musicas;
}
