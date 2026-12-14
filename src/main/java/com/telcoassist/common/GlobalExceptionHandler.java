package com.telcoassist.common;

import com.telcoassist.catalog.PlanNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Returns errors as RFC 9457 "Problem Details" JSON: a standard error format, so
 * every API in the platform fails the same, predictable way.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PlanNotFoundException.class)
    public ProblemDetail handlePlanNotFound(PlanNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Plan not found");
        return problem;
    }
}
