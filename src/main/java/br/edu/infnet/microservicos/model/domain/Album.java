package br.edu.infnet.microservicos.model.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Entity
public class Album {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Column
	private String nome;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Musica> musicas;
}
