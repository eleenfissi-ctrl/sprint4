package com.alaa.entities;

import org.springframework.data.rest.core.config.Projection;

/**
 * Projection Spring Data REST pour Parfum.
 *
 * Utilisable via : GET /parfum/rest?projection=nomProd
 * Retourne uniquement le nom du parfum.
 */
@Projection(name = "nomProd", types = { Parfum.class })
public interface ParfumProjection {
    String getNomParfum();
}
