package com.fibonacci.java_exercise.services;

import com.fibonacci.java_exercise.entities.FibonacciResultEntity;
import com.fibonacci.java_exercise.repositories.FibonacciResultRepository;
import org.apache.coyote.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigInteger;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FibonacciServiceTest {

    @Mock
    private FibonacciResultRepository fibonacciResultRepository;

    @Mock
    private ConsultationService consultationService;

    @InjectMocks
    private FibonacciService fibonacciService;


    @Test
    void obtainNFromSequenceReturnsHardcodedResultWhenValueIs0() throws BadRequestException {
        BigInteger result = fibonacciService.obtainNFromSequence(0);

        assertEquals(BigInteger.valueOf(0), result);
    }

    @Test
    void obtainNFromSequenceReturnsHardcodedResultWhenValueIs1() throws BadRequestException {
        BigInteger result = fibonacciService.obtainNFromSequence(1);

        assertEquals(BigInteger.valueOf(1), result);
    }

    @Test
    void obtainNFromSequenceReturnsHardcodedResultWhenValueIsMinus1() throws BadRequestException {
        BigInteger result = fibonacciService.obtainNFromSequence(-1);

        assertEquals(BigInteger.valueOf(-1), result);
    }

    @Test
    void obtainNFromSequenceReturnsHardcodedResultWhenValueIs2() throws BadRequestException {
        BigInteger result = fibonacciService.obtainNFromSequence(2);

        assertEquals(BigInteger.valueOf(2), result);
    }

    @Test
    void obtainNFromSequenceReturnsHardcodedResultWhenValueIsMinus2() throws BadRequestException {
        BigInteger result = fibonacciService.obtainNFromSequence(-2);

        assertEquals(BigInteger.valueOf(-2), result);
    }

    @Test
    void obtainNFromSequenceCalculatesAndStoresWhenValueNotExists() throws BadRequestException {
        when(fibonacciResultRepository.findByN(50)).thenReturn(Optional.empty());

        BigInteger result = fibonacciService.obtainNFromSequence(50);

        assertEquals(new BigInteger("20365011074"), result);
        verify(fibonacciResultRepository).save(new FibonacciResultEntity(50, "20365011074"));
    }

    @Test
    void obtainNFromSequenceReturnsStoredValueWhenValueExists() throws BadRequestException {
        when(fibonacciResultRepository.findByN(50))
                .thenReturn(Optional.of(new FibonacciResultEntity(50, "20365011074")));

        BigInteger result = fibonacciService.obtainNFromSequence(50);

        assertEquals(new BigInteger("20365011074"), result);
        verify(fibonacciResultRepository, never()).save(any());
    }

    @Test
    void obtainNFromSequenceThrowsBadRequestWhenValueIsGreaterThan5000() {
        assertThrows(BadRequestException.class, () -> fibonacciService.obtainNFromSequence(5001));
    }

    @Test
    void obtainNFromSequenceThrowsBadRequestWhenValueIsLowerThanMinus5000() {
        assertThrows(BadRequestException.class, () -> fibonacciService.obtainNFromSequence(-5001));
    }

    @Test
    void obtainNFromSequenceCalculatesPositiveBoundaryValue() {
        when(fibonacciResultRepository.findByN(5000)).thenReturn(Optional.empty());

        BigInteger result = assertDoesNotThrow(() -> fibonacciService.obtainNFromSequence(5000));

        assertNotNull(result);
        verify(fibonacciResultRepository).save(new FibonacciResultEntity(5000, result.toString()));
    }

    @Test
    void obtainNFromSequenceCalculatesNegativeBoundaryValue() {
        when(fibonacciResultRepository.findByN(-5000)).thenReturn(Optional.empty());

        BigInteger result = assertDoesNotThrow(() -> fibonacciService.obtainNFromSequence(-5000));

        assertNotNull(result);
        verify(fibonacciResultRepository).save(new FibonacciResultEntity(-5000, result.toString()));
    }
}
