package com.felipe.view;



import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;

@ApplicationScoped
public class SegurancaBean {

	private Repositorios rep = new Repositorios();

	private String nomeUsuario;
	private String senha;

	public String logar() {

		try {
			this.getRequest().login(nomeUsuario, senha);
			return "Home?Faces-redirect=true";
		} catch (ServletException e) {
			FacesUtil.addMensagem("loginError", FacesMessage.SEVERITY_ERROR, "Usuário ou senha invalido! Tenten novamente");
			return null;
		}
	}

	public String sair() throws ServletException {
		this.getRequest().logout();
		return "Login?Faces-redirect=true";
	}

	private HttpServletRequest getRequest() {
		FacesContext context = FacesContext.getCurrentInstance();

		return (HttpServletRequest) context.getExternalContext().getRequest();
	}

	public void setNomeUsuario(String nomeUsuario) {
		this.nomeUsuario = nomeUsuario;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getNomeUsuario() {
		return nomeUsuario;
	}

	public String getSenha() {
		return senha;
	}

}
