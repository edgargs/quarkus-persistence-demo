package org.acme;

public record PetDto(
    String category,
    String name,
    Integer age
) {
}
