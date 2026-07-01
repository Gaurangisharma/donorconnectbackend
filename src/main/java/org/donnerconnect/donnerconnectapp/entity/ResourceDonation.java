package org.donnerconnect.donnerconnectapp.entity;
import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resource_donation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceDonation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resource_donation_id")
    private Long resourceDonationId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donation_id", nullable = false, unique = true)
    private Donation donation;

    @Column(name = "resource_type", nullable = false)
    private String resourceType;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal quantity;

}