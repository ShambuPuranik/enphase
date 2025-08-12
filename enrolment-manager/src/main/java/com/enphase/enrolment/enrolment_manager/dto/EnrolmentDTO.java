package com.enphase.enrolment.enrolment_manager.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrolmentDTO {

    private Long enrolmentId;
    private Long userId;
    private Long programId;
    private String status;
}
