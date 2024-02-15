package br.edu.infnet.microservicos.model.domain.streaming;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class Album {
	private UUID id;
	private String nome;
	private Banda banda;
	private List<Musica> musicas;
}
