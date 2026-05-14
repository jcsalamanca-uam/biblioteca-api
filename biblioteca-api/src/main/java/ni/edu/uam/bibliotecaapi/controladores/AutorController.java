package ni.edu.uam.bibliotecaapi.controladores;

import ni.edu.uam.bibliotecaapi.modelos.Autor;
import ni.edu.uam.bibliotecaapi.servicios.AutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public List<Autor> listar() {
        return autorService.obtenerTodos();
    }

    @PostMapping
    public Autor guardar(@RequestBody Autor autor) {
        return autorService.guardar(autor);
    }

    @GetMapping("/{id}")
    public Autor obtener(@PathVariable Long id) {
        return autorService.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Autor actualizar(@PathVariable Long id,
                            @RequestBody Autor autor) {

        autor.setId(id);
        return autorService.guardar(autor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        autorService.eliminar(id);
    }
}