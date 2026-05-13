package com.alaa.parfum.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.alaa.dto.ParfumDTO;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;

public interface ParfumService {
    Page<Parfum> getAllParfumsParPage(int page, int size);
    List<Genre>  getAllGenres();
    
    // REST API DTO methods
    ParfumDTO    saveParfumDTO(ParfumDTO parfum);
    ParfumDTO    getParfumDTO(Long id);
    List<ParfumDTO> getAllParfumsDTO();
    List<ParfumDTO> findByGenreIdGenreDTO(Long idGenre);
    List<ParfumDTO> findByNomParfumContainsDTO(String nom);
    ParfumDTO    updateParfumDTO(ParfumDTO parfum);
    
    // Web Controller Entity methods
    Parfum       saveParfum(Parfum parfum);
    Parfum       getParfum(Long id);
    List<Parfum> getAllParfums();
    List<Parfum> findByGenreIdGenre(Long idGenre);
    List<Parfum> findByNomParfumContains(String nom);
    Parfum       updateParfum(Parfum parfum);
    
    void         deleteParfumById(Long id);
    
    // Conversion methods
    ParfumDTO convertEntityToDto(Parfum parfum);
    Parfum convertDtoToEntity(ParfumDTO parfumDTO);
}