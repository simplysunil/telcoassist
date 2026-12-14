package com.telcoassist.catalog;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

/**
 * Week 1 stand-in for a real database. Sample data only: prices and plans are illustrative.
 */
@Repository
class InMemoryPlanRepository implements PlanRepository {

    private static final List<Plan> PLANS = List.of(
            new Plan("PRE-199", "Starter 28", PlanType.PREPAID, new BigDecimal("199"),
                    1.5, true, 28, List.of()),
            new Plan("PRE-299", "Smart 28", PlanType.PREPAID, new BigDecimal("299"),
                    2.0, true, 28, List.of("Music streaming")),
            new Plan("PRE-719", "Value 84", PlanType.PREPAID, new BigDecimal("719"),
                    2.0, true, 84, List.of("Music streaming", "Weekend data rollover")),
            new Plan("POST-499", "Family Basic", PlanType.POSTPAID, new BigDecimal("499"),
                    3.0, true, 30, List.of("1 add-on SIM", "Video OTT basic")),
            new Plan("POST-999", "Family Premium", PlanType.POSTPAID, new BigDecimal("999"),
                    5.0, true, 30, List.of("3 add-on SIMs", "Video OTT premium", "International roaming pack")));

    @Override
    public List<Plan> findAll() {
        return PLANS;
    }

    @Override
    public Optional<Plan> findById(String id) {
        return PLANS.stream().filter(p -> p.id().equalsIgnoreCase(id)).findFirst();
    }
}
