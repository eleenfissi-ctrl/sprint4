package com.alaa.repos;

import com.alaa.entities.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

// ✅ CORRECTION : @RepositoryRestResource retiré car il entre en conflit
// avec GenreRESTController sur /api/genre.
// Les endpoints Spring Data REST sont maintenant accessibles via /data/genre
// (configuré dans application.properties : spring.data.rest.base-path=/data)
public interface GenreRepository extends JpaRepository<Genre, Long> {

}
