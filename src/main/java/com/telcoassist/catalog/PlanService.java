package com.telcoassist.catalog;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

/**
 * Business rules for browsing the catalog. In Week 5 these same methods are exposed
 * to the LLM as "tools", so the AI assistant answers from real data instead of guessing.
 */
@Service
public class PlanService {

    private final PlanRepository repository;

    public PlanService(PlanRepository repository) {
        this.repository = repository;
    }

    /**
     * Finds plans matching optional filters, cheapest first.
     *
     * @param type     plan type, or null for any
     * @param maxPrice maximum monthly price, or null for no limit
     */
    public List<Plan> findPlans(PlanType type, BigDecimal maxPrice) {
        return repository.findAll().stream()
                .filter(p -> type == null || p.type() == type)
                .filter(p -> maxPrice == null || p.monthlyPrice().compareTo(maxPrice) <= 0)
                .sorted(Comparator.comparing(Plan::monthlyPrice))
                .toList();
    }

    public Plan getPlan(String id) {
        return repository.findById(id).orElseThrow(() -> new PlanNotFoundException(id));
    }
}
