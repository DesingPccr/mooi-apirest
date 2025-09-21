package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.Objects;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "experience_config_day", schema = "experience")
public class ExperienceConfigDay {

    @Id
    @Column(name = "id_type_config_day", nullable = false)
    private Long typeConfigDayId;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_experience_detail", referencedColumnName = "id_experience_detail", nullable = false)
    private ExperienceDetail experienceDetail;

    @Column(name = "ind_active", nullable = false)
    private boolean active;

    @Column(name = "creation_day", nullable = false)
    private Date creationDay;

    @Column(name = "end_day")
    private Date endDay;


    public ExperienceConfigDay(Long typeConfigDayId, ExperienceDetail experienceDetail, boolean active, Date creationDay) {
        this.typeConfigDayId = typeConfigDayId;
        this.experienceDetail = experienceDetail;
        this.active = active;
        this.creationDay = creationDay;
    }
}
