package org.acme;


import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Find;
import jakarta.data.repository.Repository;
import java.util.List;

@Repository
public interface PetRepository extends CrudRepository<PetEntity, Integer> {

  // Query Methods
  @Find
  List<PetEntity> findByAge(Integer age);
}
