package Desafio.Screen.Sound.Musicas.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "artistas")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoArtista tipo;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL)
    private List<Musica> musicas = new ArrayList<>();

    public Artista() {
    }

    public Artista(String nome, TipoArtista tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoArtista getTipo() {
        return tipo;
    }

    public void setTipo(TipoArtista tipo) {
        this.tipo = tipo;
    }

    public List<Musica> getMusicas() {
        return Collections.unmodifiableList(musicas);
    }

    // Mantém a lista do artista e a referência da música em sintonia.
    public void adicionarMusica(Musica musica) {
        Objects.requireNonNull(musica, "A música não pode ser nula.");
        if (musica.getArtista() != null && musica.getArtista() != this) {
            throw new IllegalArgumentException("A música já está vinculada a outro artista.");
        }
        if (!musicas.contains(musica)) {
            musicas.add(musica);
        }
        musica.vincularArtista(this);
    }

    @Override
    public String toString() {
        return "Artista{nome='" + nome + "', tipo=" + tipo + "}";
    }
}
