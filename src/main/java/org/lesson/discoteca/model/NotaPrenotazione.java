package org.lesson.discoteca.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "note")
public class NotaPrenotazione {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false)
	private String nomeNota;

	@Column(nullable = false)
	private String testoNota;

	@Column(name = "created_at")
	private LocalDate createdAt;
	
	@Column(nullable = false) // Operatore o ADMIN
	private String autoreNota;
	
//    fare relazione 	
//	prenotazione (ManyToOne)

	
	 //GETTER E SETTER
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomeNota() {
		return nomeNota;
	}

	public void setNomeNota(String nomeNota) {
		this.nomeNota = nomeNota;
	}

	public String getTestoNota() {
		return testoNota;
	}

	public void setTestoNota(String testoNota) {
		this.testoNota = testoNota;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public String getAutoreNota() {
		return autoreNota;
	}

	public void setAutoreNota(String autoreNota) {
		this.autoreNota = autoreNota;
	}
	
}
