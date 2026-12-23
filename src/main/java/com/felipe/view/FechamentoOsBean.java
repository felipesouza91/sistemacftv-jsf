package com.felipe.view;

import java.io.Serializable;
import java.util.Calendar;


import com.felipe.model.FechamentoOs;
import com.felipe.model.OrdemServico;
import com.felipe.repository.FechamentoOsRepository;
import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;

import jakarta.faces.annotation.FacesConfig;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@FacesConfig
public class FechamentoOsBean implements Serializable {

	private static final long serialVersionUID = 1L;


	
	@Inject
	private FechamentoOsRepository fechamentoDao;
	
	private OrdemServico os;


	private FechamentoOs fechamento = new FechamentoOs(Calendar.getInstance().getTime());


	public void salvar() {

		try {
			this.os.setFechamento(this.fechamento);
			this.fechamento.setOs(this.os);

			fechamentoDao.salvar(this.fechamento);

			FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Fechamento realizado com sucesso.");
		} catch (Exception e) {
			FacesUtil.addMensagem(FacesMessage.SEVERITY_ERROR, "Falha ao realizar fechamento");
		}

	}

	public OrdemServico getOs() {
		return os;
	}

	public void setOs(OrdemServico os) {
		this.os = os;
	}

	public FechamentoOs getFechamento() {
		return fechamento;
	}

	public void setFechamento(FechamentoOs fechamento) {
		this.fechamento = fechamento;
	}

}
