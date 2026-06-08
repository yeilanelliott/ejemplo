package Model;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("OBJETO")//valor que se guardara en la columna "tipo_recurso"
public class Object extends Resources{
    private String categoria;
    private String marca;

    //CONSTRUCTORES, GETTERS Y SETTERS

    public Object(String categoria, String marca) {
        this.categoria = categoria;
        this.marca = marca;
    }

    public Object(String idResources, String nombre, String categoria, String marca) {
        super(idResources, nombre);
        this.categoria = categoria;
        this.marca = marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}//FIN DE LA CLASE