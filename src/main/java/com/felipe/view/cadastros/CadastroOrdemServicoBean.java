package com.felipe.view.cadastros;

import java.io.Serializable;
import java.util.Calendar;
import java.util.List;



import com.felipe.model.Cliente;
import com.felipe.model.MotivoOs;
import com.felipe.model.OrdemServico;
import com.felipe.model.PrioridadeOs;
import com.felipe.repository.MontivoOsRepository;
import com.felipe.repository.OrdemServicoRepository;
import com.felipe.repository.dao.MotivoOsDAO;
import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CadastroOrdemServicoBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private  OrdemServicoRepository osDao;
	
	@Inject
	private MontivoOsRepository motivoOsRepository;

	private Cliente cliente;

	private List<MotivoOs> listMotivo;

	private OrdemServico ordemServico = new OrdemServico(Calendar.getInstance().getTime());

	public PrioridadeOs[] getPrioridadeOs() {

		return PrioridadeOs.values();

	}

	@PostConstruct
	public void inicio() {
		listMotivo = motivoOsRepository.getTodos();
	}

	public List<MotivoOs> getListMotivo() {
		return listMotivo;
	}

	public OrdemServico getOrdemServico() {
		return ordemServico;
	}

	public void setOrdemServico(OrdemServico ordemServico) {
		this.ordemServico = ordemServico;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void salvar() {
		this.ordemServico.setCliente(this.cliente);
		osDao.salvar(this.ordemServico);

		this.ordemServico = new OrdemServico(Calendar.getInstance().getTime());

		FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Ordem Cadastrada com sucesso!");
	}

}
