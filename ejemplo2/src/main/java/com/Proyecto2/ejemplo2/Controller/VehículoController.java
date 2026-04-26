
package com.Proyecto2.ejemplo2.Controller;

import com.Proyecto2.ejemplo2.Model.Vehículo;
import com.Proyecto2.ejemplo2.Service.VehículoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Indica que esta clase es un controlador REST
// y permitirá manejar peticiones HTTP
@RestController

// Define la ruta principal para acceder a este controlador
@RequestMapping("/vehículo")
public class VehículoController {
    
    // Inyección automática del servicio de vehículos
    // para poder usar sus métodos dentro del controlador
    @Autowired
    private VehículoServices vehículoService;
    
    
    // Método para registrar un nuevo vehículo
    // Se usa con método POST en la ruta /vehículo/nuevo
    @PostMapping("/nuevo")
    public Vehículo newVehículo(@RequestBody Vehículo vehículo){
        
        // Llama al servicio para guardar el vehículo recibido
        return this.vehículoService.newVehículo(vehículo);
    }
    
    
    // Método para mostrar todos los vehículos registrados
    // Se usa con método GET en la ruta /vehículo/mostrar
    @GetMapping("/mostrar")
    public Iterable<Vehículo> getAll(){
        
        // Retorna la lista completa de vehículos
        return vehículoService.getAll();
    }
    
    
    // Método para modificar un vehículo existente
    // Se usa con método POST en la ruta /vehículo/modificar
    @PostMapping("/modificar")
    public Vehículo updateVehículo(@RequestBody Vehículo vehículo){
        
        // Llama al servicio para actualizar los datos del vehículo
        return this.vehículoService.modifyVehículo(vehículo);
    }
    
    
    // Método para eliminar un vehículo por su ID
    // Se usa con método POST en la ruta /vehículo/{id}
    @PostMapping(value="/{id}")
    public Boolean deleteVehículo(@PathVariable(value="id") Long id){
        
        // Llama al servicio para eliminar el vehículo
        return this.vehículoService.deleteVehículo(id);
    }
    
}
    