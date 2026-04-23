package org.lesson.discoteca.model;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "eventi")
public class Evento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false)
	private String nomeEvento;
	
	@Column(nullable = false)
	private String  descizioneEvento;
	
	@Column(nullable = false)
	private String  temaEvento;
	
	@Column(nullable = false)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dataEvento;
	
	@Column(nullable = false)
	private boolean attivo;
	
	@ManyToOne
	@JoinColumn(name = "prenotazione_id", nullable = true)
	private Prenotazione prenotazione;

	@OneToMany(mappedBy = "evento",cascade = CascadeType.ALL)
	private List<Tavolo> tavoli;
	

	public Integer getId() {
		return id;
	}

	public Prenotazione getPrenotazione() {
		return prenotazione;
	}

	public void setPrenotazione(Prenotazione prenotazione) {
		this.prenotazione = prenotazione;
	}

	public List<Tavolo> getTavoli() {
		return tavoli;
	}

	public void setTavoli(List<Tavolo> tavoli) {
		this.tavoli = tavoli;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomeEvento() {
		return nomeEvento;
	}

	public void setNomeEvento(String nomeEvento) {
		this.nomeEvento = nomeEvento;
	}

	public String getDescizioneEvento() {
		return descizioneEvento;
	}

	public void setDescizioneEvento(String descizioneEvento) {
		this.descizioneEvento = descizioneEvento;
	}

	public String getTemaEvento() {
		return temaEvento;
	}

	public void setTemaEvento(String temaEvento) {
		this.temaEvento = temaEvento;
	}

	public LocalDate getDataEvento() {
		return dataEvento;
	}

	public void setDataEvento(LocalDate dataEvento) {
		this.dataEvento = dataEvento;
	}

	public boolean isAttivo() {
		return attivo;
	}

	public void setAttivo(boolean attivo) {
		this.attivo = attivo;
	}
	
	
	
	
}
