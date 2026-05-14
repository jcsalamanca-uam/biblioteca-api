package ni.edu.uam.bibliotecaapi.repository;

import ni.edu.uam.bibliotecaapi.modelos.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepo extends JpaRepository<Autor, Long> {
}