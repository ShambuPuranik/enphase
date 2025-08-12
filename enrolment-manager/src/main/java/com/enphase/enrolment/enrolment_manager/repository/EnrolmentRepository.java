package com.enphase.enrolment.enrolment_manager.repository;

import com.enphase.enrolment.enrolment_manager.domain.Enrolment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrolmentRepository extends JpaRepository<Enrolment, Long> {
}
