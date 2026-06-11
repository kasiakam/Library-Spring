package com.example.demo.controller;

import com.example.demo.model.Wypozyczenie;
import com.example.demo.dto.WypozyczenieRequest;
import com.example.demo.model.Czytelnik;
import com.example.demo.model.StatusWolumenu;
import com.example.demo.model.StatusWypozyczenia;
import com.example.demo.model.Wolumen;
import com.example.demo.repository.CzytelnikRepository;
import com.example.demo.repository.WolumenRepository;
import com.example.demo.repository.WypozyczenieRepository;
import org.springframework.web.bind.annotation.*;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.dto.WypozyczenieDTO;
import org.springframework.hateoas.CollectionModel;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/wypozyczenia")
public class WypozyczenieController {

	private final WypozyczenieRepository wypozyczenieRepository;
	private final CzytelnikRepository czytelnikRepository;
	private final WolumenRepository wolumenRepository;
	
	
	public WypozyczenieController(
			WypozyczenieRepository wypozyczenieRepository,
			CzytelnikRepository czytelnikRepository,
			WolumenRepository wolumenRepository) {
		this.wypozyczenieRepository=wypozyczenieRepository;
		this.czytelnikRepository=czytelnikRepository;
		this.wolumenRepository=wolumenRepository;
	}
	
	@GetMapping
	public List<Wypozyczenie>getAll(){
		return wypozyczenieRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Wypozyczenie getById(@PathVariable Long id) {
		return wypozyczenieRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Nie znaleziono wypożyczenia"));
	}
	
	@PostMapping
	public Wypozyczenie create(@RequestBody Wypozyczenie wypozyczenie) {
		sprawdzWypozyczenie(wypozyczenie);
		return wypozyczenieRepository.save(wypozyczenie);
	}
	
	@PutMapping("/{id}")
	public Wypozyczenie update(
            @PathVariable Long id,
            @RequestBody Wypozyczenie dane) {

        Wypozyczenie w = wypozyczenieRepository.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException("Nie znaleziono"));

        w.setDataWypozyczenia(dane.getDataWypozyczenia());
        w.setTerminZwrotu(dane.getTerminZwrotu());
        w.setDataZwrotu(dane.getDataZwrotu());
        w.setStatus(dane.getStatus());
        w.setCzytelnik(dane.getCzytelnik());
        w.setWolumen(dane.getWolumen());

        return wypozyczenieRepository.save(w);
    }
	 @DeleteMapping("/{id}")
	    public void delete(
	            @PathVariable Long id) {
		 if(!wypozyczenieRepository.existsById(id)) {
			 throw new ResourceNotFoundException("Nie znaleziono wypożyczenia");
		 }

	        wypozyczenieRepository.deleteById(id);
	    }

	 @GetMapping("/search")
	    public List<Wypozyczenie> search(
	            @RequestParam(required = false)
	            StatusWypozyczenia status) {

	        if (status != null) {
	            return wypozyczenieRepository
	                    .findByStatus(status);
	        }

	        return wypozyczenieRepository.findAll();
	    }

	 @PostMapping("/wypozycz")
	 public Wypozyczenie wypozycz(
	         @RequestBody WypozyczenieRequest request
	 ) {

	     Czytelnik czytelnik =
	             czytelnikRepository
	                     .findById(request.getCzytelnikId())
	                     .orElseThrow(()->new ResourceNotFoundException("Nie znaleziono czytelnika"));
	     
	     Wolumen wolumen =
	             wolumenRepository
	                     .findById(request.getWolumenId())
	                     .orElseThrow(()->new ResourceNotFoundException("Nie znaleziono wolumenu"));

	     if (wolumen.getStatus()
	             != StatusWolumenu.DOSTEPNY) {

	         throw new IllegalArgumentException("Wolumen nie jest dostępny do wypozyczenia");
	     }

	     Wypozyczenie w =  new Wypozyczenie();

	     w.setCzytelnik(czytelnik);

	     w.setWolumen(wolumen);

	     w.setDataWypozyczenia(LocalDate.now());

	     w.setTerminZwrotu(LocalDate.now().plusDays(30));

	     w.setStatus(StatusWypozyczenia.AKTYWNE);

	     wolumen.setStatus(StatusWolumenu.WYPOZYCZONY);

	     wolumenRepository.save(wolumen);

	     return wypozyczenieRepository.save(w);
	 }
	 
	 @PostMapping("/{id}/zwrot")
	 public Wypozyczenie zwrot(
	         @PathVariable Long id
	 ) {

	     Wypozyczenie wypozyczenie =
	             wypozyczenieRepository
	                     .findById(id)
	                     .orElseThrow(() ->
	                             new ResourceNotFoundException(
	                                     "Nie znaleziono wypożyczenia"));
	     
	     if(wypozyczenie.getStatus()==StatusWypozyczenia.ZWROCONE) {
	    	 throw new IllegalArgumentException("To wypozyczenie zostało już zwrócone");
	     }

	     wypozyczenie.setDataZwrotu(
	             java.time.LocalDate.now());

	     wypozyczenie.setStatus(
	             StatusWypozyczenia.ZWROCONE);

	     Wolumen wolumen =
	             wypozyczenie.getWolumen();

	     wolumen.setStatus(
	             StatusWolumenu.DOSTEPNY);

	     wolumenRepository.save(
	             wolumen);

	     return wypozyczenieRepository
	             .save(wypozyczenie);
	 }
	 
	 @PutMapping("/{id}/przedluz")
	 public Wypozyczenie przedluz(
	         @PathVariable Long id,
	         @RequestParam int dni
	 ) {
	     Wypozyczenie wypozyczenie = wypozyczenieRepository.findById(id)
	             .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono wypożyczenia"));

	     if (wypozyczenie.getStatus() != StatusWypozyczenia.AKTYWNE) {
	         throw new IllegalArgumentException("Można przedłużyć tylko aktywne wypożyczenie");
	     }
	     
	     if(dni<=0) {
	    	 throw new IllegalArgumentException("Liczba dni musi być większa od zera");
	     }

	     wypozyczenie.setTerminZwrotu(
	             wypozyczenie.getTerminZwrotu().plusDays(dni)
	     );

	     return wypozyczenieRepository.save(wypozyczenie);
	 }
	 
	 @GetMapping("/czytelnik/{id}")
	 public List<Wypozyczenie> historiaCzytelnika(@PathVariable Long id){
		 return wypozyczenieRepository.findByCzytelnikId(id);
	 }
	 
	 @GetMapping("/wolumen/{id}")
	 public List<Wypozyczenie> historiaWolumenu(@PathVariable Long id){
		 return wypozyczenieRepository.findByWolumenId(id);
	 }
	 
	 private WypozyczenieDTO toDto(Wypozyczenie w) {

		    WypozyczenieDTO dto = new WypozyczenieDTO(w);

		    dto.add(linkTo(methodOn(WypozyczenieController.class)
		            .getByIdHateoas(w.getId()))
		            .withSelfRel());

		    dto.add(linkTo(methodOn(CzytelnikController.class)
		            .getById(w.getCzytelnik().getId()))
		            .withRel("czytelnik"));

		    dto.add(linkTo(methodOn(WolumenController.class)
		            .getById(w.getWolumen().getId()))
		            .withRel("wolumen"));

		    return dto;
		}
	 
	 @GetMapping("/{id}/hateoas")
	 public WypozyczenieDTO getByIdHateoas(@PathVariable Long id) {
		 Wypozyczenie w = wypozyczenieRepository.findById(id)
				 .orElseThrow(()->new ResourceNotFoundException("Nie znaleziono wypożyczenia"));
		 
		 return toDto(w);
	 }
	 
	 @GetMapping("/hateoas")
	 public CollectionModel<WypozyczenieDTO>getAllHateoas(){
		 List<WypozyczenieDTO> lista=wypozyczenieRepository.findAll()
				 .stream()
				 .map(this::toDto)
				 .toList();
		 
		 return CollectionModel.of(lista,linkTo(methodOn(WypozyczenieController.class)
				 .getAllHateoas())
				 .withSelfRel());
	 }
	 
	 private void sprawdzWypozyczenie(Wypozyczenie wypozyczenie) {
		 if(wypozyczenie.getCzytelnik()==null) {
			 throw new IllegalArgumentException("Czytelnik jest wymagany");
		 }
		 
		 if(wypozyczenie.getWolumen() ==null) {
			 throw new IllegalArgumentException("Wolumen jest wymagany");
		 }
		 
		 if(wypozyczenie.getStatus()==null) {
			 throw new IllegalArgumentException("Status wypożyczenia jest wymagany");
			 
		 }
		 
		 if(wypozyczenie.getDataWypozyczenia()==null) {
			 throw new IllegalArgumentException("Data wypożyczenia jest wymagana");
		 }
		 
		 if(wypozyczenie.getTerminZwrotu()==null) {
			 throw new IllegalArgumentException("Termin zwrotu jest wymagany");
		 }
	 }
}
