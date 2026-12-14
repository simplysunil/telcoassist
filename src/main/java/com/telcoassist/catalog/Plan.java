package com.telcoassist.catalog;

import java.math.BigDecimal;
import java.util.List;

/**
 * A mobile tariff plan offered to customers.
 * <p>
 * A Java record: immutable, with equals/hashCode/toString generated. In Week 23 this
 * model is aligned with TM Forum TMF620 (Product Catalog Management).
 *
 * @param id            stable plan identifier, e.g. "PRE-299"
 * @param name          display name
 * @param type          prepaid or postpaid
 * @param monthlyPrice  price per billing cycle, in INR
 * @param dataGbPerDay  high-speed data allowance per day, in GB
 * @param unlimitedCalls whether voice calls are unlimited
 * @param validityDays  plan validity in days
 * @param benefits      extra benefits such as OTT subscriptions
 */
public record Plan(
        String id,
        String name,
        PlanType type,
        BigDecimal monthlyPrice,
        double dataGbPerDay,
        boolean unlimitedCalls,
        int validityDays,
        List<String> benefits) {

    public Plan {
        benefits = List.copyOf(benefits); // defensive copy keeps the record truly immutable
    }
}
