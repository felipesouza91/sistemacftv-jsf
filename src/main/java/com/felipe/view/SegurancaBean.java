package com.felipe.view;



import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

import com.felipe.util.FacesUtil;
import com.felipe.util.Repositorios;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;

@Named
@ApplicationScoped
public class SegurancaBean implements Serializable {

	private static final long serialVersionUID = 1L;


	private String nomeUsuario;
	private String senha;
	
	
	public String logar() {

		try {
			MessageDigest md = MessageDigest.getInstance("SHA-512");
	        byte[] hash = md.digest(senha.getBytes(StandardCharsets.UTF_8));
	        String encodePassword=  HexFormat.of().formatHex(hash);
	        System.out.println(encodePassword);
			this.getRequest().login(nomeUsuario, encodePassword);
			
			return "Home?Faces-redirect=true";
		} catch (ServletException | NoSuchAlgorithmException e) {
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
