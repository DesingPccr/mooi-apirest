// package com.mooi.service.business.model.business;

// import jakarta.persistence.*;
// import lombok.*;

// import java.time.OffsetDateTime;
// import java.util.UUID;

// @Entity
// @Table(name = "businesses", schema = "business")
// @Getter
// @Setter
// //@NoArgsConstructor
// //@AllArgsConstructor
// //@Builder
// public class Businesses {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(name = "name", nullable = false, length = 150)
//     private String name;

//     @Column(name = "description", columnDefinition = "text")
//     private String description;

//     @Column(name = "status", nullable = false, length = 15)
//     private String status;

//     @Column(name = "guid", nullable = false, unique = true, updatable = false)
//     private UUID guid;

//     @Column(name = "created_at", nullable = false, columnDefinition = "timestamptz")
//     private OffsetDateTime createdAt;

//     @Column(name = "updated_at", nullable = false, columnDefinition = "timestamptz")
//     private OffsetDateTime updatedAt;

//     // Ejemplo de relación con BusinessImages
//     @OneToMany(mappedBy = "business", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//     private java.util.List<BusinessImage> images;

//     @OneToMany(mappedBy = "business", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//     private java.util.List<BusinessBranch> branches;

//     @PrePersist
//     protected void onCreate() {
//         this.createdAt = OffsetDateTime.now();
//         this.updatedAt = OffsetDateTime.now();
//         if (this.guid == null) {
//             this.guid = UUID.randomUUID();
//         }
//     }

//     @PreUpdate
//     protected void onUpdate() {
//         this.updatedAt = OffsetDateTime.now();
//     }
// }
