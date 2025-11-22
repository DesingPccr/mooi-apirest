package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "experience_branch", schema = "experience")
public class ExperienceBranch {
    @Id
    @Column(name = "id_experience_branch")
    private Long idRewardsBranch;

    @Column(name = "ind_active", nullable = false)
    private Boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_experience")
    private Experience experience;

    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @Column(name = "end_day")
    private Date endDay;

    public ExperienceBranch(Long idRewardsBranch, Boolean isActive, Experience experience, Date creationDate) {
        this.idRewardsBranch = idRewardsBranch;
        this.isActive = isActive;
        this.experience = experience;
        this.creationDate = creationDate;
    }
}
