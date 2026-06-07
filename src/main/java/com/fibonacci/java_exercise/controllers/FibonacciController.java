package com.fibonacci.java_exercise.controllers;

import com.fibonacci.java_exercise.services.FibonacciService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;

@RestController
@RequiredArgsConstructor
@RequestMapping("/fibonacci")
public class FibonacciController {

    private final FibonacciService fibonacciService;

    @PostMapping("{n}")
    public BigInteger obtainNFromSequence(@PathVariable Integer n) throws BadRequestException {
        return fibonacciService.obtainNFromSequence(n);
    }

}
