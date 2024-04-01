package br.edu.infnet.microservicos.model.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
public class Musica {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	public UUID id;
	@Column
	public String nome;
	@Column
	public int duracao;
}
