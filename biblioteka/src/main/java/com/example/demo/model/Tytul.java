package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tytul {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String nazwa;
	private String autor;
	private String isbn;
	private String wydawnictwo;
	private Integer rokWydania;
	private String kategoria;
	
	@JsonIgnore
	@OneToMany(mappedBy="tytul")
	private List<Wolumen> wolumeny;

}
