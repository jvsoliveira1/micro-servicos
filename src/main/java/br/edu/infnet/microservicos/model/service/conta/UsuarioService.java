package br.edu.infnet.microservicos.model.service.conta;

import br.edu.infnet.microservicos.model.domain.conta.Usuario;
import br.edu.infnet.microservicos.model.repository.conta.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UsuarioService {
	private UsuarioRepository usuarioRepository;
	public Usuario ObterUsuario(UUID id) {
		Usuario usuario = this.usuarioRepository.getUsuario(id);
		return usuario;
	}


}
