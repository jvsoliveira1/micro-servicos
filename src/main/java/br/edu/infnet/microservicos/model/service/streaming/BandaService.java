package br.edu.infnet.microservicos.model.service.streaming;

import br.edu.infnet.microservicos.model.domain.streaming.Banda;
import br.edu.infnet.microservicos.model.repository.streaming.BandaRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BandaService {
	@Autowired
	private BandaRespository repository;

	public void criar(Banda banda){
		this.repository.save(banda);
	}
	public Banda getBanda(UUID id) {
		return this.repository.findById(id).get();
	}
	public List<Banda> getTodasBandas() {
		return this.repository.findAll();
	}
}
