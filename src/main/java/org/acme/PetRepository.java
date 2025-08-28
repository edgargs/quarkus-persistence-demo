package org.acme;

import jakarta.inject.Singleton;
import jakarta.persistence.EntityManager;
import java.util.Arrays;
import java.util.List;

@Singleton
public class PetRepository {

  EntityManager em;

  public PetRepository(EntityManager em) {
    this.em = em;
  }

  public List<PetEntity> findAll() {
    return em.createQuery("SELECT e FROM PetEntity e", PetEntity.class).getResultList();
  }

  public void save(PetEntity entity) {
    em.persist(entity);
  }

  public void removeById(Integer id) {
    var entity = em.getReference(PetEntity.class, id);
    em.remove(entity);
  }

  public List<PetEntity> findByAge(Integer age) {
    // JPQL query
    return em.createQuery(
        """
            SELECT e 
            FROM PetEntity e
            WHERE e.age <= :paramAge
            """, PetEntity.class )
        .setParameter("paramAge",age)
        .getResultList();
  }
}
