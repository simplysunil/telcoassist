package com.telcoassist.catalog;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

/** Web-layer slice test: starts only MVC infrastructure, not the whole application. */
@WebMvcTest(PlanController.class)
@Import({PlanService.class, InMemoryPlanRepository.class})
class PlanControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listsPrepaidPlansUnderBudget() throws Exception {
        mockMvc.perform(get("/api/v1/plans").param("type", "PREPAID").param("maxPrice", "300"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value("PRE-199"));
    }

    @Test
    void returnsSinglePlan() throws Exception {
        mockMvc.perform(get("/api/v1/plans/POST-499"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Family Basic"))
                .andExpect(jsonPath("$.benefits.length()").value(2));
    }

    @Test
    void unknownPlanReturnsProblemDetail404() throws Exception {
        mockMvc.perform(get("/api/v1/plans/NOPE"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Plan not found"))
                .andExpect(jsonPath("$.detail").value("Plan not found: NOPE"));
    }

    @Test
    void negativeMaxPriceIsRejectedWith400() throws Exception {
        mockMvc.perform(get("/api/v1/plans").param("maxPrice", "-5"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void invalidPlanTypeIsRejectedWith400() throws Exception {
        mockMvc.perform(get("/api/v1/plans").param("type", "GOLD"))
                .andExpect(status().isBadRequest());
    }
}
