package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Czytelnik {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String imie;
	private String nazwisko;
	private String email;
	private String telefon;
	private String adres;
	private LocalDate dataRejestracji;
	private Boolean aktywny;
	
	@JsonIgnore
	@OneToMany(mappedBy="czytelnik")
	private List<Wypozyczenie> wypozyczenie;
}
