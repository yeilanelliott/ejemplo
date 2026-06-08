package Repository;

import Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<User, String> {
    Optional<User> findByCarnetAndName(String carnet, String nombre);

}
