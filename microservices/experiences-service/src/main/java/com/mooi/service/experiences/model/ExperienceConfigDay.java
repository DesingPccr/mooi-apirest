package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.Objects;

@Getter
@Setter
@Entity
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

    // Composite key class
    @Getter
    @Setter
    public static class ExperienceConfigDayId implements java.io.Serializable {
        private Long typeConfigDayId;
        private Long experienceDetail;

        public ExperienceConfigDayId() {}

        public ExperienceConfigDayId(Long typeConfigDayId, Long experienceDetail) {
            this.typeConfigDayId = typeConfigDayId;
            this.experienceDetail = experienceDetail;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ExperienceConfigDayId that = (ExperienceConfigDayId) o;
            return typeConfigDayId.equals(that.typeConfigDayId) &&
                    experienceDetail.equals(that.experienceDetail);
        }

        @Override
        public int hashCode() {
            return Objects.hash(typeConfigDayId, experienceDetail);
        }
    }
}
