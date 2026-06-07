package com.fibonacci.java_exercise.services;

import com.fibonacci.java_exercise.entities.FibonacciResultEntity;
import com.fibonacci.java_exercise.repositories.FibonacciResultRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FibonacciService {

    private final FibonacciResultRepository fibonacciResultRepository;

    private final ConsultationService consultationService;

    private static final Logger log = LoggerFactory.getLogger(FibonacciService.class);


    @Transactional
    public BigInteger obtainNFromSequence(Integer n) throws BadRequestException {

        final int multiplier = n >= 0 ? 1 : -1;
        final BigInteger bigIntMultiplier = BigInteger.valueOf(multiplier);

        if (0 == n * multiplier) {
            return BigInteger.ZERO;
        }

        if (Math.abs(n * multiplier) == 1) {
            return BigInteger.ONE.multiply(bigIntMultiplier);
        }

        if (Math.abs(n * multiplier) == 2) {
            return BigInteger.valueOf(2).multiply(bigIntMultiplier);
        }

        if (Math.abs(n * multiplier) > 5000) {
            throw new BadRequestException("N given is bigger than absolute value 5000");
        }

        BigInteger finalValue;

        Optional<FibonacciResultEntity> fibonacciResultEntityOptional = fibonacciResultRepository.findByN(n);

        if(fibonacciResultEntityOptional.isEmpty()) {

            System.out.printf("Calculando fibonacci para {%s}%n", n);

            finalValue = secuenceCalculationWithWhile(n, 3*multiplier, BigInteger.TWO.multiply(bigIntMultiplier), bigIntMultiplier);

            try {
                fibonacciResultRepository.save(new FibonacciResultEntity(n, finalValue.toString()));
            } catch (DataIntegrityViolationException ex) {
                log.warn("Fibonacci results failed saving failed due to duplicate entry");
            }

        } else {

            System.out.printf("Devolviendo %s extraído de caché%n", fibonacciResultEntityOptional.get().getValue());
            finalValue = new BigInteger(fibonacciResultEntityOptional.get().getValue());

        }

        consultationService.saveConsultation(n);

        return finalValue;

    }

    /*DEPRECATED RECURISVE METHOD*/
//    @Deprecated
//    private BigInteger secuenceCalculationRecursive(Integer nGoal, Integer nCurrent, BigInteger nMinus1, BigInteger nMinus2) {
//
//        boolean positiveValues = nCurrent > 0;
//
//        BigInteger result = nMinus1.add(nMinus2);
//
//        if(nCurrent.equals(nGoal)) {
//
//            return result;
//
//        } else {
//
//            return secuenceCalculationRecursive(nGoal, positiveValues ? nCurrent+1 : nCurrent-1, result, nMinus1);
//
//        }
//
//    }

    private BigInteger secuenceCalculationWithWhile(Integer nGoal, Integer nCurrent, BigInteger nMinus1, BigInteger nMinus2) {

        boolean positiveValues = nCurrent > 0;

        while (!nCurrent.equals(nGoal)) {

            BigInteger result = nMinus1.add(nMinus2);

            nMinus2 = nMinus1;
            nMinus1 = result;

            nCurrent = positiveValues ? nCurrent + 1 : nCurrent - 1;

        }

        return nMinus1.add(nMinus2);

    }
}
