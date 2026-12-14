package com.telcoassist.catalog;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.constraints.Positive;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Versioned REST API for the plan catalog. "/v1" in the path lets us evolve the
 * contract later without breaking existing consumers.
 * <p>
 * No class-level @Validated: Spring MVC's built-in method validation checks @Positive
 * and answers 400 Bad Request (with @Validated it would surface as a 500).
 */
@RestController
@RequestMapping("/api/v1/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public List<Plan> listPlans(
            @RequestParam(required = false) PlanType type,
            @RequestParam(required = false) @Positive BigDecimal maxPrice) {
        return planService.findPlans(type, maxPrice);
    }

    @GetMapping("/{id}")
    public Plan getPlan(@PathVariable String id) {
        return planService.getPlan(id);
    }
}
