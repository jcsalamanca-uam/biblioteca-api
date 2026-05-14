package ni.edu.uam.bibliotecaapi.repository;

import ni.edu.uam.bibliotecaapi.modelos.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepo extends JpaRepository<Libro, Long> {
}