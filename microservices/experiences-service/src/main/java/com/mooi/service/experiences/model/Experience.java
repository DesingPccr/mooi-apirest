package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "experience", schema = "experience")
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experience")
    private Long id;

    @UuidGenerator
    @Column(name = "guid", nullable = false, unique = true, updatable = false)
    private UUID guid;

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @UpdateTimestamp
    @Column(name = "modification_date")
    private Date modificationDate;

    @Column(name = "end_day")
    private Date endDate;

    @Column(name = "id_business", nullable = false)
    private Long id_business;

    @Column(name = "id_status", nullable = false)
    private Integer statusId;

    @Column(name = "programation_experience")
    private Boolean programationExperience;

    @Column(name = "ind_repeat_monthly", nullable = false)
    private boolean repeatMonthly = false;

    @Column(name = "ind_accept_terms")
    private Boolean acceptTerms;

    @OneToMany(mappedBy = "experience", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExperienceDetail> details;

    @OneToMany(mappedBy = "experience", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExperienceBranch> branches;

    public Experience(UUID guid, Date creationDate, Long id_business, Integer statusId, Boolean programationExperience, boolean repeatMonthly, Boolean acceptTerms,
                      List<ExperienceDetail> details) {
        this.guid = guid;
        this.creationDate = creationDate;
        this.id_business = id_business;
        this.statusId = statusId;
        this.programationExperience = programationExperience;
        this.repeatMonthly = repeatMonthly;
        this.acceptTerms = acceptTerms;
        this.details = details;
    }
}
