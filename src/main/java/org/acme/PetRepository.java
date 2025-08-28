package org.acme;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class PetRepository implements PanacheRepositoryBase<PetEntity, Integer> {

  public List<PetEntity> findByAge(Integer age) {
    // PanacheQL (a subset of JPQL)
    return list("age <= ?1", age);
  }
}
