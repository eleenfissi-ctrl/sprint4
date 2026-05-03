package com.alaa.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alaa.entities.Image;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
