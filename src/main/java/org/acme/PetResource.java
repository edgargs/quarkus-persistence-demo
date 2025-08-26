package org.acme;

import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Set;

@Path("/pets")
public class PetResource {

    private Set<PetDomain> pets = Collections.newSetFromMap(Collections.synchronizedMap(new LinkedHashMap<>()));

    @GET
    public Set<PetDomain> list() {
      return pets;
    }

    @POST
    public Set<PetDomain> add(PetDomain pet) {
      pets.add(pet);
      return pets;
    }

    @DELETE
    @Path("/{id}")
    public Set<PetDomain> delete(Integer id) {
        var pet = pets.stream().filter(
            p -> p.id().equals(id)
        ).findFirst().get();

        pets.remove(pet);

        return pets;
    }
}
