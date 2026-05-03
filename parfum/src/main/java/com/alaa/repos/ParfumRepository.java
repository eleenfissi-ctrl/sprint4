package com.alaa.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;
import java.util.List;

// ✅ CORRECTION : @RepositoryRestResource retiré car il entre en conflit
// avec ParfumRestController sur /api/*.
// Le ParfumRestController gère tous les endpoints /api/*
public interface ParfumRepository extends JpaRepository<Parfum, Long> {

    List<Parfum> findByNomParfum(String nom);

    List<Parfum> findByNomParfumContains(String nom);

    @Query("SELECT p FROM Parfum p WHERE p.nomParfum = :nom AND p.prixParfum = :prix")
    List<Parfum> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);

    @Query("SELECT p FROM Parfum p WHERE p.genre = ?1")
    List<Parfum> findByGenre(Genre genre);

    List<Parfum> findByGenreIdGenre(Long id);

    List<Parfum> findByGenre_IdGenre(Long idGenre);

    List<Parfum> findByOrderByNomParfumAsc();

    @Query("SELECT p FROM Parfum p ORDER BY p.nomParfum ASC, p.prixParfum ASC")
    List<Parfum> trierParfumsNomsPrix();
}