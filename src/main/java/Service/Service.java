package Service;

import Model.Reserva;
import Model.User;
import Repository.ReservaRepository;
import Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    private UsuarioRepository repository;

    //metodo para buscar todo los usiarios
    public List<User> findAll(){
        return repository.findAll();
    }

    //metodo para agregar un usuario
    public User add(){

        return null;
    }


}
