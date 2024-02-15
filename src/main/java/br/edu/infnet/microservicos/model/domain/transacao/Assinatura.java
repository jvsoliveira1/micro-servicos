package br.edu.infnet.microservicos.model.domain.transacao;


import java.util.Date;
import java.util.UUID;

public class Assinatura {
	private UUID id;
	private Plano plano;
	private boolean ativo;
	private Date data;
}
