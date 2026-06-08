package Model.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDTO {
    @NotBlank(message = "El carnet no puede quedar en blanco")
    private String carnet;
    @NotBlank(message = "El nombre no puede venir en blanco")
    private String nombre;
    @NotBlank(message = "La contraseña no puede quedar en blanco")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[!@#$%^&*(),.?\":{}|<>]).*$",
            message = "La contraseña debe contener al menos una letra mayúscula y al menos un símbolo especial (!@#$%^&*, etc.)"
    )
    private String password;

    //CONSTRUCTOR, GETTERS Y SETTERS
    public UserDTO() {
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}//Fin de la clase
