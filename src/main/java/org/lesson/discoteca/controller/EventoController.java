package org.lesson.discoteca.controller;

import java.util.List;
import org.lesson.discoteca.model.Evento;
import org.lesson.discoteca.service.EventoService;
import org.lesson.discoteca.service.PrenotazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/eventi")
public class EventoController {

	@Autowired
	private EventoService service;

	@Autowired
	private PrenotazioneService prenotazioneService;

	// INDEX
	@GetMapping()
	public String index(Model model) {
		List<Evento> eventi = service.findAll();
		model.addAttribute("eventi", eventi);
		return "/eventi/index";
	}

	// FIND BY NOME EVENTO
	@GetMapping("/findByNomeEvento/{nomeEvento}")
	public String findByNomeEvento(@PathVariable String nomeEvento, Model model) {

		List<Evento> eventi;

		if (nomeEvento != null) {
			model.addAttribute("nomeEvento", nomeEvento);
			eventi = service.findByNomeEvento(nomeEvento);
		} else {
			eventi = service.findAll();
		}

		model.addAttribute("eventi", eventi);
		return "/eventi/index";
	}

	// SHOW
	@GetMapping("/{id}")
	public String show(@PathVariable Integer id, Model model) {

		Evento evento = service.findById(id);

		if (evento == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}

		model.addAttribute("evento", evento);
		return "eventi/show";
	}

	// CREATE
	@GetMapping("/create")
	public String create(Model model) {
		model.addAttribute("evento", new Evento());// aggiungo nuovo evento
		model.addAttribute("prenotazioni", prenotazioneService.findAllSortedByUpdate());// aggiungo nuova prenotazione
		return "/eventi/create";
	}

	// STORE
	@PostMapping("/create")
	public String store(
			// Validazione
			@Valid @ModelAttribute("evento") Evento formEvento, BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("prenotazioni", prenotazioneService.findAllSortedByUpdate());
			return "/eventi/create";
		} // se ci sono errori "torna indetro" altrimenti salva
		service.create(formEvento);

		return "redirect:/eventi"; // ritorna alla index
	}

	// EDIT
	@GetMapping("/edit/{id}") // cerchiamo lo studente e lo inserisco nel modello
	public String edit(@PathVariable("id") Integer id, Model model) {
		model.addAttribute("evento", service.findById(id));

		return "eventi/edit";
	}

	// UPDATE
	@PostMapping("/edit/{id}")
	public String update(
			// Validazione
			@Valid @ModelAttribute("evento") Evento formUpdateEvento, BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			return "/eventi/edit";
		} // se ci sono errori "torna indetro" altrimenti salva
		service.updateEvento(formUpdateEvento);

		return "redirect:/eventi"; // ritorna alla index
	}
	
    // DELETE
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.deleteEventoById(id);
        return "redirect:/eventi";
    }
	

}