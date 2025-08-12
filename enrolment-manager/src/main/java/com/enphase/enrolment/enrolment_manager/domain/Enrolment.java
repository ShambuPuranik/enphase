package com.enphase.enrolment.enrolment_manager.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "enrolments")
public class Enrolment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "enrolment_id")
    private Long enrolmentId;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "program_id")
    private Long programId;

    @Column(name = "status")
    private String status;
}
