package com.fibonacci.java_exercise.repositories;

import com.fibonacci.java_exercise.entities.FibonacciResultEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FibonacciResultRepository extends CrudRepository<FibonacciResultEntity, Long> {

    Optional<FibonacciResultEntity> findByN(Integer n);

}
