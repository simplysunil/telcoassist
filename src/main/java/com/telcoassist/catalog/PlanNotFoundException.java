package com.telcoassist.catalog;

public class PlanNotFoundException extends RuntimeException {

    public PlanNotFoundException(String planId) {
        super("Plan not found: " + planId);
    }
}
