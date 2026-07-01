package org.donnerconnect.donnerconnectapp.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

import lombok.*;
import org.donnerconnect.donnerconnectapp.enums.VerificationStatus;

@Entity
@Table(name = "ngo_documents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NgoDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "document_id")
    private Long documentId;

    @ManyToOne
    @JoinColumn(name = "ngo_id", nullable = false)
    private Ngo ngo;

    @Column(name = "document_type", nullable = false)
    private String documentType;

    @Column(name = "document_url", nullable = false, length = 500)
    private String documentUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status")
    private VerificationStatus verificationStatus;

    @Column(name = "uploaded_at")
    private LocalDateTime uploadedAt;

    @Column(name = "remarks")
    private String remarks;
}
