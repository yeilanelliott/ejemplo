package Model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SALA")// valor que se guardara en la columna tipo_recurso
public class Salas extends Resources{
    private Integer capacidadMaxima;
    private String ubicacion; //para saber que sala escogio y en que zona

    //CONSTRUCTORES GETTERS Y SETTERS
    public Salas(Integer capacidadMaxima, String ubicacion) {
        this.capacidadMaxima = capacidadMaxima;
        this.ubicacion = ubicacion;
    }

    public Salas(String idResources, String nombre, Integer capacidadMaxima, String ubicacion) {
        super(idResources, nombre);// se usa dentro de un constructor cuando aplicamos herencia
        this.capacidadMaxima = capacidadMaxima;
        this.ubicacion = ubicacion;
    }

    public Integer getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(Integer capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}//FIN DE LA CLASE
