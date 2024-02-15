package br.edu.infnet.microservicos.model.domain.streaming;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class Banda {
	private UUID id;
	private String nome;
	private List<Album> albums;
}
