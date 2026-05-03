package com.alaa.parfum.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;
import com.alaa.parfum.service.ParfumService;
import jakarta.validation.Valid;

@Controller
public class ParfumController {

    @Autowired
    ParfumService parfumService;

    @RequestMapping("/ListeParfums")
    public String listeParfums(ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {
        Page<Parfum> prods = parfumService.getAllParfumsParPage(page, size);
        modelMap.addAttribute("parfums", prods);
        modelMap.addAttribute("pages", new int[prods.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listeParfum";
    }
    @RequestMapping("/showCreate")
    public String showCreate(ModelMap modelMap) {
        List<Genre> genres = parfumService.getAllGenres();
        modelMap.addAttribute("parfum", new Parfum());
        modelMap.addAttribute("mode", "new");
        modelMap.addAttribute("genres", genres);
        return "formParfum";
    }

    @RequestMapping("/saveParfum")
    public String saveParfum(@Valid Parfum parfum, BindingResult bindingResult,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            ModelMap modelMap) {

        if (bindingResult.hasErrors()) {
            modelMap.addAttribute("genres", parfumService.getAllGenres());
            modelMap.addAttribute("mode", parfum.getIdParfum() == null ? "new" : "edit");
            return "formParfum";
        }

        boolean isNew = (parfum.getIdParfum() == null);
        parfumService.saveParfum(parfum);

        int currentPage;
        if (isNew) {
            Page<Parfum> prods = parfumService.getAllParfumsParPage(page, size);
            currentPage = prods.getTotalPages() - 1;
        } else {
            currentPage = page;
        }
        return "redirect:/ListeParfums?page=" + currentPage + "&size=" + size;
    }

    @RequestMapping("/modifierParfum")
    public String editerParfum(@RequestParam("id") Long id, ModelMap modelMap) {
        Parfum p = parfumService.getParfum(id);
        List<Genre> genres = parfumService.getAllGenres();
        modelMap.addAttribute("parfum", p);
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("genres", genres);
        return "formParfum";
    }

    @RequestMapping("/supprimerParfum")
    public String supprimerParfum(@RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {
        parfumService.deleteParfumById(id); 
        return "redirect:/ListeParfums?page=" + page + "&size=" + size;
    }
    @GetMapping(value = "/")
    public String welcome() {
     return "index";
    }
}