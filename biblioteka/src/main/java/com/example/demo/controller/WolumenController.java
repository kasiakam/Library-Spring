package com.example.demo.controller;

import com.example.demo.model.StanWolumenu;
import com.example.demo.model.StatusWolumenu;
import com.example.demo.model.Wolumen;
import com.example.demo.repository.WolumenRepository;
import org.springframework.web.bind.annotation.*;
import com.example.demo.exception.ResourceNotFoundException;
import java.util.List;

@RestController
@RequestMapping("/wolumeny")
public class WolumenController {

	private final WolumenRepository wolumenRepository;
	
	public WolumenController(WolumenRepository wolumenRepository) {
		this.wolumenRepository=wolumenRepository;
	}
	@GetMapping
    public List<Wolumen> getAll() {
        return wolumenRepository.findAll();
    }
	
	@GetMapping("/{id}")
	public Wolumen getById(@PathVariable Long id) {
		return wolumenRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono wolumenu o id: " + id));
	}
	
	@PostMapping
	public Wolumen create(@RequestBody Wolumen wolumen) {
		sprawdzWolumen(wolumen);
		return wolumenRepository.save(wolumen);
	}
	
	@PutMapping("/{id}")
	public Wolumen update(@PathVariable Long id, @RequestBody Wolumen dane) {
		Wolumen wolumen = wolumenRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono wolumenu o id: " + id));
		sprawdzWolumen(dane);
		wolumen.setSygnatura(dane.getSygnatura());
		wolumen.setStatus(dane.getStatus());
		wolumen.setStan(dane.getStan());
		wolumen.setDataZakupu(dane.getDataZakupu());
		wolumen.setTytul(dane.getTytul());
		
		return wolumenRepository.save(wolumen);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		
		if(!wolumenRepository.existsById(id)) {
			throw new ResourceNotFoundException("Nie znaleziono wolumenu o id: "+ id);
		}
		wolumenRepository.deleteById(id);
	}
	
	@GetMapping("/search")
	public List<Wolumen> search(
			@RequestParam(required=false) StatusWolumenu status,
			@RequestParam(required=false) StanWolumenu stan,
			@RequestParam(required=false) Long tytulId
			){
		if(status !=null) {
			return wolumenRepository.findByStatus(status);
		}
		if(stan != null) {
			return wolumenRepository.findByStan(stan);
		}
		if(tytulId != null) {
			return wolumenRepository.findByTytulId(tytulId);
		}
		return wolumenRepository.findAll();
	}
	
	private void sprawdzWolumen(Wolumen wolumen) {
		if (wolumen.getSygnatura()==null || wolumen.getSygnatura().isBlank()){
			throw new IllegalArgumentException("Sygnatura jest wymagana");
		}
		if (wolumen.getStatus() == null ) {
			throw new IllegalArgumentException("Status wolumenu jest wymagany");
		}
		
		if (wolumen.getStan() == null) {
			throw new IllegalArgumentException("Stan wolumenu jest wymagany");
		}
		
		if (wolumen.getTytul() == null) {
			throw new IllegalArgumentException("Tytuł jest wymagany");
		}
	}
}
