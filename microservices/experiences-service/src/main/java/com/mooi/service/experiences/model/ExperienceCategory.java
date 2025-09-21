package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "experience_category", schema = "experience")
public class ExperienceCategory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experience_category")
    private Long id;
    
    @Column(name = "desc_category", nullable = false, length = 200)
    private String description;
    
    @Column(name = "ind_active", nullable = false)
    private boolean active = true;
    
    @CreationTimestamp
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDate creationDate;
    
    @UpdateTimestamp
    @Column(name = "modification_date")
    private LocalDate modificationDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;

    public ExperienceCategory(Long id) {
        this.id = id;
    }
}
