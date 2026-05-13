package com.alaa.parfum.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.alaa.dto.ParfumDTO;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;

import com.alaa.repos.GenreRepository;
import com.alaa.repos.ParfumRepository;
import java.util.stream.Collectors;

@Transactional
@Service
public class ParfumServiceImpl implements ParfumService {

    @Autowired
    private ParfumRepository parfumRepository;

    @Autowired
    private GenreRepository genreRepository;


    
    @Autowired
    private ModelMapper modelMapper;
    
    @Override
    public ParfumDTO convertEntityToDto(Parfum parfum) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        ParfumDTO parfumDTO = modelMapper.map(parfum, ParfumDTO.class);
        if (parfum.getGenre() != null) {
            parfumDTO.setNomGenre(parfum.getGenre().getNomGenre());
        }
        return parfumDTO;
    }

    @Override
    public Parfum convertDtoToEntity(ParfumDTO parfumDTO) {
        Parfum parfum = modelMapper.map(parfumDTO, Parfum.class);
        return parfum;
    }

    // =============== DTO Methods (for REST API) ===============
    
    @Override 
    public List<ParfumDTO> getAllParfumsDTO() {
        return parfumRepository.findAll()
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ParfumDTO saveParfumDTO(ParfumDTO parfumDTO) {
        Parfum parfum = convertDtoToEntity(parfumDTO);
        return convertEntityToDto(parfumRepository.save(parfum));
    }






    @Override
    public ParfumDTO getParfumDTO(Long id) {
        return convertEntityToDto(parfumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parfum introuvable : " + id)));
    }

    @Override
    public List<ParfumDTO> findByGenreIdGenreDTO(Long idGenre) {
        return parfumRepository.findByGenre_IdGenre(idGenre)
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ParfumDTO> findByNomParfumContainsDTO(String nom) {
        return parfumRepository.findByNomParfumContains(nom)
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ParfumDTO updateParfumDTO(ParfumDTO parfumDTO) {
        Parfum existingParfum = parfumRepository.findById(parfumDTO.getIdParfum())
                .orElseThrow(() -> new RuntimeException("Parfum introuvable : " + parfumDTO.getIdParfum()));
        
        existingParfum.setNomParfum(parfumDTO.getNomParfum());
        existingParfum.setPrixParfum(parfumDTO.getPrixParfum());
        existingParfum.setDateCreation(parfumDTO.getDateCreation());
        existingParfum.setGenre(parfumDTO.getGenre());
        existingParfum.setImage(parfumDTO.getImage());
        existingParfum.setImagePath(parfumDTO.getImagePath());

        // Si l'image principale est nulle, on prend la première de la galerie
        if (existingParfum.getImage() == null && 
            existingParfum.getImages() != null && !existingParfum.getImages().isEmpty()) {
            existingParfum.setImage(existingParfum.getImages().get(0));
        }

        return convertEntityToDto(parfumRepository.save(existingParfum));
    }



    // =============== Entity Methods (for Web Controllers) ===============
    
    @Override 
    public List<Parfum> getAllParfums() {
        return parfumRepository.findAll();
    }

    @Override
    public Page<Parfum> getAllParfumsParPage(int page, int size) {
        return parfumRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    @Override
    public Parfum saveParfum(Parfum parfum) {
        return parfumRepository.save(parfum);
    }

    @Override
    public Parfum getParfum(Long id) {
        return parfumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parfum introuvable : " + id));
    }

    @Override
    public void deleteParfumById(Long id) {
        parfumRepository.deleteById(id);
    }

    @Override
    public List<Parfum> findByGenreIdGenre(Long idGenre) {
        return parfumRepository.findByGenre_IdGenre(idGenre);
    }

    @Override
    public List<Parfum> findByNomParfumContains(String nom) {
        return parfumRepository.findByNomParfumContains(nom);
    }

    @Override
    public Parfum updateParfum(Parfum parfum) {     
        Parfum existingParfum = parfumRepository.findById(parfum.getIdParfum())
                .orElseThrow(() -> new RuntimeException("Parfum introuvable : " + parfum.getIdParfum()));
        existingParfum.setNomParfum(parfum.getNomParfum());
        existingParfum.setPrixParfum(parfum.getPrixParfum());
        existingParfum.setDateCreation(parfum.getDateCreation());
        existingParfum.setGenre(parfum.getGenre());

        return parfumRepository.save(existingParfum);
    }
}