package Model;

import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;


public class Resources {
    @Id
    @NotBlank(message = "El identificador del recurso no puede estar vacio")
    private String idResources;
    @NotBlank(message = "El nombre del recurso no puede estar vacio")
    private String nombre;

    //CONTRUCTORES GETTERS Y SETTERS

    public Resources() {
    }

    public Resources(String idResources, String nombre) {
        this.idResources = idResources;
        this.nombre = nombre;
    }

    public String getIdResources() {
        return idResources;
    }

    public void setIdResources(String idResources) {
        this.idResources = idResources;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}//Fin de la clase
