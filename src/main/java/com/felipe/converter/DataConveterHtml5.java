package com.felipe.converter;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;



@FacesConverter("com.felipe.converter.dataHtml5")
public class DataConveterHtml5 implements Converter {

	private final DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		Date c = null;
		try {
			c = sdf.parse(value);

		} catch (Exception e) {
			c = null;
		}
		return c;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		if (value == null ) {
			return "";
		}
		return sdf.format((Date) value);
	}

}
