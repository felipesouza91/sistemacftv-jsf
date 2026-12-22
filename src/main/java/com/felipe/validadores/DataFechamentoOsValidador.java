package com.felipe.validadores;

import java.util.Calendar;
import java.util.Date;


import com.sun.faces.util.MessageFactory;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator("com.felipe.validadores.dataFechamento")
public class DataFechamentoOsValidador implements Validator {

	private Date getDataHoje() {
		return Calendar.getInstance().getTime();
	}

	@Override
	public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
		Date date = (Date) value;
		Object label = MessageFactory.getLabel(context, component);
		if (date != null && date.after(getDataHoje())) {
			String desc = label + "não pode ser depois que hoje";
			FacesMessage fmsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, desc, desc);

			throw new ValidatorException(fmsg);
		}

	}

}
