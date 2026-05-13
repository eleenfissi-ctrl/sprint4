package com.alaa.dto;

import java.util.List;
import java.util.Date;
import com.alaa.entities.Genre;
import com.alaa.entities.Image;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParfumDTO {
    private Long idParfum;
    private String nomParfum;
    private double prixParfum;
    @com.fasterxml.jackson.annotation.JsonFormat(pattern = "dd/MM/yyyy")
    private Date dateCreation;

    private Genre genre;
    private String nomGenre;
    private Image image;
    private List<Image> images;
    private String imagePath;
}



