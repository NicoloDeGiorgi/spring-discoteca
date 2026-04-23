package org.lesson.discoteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomePageController {

	   @GetMapping("/")
	    public String home(Model model) {
	        return "/pages/homepage";  // carica home.html
	    }
	}