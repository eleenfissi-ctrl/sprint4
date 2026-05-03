package com.alaa.parfum.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;
import com.alaa.repos.GenreRepository;
import com.alaa.repos.ParfumRepository;
import com.alaa.repos.ImageRepository;

@Transactional
@Service
public class ParfumServiceImpl implements ParfumService {

    @Autowired
    private ParfumRepository parfumRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private ImageRepository imageRepository;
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
        Parfum p = getParfum(id);
        try {
            if (p.getImagePath() != null) {
                java.nio.file.Files.delete(java.nio.file.Paths.get(System.getProperty("user.home") + "/images/" + p.getImagePath()));
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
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
        existingParfum.setImages(parfum.getImages());
        existingParfum.setImagePath(parfum.getImagePath());
        return parfumRepository.save(existingParfum);
    }
}