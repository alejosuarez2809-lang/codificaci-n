
package com.Proyecto2.ejemplo2.Service;

import com.Proyecto2.ejemplo2.Model.Vehículo;

// Esta interfaz define los métodos que se usarán
// para gestionar las operaciones del vehículo
// en la capa de servicio
public interface VehículoServices {
    
    // Método para registrar un nuevo vehículo
    Vehículo newVehículo(Vehículo newVehículo);
    
    
    // Método para obtener todos los vehículos registrados
    Iterable<Vehículo> getAll();
    
    
    // Método para modificar los datos de un vehículo existente
    Vehículo modifyVehículo(Vehículo vehículo);
    
    
    // Método para eliminar un vehículo por su ID
    // Retorna true si la eliminación fue exitosa
    boolean deleteVehículo(Long id);
    
}
