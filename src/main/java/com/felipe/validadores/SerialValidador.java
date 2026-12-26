package com.felipe.validadores;

import java.util.List;

import com.felipe.model.Dvr;

import com.felipe.repository.DvrRepository;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Inject;


@FacesValidator(value = "com.felipe.validadores.serialValidador", managed = true)
public class SerialValidador implements Validator {

	@Inject
	private DvrRepository dvrDao;

	@Override
	public void validate(FacesContext context, UIComponent componet, Object value) throws ValidatorException {
		String serial = (String) value;
		List<Dvr> buscaSerial = dvrDao.getporSerial(serial);
		if (serial != null && !buscaSerial.isEmpty()) {
			String msg = "O serial já esta sendo utilizado no cliente: " + buscaSerial.get(0).getCliente().getFantazia()
					+ " !";
			FacesMessage fmsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, msg);
			throw new ValidatorException(fmsg);
		}

	}

}
