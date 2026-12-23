package com.felipe.view.cadastros;

import java.io.Serializable;
import java.util.List;



import com.felipe.model.Cliente;
import com.felipe.model.Dvr;
import com.felipe.model.TipoFabricante;
import com.felipe.repository.DvrRepository;
import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CadastroDvrBean implements Serializable {

	private static final long serialVersionUID = 1L;


	@Inject
	private DvrRepository dvrDao;


	private Cliente cliente;
	private Dvr dvr = new Dvr();
	private List<Dvr> listDvr;
	private boolean editSerial = false;
	private String opcao;

	public void salvar() {

		dvr.setCliente(this.cliente);

		dvrDao.salvar(dvr);

		FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Cadastro realizado com Sucesso!");
	}

	public void editaSerial() {
		if (this.getOpcao().equals("INTELBRAS")) {
			editSerial = true;
		} else {
			editSerial = false;
		}
	}

	public void mudaFabricante(ValueChangeEvent evt) {
		this.opcao = (String) evt.getNewValue();
		this.editaSerial();
		FacesContext.getCurrentInstance().renderResponse();

	}

	public String getOpcao() {
		return opcao;
	}

	public void setOpcao(String opcao) {
		this.opcao = opcao;
	}

	public TipoFabricante[] getTiposFabricante() {
		return TipoFabricante.values();
	}

	public Dvr getDvr() {
		return dvr;
	}

	public void setDvr(Dvr dvr) {
		this.dvr = dvr;
	}

	public List<Dvr> getListDvr() {
		return listDvr;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public boolean isEditSerial() {
		return editSerial;
	}

	public void setEditSerial(boolean editSerial) {
		this.editSerial = editSerial;
	}

}
