package com.mooi.service.experiences.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "experience_detail", schema = "experience")
@Getter
@Setter
public class ExperienceDetail {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experience_detail")
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_experience", nullable = false)
    private Experience experience;
    
    @Column(name = "schedule_date", nullable = false)
    private LocalDate scheduleDate;
    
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

}
