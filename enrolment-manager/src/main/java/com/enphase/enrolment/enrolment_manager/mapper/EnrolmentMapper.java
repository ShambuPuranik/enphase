package com.enphase.enrolment.enrolment_manager.mapper;


import com.enphase.enrolment.enrolment_manager.domain.Enrolment;
import com.enphase.enrolment.enrolment_manager.dto.EnrolmentDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EnrolmentMapper {
    EnrolmentDTO toDto(Enrolment entity);

    Enrolment toEntity(EnrolmentDTO dto);

    List<EnrolmentDTO> toDtoList(List<Enrolment> entities);

    List<Enrolment> toEntityList(List<EnrolmentDTO> dtoList);
}
