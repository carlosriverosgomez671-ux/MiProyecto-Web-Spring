package com.viajes.service;

import java.util.List;

import com.viajes.entity.Horario;

public interface HorarioService implements ICRUD<Horario> {
	List<Horario> listar();
	void registrarHorario(Horario horario);
	Horario buscarPorId(int id);
	void actualizarHorario(Horario horario);
	void desactivarEstadoHorario(int id);
	List<Horario> buscarViajes(int Origen, int Destino, LocalDate fecha);
	return repoHorario.buscarViajes(Origen, Destino, fecha);
}