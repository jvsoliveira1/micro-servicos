package br.edu.infnet.microservicos.model.domain.streaming;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import net.minidev.json.annotate.JsonIgnore;

import javax.persistence.ManyToOne;
import java.util.UUID;

@Getter
@Setter
@Entity
@Data
public class Musica {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private UUID id;
	@Column
	private String nome;
	@Column
	public int duracao;
	@JsonIgnore
	@ManyToOne
	private Album album;
}
