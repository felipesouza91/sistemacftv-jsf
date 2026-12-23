package com.felipe.view;

import java.io.Serializable;
import java.util.List;


import com.felipe.model.OrdemServico;
import com.felipe.repository.OrdemServicoRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class HomeOsBean   implements Serializable {

	private static final long serialVersionUID = 1L;

	
	@Inject
	private OrdemServicoRepository rep ;
	
	private List<OrdemServico> listOs;


	public List<OrdemServico> getListOs() {
		return rep.getComPendencias();
	}

}
