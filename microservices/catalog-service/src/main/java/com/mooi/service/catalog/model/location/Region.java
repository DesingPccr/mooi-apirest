package com.mooi.service.catalog.model.location;

import com.mooi.shared.enums.StatusEnum;
//import com.mooi.shared.enums.StatusEnumConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "regions", schema = "location")
public class Region {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "country_id", referencedColumnName = "id")
    private Country country;

    @Column(name = "name")
    private String name;

    @Column(name = "code")
    private String code;

    @Column(name = "zip_code")
    private String zipCode;

    @Column(name = "status", nullable = false, updatable = false, insertable = false)
    private String status;

    @Column(name = "guid", nullable = false, updatable = false, insertable = false)
    private UUID guid;
}
