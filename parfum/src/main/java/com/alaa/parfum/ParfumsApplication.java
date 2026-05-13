package com.alaa.parfum;

import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;
import com.alaa.repos.GenreRepository;
import com.alaa.repos.ParfumRepository;
import java.util.Date;
import java.util.List;



@SpringBootApplication
@EntityScan(basePackages = "com.alaa.entities")          
@EnableJpaRepositories(basePackages = "com.alaa.repos")   
public class ParfumsApplication implements CommandLineRunner {

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    @Autowired
    private ParfumRepository parfumRepository;

    @Autowired
    private GenreRepository genreRepository;


    public static void main(String[] args) {
        SpringApplication.run(ParfumsApplication.class, args);
    }
    
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

       @Override
    public void run(String... args) throws Exception {
        repositoryRestConfiguration.exposeIdsFor(Parfum.class, Genre.class);
        // L'ajout automatique est désormais supprimé pour éviter les doublons.
    }



}