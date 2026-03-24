package com.cosmos.resource;

import com.cosmos.domain.Project;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"Administrador", "Colaborador"})
public class ProjectResource {

    @GET
    public List<Project> list() {
        return Project.listAll();
    }

    @POST
    @Transactional
    public Response create(Project project) {
        project.persist();
        return Response.status(Response.Status.CREATED).entity(project).build();
    }

    @GET
    @Path("/{id}")
    public Project get(@PathParam("id") Long id) {
        Project project = Project.findById(id);
        if (project == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return project;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @RolesAllowed({"Administrador"})
    public Project update(@PathParam("id") Long id, Project updated) {
        Project entity = Project.findById(id);
        if (entity == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        entity.name = updated.name;
        entity.description = updated.description;
        entity.deadline = updated.deadline;
        entity.deliveryDate = updated.deliveryDate;
        entity.status = updated.status;
        return entity;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed({"Administrador"})
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = Project.deleteById(id);
        if (!deleted) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return Response.noContent().build();
    }
}
