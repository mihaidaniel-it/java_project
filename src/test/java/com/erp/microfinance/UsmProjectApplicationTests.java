package com.erp.microfinance;

import com.erp.microfinance.repository.LoanApplicationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class UsmProjectApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LoanApplicationRepository repository;

    @Test
    void contextLoads() {
    }

    @Test
    void pagesRender() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Активные кредиты")));

        mockMvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Добавить заявку")));

        mockMvc.perform(get("/analytics"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Средняя сумма кредита")));
    }

    @Test
    void managerCanCreateApplication() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(post("/clients")
                        .param("firstName", "Тест")
                        .param("lastName", "Менеджер")
                        .param("identityNumber", "ID-TEST-001")
                        .param("gender", "MALE")
                        .param("country", "Moldova")
                        .param("age", "33")
                        .param("amount", "25000.00")
                        .param("termMonths", "18")
                        .param("status", "APPROVED"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/clients"));

        assertThat(repository.count()).isEqualTo(countBefore + 1);
    }
}
