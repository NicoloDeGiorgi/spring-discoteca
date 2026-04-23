package org.lesson.discoteca.repository;

import java.util.List;


import org.lesson.discoteca.model.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrenotazioneRepository extends JpaRepository <Prenotazione, Integer> {

	List<Prenotazione> findBynomeCliente(String nomeCliente);

	List<Prenotazione> findByNomeClienteContains(String searchedText);

	

}
