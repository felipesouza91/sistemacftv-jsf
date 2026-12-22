package com.felipe.converter;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

@FacesConverter("com.felipe.converter.dataConverter")
public class DataConverter implements Converter {

	private final DateFormat sdf = new SimpleDateFormat("dd/MM/yyyy - HH:mm:ss");

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {

		Date c = null;
		try {
			c = sdf.parse(value);
			return c;
		} catch (Exception e) {
			return null;
		}

	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		return sdf.format((Date) value);
	}

}
