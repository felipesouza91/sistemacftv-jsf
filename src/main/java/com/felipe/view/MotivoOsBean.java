package com.felipe.view;

import java.io.Serializable;
import java.util.List;



import com.felipe.model.MotivoOs;
import com.felipe.repository.MontivoOsRepository;
import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;


@Named
@ViewScoped
public class MotivoOsBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private MontivoOsRepository motivoOsDao;

	private MotivoOs motivoOs = new MotivoOs();
	private MotivoOs motivoSelecionado = new MotivoOs();
	private List<MotivoOs> listMotivoOs;

	@PostConstruct
	public void inicio() {
		listMotivoOs = motivoOsDao.getTodos();
	}

	public MotivoOs getMotivoOs() {
		return motivoOs;
	}

	public void setMotivoOs(MotivoOs motivoOs) {
		this.motivoOs = motivoOs;
	}

	public MotivoOs getMotivoSelecionado() {
		return motivoSelecionado;
	}

	public void setMotivoSelecionado(MotivoOs motivoSelecionado) {
		this.motivoSelecionado = motivoSelecionado;
	}

	public List<MotivoOs> getListMotivoOs() {
		return listMotivoOs;
	}

	public void salvar() {

		motivoOsDao.salvar(motivoOs);

		this.motivoOs = new MotivoOs();

		FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Motivo Cadastrado com Sucesso!");
		this.inicio();
	}

	public void excluir() {
		String msg;
		FacesMessage.Severity severity;
		try {
			motivoOsDao.excluir(this.motivoSelecionado);
			msg = "Motivo de Ordem de Serviço excluido com sucesso";
			severity = FacesMessage.SEVERITY_INFO;
		} catch (Exception e) {
			msg = "Erro ao Excluir: \n" + e.getMessage();
			severity = FacesMessage.SEVERITY_ERROR;
		}

		FacesUtil.addMensagem(severity, msg);
		this.inicio();
	}
}
