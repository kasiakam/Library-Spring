package com.example.demo.dto;

import com.example.demo.model.Wypozyczenie;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

public class WypozyczenieDTO extends RepresentationModel<WypozyczenieDTO>{

	private Long id;
	private LocalDate dataWypozyczenia;
	private LocalDate terminZwrotu;
	private LocalDate dataZwrotu;
	private String status;
	
	public WypozyczenieDTO(Wypozyczenie w) {
		this.id=w.getId();
		this.dataWypozyczenia=w.getDataWypozyczenia();
		this.terminZwrotu=w.getTerminZwrotu();
		this.dataZwrotu=w.getDataZwrotu();
		this.status=w.getStatus().name();
	}
	
	public Long getId() {
		return id;
	}
	
	 public LocalDate getDataWypozyczenia() {
	        return dataWypozyczenia;
	    }

	    public LocalDate getTerminZwrotu() {
	        return terminZwrotu;
	    }

	    public LocalDate getDataZwrotu() {
	        return dataZwrotu;
	    }

	    public String getStatus() {
	        return status;
	    }
}
