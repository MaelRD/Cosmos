package com.cosmos.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, length = 200)
    public String name;

    public String description;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    public Client client;

    public LocalDate deadline;

    @Column(name = "delivery_date")
    public LocalDate deliveryDate;

    @Column(length = 50)
    public String status;

    @Column(name = "created_at", insertable = false, updatable = false)
    public LocalDateTime createdAt;
}
