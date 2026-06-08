package Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
@Entity
@Table(name = "reservas")
public class Reserva {
    //Variables
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String estado;
    private LocalDateTime fechaStart;
    private LocalDateTime fechaEnd;
    private String objetos;
    private Integer maxPersonas;

    @ManyToMany
    @JoinColumn(name = "usuario_carnet", referencedColumnName = "carnet")
    private User user;

    @ManyToOne
    @JoinColumn(name = "recurso_id", referencedColumnName = "idRecursos")
    private Resources resources;

    //CONSTRUCTORES Y GETTERS Y SETTERS
    public Reserva() {
    }

    public Reserva(String estado, Integer id, LocalDateTime fechaStart, LocalDateTime fechaEnd, String objetos, Integer maxPersonas, User user, Resources resources) {
        this.estado = estado;
        this.id = id;
        this.fechaStart = fechaStart;
        this.fechaEnd = fechaEnd;
        this.objetos = objetos;
        this.maxPersonas = maxPersonas;
        this.user = user;
        this.resources = resources;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaStart() {
        return fechaStart;
    }

    public void setFechaStart(LocalDateTime fechaStart) {
        this.fechaStart = fechaStart;
    }

    public LocalDateTime getFechaEnd() {
        return fechaEnd;
    }

    public void setFechaEnd(LocalDateTime fechaEnd) {
        this.fechaEnd = fechaEnd;
    }

    public String getObjetos() {
        return objetos;
    }

    public void setObjetos(String objetos) {
        this.objetos = objetos;
    }

    public Integer getMaxPersonas() {
        return maxPersonas;
    }

    public void setMaxPersonas(Integer maxPersonas) {
        this.maxPersonas = maxPersonas;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Resources getResources() {
        return resources;
    }

    public void setResources(Resources resources) {
        this.resources = resources;
    }
}//Fin de la clase
