package com.inube.inube_authentication_service.repository;

import com.inube.inube_authentication_service.entity.InuUsuarioSucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
//Interfaz que maneja las operaciones de base de datos para la entidad InuUsuarioSucursal
public interface InuUsuarioSucursalRepository extends JpaRepository<InuUsuarioSucursal, UUID> {
    //Busca todas las relaciones de sucursales asignadas a un usuario
    //El metodo sigue la convencion de nombres de Spring Data
    //por lo que Spring genera automaticamente la consulta:
    //SELECT * FROM inu_usuario_sucursal WHERE uuid_usuario= :uuidUsuario
    List<InuUsuarioSucursal> findByUuidUsuario(UUID uuidUsuario);
}
