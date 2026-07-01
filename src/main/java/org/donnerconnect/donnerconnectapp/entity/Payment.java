package org.donnerconnect.donnerconnectapp.entity;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.donnerconnect.donnerconnectapp.enums.PaymentStatus;

@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Long paymentId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "money_donation_id", nullable = false, unique = true)
    private MoneyDonation moneyDonation;

    @Column(name = "payment_gateway", nullable = false)
    private String paymentGateway;

    @Column(name = "transaction_id", nullable = false, unique = true)
    private String transactionId;

    @Column(name = "payment_method", nullable = false)
    private String paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus paymentStatus;

    @Column(name = "payment_date", nullable = false)
    private LocalDateTime paymentDate;
}
