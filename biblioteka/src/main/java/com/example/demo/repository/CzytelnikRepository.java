package com.example.demo.repository;
import com.example.demo.model.Czytelnik;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CzytelnikRepository 
extends JpaRepository<Czytelnik, Long>{

	List<Czytelnik> findByNazwiskoContainingIgnoreCase(String nazwisko);
}
