package org.acme;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PetRepository implements PanacheRepositoryBase<PetEntity, Integer> {

}
