package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "experience_detail", schema = "experience")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experience_detail")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_experience", nullable = false)
    private Experience experience;

    @OneToMany(mappedBy = "experienceDetail", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExperienceConfigImage> experienceConfigImage;

    @OneToMany(mappedBy = "experienceDetail", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExperienceConfigDay> experienceConfigDay;

    @Column(name = "schedule_date")
    private Date scheduleDate;

    @Column(name = "experience_title", nullable = false, length = 200)
    private String title;

    @Column(name = "experience_desc", length = 500)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_experience_category", nullable = false)
    private ExperienceCategory category;

    @Column(name = "experie_cost")
    private BigDecimal cost;

    @Column(name = "experience_guests_customer")
    private Long guestsPerCustomer;

    @Column(name = "experience_limit_customer", nullable = false)
    private boolean limitCustomers;

    @Column(name = "experience_member_number")
    private Long memberNumber;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "ind_schedule", nullable = false)
    private boolean isProgramation;

    public ExperienceDetail(Experience experience, Date scheduleDate, String title, String description,
                            ExperienceCategory category, BigDecimal cost, Long guestsPerCustomer, boolean limitCustomers, Long memberNumber,
                            LocalTime startTime, LocalTime endTime, boolean isProgramation) {
        this.experience = experience;
        this.scheduleDate = scheduleDate;
        this.title = title;
        this.description = description;
        this.category = category;
        this.cost = cost;
        this.guestsPerCustomer = guestsPerCustomer;
        this.limitCustomers = limitCustomers;
        this.memberNumber = memberNumber;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isProgramation = isProgramation;
    }
}
