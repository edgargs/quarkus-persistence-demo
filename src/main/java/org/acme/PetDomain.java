package org.acme;

public record PetDomain (
  Integer id,
  String category,
  String name,
  Integer age
) {
}
