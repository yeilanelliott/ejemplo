package Model.DTO;

import jakarta.validation.constraints.NotBlank;

public class LoginDTO {
    @NotBlank(message = "Debe ingresar su carnet")
    private String carnet;
    @NotBlank(message = "Debe ingresar su contraseña")
    private String password;

    //CONTRUCTOR GETTERS Y SETTERS
    public LoginDTO() {
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}//Fin de la clase
