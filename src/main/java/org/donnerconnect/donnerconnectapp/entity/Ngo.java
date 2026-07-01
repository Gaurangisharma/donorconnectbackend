package org.donnerconnect.donnerconnectapp.entity;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import org.donnerconnect.donnerconnectapp.enums.VerificationStatus;
import org.springframework.security.core.userdetails.User;

@Entity
@Table(
        name = "ngo",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "registration_number"),
                @UniqueConstraint(columnNames = "ngo_name"),
                @UniqueConstraint(columnNames = "user_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ngo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ngo_id")
    private Long ngoId;

    @Column(name = "ngo_name", nullable = false)
    private String ngoName;

    @Column(name = "registration_number", nullable = false)
    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status")
    private VerificationStatus verificationStatus =
            VerificationStatus.PENDING;

    @Column(name = "verification_remark")
    private String verificationRemark;

    @Column(name = "registered_at", updatable = false)
    private LocalDateTime registeredAt;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "email",
            referencedColumnName = "email",
            nullable = false
    )
    private Users user;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "phoneNumber",
            nullable = false
    )
    private String phoneNumber;

    @PrePersist
    public void prePersist() {
        registeredAt = LocalDateTime.now();
    }

    @OneToOne(
            mappedBy = "ngo",
            cascade = CascadeType.ALL
    )
    private NgoProfile profile;
}