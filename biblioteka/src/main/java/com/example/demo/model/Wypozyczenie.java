package com.example.demo.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Wypozyczenie {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private LocalDate dataWypozyczenia;
	private LocalDate terminZwrotu;
	private LocalDate dataZwrotu;
	
	@Enumerated(EnumType.STRING)
	private StatusWypozyczenia status;
	
	@ManyToOne
	private Czytelnik czytelnik;
	
	@ManyToOne
	private Wolumen wolumen;
}
