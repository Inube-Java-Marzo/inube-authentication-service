package com.inube.inube_authentication_service.repository;

import com.inube.inube_authentication_service.entity.ViwUsuarioSucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;
import java.util.UUID;
//repositorio para consultar la vista 'ViwUsuarioSucursal'
//Esta vista probablemente une informacion de usuarios y sus sucursales
//para simplificar consultas sin necesidad de escribir SQl manual
@Repository
public interface ViwUsuarioSucursalRepository extends JpaRepository<ViwUsuarioSucursal, UUID> {
    //Consulta todas las sucursales asociadas a un usuario especifico

    //Spring Data JPA genera automaticamente una consulta equivalente a:
    //SLECT * FROM viw_usuario_sucursal WHERE uuid_usuario = :uuidUsuario;

    //Nota: COmo es una vista, este repositorio solo debe usarse para consultar
    //(findBy...., findALL), no para operaciones de escritura(save,delete,etc.)

    List<ViwUsuarioSucursal> findByUuidUsuario(UUID uuidUsuario);
}
