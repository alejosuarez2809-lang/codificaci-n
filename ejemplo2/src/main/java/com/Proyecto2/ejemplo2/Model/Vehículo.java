
package com.Proyecto2.ejemplo2.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

// Indica que esta clase representa una entidad
// y será mapeada como una tabla en la base de datos
@Entity

// Lombok genera automáticamente:
// getters, setters, toString, equals y hashCode
@Data
public class Vehículo {
    
    // Campo que representa la clave primaria (ID)
    // de la tabla vehículo
    @Id
    @Column
    private int id;
    
    
    // Campo para almacenar la placa del vehículo
    @Column
    private String placa;
    
    
    // Campo para almacenar el tipo de vehículo
    // Ejemplo: carro, moto, camioneta, etc.
    @Column
    private String tipo;
    
    
    // Campo para almacenar la marca del vehículo
    @Column
    private String marca;
    
    
    // Campo para almacenar el color del vehículo
    @Column
    private String color;
    
    
    // Campo para almacenar el nombre del propietario
    @Column
    private String propietario;
    
}
