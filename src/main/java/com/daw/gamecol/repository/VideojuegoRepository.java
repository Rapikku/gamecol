package com.daw.gamecol.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.daw.gamecol.model.Videojuego;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego,Long> {
    List<Videojuego> findByPlataformaIgnoreCase(String plataforma);
    List<Videojuego> findByTituloContainingIgnoreCase(String fragmento);
    List<Videojuego> findByPrecioGreaterThanEqual(Double precio);
}
