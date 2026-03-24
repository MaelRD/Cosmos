package com.cosmos.resource;

import com.cosmos.domain.Client;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/clients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"Administrador", "Colaborador"})
public class ClientResource {

    @GET
    public List<Client> list() {
        return Client.listAll();
    }

    @POST
    @Transactional
    public Response create(Client client) {
        client.persist();
        return Response.status(Response.Status.CREATED).entity(client).build();
    }

    @GET
    @Path("/{id}")
    public Client get(@PathParam("id") Long id) {
        Client client = Client.findById(id);
        if (client == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return client;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @RolesAllowed({"Administrador"})
    public Client update(@PathParam("id") Long id, Client updated) {
        Client entity = Client.findById(id);
        if (entity == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        entity.name = updated.name;
        entity.contactEmail = updated.contactEmail;
        entity.industry = updated.industry;
        return entity;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed({"Administrador"})
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = Client.deleteById(id);
        if (!deleted) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return Response.noContent().build();
    }
}
