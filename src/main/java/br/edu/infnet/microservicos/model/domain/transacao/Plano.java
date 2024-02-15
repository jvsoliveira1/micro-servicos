package br.edu.infnet.microservicos.model.domain.transacao;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class Plano {
	private UUID id;
	private String nome;
	private String descricao;
	private double valor;

}
