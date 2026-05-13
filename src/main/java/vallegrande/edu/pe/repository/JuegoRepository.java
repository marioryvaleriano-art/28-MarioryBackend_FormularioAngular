package vallegrande.edu.pe.repository;

import vallegrande.edu.pe.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JuegoRepository extends JpaRepository<Juego, Integer> {
}