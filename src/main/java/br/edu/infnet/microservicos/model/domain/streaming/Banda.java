package br.edu.infnet.microservicos.model.domain.streaming;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Data
public class Banda {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Column
	private String nome;
	@Column
	private String descricao;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Album> albums;
}
