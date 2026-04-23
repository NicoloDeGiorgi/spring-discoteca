package org.lesson.discoteca.service;

import java.util.List;

import org.lesson.discoteca.model.Evento;
import org.lesson.discoteca.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventoService {

    @Autowired
    private EventoRepository repository;

    // INDEX
    public List<Evento> findAll() {
        return repository.findAll();
    }

    // FIND BY NOME EVENTO
    public List<Evento> findByNomeEvento(String nomeEvento) {
        return repository.findBynomeEvento(nomeEvento);
    }

    // SHOW
    public Evento findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // CREATE
    public Evento create (Evento evento) {
        return repository.save(evento);
    }
    
    
  //UPDATE
  	public Evento updateEvento (Evento evento) {
  	   return repository.save(evento);
  	}
  	
    // DELETE
    public void deleteEventoById(Integer id) {
        repository.deleteById(id);
    }

  	
}
