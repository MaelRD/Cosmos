package com.cosmos.resource;

import com.cosmos.domain.User;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"Administrador"})
public class UserResource {

    @GET
    public List<User> list() {
        return User.listAll();
    }

    @POST
    @Transactional
    public Response create(User user) {
        if (user.passwordHash != null) {
            user.passwordHash = BcryptUtil.bcryptHash(user.passwordHash); // Ensure plain text sent gets hashed config
        }
        user.persist();
        return Response.status(Response.Status.CREATED).entity(user).build();
    }

    @GET
    @Path("/{id}")
    public User get(@PathParam("id") Long id) {
        User user = User.findById(id);
        if (user == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return user;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = User.deleteById(id);
        if (!deleted) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return Response.noContent().build();
    }
}
