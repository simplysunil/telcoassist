package com.telcoassist.catalog;

import java.util.List;
import java.util.Optional;

/**
 * Port for plan storage. The service depends on this interface, not on a database,
 * so the in-memory version can be swapped for PostgreSQL (Week 4) without touching
 * business logic: the dependency inversion principle in practice.
 */
public interface PlanRepository {

    List<Plan> findAll();

    Optional<Plan> findById(String id);
}
