package com.daw.gamecol.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "videojuegos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Videojuego {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120,unique = true)
    private String titulo;

    @Column(nullable = false,length = 60)
    private String plataforma;

    @Column(nullable = false)
    private Double precio;

    @Column(name = "fecha_lanzamiento",nullable = false)
    private LocalDate fechaLanzamiento;

    @Column(nullable = false)
    private Boolean disponible;

    @Column(nullable = false)
    private Boolean aceptaTerminos;

    @Column(length = 120)
    private String emailDesarrollador;

    @CollectionTable(
            name = "videojuego_etiquetas",
            joinColumns = @JoinColumn(name = "videojuego_id")
    )
    @Column(name = "etiqueta",length = 40)
    private List <String> etiquetas;


}
