package org.lesson.discoteca.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "prenotazioni")
public class Prenotazione {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false)
	private String nomeCliente;
	
	@Column(nullable = false)
	private String telefonoCliente;
	
	@Column(nullable = false)
	private Integer numeroPersone;
	
	@Column(name = "created_at")
	private LocalDate createdAt;
	
	// ENUM utilizzato per usufruire dei valori costanti scelti in precedenza
	// IN_ATTESA,CONFERMATA,COMPLETATA,ANNULLATA
	@Enumerated(EnumType.STRING)
	private StatoPrenotazione state;
	
	//da fare collegamento tabelle
	//evento (ManyToOne)
	@OneToMany(mappedBy = "prenotazione", cascade = CascadeType.REMOVE)
	private List<Evento> eventi;

	@ManyToMany
	@JoinTable(
	    name = "prenotazione_tavoli", 
	    joinColumns = @JoinColumn (name = "prenotazione_id"),
	    inverseJoinColumns = @JoinColumn(name = "tavolo_id")
	)
	private List<Tavolo> tavoli = new ArrayList<>();	
	
	
   public List<Evento> getEventi() {
		return eventi;
	}

	public void setEventi(List<Evento> eventi) {
		this.eventi = eventi;
	}

	public List<Tavolo> getTavoli() {
		return tavoli;
	}

	public void setTavoli(List<Tavolo> tavoli) {
		this.tavoli = tavoli;
	}

	// GETTER E SETTER
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public String getTelefonoCliente() {
		return telefonoCliente;
	}

	public void setTelefonoCliente(String telefonoCliente) {
		this.telefonoCliente = telefonoCliente;
	}

	public Integer getNumeroPersone() {
		return numeroPersone;
	}

	public void setNumeroPersone(Integer numeroPersone) {
		this.numeroPersone = numeroPersone;
	}


	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public StatoPrenotazione getState() {
		return state;
	}

	public void setState(StatoPrenotazione state) {
		this.state = state;
	}
	
//da fare collegamento tabelle
//evento (ManyToOne)
//tavolo (ManyToOne)
//operatore (ManyToOne)
	
	
	
}
