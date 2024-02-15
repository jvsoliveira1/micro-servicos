package br.edu.infnet.microservicos.model.domain.conta;

import br.edu.infnet.microservicos.model.domain.streaming.Musica;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class Playlist {
	private UUID id;
	private String nome;
	private boolean publica;
	private List<Musica> musicas;
}
