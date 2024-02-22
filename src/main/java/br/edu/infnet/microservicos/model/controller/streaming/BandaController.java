package br.edu.infnet.microservicos.model.controller.streaming;

import br.edu.infnet.microservicos.model.domain.streaming.Banda;
import br.edu.infnet.microservicos.model.service.streaming.BandaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/banda")
public class BandaController {
	@Autowired
	private BandaService bandaService;

	@GetMapping
	public ResponseEntity<List<Banda>> getTodasBandas() {
		List<Banda> banda = this.bandaService.getTodasBandas();
		return new ResponseEntity<>(banda, HttpStatus.OK);
	}

	@GetMapping("{id}")
	public ResponseEntity<Banda> get(@PathVariable("id")UUID id) {
		Banda banda = this.bandaService.getBanda(id);

		if (banda == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(banda, HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<Banda> criar(@RequestBody Banda banda) {
		this.bandaService.criar(banda);
		return new ResponseEntity<>(banda, HttpStatus.CREATED);
	}
}
