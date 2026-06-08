package Repository;

import Model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface ReservaRepository extends JpaRepository<Reserva, Integer> {

}
