package com.enphase.enrolment.enrolment_manager.service.Implementation;

import com.enphase.enrolment.enrolment_manager.domain.Enrolment;
import com.enphase.enrolment.enrolment_manager.dto.EnrolmentDTO;
import com.enphase.enrolment.enrolment_manager.mapper.EnrolmentMapper;
import com.enphase.enrolment.enrolment_manager.repository.EnrolmentRepository;
import com.enphase.enrolment.enrolment_manager.service.EnrolmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EnrolmentServiceImpl implements EnrolmentService {

    @Autowired
    private EnrolmentRepository repository;

    @Autowired
    private EnrolmentMapper mapper;

    @Override
    public EnrolmentDTO create(EnrolmentDTO dto) {
        Enrolment enrolment = mapper.toEntity(dto);
        return mapper.toDto(repository.save(enrolment));
    }

    @Override
    public EnrolmentDTO getById(Long id) {
        return null;
    }

    @Override
    public List<EnrolmentDTO> getAll() {
        return List.of();
    }

    @Override
    public EnrolmentDTO update(Long id, EnrolmentDTO dto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
