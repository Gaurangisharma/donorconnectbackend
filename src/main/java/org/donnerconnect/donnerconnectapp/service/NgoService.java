package org.donnerconnect.donnerconnectapp.service;

import org.donnerconnect.donnerconnectapp.dto.NgoBankAccountDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoDocumentDTO;
import org.donnerconnect.donnerconnectapp.dto.NgoProfileDTO;
import org.springframework.web.multipart.MultipartFile;

public interface NgoService {
    NgoDTO registerNgo(NgoDTO ngoDTO);
    NgoProfileDTO registerNgoProfile(NgoProfileDTO profileDTO);
    NgoBankAccountDTO registerBankDetails(NgoBankAccountDTO bankAccountDTO);
    NgoDocumentDTO uploadDocs(NgoDocumentDTO dto);
}
