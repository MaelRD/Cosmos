package com.cosmos.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, length = 255)
    public String title;

    public String description;

    @Column(name = "ticket_type", nullable = false, length = 50)
    public String ticketType;

    @Column(nullable = false, length = 50)
    public String status;

    @Column(length = 50)
    public String priority;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    public Project project;

    @ManyToOne
    @JoinColumn(name = "reporter_id", nullable = false)
    public User reporter;

    @ManyToOne
    @JoinColumn(name = "assignee_id")
    public User assignee;

    @Column(name = "resolution_notes")
    public String resolutionNotes;

    @ManyToOne
    @JoinColumn(name = "closed_by")
    public User closedBy;

    @Column(name = "closed_at")
    public LocalDateTime closedAt;

    @Column(name = "created_at", insertable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    public LocalDateTime updatedAt;
}

