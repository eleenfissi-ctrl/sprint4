package com.alaa.entities;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Genre {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       private long idGenre;
       private String nomGenre;
       private String descriptionGenre;
       @JsonIgnore
       @OneToMany(mappedBy = "genre")
       private List<Parfum> parfums;
       public Genre(String nomGenre, String descriptionGenre, List<Parfum> parfums) {
        this.nomGenre = nomGenre;
        this.descriptionGenre = descriptionGenre;
        this.parfums = parfums;
       }
       public long getIdGenre() {
          return idGenre;
       }
        public void setIdGenre(long idGenre) {
             this.idGenre = idGenre;
        }
        public String getNomGenre() {
            return nomGenre;
        }
        public void setNomGenre(String nomGenre) {
            this.nomGenre = nomGenre;
        }
        public String getDescriptionGenre() {
            return descriptionGenre;
        }
        public void setDescriptionGenre(String descriptionGenre) {
            this.descriptionGenre = descriptionGenre;
        }
        public String toString() {
            return "Genre [idGenre=" + idGenre + ", nomGenre=" + nomGenre + ", descriptionGenre=" + descriptionGenre
                    + "]";
        }

}