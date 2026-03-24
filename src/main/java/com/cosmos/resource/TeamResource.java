package com.cosmos.resource;

import com.cosmos.domain.Team;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/teams")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"Administrador"})
public class TeamResource {

    @GET
    public List<Team> list() {
        return Team.listAll();
    }

    @POST
    @Transactional
    public Response create(Team team) {
        team.persist();
        return Response.status(Response.Status.CREATED).entity(team).build();
    }

    @GET
    @Path("/{id}")
    public Team get(@PathParam("id") Long id) {
        Team team = Team.findById(id);
        if (team == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return team;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Team update(@PathParam("id") Long id, Team updated) {
        Team entity = Team.findById(id);
        if (entity == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        entity.name = updated.name;
        entity.description = updated.description;
        entity.members = updated.members;
        return entity;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = Team.deleteById(id);
        if (!deleted) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return Response.noContent().build();
    }
}
