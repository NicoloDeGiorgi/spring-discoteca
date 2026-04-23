package org.lesson.discoteca.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tavoli")
public class Tavolo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false)
	private Integer numeroTavolo;
	
	@Column(nullable = false)
	private Integer capienzaTavolo;
	
	@Column(nullable = false)
	private double prezzoTavolo;
	
	@Column()
	private String zonaEvento;  //nella import inserire -> (VIP / PISTA / TERRAZZA)
	
	@Column(nullable = false)
	private boolean disponibile;
	
	@ManyToOne
	@JoinColumn(name = "evento_id", nullable = false) 
	private Evento evento;

	@ManyToMany(mappedBy = "tavoli", cascade = CascadeType.ALL)
	private List<Prenotazione> prenotazioni = new ArrayList<>();
	
     // GETTER E SETTER
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public Integer getNumeroTavolo() {
		return numeroTavolo;
	}

	public void setNumeroTavolo(Integer numeroTavolo) {
		this.numeroTavolo = numeroTavolo;
	}

	public Integer getCapienzaTavolo() {
		return capienzaTavolo;
	}

	public void setCapienzaTavolo(Integer capienzaTavolo) {
		this.capienzaTavolo = capienzaTavolo;
	}

	public double getPrezzoTavolo() {
		return prezzoTavolo;
	}

	public void setPrezzoTavolo(double prezzoTavolo) {
		this.prezzoTavolo = prezzoTavolo;
	}

	public String getZonaEvento() {
		return zonaEvento;
	}

	public void setZonaEvento(String zonaEvento) {
		this.zonaEvento = zonaEvento;
	}

	public boolean isDisponibile() {
		return disponibile;
	}

	public void setDisponibile(boolean disponibile) {
		this.disponibile = disponibile;
	}

	public Evento getEvento() {
		return evento;
	}

	public void setEvento(Evento evento) {
		this.evento = evento;
	}

	public List<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}

	public void setPrenotazioni(List<Prenotazione> prenotazioni) {
		this.prenotazioni = prenotazioni;
	}

	
}

