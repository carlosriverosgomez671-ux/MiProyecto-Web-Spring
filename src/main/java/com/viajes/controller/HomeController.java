package com.viajes.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.viajes.service.CiudadService;
import com.viajes.service.HorarioService;

@Controller
public class HomeController {

@Autowired
private CiudadService serviceCiudadService;
@Autowired
private HorarioService serviceH;

@GetMapping ("/")
public String inicio(Model mimodelo) {
	mimodelo.addAttribute("ciudades", serviceCiudadService.listar());
	return "home";
}
//metodod para buscar horario de viajes
@GetMapping("/buscar")
public String buscarHorarios(@RequestParam int idOrigen,
		@RequestParam int idDestino,
		@RequestParam LocalDate fecha,
		Model mimodelo) {
	mimodelo.addAttribute(mimodelo){"ciudades", serviceC.listar());
	mimodelo.addAttribute("horarios", serviceH.buscarViajes(Origen, Destino, fecha));
	mimodelo.addAttribute("OrigenSeleccionado", origen);
	mimodelo.addAttribute("DestinoSeleccionado", destino);
	mimodelo.addAttribute("fechaSeleccionada", fecha);
	
	return "Index";
}