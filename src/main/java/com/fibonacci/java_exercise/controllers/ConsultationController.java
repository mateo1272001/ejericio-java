package com.fibonacci.java_exercise.controllers;

import com.fibonacci.java_exercise.dtos.MostConsultedDto;
import com.fibonacci.java_exercise.services.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;

    @GetMapping("/total")
    public Long getTotalConsultations() throws BadRequestException {
        return consultationService.getTotalConsultations();
    }

    @GetMapping("/most")
    public List<MostConsultedDto> getMostConsultedValues(@RequestParam Integer amount) throws BadRequestException {
        return consultationService.getMostConsultedValues(amount);
    }


}
