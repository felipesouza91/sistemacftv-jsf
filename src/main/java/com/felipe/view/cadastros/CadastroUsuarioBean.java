package com.felipe.view.cadastros;


import java.io.Serializable;

import com.felipe.model.PrivilegioUsuario;
import com.felipe.model.Usuario;
import com.felipe.repository.UsuarioRepository;
import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CadastroUsuarioBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private UsuarioRepository usuarioDao;
	Usuario usuario = new Usuario();

	public PrivilegioUsuario[] getPrivilegioUsuario() {
		return PrivilegioUsuario.values();
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public void salvar() {

		usuarioDao.salvar(this.usuario);

		FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Usuário cadastrado com suscesso");
	}

	public void novoUsuario() {
		this.usuario = new Usuario();
	}

}
