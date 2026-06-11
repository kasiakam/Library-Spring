package com.example.demo.repository;

import com.example.demo.model.StatusWypozyczenia;

import com.example.demo.model.Wypozyczenie;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WypozyczenieRepository 
extends JpaRepository<Wypozyczenie, Long>{
	
	List <Wypozyczenie> findByStatus(StatusWypozyczenia status);
	
	List<Wypozyczenie> findByCzytelnikId(Long czytelnikId);
	
	List<Wypozyczenie> findByWolumenId(Long wolumenId);
	
	@Query("""
			SELECT w.czytelnik.id,
			       w.czytelnik.imie,
			       w.czytelnik.nazwisko,
			       COUNT(w)
			FROM Wypozyczenie w
			WHERE
			w.status='AKTYWNE'
			AND
			w.terminZwrotu<CURRENT_DATE
			GROUP BY
			w.czytelnik.id,
			w.czytelnik.imie,
			w.czytelnik.nazwisko
			""")
			List<Object[]> raportPrzeterminowanych();

}
