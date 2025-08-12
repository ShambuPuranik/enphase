package com.enphase.enrolment.enrolment_manager.rest;


import com.enphase.enrolment.enrolment_manager.dto.EnrolmentDTO;
import com.enphase.enrolment.enrolment_manager.service.EnrolmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/enrolments")
public class EnrolmentController {
    @Autowired
    private EnrolmentService service;

    @PostMapping
    public EnrolmentDTO create(@RequestBody EnrolmentDTO dto) {
        return service.create(dto);
    }
}
