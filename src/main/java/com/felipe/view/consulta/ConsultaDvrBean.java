package com.felipe.view.consulta;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;



import com.felipe.model.Cliente;
import com.felipe.model.Dvr;
import com.felipe.repository.DvrRepository;
import com.felipe.repository.StatusPortaRepository;
import com.felipe.util.Repositorios;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class ConsultaDvrBean   implements Serializable {

	private static final long serialVersionUID = 1L;

	
	@Inject
	private StatusPortaRepository statusPortasDao;
	
	@Inject
	private DvrRepository dvrDao;
	
	private Cliente cliente;
	private List<Dvr> listDvr = new ArrayList<Dvr>();
	
	

	@PostConstruct
	public void init() {
		listDvr = dvrDao.getTodosUltimaAtualizacao();
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public List<Dvr> getListDvr() {
		return listDvr;
	}

}
