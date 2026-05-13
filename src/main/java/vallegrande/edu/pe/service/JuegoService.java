package vallegrande.edu.pe.service;

import vallegrande.edu.pe.model.Juego;
import vallegrande.edu.pe.repository.JuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JuegoService {

    @Autowired
    private JuegoRepository repo;

    public List<Juego> listar() {
        return repo.findAll();
    }

    public Juego guardar(Juego j) {
        return repo.save(j);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}