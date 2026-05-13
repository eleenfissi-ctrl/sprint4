package com.alaa.parfum.restcontrollers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.alaa.entities.Image;
import com.alaa.entities.Parfum;
import com.alaa.parfum.service.ImageService;
import com.alaa.parfum.service.ParfumService;

@RestController
@RequestMapping("/api/image")
public class ImageRestController {

    @Autowired
    ImageService imageService;

    @Autowired
    ParfumService produitService;

    // ── Upload simple (sans lien produit) ──
    @PostMapping(value = "/upload")
    public Image uploadImage(@RequestParam("image") MultipartFile file) throws IOException {
        return imageService.uplaodImage(file);
    }

    @GetMapping(value = "/get/info/{id}")
    public Image getImageDetails(@PathVariable("id") Long id) throws IOException {
        return imageService.getImageDetails(id);
    }

    @GetMapping(value = "/load/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable("id") Long id) throws IOException {
        return imageService.getImage(id);
    }

    @DeleteMapping(value = "/delete/{id}")
    public void deleteImage(@PathVariable("id") Long id) {
        imageService.deleteImage(id);
    }

    // ── Multi-images par produit ──
    @PostMapping(value = "/uplaodImageProd/{idProd}")
    public Image uploadMultiImages(@RequestParam("image") MultipartFile file,
                                   @PathVariable("idProd") Long idProd) throws IOException {
        return imageService.uplaodImageProd(file, idProd);
    }

    @GetMapping(value = "/getImagesProd/{idProd}")
    public List<Image> getImagesProd(@PathVariable("idProd") Long idProd) throws IOException {
        return imageService.getImagesParProd(idProd);
    }

    // ── Stockage dans le dossier (FileSystem) ──
    @PostMapping(value = "/uploadFS/{id}")
    public void uploadImageFS(@RequestParam("image") MultipartFile file,
                              @PathVariable("id") Long id) throws IOException {
        Parfum p = produitService.getParfum(id);
        p.setImagePath(id + ".jpg");
        Files.write(Paths.get(System.getProperty("user.home") + "/images/" + p.getImagePath()),
                file.getBytes());
        produitService.saveParfum(p);
    }

    @GetMapping(value = "/loadfromFS/{id}",
            produces = org.springframework.http.MediaType.IMAGE_JPEG_VALUE)
    public byte[] getImageFS(@PathVariable("id") Long id) throws IOException {
        Parfum p = produitService.getParfum(id);
        return Files.readAllBytes(Paths.get(System.getProperty("user.home") + "/images/" + p.getImagePath()));
    }
}
