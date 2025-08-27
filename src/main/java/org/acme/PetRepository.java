package org.acme;


import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

@Repository
public interface PetRepository extends CrudRepository<PetEntity, Integer> {

}
