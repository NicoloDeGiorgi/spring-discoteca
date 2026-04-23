package org.lesson.discoteca.service;

import java.util.List;

import org.lesson.discoteca.model.Prenotazione;
import org.lesson.discoteca.model.Tavolo;
import org.lesson.discoteca.repository.PrenotazioneRepository;
import org.lesson.discoteca.repository.TavoloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PrenotazioneService {
    
    @Autowired
    public PrenotazioneRepository repository;
    
    @Autowired
    private TavoloRepository tavoloRepository;
    
    // INDEX
    public List<Prenotazione> findAllSortedByUpdate() {
        return repository.findAll(Sort.by("nomeCliente"));
    }
    
    public List<Prenotazione> findAllByName(String searchedText) {
        return repository.findByNomeClienteContains(searchedText);
    }
    
    // SHOW
    public Prenotazione getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // CREATE
    public Prenotazione createPrenotazione(Prenotazione prenotazione) {
        return repository.save(prenotazione);
    }

    // UPDATE
    public Prenotazione updatePrenotazione(Prenotazione prenotazione) {
        return repository.save(prenotazione);
    }

    // DELETE
    public void deletePrenotazioneById(Integer id) {
        repository.deleteById(id);
    }

    // TAVOLI
    public List<Tavolo> getAllTavoli() {
        return tavoloRepository.findAll();
    }

    public List<Tavolo> getTavoliByIds(List<Integer> ids) {
        return tavoloRepository.findAllById(ids);
    }
}