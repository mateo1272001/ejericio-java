package com.fibonacci.java_exercise.services;

import com.fibonacci.java_exercise.dtos.MostConsultedDto;
import com.fibonacci.java_exercise.entities.ConsultationEntity;
import com.fibonacci.java_exercise.repositories.ConsultationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationRepository consultationRepository;

    public void saveConsultation(Integer n) {

        ConsultationEntity consultationEntity = new ConsultationEntity();
        consultationEntity.setN(n);
        consultationEntity.setConsultedAt(LocalDateTime.now());

        consultationRepository.save(consultationEntity);

    }

    public Long getTotalConsultations() {

        return consultationRepository.count();

    }

    public List<MostConsultedDto> getMostConsultedValues(Integer amount) {

        return consultationRepository.getMostConsultedValues(amount);

    }
}
