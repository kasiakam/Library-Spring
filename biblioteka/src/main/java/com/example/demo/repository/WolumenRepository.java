package com.example.demo.repository;
import com.example.demo.model.StanWolumenu;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import com.example.demo.model.StatusWolumenu;
import com.example.demo.model.Wolumen;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WolumenRepository 
extends JpaRepository<Wolumen, Long>{

	List <Wolumen> findByStatus(StatusWolumenu status);
	
	List <Wolumen> findByStan(StanWolumenu stan);
	
	List<Wolumen> findByTytulId(Long tytulId);
	
	List<Wolumen> findByTytulIdAndDataZakupuLessThanEqual(Long tytulId, LocalDate data);
	
}
