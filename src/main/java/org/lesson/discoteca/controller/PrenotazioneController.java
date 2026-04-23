package org.lesson.discoteca.controller;

import java.util.ArrayList;
import java.util.List;
import org.lesson.discoteca.model.Prenotazione;
import org.lesson.discoteca.model.Tavolo;
import org.lesson.discoteca.service.PrenotazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/prenotazioni")
public class PrenotazioneController {

    @Autowired
    private PrenotazioneService service;

    // INDEX
    @GetMapping()
    public String index(Model model) {
        List<Prenotazione> prenotazioni = service.findAllSortedByUpdate();
        model.addAttribute("prenotazioni", prenotazioni);
        return "/prenotazioni/index";
    }

    // SHOW
    @GetMapping("/{id}")
    public String show(@PathVariable Integer id, Model model) {
        model.addAttribute("prenotazione", service.getById(id));
        return "/prenotazioni/show";
    }

    // CREATE - form
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prenotazione", new Prenotazione());
        model.addAttribute("tavoli", service.getAllTavoli());
        return "/prenotazioni/create";
    }

    // CREATE - store
    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("prenotazione") Prenotazione formPrenotazione,
                        BindingResult bindingResult,
                        @RequestParam(value="tavoliIds", required=false) List<Integer> tavoliIds,
                        Model model) {

        if(bindingResult.hasErrors()) {
            model.addAttribute("tavoli", service.getAllTavoli());
            return "/prenotazioni/create";
        }

        if(tavoliIds != null) {
            List<Tavolo> tavoliSelezionati = service.getTavoliByIds(tavoliIds);
            formPrenotazione.setTavoli(tavoliSelezionati);
        }

        service.createPrenotazione(formPrenotazione);

        return "redirect:/prenotazioni";
    }

    // EDIT - form
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("prenotazione", service.getById(id));
        model.addAttribute("tavoli", service.getAllTavoli());
        return "/prenotazioni/edit";
    }

    // EDIT - update
    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("prenotazione") Prenotazione formPrenotazione,
                         BindingResult bindingResult,
                         @RequestParam(value="tavoliIds", required=false) List<Integer> tavoliIds,
                         Model model) {

        if(bindingResult.hasErrors()) {
            model.addAttribute("tavoli", service.getAllTavoli());
            return "/prenotazioni/edit";
        }

        if(tavoliIds != null) {
            List<Tavolo> tavoliSelezionati = service.getTavoliByIds(tavoliIds);
            formPrenotazione.setTavoli(tavoliSelezionati);
        } else {
            formPrenotazione.setTavoli(new ArrayList<>());
        }

        service.updatePrenotazione(formPrenotazione);

        return "redirect:/prenotazioni";
    }

    // DELETE
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.deletePrenotazioneById(id);
        return "redirect:/prenotazioni";
    }
}