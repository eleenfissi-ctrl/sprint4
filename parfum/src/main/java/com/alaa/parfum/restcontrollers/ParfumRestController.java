package com.alaa.parfum.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.alaa.entities.Parfum;
import com.alaa.parfum.service.ParfumService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ParfumRestController {

    @Autowired
    ParfumService parfumService;

    // ✅ CORRECTION : ajout du "/" devant "all" → /api/all
    @RequestMapping(path = "/all", method = RequestMethod.GET)
    public List<Parfum> getAllParfums() {
        return parfumService.getAllParfums();
    }

    @RequestMapping(value = "/getbyid/{id}", method = RequestMethod.GET)
    public Parfum getParfumById(@PathVariable("id") Long id) {
        return parfumService.getParfum(id);
    }

    @RequestMapping(path = "/addprod", method = RequestMethod.POST)
    public Parfum createParfum(@RequestBody Parfum parfum) {
        return parfumService.saveParfum(parfum);
    }

    @RequestMapping(path = "/updateprod", method = RequestMethod.PUT)
    public Parfum updateParfum(@RequestBody Parfum parfum) {
        return parfumService.updateParfum(parfum);
    }

    @RequestMapping(value = "/delprod/{id}", method = RequestMethod.DELETE)
    public void deleteParfum(@PathVariable("id") Long id) {
        parfumService.deleteParfumById(id);
    }

    @RequestMapping(value = "/prodscat/{idGenre}", method = RequestMethod.GET)
    public List<Parfum> getParfumsByGenreId(@PathVariable("idGenre") Long idGenre) {
        return parfumService.findByGenreIdGenre(idGenre);
    }

    @RequestMapping(value = "/parfumsByName/{nom}", method = RequestMethod.GET)
    public List<Parfum> findByNomParfumContains(@PathVariable("nom") String nom) {
        return parfumService.findByNomParfumContains(nom);
    }
}