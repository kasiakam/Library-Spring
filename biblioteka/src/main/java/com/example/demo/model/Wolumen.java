package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.*;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Wolumen {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String sygnatura;
	
	@Enumerated(EnumType.STRING)
	private StatusWolumenu status;
	
	@Enumerated(EnumType.STRING)
	private StanWolumenu stan;
	
	private LocalDate dataZakupu;
	
	@ManyToOne
	private Tytul tytul;
	
	@JsonIgnore
	@OneToMany(mappedBy="wolumen")
	private List<Wypozyczenie> wypozyczenia;
}
