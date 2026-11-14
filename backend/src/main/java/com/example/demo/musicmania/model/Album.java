package com.example.demo.musicmania.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ALBUM")
@Data
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_album")
    private Long idAlbum;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(name = "portada_url", length = 500)
    private String portadaUrl;

    @Column(nullable = false)
    private Double precio;
}