package com.cosmos.config;

import com.cosmos.domain.Client;
import com.cosmos.domain.Project;
import com.cosmos.domain.Role;
import com.cosmos.domain.User;
import io.quarkus.elytron.security.common.BcryptUtil;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class Startup {

    @Transactional
    public void loadUsers(@Observes StartupEvent evt) {
        // Create initial roles if they don't exist
        Role adminRole = Role.find("name", "Administrador").firstResult();
        if (adminRole == null) {
            adminRole = new Role();
            adminRole.name = "Administrador";
            adminRole.description = "System Admin";
            adminRole.persist();
        }

        Role collabRole = Role.find("name", "Colaborador").firstResult();
        if (collabRole == null) {
            collabRole = new Role();
            collabRole.name = "Colaborador";
            collabRole.description = "System Collaborator";
            collabRole.persist();
        }

        // Create an initial admin user if no users exist
        if (User.count() == 0) {
            User admin = new User();
            admin.username = "admin";
            admin.email = "admin@cosmos.local";
            admin.passwordHash = BcryptUtil.bcryptHash("admin");
            admin.role = adminRole;
            admin.persist();
        }

        // Create initial client if missing
        if (Client.count() == 0) {
            Client defaultClient = new Client();
            defaultClient.name = "Cosmos Internal";
            defaultClient.contactEmail = "hello@cosmos.local";
            defaultClient.persist();

            // Create initial project linked to the client
            Project defaultProject = new Project();
            defaultProject.name = "Proyecto Principal";
            defaultProject.description = "Proyecto por defecto para iniciar a crear tickets";
            defaultProject.client = defaultClient;
            defaultProject.status = "ACTIVO";
            defaultProject.persist();
        }
    }
}
