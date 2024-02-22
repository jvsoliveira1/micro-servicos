package br.edu.infnet.microservicos.model.domain.streaming;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import net.minidev.json.annotate.JsonIgnore;

import javax.persistence.ManyToOne;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Data
public class Album {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private UUID id;
	@Column
	private String nome;
	@JsonIgnore
	private Banda banda;
	@ManyToOne
	private List<Musica> musicas;
}
