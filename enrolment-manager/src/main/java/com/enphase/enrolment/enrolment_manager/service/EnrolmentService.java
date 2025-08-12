package com.enphase.enrolment.enrolment_manager.service;


import com.enphase.enrolment.enrolment_manager.dto.EnrolmentDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EnrolmentService {

    EnrolmentDTO create(EnrolmentDTO dto);
    EnrolmentDTO getById(Long id);
    List<EnrolmentDTO> getAll();
    EnrolmentDTO update(Long id, EnrolmentDTO dto);
    void delete(Long id);
}
