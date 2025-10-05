package com.vicentemilla.loginyregistro.repositorios;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.vicentemilla.loginyregistro.modelos.Usuario;

@Repository
public interface repositoriousuario extends CrudRepository<Usuario, Long>{
	List<Usuario> findAll();
	
	Usuario findByNombreUsuario(String nombreUsuario);
    Usuario findByNombreUsuarioAndContrasenia(String nombreUsuario, String contrasenia);
	
}