package org.acme;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import java.util.List;

@Path("/pets")
public class PetResource {

    PetService petService;

    public PetResource(PetService petService) {
      this.petService = petService;
    }

    @GET
    public List<PetDomain> list() {
      return petService.findAll();
    }

    @POST
    @Transactional
    public PetDomain add(PetDto dto) {
      var pet = petService.create(dto);
      return pet;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public List<PetDomain> delete(Integer id) {
        petService.remove(id);

        var pets = petService.findAll();

        return pets;
    }
}
