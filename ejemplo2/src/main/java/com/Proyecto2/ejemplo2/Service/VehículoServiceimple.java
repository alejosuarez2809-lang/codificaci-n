
package com.Proyecto2.ejemplo2.Service;

import com.Proyecto2.ejemplo2.Model.Vehículo;
import com.Proyecto2.ejemplo2.Repository.RegistroVehiculo;
import java.util.Optional;
import org.springframework.stereotype.Service;

// Indica que esta clase pertenece a la capa de servicio
// y Spring la reconocerá automáticamente como un Service
@Service
public class VehículoServiceimple implements VehículoServices {

    // Se declara el repositorio como final para que
    // solo pueda ser inicializado una vez
    private final RegistroVehiculo registrovehiculo;

    
    // Constructor para la inyección de dependencias
    // Spring inyecta automáticamente el repositorio
    public VehículoServiceimple(RegistroVehiculo registrovehiculo) {
        this.registrovehiculo = registrovehiculo;
    }

    
    // Método para registrar (guardar) un nuevo vehículo
    @Override
    public Vehículo newVehículo(Vehículo newVehículo) {
        
        // Guarda el vehículo en la base de datos
        return registrovehiculo.save(newVehículo);
    }

    
    // Método para obtener todos los vehículos registrados
    @Override
    public Iterable<Vehículo> getAll() {
        
        // Retorna todos los registros de la tabla vehículo
        return registrovehiculo.findAll();
    }

    
    // Método para modificar los datos de un vehículo existente
    @Override
    public Vehículo modifyVehículo(Vehículo vehículo) {
        
        // Busca el vehículo por su ID
        Optional<Vehículo> vehiculoEncontrado =
                registrovehiculo.findById(Long.valueOf(vehículo.getId()));

        
        // Verifica si el vehículo existe
        if (vehiculoEncontrado.isPresent()) {
            
            // Actualiza cada uno de los campos
            vehiculoEncontrado.get().setPropietario(vehículo.getPropietario());
            vehiculoEncontrado.get().setPlaca(vehículo.getPlaca());
            vehiculoEncontrado.get().setMarca(vehículo.getMarca());
            vehiculoEncontrado.get().setTipo(vehículo.getTipo());
            vehiculoEncontrado.get().setColor(vehículo.getColor());

            // Guarda los cambios realizados
            return newVehículo(vehiculoEncontrado.get());
        }

        
        // Si no encuentra el vehículo, retorna null
        return null;
    }

    
    // Método para eliminar un vehículo por su ID
    @Override
    public boolean deleteVehículo(Long id) {
        
        // Elimina el registro de la base de datos
        registrovehiculo.deleteById(id);
        
        // Retorna true si la operación se ejecuta
        return true;
    }
}
