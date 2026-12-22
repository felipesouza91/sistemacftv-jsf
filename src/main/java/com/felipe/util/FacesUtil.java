package com.felipe.util;


import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletRequest;

public class FacesUtil {

	private FacesUtil() {}

	public static void addMensagem(FacesMessage.Severity serv, String msg) {
		FacesContext context = FacesContext.getCurrentInstance();

		FacesMessage facesMsg = new FacesMessage(serv, msg, msg);
		
		context.addMessage(null, facesMsg);
	}


	public static void addMensagem(String clientId, FacesMessage.Severity serv, String msg) {
		FacesContext context = FacesContext.getCurrentInstance();

		FacesMessage facesMsg = new FacesMessage(serv, msg, msg);

		context.addMessage(clientId, facesMsg);
	}

	public static Object getRequestAttribute(String nome) {
		FacesContext facesContext = FacesContext.getCurrentInstance();
		ExternalContext externalContext = facesContext.getExternalContext();
		HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
		return request.getAttribute(nome);
	}

}
