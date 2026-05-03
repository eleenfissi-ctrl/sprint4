package com.alaa.parfum.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;

public interface ParfumService {
    Page<Parfum> getAllParfumsParPage(int page, int size);
    List<Genre>  getAllGenres();
    Parfum       saveParfum(Parfum parfum);
    Parfum       getParfum(Long id);
    void         deleteParfumById(Long id);
    List<Parfum> getAllParfums();
    List<Parfum> findByGenreIdGenre(Long idGenre);
    List<Parfum> findByNomParfumContains(String nom);
    Parfum updateParfum(Parfum parfum);
}