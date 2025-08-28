package org.acme;

import jakarta.inject.Singleton;
import java.util.List;

@Singleton
public class PetService {

  PetRepository petRepository;

  public PetService(PetRepository petRepository) {
    this.petRepository = petRepository;
  }

  public List<PetDomain> findAll() {
    var pets = petRepository.findAll().toList()
        .stream().map(
        e -> new PetDomain(
            e.getId(),
            e.getCategory(),
            e.getName(),
            e.getAge()
        )
    ).toList();
    return pets;
  }

  public PetDomain create(PetDto dto) {
    var entity = new PetEntity();
    entity.setCategory(dto.category());
    entity.setName(dto.name());
    entity.setAge(dto.age());

    petRepository.save(entity);

    var pet = new PetDomain(
        entity.getId(),
        entity.getCategory(),
        entity.getName(),
        entity.getAge()
    );
    return pet;
  }

  public void remove(Integer id) {
    petRepository.deleteById(id);
  }

  public List<PetDomain> findByAge(Integer age) {
    return petRepository.findByAge(age)
        .stream().map(
            e -> new PetDomain(
                e.getId(),
                e.getCategory(),
                e.getName(),
                e.getAge()
            )
        ).toList();
  }
}
