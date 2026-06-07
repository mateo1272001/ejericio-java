package com.fibonacci.java_exercise.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "fibonacci_results")
public class FibonacciResultEntity {

    @Id
    private Integer n;

    private String value;

}
