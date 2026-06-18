package com.viajes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.viajes.service.MarcaBusService;

@Controller
@RequestMapping("/stionmarcabus")
public class MarcaBusController {
	@Autowired
	private MarcaBusService serviceMB;
	
	@GetMapping("/lista")
	public String listandoMarcaBuses(Model model) {
		model.addAttribute("mensaje", "Bienvinido al modulo de marca Buses");
		model.addAttribute("marcab", serviceMB.listar());
		return "marca/listaMarcaBuses"; 
		
		
	}

}
