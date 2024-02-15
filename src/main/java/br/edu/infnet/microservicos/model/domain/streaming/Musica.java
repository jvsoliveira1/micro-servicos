package br.edu.infnet.microservicos.model.domain.streaming;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class Musica {
	private UUID id;
	private String nome;
	private Album album;
}
