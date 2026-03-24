package com.cosmos.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 100)
    public String username;

    @Column(nullable = false, unique = true, length = 150)
    public String email;

    @Column(name = "password_hash", nullable = false)
    public String passwordHash;

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    public Role role;

    @Column(name = "created_at", insertable = false, updatable = false)
    public LocalDateTime createdAt;
}
