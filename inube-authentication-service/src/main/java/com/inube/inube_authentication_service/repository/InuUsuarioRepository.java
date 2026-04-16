package com.inube.inube_authentication_service.repository;

import com.inube.inube_authentication_service.entity.InuUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InuUsuarioRepository  extends JpaRepository<InuUsuario, UUID> {
    //Hereda de JpaRepositpry todas las operaciones CRUD:
    //save(), findById(), findAll(), delete(), etc.
    //El primer parametro es la entidad y el segundo el tipo de su ID

    //Busca un usuario por su nombre de usuario (username)
    //Spring Dta genera automaticamente la consulta basada en el nombre del metodo
    Optional<InuUsuario> findBynombreUsuario(String nombreUsuario);

    //Busca un usuario usando el UUID asociado a la persona
    //Tambien es un finder automatico sin necesidad de escribir la consulta
    Optional<InuUsuario> findByUuidPersona(UUID uuidPersona);
}
