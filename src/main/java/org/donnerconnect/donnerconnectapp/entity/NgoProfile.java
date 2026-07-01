package org.donnerconnect.donnerconnectapp.entity;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import org.donnerconnect.donnerconnectapp.enums.CampaignType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "ngo_profile")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NgoProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "profile_id")
    private Long profileId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ngo_id",
            nullable = false,
            unique = true
    )
    private Ngo ngo;

    @Enumerated(EnumType.STRING)
    @Column(name = "ngo_type")
    private CampaignType ngoType;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "address_id",
            nullable = false
    )
    private Address address;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String mission;

    @Column(columnDefinition = "TEXT")
    private String vision;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "cover_image_url", length = 500)
    private String coverImageUrl;

    @Column(name = "profile_image_url", length = 500)
    private String profileImageUrl;

    @Column(name = "ngo_head_name")
    private String headName;

    @Column(name = "ngo_head_designation")
    private String headDesignation;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
