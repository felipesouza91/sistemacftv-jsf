package com.felipe.view;

import java.util.List;


import com.felipe.model.OrdemServico;
import com.felipe.util.Repositorios;
import jakarta.faces.view.ViewScoped;

@ViewScoped
public class HomeOsBean {

	private List<OrdemServico> listOs;

	private Repositorios rep = new Repositorios();

	public List<OrdemServico> getListOs() {
		return rep.getOs().getComPendencias();
	}

}
