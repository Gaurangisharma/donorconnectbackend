package org.donnerconnect.donnerconnectapp.controllers;

import org.donnerconnect.donnerconnectapp.dto.NgoBankAccountDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoDocumentDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoProfileDTO;
import org.donnerconnect.donnerconnectapp.service.NgoService;
import org.donnerconnect.donnerconnectapp.service.NgoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("donnerconnect/ngo")
public class NgoController {
    @Autowired
    NgoService ngoService;

    @PostMapping("/register")
    public ResponseEntity<NgoDTO> getNgoRegistered(@RequestBody NgoDTO ngoDTO){
        NgoDTO dto=ngoService.registerNgo(ngoDTO);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }
    @PostMapping(value = "/register-profile",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<NgoProfileDTO> getNgoProfileRegistered(@ModelAttribute NgoProfileDTO profileDTO){
        NgoProfileDTO profileObj=ngoService.registerNgoProfile(profileDTO);
        return new ResponseEntity<>(profileDTO, HttpStatus.CREATED);
    }

    @PostMapping("/register-bank-details")
    public ResponseEntity<NgoBankAccountDTO> getNgoBankRegistered(@RequestBody NgoBankAccountDTO ngoBankAccountDTO){
        NgoBankAccountDTO accountDTO=ngoService.registerBankDetails(ngoBankAccountDTO);
        return new ResponseEntity<>(accountDTO, HttpStatus.CREATED);
    }

    @PostMapping(value = "/register-documents",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<NgoDocumentDTO> uploadDocuments(
            @ModelAttribute NgoDocumentDTO dto) {

        NgoDocumentDTO response = ngoService.uploadDocs(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
