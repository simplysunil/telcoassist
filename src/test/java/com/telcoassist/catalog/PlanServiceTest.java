package com.telcoassist.catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

/** Plain unit test: no Spring context, runs in milliseconds. */
class PlanServiceTest {

    private final PlanService service = new PlanService(new InMemoryPlanRepository());

    @Test
    void returnsAllPlansCheapestFirstWhenNoFilter() {
        List<Plan> plans = service.findPlans(null, null);

        assertThat(plans).hasSize(5);
        assertThat(plans).extracting(Plan::monthlyPrice).isSorted();
    }

    @Test
    void filtersByTypeAndMaxPrice() {
        List<Plan> plans = service.findPlans(PlanType.PREPAID, new BigDecimal("300"));

        assertThat(plans).extracting(Plan::id).containsExactly("PRE-199", "PRE-299");
    }

    @Test
    void getPlanIsCaseInsensitive() {
        assertThat(service.getPlan("post-999").name()).isEqualTo("Family Premium");
    }

    @Test
    void unknownPlanThrows() {
        assertThatThrownBy(() -> service.getPlan("NOPE"))
                .isInstanceOf(PlanNotFoundException.class)
                .hasMessageContaining("NOPE");
    }
}
