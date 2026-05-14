package ni.edu.uam.bibliotecaapi.servicios;

import ni.edu.uam.bibliotecaapi.modelos.Libro;
import ni.edu.uam.bibliotecaapi.repository.LibroRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepo libroRepo;

    public LibroService(LibroRepo libroRepo) {
        this.libroRepo = libroRepo;
    }

    public List<Libro> obtenerTodos() {
        return libroRepo.findAll();
    }

    public Libro guardar(Libro libro) {
        return libroRepo.save(libro);
    }

    public Libro obtenerPorId(Long id) {
        return libroRepo.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        libroRepo.deleteById(id);
    }
}