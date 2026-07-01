package org.donnerconnect.donnerconnectapp.service;

import org.donnerconnect.donnerconnectapp.dto.NgoBankAccountDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoDocumentDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoProfileDTO;
import org.donnerconnect.donnerconnectapp.entity.Ngo;
import org.donnerconnect.donnerconnectapp.entity.NgoBankAccount;
import org.donnerconnect.donnerconnectapp.entity.NgoDocument;
import org.donnerconnect.donnerconnectapp.entity.NgoProfile;
import org.donnerconnect.donnerconnectapp.enums.VerificationStatus;
import org.donnerconnect.donnerconnectapp.repository.NgoBankAccountRepository;
import org.donnerconnect.donnerconnectapp.repository.NgoDocumentRepository;
import org.donnerconnect.donnerconnectapp.repository.NgoRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NgoServiceImpl implements NgoService {
    @Autowired
    NgoRepo ngoRepo;

    @Autowired
    ModelMapper mapper;

    @Autowired
    NgoBankAccountRepository ngoBankAccountRepository;

    @Autowired

    NgoDocumentRepository ngoDocumentRepository;

    @Autowired
    CloudinaryService cloudinaryService;


    public NgoDTO registerNgo(NgoDTO ngoDTO) {
        Ngo ngo = new Ngo();
        ngo.setNgoName(ngoDTO.getNgoName());
        ngo.setPhoneNumber(ngoDTO.getPhoneNumber());
        ngo.setRegistrationNumber(ngoDTO.getRegistrationNumber());

        Ngo savedNgo = this.ngoRepo.save(ngo);
        return mapper.map(savedNgo, NgoDTO.class);
    }

    public NgoProfileDTO registerNgoProfile(NgoProfileDTO profileDTO) {
        NgoProfile profile = new NgoProfile();

        String logoUrl = cloudinaryService.uploadFile(profileDTO.getLogoImage());
        String coverImageUrl = cloudinaryService.uploadFile(profileDTO.getCoverImage());
        String profileImageUrl = cloudinaryService.uploadFile(profileDTO.getProfileImage());

        profile.setAddress(profileDTO.getAddress());
        profile.setCoverImageUrl(coverImageUrl);
        profile.setHeadDesignation(profileDTO.getHeadDesignation());
        profile.setHeadName(profileDTO.getHeadName());
        profile.setMission(profileDTO.getMission());
        profile.setVision(profileDTO.getVision());
        profile.setLogoUrl(logoUrl);
        profile.setProfileImageUrl(profileImageUrl);

        NgoProfileDTO savedProfile = new NgoProfileDTO();
        return mapper.map(savedProfile, NgoProfileDTO.class);
    }

    @Override
    public NgoBankAccountDTO registerBankDetails(NgoBankAccountDTO bankAccountDTO) {
        NgoBankAccountDTO dto = new NgoBankAccountDTO();
        Ngo ngo = ngoRepo.findById(bankAccountDTO.getNgoId())
                .orElseThrow(() -> new RuntimeException("NGO not found"));

        NgoBankAccount bankAccount = new NgoBankAccount();

        bankAccount.setNgo(ngo);
        bankAccount.setAccountHolderName(bankAccountDTO.getAccountHolderName());
        bankAccount.setAccountNumber(bankAccountDTO.getAccountNumber());
        bankAccount.setIfscCode(bankAccountDTO.getIfscCode());
        bankAccount.setBankName(bankAccountDTO.getBankName());

        NgoBankAccount savedAccount = ngoBankAccountRepository.save(bankAccount);
        return mapper.map(savedAccount, NgoBankAccountDTO.class);
    }


    @Override
    public NgoDocumentDTO uploadDocs(NgoDocumentDTO dto) {

        Ngo ngo = ngoRepo.findById(dto.getNgoId())
                .orElseThrow(() -> new RuntimeException("NGO not found."));
        String documentUrl = cloudinaryService.uploadFile(dto.getDocument());
        NgoDocument document = new NgoDocument();
        document.setNgo(ngo);
        document.setDocumentType(dto.getDocumentType());
        document.setDocumentUrl(documentUrl);
        document.setVerificationStatus(VerificationStatus.PENDING);
        document.setUploadedAt(LocalDateTime.now());
        document.setRemarks(dto.getRemarks());
        NgoDocument savedDocument = ngoDocumentRepository.save(document);
        return mapper.map(savedDocument,NgoDocumentDTO.class);
    }
}





