package org.donnerconnect.donnerconnectapp.dto;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import org.donnerconnect.donnerconnectapp.entity.Address;
import org.donnerconnect.donnerconnectapp.enums.CampaignType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

public class NgoProfileDTO {
    private CampaignType ngoType;

    private Address address;

    private String mission;

    private String vision;

    public MultipartFile getLogoImage() {
        return logoImage;
    }

    public void setLogoImage(MultipartFile logoImage) {
        this.logoImage = logoImage;
    }

    public MultipartFile getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(MultipartFile coverImage) {
        this.coverImage = coverImage;
    }

    public MultipartFile getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(MultipartFile profileImage) {
        this.profileImage = profileImage;
    }

    private MultipartFile logoImage;

    private MultipartFile coverImage;

    private MultipartFile profileImage;



    private String headName;

    private String headDesignation;

    public CampaignType getNgoType() {
        return ngoType;
    }

    public void setNgoType(CampaignType ngoType) {
        this.ngoType = ngoType;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getMission() {
        return mission;
    }

    public void setMission(String mission) {
        this.mission = mission;
    }

    public String getVision() {
        return vision;
    }

    public void setVision(String vision) {
        this.vision = vision;
    }

    public String getHeadName() {
        return headName;
    }

    public void setHeadName(String headName) {
        this.headName = headName;
    }

    public String getHeadDesignation() {
        return headDesignation;
    }

    public void setHeadDesignation(String headDesignation) {
        this.headDesignation = headDesignation;
    }
}
