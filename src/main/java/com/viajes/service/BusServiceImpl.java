package com.viajes.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.viajes.repository.BusRepository;
import com.viajes.entity.Bus;
import com.viajes.service.BusService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.viajes.controller.BusController;
import com.viajes.controller.CiudadController;
import com.viajes.service.CiudadService;
import com.viajes.entity.Ciudad;

@Service
public interface BusServiceImpl implements BusService {

	@Autowired
	private BusRepository repoBus;
	
@Override
	public List<Bus> listar(){
		return repoBus.findAll();
	}

		@Override
	public void registrar(Bus obj) {
			try {
				repoBus.save(obj);
			} catch (Exception e) {
			}
		
		}
		@Override
	public void actualizar(Bus obj) {
			try {
				repoBus.save(obj);
			} catch (Exception e) {
			}
		}
	@Override
	public void desactivar(int id) {
		Bus b=buscarPorId(id);
		//validar el objeto b
		if(b!=null) {
			b.setEstado("INACTIVO);
			repoBus.save(b);
		}
	@Override
	public void buscarPodId(int id) {
		return repoBus.findById(id).orElse(null);
	}

}
