package com.felipe.view.consulta;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


import com.felipe.model.Cliente;
import com.felipe.repository.ClienteRepository;
import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class ConsultaClienteBean  implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private ClienteRepository clienteDAO;
	private List<Cliente> listCliente = new ArrayList<Cliente>();
	private Integer tipoPesquisa;
	private Cliente clienteExcluir = new Cliente();
	private String descricaoPesquisa = null;
	private boolean edita = false;

	public List<Cliente> getListCliente() {
		return listCliente;
	}

	@SuppressWarnings("unchecked")
	public void pesquisar() {
		listCliente.clear();

		listCliente = clienteDAO.getPorFiltro(tipoPesquisa, descricaoPesquisa);

		if (listCliente.isEmpty()) {
			FacesUtil.addMensagem(FacesMessage.SEVERITY_ERROR, "Não foi encontrado Clientes com as informações descritas");
		}
	}

	public void excluir() {

		try {
			clienteDAO.excluir(clienteExcluir);
			FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Cliente excluido com sucesso");
			listCliente = clienteDAO.getPorFiltro(tipoPesquisa, descricaoPesquisa);
		} catch (Exception e) {
			FacesUtil.addMensagem(FacesMessage.SEVERITY_ERROR, "Erro ao excluir cliente");
		}

	}

	public Cliente getClienteExcluir() {
		return clienteExcluir;
	}

	public void setClienteExcluir(Cliente clienteExcluir) {
		this.clienteExcluir = clienteExcluir;
	}

	public Integer getTipoPesquisa() {
		return tipoPesquisa;
	}

	public void setTipoPesquisa(Integer tipoPesquisa) {
		this.tipoPesquisa = tipoPesquisa;
	}

	public void setDescricaoPesquisa(String descricaoPesquisa) {
		this.descricaoPesquisa = descricaoPesquisa;
	}

	public String getDescricaoPesquisa() {
		return descricaoPesquisa;
	}

	public void modificaCampo(ValueChangeEvent evt) {
		Integer a = (Integer) evt.getNewValue();

		if (a != 0) {
			this.edita = true;

		} else {
			if (a == 0) {
				this.edita = false;
			}
		}
		this.descricaoPesquisa = null;
	}

	public boolean isEdita() {
		return edita;
	}

	public void modificaDescricao(ValueChangeEvent evt) {
		this.descricaoPesquisa = (String) evt.getNewValue();
	}

}
