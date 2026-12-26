package com.felipe.converter;


import com.felipe.model.Usuario;
import com.felipe.repository.UsuarioRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

@FacesConverter(forClass = Usuario.class, managed = true)
public class UsuarioConverter implements Converter {

	@Inject
	UsuarioRepository usuarioDao;

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		Usuario retorno = null;
		if (value != null) {
			retorno = usuarioDao.getPorCodigo(Integer.parseInt(value));
		}
		return retorno;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		if (value != null) {
			Integer id = ((Usuario) value).getId();
			return id == null ? null : id.toString();
		}
		return null;
	}

}
