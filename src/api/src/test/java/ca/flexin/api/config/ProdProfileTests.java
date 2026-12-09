package ca.flexin.api.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Boots the app with the prod profile. DB_* point at H2 here; CI's
 * SPRING_DATASOURCE_* overrides still swap in real MySQL.
 */
@SpringBootTest(properties = {
    "DB_URL=jdbc:h2:mem:prod;MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1",
    "DB_USER=sa",
    "DB_PASSWORD=",
})
@AutoConfigureMockMvc
@ActiveProfiles("prod")
class ProdProfileTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ApplicationContext context;

    @Test
    void healthShowsNoDetails() throws Exception {
        mvc.perform(get("/actuator/health"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("UP"))
            .andExpect(jsonPath("$.components").doesNotExist());
    }

    @Test
    void allowsNoCorsOriginsByDefault() throws Exception {
        mvc.perform(options("/api/users/1")
                .header("Origin", "http://localhost:8081")
                .header("Access-Control-Request-Method", "GET"))
            .andExpect(status().isForbidden());
    }

    @Test
    void trustsProxyForwardedHeaders() {
        assertThat(context.containsBean("forwardedHeaderFilter")).isTrue();
    }
}
