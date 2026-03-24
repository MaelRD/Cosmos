package com.cosmos.resource;

import com.cosmos.domain.Ticket;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/tickets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"Administrador", "Colaborador"})
public class TicketResource {

    @GET
    public List<Ticket> list(@QueryParam("projectId") Long projectId, @QueryParam("status") String status) {
        if (projectId != null && status != null) {
            return Ticket.list("project.id = ?1 and status = ?2", projectId, status);
        } else if (projectId != null) {
            return Ticket.list("project.id", projectId);
        } else if (status != null) {
            return Ticket.list("status", status);
        }
        return Ticket.listAll();
    }

    @POST
    @Transactional
    public Response create(Ticket ticket) {
        ticket.persist();
        return Response.status(Response.Status.CREATED).entity(ticket).build();
    }

    @GET
    @Path("/{id}")
    public Ticket get(@PathParam("id") Long id) {
        Ticket ticket = Ticket.findById(id);
        if (ticket == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return ticket;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Ticket update(@PathParam("id") Long id, Ticket updated) {
        Ticket entity = Ticket.findById(id);
        if (entity == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        entity.title = updated.title;
        entity.description = updated.description;
        entity.ticketType = updated.ticketType;
        entity.status = updated.status;
        entity.priority = updated.priority;
        entity.assignee = updated.assignee;
        return entity;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = Ticket.deleteById(id);
        if (!deleted) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return Response.noContent().build();
    }
}
