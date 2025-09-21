package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Blob;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "experience_config_image", schema = "experience")
public class ExperienceConfigImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experience_image")
    private Long id;

    @Column(name = "id_maestro", nullable = false)
    private Long maestroId;

    @Column(name = "id_maestro_detalle", nullable = false)
    private Long maestroDetailId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_experience_detail", nullable = false)
    private ExperienceDetail experienceDetail;

    @Column(name = "ind_active", nullable = false)
    private boolean active = true;

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @Column(name = "end_day")
    private Date endDay;

    public ExperienceConfigImage(Long maestroId, Long maestroDetailId, Date creationDate,
                                 ExperienceDetail experienceDetail) {
        this.maestroId = maestroId;
        this.maestroDetailId = maestroDetailId;
        this.creationDate = creationDate;
        this.experienceDetail = experienceDetail;
    }
}
