package com.felipe.validadores;

import java.util.ArrayList;

import com.felipe.model.Dvr;

import com.felipe.repository.DvrRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;


@FacesValidator("com.felipe.validadores.serialValidador")
public class SerialValidador implements Validator {

	Repositorios rep = new Repositorios();

	@Override
	public void validate(FacesContext context, UIComponent componet, Object value) throws ValidatorException {
		String serial = (String) value;
		DvrRepository dvrDao = rep.getDvr();
		ArrayList<Dvr> buscaSerial = (ArrayList) dvrDao.getporSerial(serial);
		if (serial != null && !buscaSerial.isEmpty()) {
			String msg = "O serial já esta sendo utilizado no cliente: " + buscaSerial.get(0).getCliente().getFantazia()
					+ " !";
			FacesMessage fmsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, msg);
			throw new ValidatorException(fmsg);
		}

	}

}
