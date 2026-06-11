package com.example.demo.controller;

import com.example.demo.repository.WolumenRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import com.example.demo.model.Wolumen;
import com.example.demo.model.Tytul;
import com.example.demo.repository.TytulRepository;
import com.example.demo.repository.WypozyczenieRepository;

import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

@RestController
@RequestMapping("/raporty")
public class RaportController {

	private final TytulRepository tytulRepository;
	private final WolumenRepository wolumenRepository;
	private final WypozyczenieRepository wypozyczenieRepository;
	
	public RaportController(WolumenRepository wolumenRepository, TytulRepository tytulRepository,
			WypozyczenieRepository wypozyczenieRepository) {
		this.wolumenRepository=wolumenRepository;
		this.tytulRepository=tytulRepository;
		this.wypozyczenieRepository=wypozyczenieRepository;
	}
	
	@GetMapping("/wolumeny")
	public List<Map<String, Object>> raportWolumenow(
	        @RequestParam LocalDate data
	) {
		
		if (data == null) {
	        throw new IllegalArgumentException("Data raportu jest wymagana");
	    }

	    if (data.isAfter(LocalDate.now())) {
	        throw new IllegalArgumentException("Data raportu nie może być z przyszłości");
	    }
	    
	    List<Tytul> tytuly = tytulRepository.findAll();
	    List<Map<String, Object>> raport = new ArrayList<>();

	    for (Tytul tytul : tytuly) {
	    	List<Wolumen> wolumeny = wolumenRepository.findByTytulIdAndDataZakupuLessThanEqual(tytul.getId(), data);;

	        Map<String, Integer> wedlugStatusu = new HashMap<>();
	        Map<String, Integer> wedlugStanu = new HashMap<>();

	        for (Wolumen wolumen : wolumeny) {
	            String status = wolumen.getStatus().name();
	            String stan = wolumen.getStan().name();

	            wedlugStatusu.put(status, wedlugStatusu.getOrDefault(status, 0) + 1);
	            wedlugStanu.put(stan, wedlugStanu.getOrDefault(stan, 0) + 1);
	        }

	        Map<String, Object> pozycja = new LinkedHashMap<>();
	        pozycja.put("dataRaportu", data);
	        pozycja.put("idTytulu", tytul.getId());
	        pozycja.put("tytul", tytul.getNazwa());
	        pozycja.put("liczbaWolumenow", wolumeny.size());
	        pozycja.put("wedlugStatusu", wedlugStatusu);
	        pozycja.put("wedlugStanu", wedlugStanu);

	        raport.add(pozycja);
	    }

	    return raport;
}
	@GetMapping("/przeterminowani")
	public List<Map<String,Object>>
	raportPrzeterminowanych(){

	List<Map<String,Object>>
	wynik=
	new ArrayList<>();

	for(
	Object[] row:
	wypozyczenieRepository
	.raportPrzeterminowanych()
	){

	Map<String,Object>
	rekord=
	new LinkedHashMap<>();

	rekord.put(
	"idCzytelnika",
	row[0]
	);

	rekord.put(
	"imie",
	row[1]
	);

	rekord.put(
	"nazwisko",
	row[2]
	);

	rekord.put(
	"liczbaPrzeterminowanych",
	row[3]
	);

	wynik.add(
	rekord
	);

	}

	return wynik;

	}
}
