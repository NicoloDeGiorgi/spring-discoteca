package org.lesson.discoteca.controller;

import java.util.List;

import org.lesson.discoteca.model.Evento;
import org.lesson.discoteca.model.Tavolo;
import org.lesson.discoteca.service.EventoService;
import org.lesson.discoteca.service.PrenotazioneService;
import org.lesson.discoteca.service.TavoloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/tavoli")
public class TavoloController {

    @Autowired
    private TavoloService service;
    @Autowired
	private PrenotazioneService prenotazioneService;
    @Autowired
	private EventoService eventoService;

    

    // INDEX
    @GetMapping()
    public String index(Model model) {
        List<Tavolo> tavoli = service.findAll();
        model.addAttribute("tavoli", tavoli);
        return "/tavoli/index";
    }

    // FIND BY NUMERO TAVOLO
    @GetMapping("/findByNumeroTavolo/{numeroTavolo}")
    public String findByNumeroTavolo(@PathVariable Integer numeroTavolo, Model model) {

        List<Tavolo> tavoli;

        if (numeroTavolo != null) {
            model.addAttribute("numeroTavolo", numeroTavolo);
            tavoli = service.findByNumeroTavolo(numeroTavolo);
        } else {
            tavoli = service.findAll();
        }

        model.addAttribute("tavoli", tavoli);
        return "/tavoli/index";
    }

    // SHOW
    @GetMapping("/{id}")
    public String show(@PathVariable Integer id, Model model) {

    	Tavolo tavolo = service.findById(id);

        if (tavolo == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("tavolo", tavolo);
        return "tavoli/show";
    }
    
	// CREATE
	@GetMapping("/create")
	public String create(Model model) {
		model.addAttribute("tavolo", new Tavolo());// aggiungo nuovo Tavolo
		model.addAttribute("prenotazioni", prenotazioneService.findAllSortedByUpdate());// aggiungo nuova prenotazione
		model.addAttribute("eventi", eventoService.findAll());
		return "/tavoli/create";
	}

	@PostMapping("/create")
	public String store(
	        @Valid @ModelAttribute("tavolo") Tavolo formTavolo, BindingResult bindingResult,
	        @RequestParam("eventoId") Integer eventoId,
	        Model model) {
	    if (bindingResult.hasErrors()) {
	        model.addAttribute("prenotazioni", prenotazioneService.findAllSortedByUpdate());
	        model.addAttribute("eventi", eventoService.findAll());
	        return "/tavoli/create";
	    }

	    Evento evento = eventoService.findById(eventoId);
	    formTavolo.setEvento(evento);
	    service.create(formTavolo);

	    return "redirect:/tavoli";
	}



    

	// EDIT
	@GetMapping("/edit/{id}") // cerchiamo lo studente e lo inserisco nel modello
	public String edit(@PathVariable("id") Integer id, Model model) {
		model.addAttribute("tavolo", service.findById(id));

		return "tavoli/edit";
	}

	// UPDATE
	@PostMapping("/edit/{id}")
	public String update(
			// Validazione
			@Valid @ModelAttribute("Tavolo") Tavolo formUpdateTavolo, BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			return "/tavoli/edit";
		} // se ci sono errori "torna indetro" altrimenti salva
		service.updateTavolo(formUpdateTavolo);

		return "redirect:/tavoli"; // ritorna alla index
	}


    // DELETE
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.deleteTavoloById(id);
        return "redirect:/prenotazioni";
    }
    
    
    
}