package br.edu.infnet.microservicos.model.domain.conta;

import br.edu.infnet.microservicos.model.domain.conta.exceptions.CartaoException;
import br.edu.infnet.microservicos.model.domain.exceptions.BusinessValidation;
import br.edu.infnet.microservicos.model.domain.transacao.Transacao;
import jakarta.annotation.Nullable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static java.util.Arrays.stream;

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
	private LocalDate dataVencimento;
	private List<Transacao> transacoes = new ArrayList<>();

	final int TEMPO_INTERVALO_DE_TRANSACAO = -2;
	final int VENDEDOR_TRANSACAO_REPETIDO = 1;

	public void criarTransacao(String vendedor, double valor, String descricao) throws Exception {
		CartaoException validationErrors = new CartaoException();

		this.isCartaoAtivo(validationErrors);

		Transacao transacao = new Transacao();
		transacao.setVendedor(vendedor);
		transacao.setValor(valor);
		transacao.setData(LocalDateTime.now());

		var ultimasTransacao = this.transacoes.stream().filter(transacao1 -> transacao1.getData().isAfter(LocalDateTime.now().plusMinutes(TEMPO_INTERVALO_DE_TRANSACAO)));

		if(ultimasTransacao.count() >= 3) {
			throw new Exception("Cartão utilizado muitas vezes em um período curto.");
		}

		//var transacaoVendedorRepetido = ultimasTransacao.Where(x => x.getVendedor().ToUpper() == transacao.getVendedor.ToUpper() && x.valor == transacao.valor).Count() == VENDEDOR_TRANSACAO_REPETIDO;

		long ultimasTransacao.stream().filter(x -> x.getVendedor().toUpperCase().equals(transacao.getVendedor().toUpperCase()) && x.getValor() == transacao.getValor()).count() == VENDEDOR_TRANSACAO_REPETIDO;

		//Transaccao valido
		transacao.setId(UUID.randomUUID());

		//Diminui o limite
		this.limite = this.limite - transacao.getValor();

		//Adiciona na lista de transacoes
		this.transacoes.add(transacao);


	}
	public void isCartaoAtivo(CartaoException validationErrors) {
		if (!this.isAtivo()) {
			validationErrors.AddError(new BusinessValidation() {
				@Override
				public void setErrorName(String errorName) {
					super.setErrorName(errorName);
				}
			});
		}
	}
}
