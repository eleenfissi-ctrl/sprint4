package com.alaa.parfum.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.alaa.dto.ParfumDTO;
import com.alaa.parfum.service.ParfumService;

@RestController
@RequestMapping("/api")
public class ParfumRestController {



    @Autowired
    ParfumService parfumService;

    @GetMapping("/hello")
    public String sayHello() {
        return "Le contrôleur Parfum répond bien !";
    }


    @GetMapping("/all")
    public List<ParfumDTO> getAllParfums() {
        return parfumService.getAllParfumsDTO();
    }

    @GetMapping("/getbyid/{id}")
    public ParfumDTO getParfumById(@PathVariable("id") Long id) {
        return parfumService.getParfumDTO(id);
    }

    @PostMapping("/addprod")
    public ParfumDTO createParfum(@RequestBody ParfumDTO parfumDTO) {
        System.out.println("--- Tentative d'ajout du parfum : " + parfumDTO.getNomParfum());
        return parfumService.saveParfumDTO(parfumDTO);
    }


    @PutMapping("/updateprod")
    public ParfumDTO updateParfum(@RequestBody ParfumDTO parfumDTO) {
        return parfumService.updateParfumDTO(parfumDTO);
    }

    @DeleteMapping("/delprod/{id}")
    public void deleteParfum(@PathVariable("id") Long id) {
        parfumService.deleteParfumById(id);
    }

    @GetMapping("/prodscat/{idGenre}")
    public List<ParfumDTO> getParfumsByGenreId(@PathVariable("idGenre") Long idGenre) {
        return parfumService.findByGenreIdGenreDTO(idGenre);
    }

    @GetMapping("/parfumsByName/{nom}")
    public List<ParfumDTO> findByNomParfumContains(@PathVariable("nom") String nom) {
        return parfumService.findByNomParfumContainsDTO(nom);
    }

    @GetMapping("/auth")
    public Authentication getAuth(Authentication auth) {
        return auth;
    }
}
