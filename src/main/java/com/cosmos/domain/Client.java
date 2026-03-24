package com.cosmos.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "clients")
public class Client extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, length = 150)
    public String name;

    @Column(name = "contact_email", length = 150)
    public String contactEmail;

    @Column(length = 100)
    public String industry;

    @Column(name = "created_at", insertable = false, updatable = false)
    public LocalDateTime createdAt;
}
