package br.edu.infnet.microservicos.model.domain.conta;

import br.edu.infnet.microservicos.model.domain.transacao.Transacao;
import jakarta.annotation.Nullable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Nullable
public class Cartao {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private UUID id;
	private String titular;
	private String numero;
	private String descricao;
	private boolean ativo;
	private double saldo;
	private double limite;
	private Date dataVencimento;
	private List<Transacao> transacoes;

	final int TEMPO_INTERVALO_DE_TRANSACAO = -2;
	final int VENDEDOR_TRANSACAO_REPETIDO = 1;

	public void criarTransacao(String vendedor, double valor, String descricao) {
		this.isCartaoAtivo();

		Transacao transacao = new Transacao();
		transacao.setVendedor(vendedor);
		transacao.setValor(valor);
		transacao.setDataTransacao(LocalDateTime.now());

		var ultimasTransacao = this.transacoes.Where(x => x.dataTransacao >= LocalDateTime.now().plusMinutes(TEMPO_INTERVALO_DE_TRANSACAO));

		if(ultimasTransacao?.Count() >= 3)
			throw new Exception("Cartão utilizado muitas vezes em um período curto.");

		var transacaoVendedorRepetido = ultimasTransacao.Where(x => x.getVendedor().ToUpper() == transacao.getVendedor.ToUpper() && x.valor == transacao.valor).Count() == VENDEDOR_TRANSACAO_REPETIDO;

		//Transaccao valido
		transacao.id = UUID.randomUUID();

		//Diminui o limite
		this.limite = this.limite - transacao.valor;

		//Adiciona na lista de transacoes
		this.transacoes.add(transacao);


	}
	public void isCartaoAtivo() {
		if (this.ativo == false) {
			throw new Exception("Cartão não está ativo");
		}
	}
}
