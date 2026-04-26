package com.smpa.flota.dominio.modelo.enumeraciones;

/* public enum MarcaVehiculo {
    CHEVROLET("Chevrolet"),
    TOYOTA("Toyota"),
    NISSAN("Nissan"),
    MAZDA("Mazda"),
    HYUNDAI("Hyundai"),
    KIA("Kia"),
    RENAULT("Renault"),
    FORD("Ford"),
    VOLKSWAGEN("Volkswagen"),
    BMW("BMW"),
    MERCEDES("Mercedes-Benz"),
    BYD("BYD"),
    CHERY("Chery"),
    OTRO("Otro");

    private final String descripcion;

    MarcaVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
*/

//import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//import java.util.stream.Collectors;
import com.fasterxml.jackson.annotation.JsonCreator;


public enum MarcaVehiculo {
    RENAULT("Renault", "CLIO", "TWINGO", "LAGUNA", "MEGANE", "SCENIC", "KANGOO", 
            "LOGAN", "SANDERO", "STEPWAY", "KOLEOS", "FLUENCE", "DUSTER", 
            "CAPTUR", "KWID", "ARKANA", "KARDIAN"),
    
    CHEVROLET("Chevrolet", "SPRINT", "SWIFT", "CHEVETTE", "MONZA", "SAMURAI", 
              "LUV", "CORSA", "AVEO", "OPTRA", "SPARK", "SAIL", "ONIX", 
              "TRACKER", "CRUZE", "CAPTIVA", "MONTANA"),
    
    TOYOTA("Toyota", "COROLLA", "CAMRY", "LAND CRUISER", "HILUX", "YARIS", 
           "PRADO", "FORTUNER", "RAV4", "COROLLA CROSS", "RAIZE"),
    
    MAZDA("Mazda", "323", "626", "MAZDA 3", "MAZDA 6", "CX-3", "CX-5", "CX-30", "CX-50"),
    
    NISSAN("Nissan", "SENTRA", "PRIMERA", "PATROL", "X-TRAIL", "FRONTIER", 
           "ALTIMA", "VERSA", "KICKS", "QASHQAI"),
    
    KIA("Kia", "PICANTO", "RIO", "CERATO", "SPORTAGE", "SORENTO", "K3", "SELTOS"),
    
    HYUNDAI("Hyundai", "ACCENT", "ELANTRA", "TUCSON", "SANTA FE", "CRETA", "KONA"),
    
    VOLKSWAGEN("Volkswagen", "GOLF", "JETTA", "PASSAT", "GOL", "POLO", "AMAROK", "TIGUAN", "TAOS"),
    
    FORD("Ford", "FIESTA", "ESCORT", "EXPLORER", "FOCUS", "RANGER", "ESCAPE", "ECOSPORT", "MAVERICK", "BRONCO"),
    
    BYD("BYD", "F3", "DOLPHIN", "YUAN", "TANG", "HAN"),
    
    CHERY("Chery", "QQ", "TIGGO", "TIGGO 2", "TIGGO 4 PRO", "TIGGO 8 PRO"),
    
    BMW("BMW", "SERIE 1", "SERIE 3", "SERIE 5", "X1", "X3", "X5", "IX"),
    
    MERCEDES("Mercedes-Benz", "CLASE A", "CLASE C", "CLASE E", "CLASE S", "GLA", "GLC", "GLE");

    private final String nombre;
    private final List<String> modelos;

    MarcaVehiculo(String nombre, String... modelos) {
        this.nombre = nombre;
        this.modelos = Arrays.asList(modelos);
    }

    public String getNombre() {
        return nombre;
    }

    public List<String> getModelos() {
        return modelos;
    }
    
    // Método para obtener el enum desde el nombre
    public static MarcaVehiculo fromNombre(String nombre) {
        for (MarcaVehiculo marca : values()) {
            if (marca.getNombre().equalsIgnoreCase(nombre)) {
                return marca;
            }
        }
        throw new IllegalArgumentException("Marca no válida: " + nombre);
    }
    
    // Método para validar si un modelo pertenece a esta marca
    public boolean contieneModelo(String modelo) {
        return modelos.stream().anyMatch(m -> m.equalsIgnoreCase(modelo));
    }

    @JsonCreator
    public static MarcaVehiculo from(String value) {
    return fromNombre(value);
    }
}