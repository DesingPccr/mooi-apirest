package com.mooi.service.catalog.model.location;

import com.mooi.shared.enums.StatusEnum;
//import com.mooi.shared.enums.StatusEnumConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "regions", schema = "location")
public class Region {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "country_id", nullable = false)
    @Column(name = "country_id")
    private Long countryId;

    @Column(name = "name")
    private String name;

    @Column(name = "code")
    private String code;

    @Column(name = "zip_code")
    private String zipCode;

//    @Enumerated(EnumType.STRING)
//    @Convert(converter = StatusEnumConverter.class)
    @Column(name = "status", columnDefinition = "shared.status_enum")
    private StatusEnum status;
}
