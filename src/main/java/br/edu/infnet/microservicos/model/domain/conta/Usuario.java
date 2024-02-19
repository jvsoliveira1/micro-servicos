package br.edu.infnet.microservicos.model.domain.conta;

import br.edu.infnet.microservicos.model.domain.transacao.Assinatura;
import br.edu.infnet.microservicos.model.domain.transacao.Plano;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private UUID id;
	private String cpf;
	private String nome;
	private String senha;
	private List<Cartao> cartoes = new ArrayList<>();
	private List<Playlist> playlists = new ArrayList<>();
	private List<Assinatura> assinaturas = new ArrayList<>();

	public void Criar(String nome, Plano plano, Cartao cartao) {
		this.nome = nome;
		//Assinar um plano
		this.AssinarPlano(plano, cartao);
		//Adicionar o cartao de credito na conta do usuario
		this.AdicionarCartao(cartao);
		//Criar Playlist default
		this.CriarPlaylist();
	}

	private void AssinarPlano(Plano plano, Cartao cartao) {
		cartao.criarTransacao(plano.getNome(), plano.getValor(), plano.getDescricao());

		if (this.assinaturas.size() > 0 && this.assinaturas.stream().findAny(x => x.ativo)) {
			var planoAtivo = this.assinaturas.stream().findFirst(x => x.ativo);
		}

		this.assinaturas.add()
	}

	public void CriarPlaylist(String nome = "Favoritas") {
		this.playlists.add(new Playlist() {
			id =
		})
	}
}
