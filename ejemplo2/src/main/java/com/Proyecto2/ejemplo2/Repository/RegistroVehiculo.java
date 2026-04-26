
package com.Proyecto2.ejemplo2.Repository;

import com.Proyecto2.ejemplo2.Model.Vehículo;
import org.springframework.data.jpa.repository.JpaRepository;

// Esta interfaz representa el repositorio de la entidad Vehículo
// Permite realizar operaciones CRUD automáticamente
// gracias a que extiende de JpaRepository
public interface RegistroVehiculo extends JpaRepository<Vehículo, Long> {
    
    // JpaRepository ya incluye métodos como:
    // save() -> guardar un registro
    // findAll() -> mostrar todos los registros
    // findById() -> buscar por ID
    // deleteById() -> eliminar por ID
    // entre otros
    
}
