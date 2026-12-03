package icop.parcialpromocionescobarg.repository;

import icop.parcialpromocionescobarg.entity.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    boolean existsByTituloLibroAndDevueltoFalse(String tituloLibro);
}
