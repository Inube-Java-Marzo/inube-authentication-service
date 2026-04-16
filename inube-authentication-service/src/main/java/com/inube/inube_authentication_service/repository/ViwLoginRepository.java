package com.inube.inube_authentication_service.repository;

import com.inube.inube_authentication_service.entity.ViwLogin;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
//Repositorio para consultar la vista 'ViwLogin' en la BD
//Esta vista probablemente contiene datos necesarios para el proceso de login
//(usuario,contrasena, estado, roles, etc.)
@Repository
public interface ViwLoginRepository extends CrudRepository<ViwLogin, Integer> {
    //Busca un registro dentro de la vista usando el nombre de usuario
    //Spring Data JPA generara automaticamente la consulta equivalente a:
    //SELECT * FROM viw_login WHERE usuario = :usuario;

    //Como esta vista es de solo lectura, el repositorio se usa unicamente para consultar
    //y no para operaciones como save(), update() o delete()
    Optional<ViwLogin> findByUsuario(String usuario);

}
