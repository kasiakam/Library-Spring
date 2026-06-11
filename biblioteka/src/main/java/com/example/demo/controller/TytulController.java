package com.example.demo.controller;

import com.example.demo.model.Tytul;
import com.example.demo.repository.TytulRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.example.demo.exception.ResourceNotFoundException;
@RestController
@RequestMapping("/tytuly")
public class TytulController {
	
	private final TytulRepository tytulRepository;
	
	public TytulController(TytulRepository tytulRepository) {
		this.tytulRepository=tytulRepository;
	}
	
	@GetMapping
	public List<Tytul> getAll(){
		return tytulRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Tytul getById(@PathVariable Long id) {
		return tytulRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Nie znaleziono tytułu o id: " + id));
	}
	
	@PostMapping
	public Tytul create(@RequestBody Tytul tytul) {
		sprawdzTytul(tytul);
	    return tytulRepository.save(tytul);
	}

	@PutMapping("/{id}")
	public Tytul update(@PathVariable Long id, @RequestBody Tytul dane) {
	    Tytul tytul = tytulRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono tytułu o id: " + id));

	    sprawdzTytul(dane);
	    
	    tytul.setNazwa(dane.getNazwa());
	    tytul.setAutor(dane.getAutor());
	    tytul.setIsbn(dane.getIsbn());
	    tytul.setWydawnictwo(dane.getWydawnictwo());
	    tytul.setRokWydania(dane.getRokWydania());
	    tytul.setKategoria(dane.getKategoria());

	    return tytulRepository.save(tytul);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		
		if(!tytulRepository.existsById(id)) {
			throw new ResourceNotFoundException("Nie znaleziono tytułu o id:" + id);
		}
		tytulRepository.deleteById(id);
	}
	
	@GetMapping("/search")
	public List<Tytul> search(
			@RequestParam(required=false)String autor,
			@RequestParam(required=false)String kategoria,
			@RequestParam(required=false)String nazwa,
			@RequestParam(required=false)String isbn,
			@RequestParam(required=false)String wydawnictwo,
			@RequestParam(required=false)Integer rokWydania
			){
		return tytulRepository.findAll(
	            (root, query, cb) -> {

	                var predicates =
	                        new java.util.ArrayList<>();

	                if (autor != null) {

	                    predicates.add(
	                            cb.like(
	                                    cb.lower(
	                                            root.get(
	                                                    "autor")),
	                                    "%"
	                                    +
	                                    autor.toLowerCase()
	                                    +
	                                    "%"
	                            )
	                    );
	                }

	                if (nazwa != null) {

	                    predicates.add(
	                            cb.like(
	                                    cb.lower(
	                                            root.get(
	                                                    "nazwa")),
	                                    "%"
	                                    +
	                                    nazwa.toLowerCase()
	                                    +
	                                    "%"
	                            )
	                    );
	                }

	                if (isbn != null) {

	                    predicates.add(
	                            cb.equal(
	                                    root.get(
	                                            "isbn"),
	                                    isbn
	                            )
	                    );
	                }

	                if (wydawnictwo != null) {

	                    predicates.add(
	                            cb.like(
	                                    cb.lower(
	                                            root.get(
	                                                    "wydawnictwo")),
	                                    "%"
	                                    +
	                                    wydawnictwo.toLowerCase()
	                                    +
	                                    "%"
	                            )
	                    );
	                }

	                if (kategoria != null) {

	                    predicates.add(
	                            cb.like(
	                                    cb.lower(
	                                            root.get(
	                                                    "kategoria")),
	                                    "%"
	                                    +
	                                    kategoria.toLowerCase()
	                                    +
	                                    "%"
	                            )
	                    );
	                }

	                if (rokWydania != null) {

	                    predicates.add(
	                            cb.equal(
	                                    root.get(
	                                            "rokWydania"),
	                                    rokWydania
	                            )
	                    );
	                }

	                return cb.and(
	                        predicates.toArray(
	                                new jakarta.persistence.criteria.Predicate[0]
	                        )
	                );

	            }
	    );
	}
	
	private void sprawdzTytul(Tytul tytul) {
		if(tytul.getNazwa()==null || tytul.getNazwa().isBlank()) {
			throw new IllegalArgumentException("Nazwa tytułu jest wymagana");
		}
		
		if(tytul.getAutor()==null || tytul.getAutor().isBlank()) {
			throw new IllegalArgumentException("Autor jest wymagany");
		}
		
		if(tytul.getIsbn()==null || tytul.getIsbn().isBlank()) {
			throw new IllegalArgumentException("ISBN jest wymagany");
		}
		
		if(tytul.getRokWydania() != null && tytul.getRokWydania()<0) {
			throw new IllegalArgumentException("Rok wydania nie może być ujemny");
		}
	}

}
