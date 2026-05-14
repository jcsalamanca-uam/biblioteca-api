package ni.edu.uam.bibliotecaapi.servicios;

import ni.edu.uam.bibliotecaapi.modelos.Autor;
import ni.edu.uam.bibliotecaapi.repository.AutorRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepo autorRepo;

    public AutorService(AutorRepo autorRepo) {
        this.autorRepo = autorRepo;
    }

    public List<Autor> obtenerTodos() {
        return autorRepo.findAll();
    }

    public Autor guardar(Autor autor) {
        return autorRepo.save(autor);
    }

    public Autor obtenerPorId(Long id) {
        return autorRepo.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        autorRepo.deleteById(id);
    }
}