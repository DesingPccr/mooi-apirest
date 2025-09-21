package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@Entity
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
    
    @Column(name = "experience_detail_id", nullable = false)
    private Long experienceDetailId;
    
    @Column(name = "ind_active", nullable = false)
    private boolean active = true;
    
    @CreationTimestamp
    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;
    
    @Column(name = "end_day")
    private Date endDay;
    
    @Lob
    @Column(name = "image_blob")
    private byte[] imageData;
    
}
