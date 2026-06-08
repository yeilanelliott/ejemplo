package Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;
@Entity
@Table(name = "usuarios")
public class User {
    //Atributos sobre el usuario, como carnet, nombre y el array list
    @Id
    @NotBlank(message = "El carnet no puede estar vacio")
    private String carnet;
    @NotBlank(message = "El nombre no puede quedar vacio")
    private String nombre;
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonIgnore //Usamos @JsonIgnore para evitar que el JSON se quede en un bucle infinito al consultar.
    private List<Reserva> reservas;

    //CONTRUCTORES GETTERS Y SETTERS
    public User() {
    }

    public User(String carnet, String nombre, List<Reserva> reservas) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.reservas = reservas;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }
}//Fin de la clase
