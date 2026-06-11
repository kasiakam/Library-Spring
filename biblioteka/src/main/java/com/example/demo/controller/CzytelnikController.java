package com.example.demo.controller;

import com.example.demo.model.Czytelnik;
import com.example.demo.repository.CzytelnikRepository;
import org.springframework.web.bind.annotation.*;
import com.example.demo.exception.ResourceNotFoundException;

import java.util.List;

@RestController
@RequestMapping("/czytelnicy")
public class CzytelnikController {

	private final CzytelnikRepository czytelnikRepository;
	
	public CzytelnikController(CzytelnikRepository czytelnikRepository) {
		this.czytelnikRepository=czytelnikRepository;
	}
	
	@GetMapping
	public List<Czytelnik>getAll(){
		return czytelnikRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Czytelnik getById(@PathVariable Long id) {
		return czytelnikRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Nie znaleziono czytelnika o id: "+id));
		
	}
	
	@PostMapping
	public Czytelnik create(@RequestBody Czytelnik czytelnik) {
		if (czytelnik.getImie() == null || czytelnik.getImie().isBlank()) {
	        throw new IllegalArgumentException("Imię czytelnika jest wymagane");
	    }

	    if (czytelnik.getNazwisko() == null || czytelnik.getNazwisko().isBlank()) {
	        throw new IllegalArgumentException("Nazwisko czytelnika jest wymagane");
	    }

	    if (czytelnik.getEmail() == null || czytelnik.getEmail().isBlank()) {
	        throw new IllegalArgumentException("Email czytelnika jest wymagany");
	    }
		
		return czytelnikRepository.save(czytelnik);
	}
	
	@PutMapping("/{id}")
	public Czytelnik update(@PathVariable Long id, @RequestBody Czytelnik dane) {
		Czytelnik czytelnik=czytelnikRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Nie znaleziono czytelnika o id: "+id));
		if (dane.getImie() == null || dane.getImie().isBlank()) {
		    throw new IllegalArgumentException("Imię czytelnika jest wymagane");
		}

		if (dane.getNazwisko() == null || dane.getNazwisko().isBlank()) {
		    throw new IllegalArgumentException("Nazwisko czytelnika jest wymagane");
		}

		if (dane.getEmail() == null || dane.getEmail().isBlank()) {
		    throw new IllegalArgumentException("Email czytelnika jest wymagany");
		}
		czytelnik.setImie(dane.getImie());
		czytelnik.setNazwisko(dane.getNazwisko());
		czytelnik.setEmail(dane.getEmail());
        czytelnik.setTelefon(dane.getTelefon());
        czytelnik.setAdres(dane.getAdres());
        czytelnik.setDataRejestracji(dane.getDataRejestracji());
        czytelnik.setAktywny(dane.getAktywny());

        return czytelnikRepository.save(czytelnik);
	}
	@DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
		 if (!czytelnikRepository.existsById(id)) {
		        throw new ResourceNotFoundException("Nie znaleziono czytelnika o id: " + id);
		    }
        czytelnikRepository.deleteById(id);
    }

    @GetMapping("/search")
    public List<Czytelnik> search(@RequestParam(required = false) String nazwisko) {
        if (nazwisko != null) {
            return czytelnikRepository.findByNazwiskoContainingIgnoreCase(nazwisko);
        }

        return czytelnikRepository.findAll();
    }
}
