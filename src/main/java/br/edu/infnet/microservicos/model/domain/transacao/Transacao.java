package br.edu.infnet.microservicos.model.domain.transacao;

import java.util.Date;
import java.util.UUID;

public class Transacao {
	private UUID id;
	private Date data;
	private double valor;
	private String vendedor;
}
