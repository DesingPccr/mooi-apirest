package com.mooi.service.business.model.business;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "business_branch_days", schema = "business",
       uniqueConstraints = @UniqueConstraint(columnNames = {"branch_id", "day_id"}))
public class BusinessBranchDays {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id", nullable = false)
    private BusinessBranches branch;

    @Column(name = "day_id", nullable = false)
    private Integer dayId; // 1=Lunes ... 7=Domingo
}
