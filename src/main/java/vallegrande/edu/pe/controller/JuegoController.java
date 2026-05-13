package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Juego;
import vallegrande.edu.pe.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/juegos")
@CrossOrigin(origins = "http://localhost:4200")
public class JuegoController {

    @Autowired
    private JuegoService service;

    @GetMapping
    public List<Juego> listar() {
        return service.listar();
    }

    @PostMapping
    public Juego guardar(@RequestBody Juego juego) {

        System.out.println("🔥 RECIBIDO: " + juego.getTitulo());

        return service.guardar(juego);
    }
}