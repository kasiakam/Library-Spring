package com.example.demo.repository;
import com.example.demo.model.Tytul;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TytulRepository 
	extends JpaRepository<Tytul,Long>, 
	JpaSpecificationExecutor<Tytul>{
		
	List<Tytul> findByAutorContainingIgnoreCase(String autor);
	
	List<Tytul> findByKategoriaContainingIgnoreCase(String kategoria);
	
	List<Tytul> findByNazwaContainingIgnoreCase(String nazwa);
	
	List<Tytul>findByIsbnContainingIgnoreCase(String isbn);
	
	List<Tytul>findByWydawnictwoContainingIgnoreCase(String wydawnictwo);
	
	List<Tytul> findByRokWydania(Integer rokWydania);
	}

