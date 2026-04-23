package org.lesson.discoteca.service;

import java.util.List;

import org.lesson.discoteca.model.Tavolo;
import org.lesson.discoteca.repository.TavoloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TavoloService {

	@Autowired
	private TavoloRepository repository;

	// INDEX
	public List<Tavolo> findAll() {
		return repository.findAll();
	}

	// FIND BY NUMERO TAVOLO
	public List<Tavolo> findByNumeroTavolo(Integer numeroTavolo) {
		return repository.findBynumeroTavolo(numeroTavolo);
	}

	// SHOW
	public Tavolo findById(Integer id) {
		return repository.findById(id).orElse(null);
	}

	// UPDATE
	public Tavolo updateTavolo(Tavolo tavolo) {
		return repository.save(tavolo);
	}

	// CREATE
	public Tavolo create(Tavolo tavolo) {
		return repository.save(tavolo);
	}
	
  	
    // DELETE
    public void deleteTavoloById(Integer id) {
        repository.deleteById(id);
    }


}
