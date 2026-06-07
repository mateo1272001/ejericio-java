package com.fibonacci.java_exercise.repositories;

import com.fibonacci.java_exercise.dtos.MostConsultedDto;
import com.fibonacci.java_exercise.entities.ConsultationEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultationRepository extends CrudRepository<ConsultationEntity, Long> {

    @Query(value = """
            SELECT n, count(n) AS amount_requested
            FROM consultation
            GROUP BY n
            ORDER BY COUNT(n) DESC
            LIMIT :amount
            """, nativeQuery = true)
    List<MostConsultedDto> getMostConsultedValues(Integer amount);
}
