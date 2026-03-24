package com.cosmos.resource;

import com.cosmos.dto.AuthRequest;
import com.cosmos.dto.RegisterRequest;
import com.cosmos.service.AuthService;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;

    @POST
    @Path("/login")
    @PermitAll
    @APIResponse(responseCode = "200", description = "")
    public Response login(AuthRequest request) {
        return Response.ok(authService.login(request)).build();
    }

    @POST
    @Path("/register")
    @PermitAll
    public Response register(RegisterRequest request) {
        return Response.status(Response.Status.CREATED)
                       .entity(authService.register(request))
                       .build();
    }
}
