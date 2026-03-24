package com.cosmos.service;

import com.cosmos.domain.User;
import com.cosmos.dto.AuthRequest;
import com.cosmos.dto.AuthResponse;
import com.cosmos.dto.RegisterRequest;
import com.cosmos.domain.Role;
import io.quarkus.elytron.security.common.BcryptUtil;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.time.Duration;
import java.util.Optional;

@ApplicationScoped
public class AuthService {

    public AuthResponse login(AuthRequest request) {
        Optional<User> userOpt = User.find("username", request.username).firstResultOptional();
        
        if (userOpt.isEmpty()) {
            throw new WebApplicationException("Invalid credentials", Response.Status.UNAUTHORIZED);
        }

        User user = userOpt.get();
        if (!BcryptUtil.matches(request.password, user.passwordHash)) {
            throw new WebApplicationException("Invalid credentials", Response.Status.UNAUTHORIZED);
        }

        String token = Jwt.issuer("https://cosmos.dev/issuer")
                          .upn(user.username)
                          .groups(user.role.name)
                          .claim("userId", user.id)
                          .expiresIn(Duration.ofHours(8))
                          .sign();

        return new AuthResponse(token, user.username, user.role.name, user.id);
    }

    @jakarta.transaction.Transactional
    public AuthResponse register(RegisterRequest request) {
        if (User.find("username", request.username).firstResultOptional().isPresent()) {
            throw new WebApplicationException("Username already exists", Response.Status.BAD_REQUEST);
        }
        if (User.find("email", request.email).firstResultOptional().isPresent()) {
            throw new WebApplicationException("Email already exists", Response.Status.BAD_REQUEST);
        }

        Role userRole = Role.find("name", "Colaborador").firstResult();
        if (userRole == null) {
            throw new WebApplicationException("Default role not found", Response.Status.INTERNAL_SERVER_ERROR);
        }

        User newUser = new User();
        newUser.username = request.username;
        newUser.email = request.email;
        newUser.passwordHash = BcryptUtil.bcryptHash(request.password);
        newUser.role = userRole;
        newUser.persist();

        AuthRequest loginReq = new AuthRequest();
        loginReq.username = request.username;
        loginReq.password = request.password;
        return login(loginReq);
    }
}
