package com.erp.microfinance.config;

import com.erp.microfinance.model.ApplicationStatus;
import com.erp.microfinance.model.Gender;
import com.erp.microfinance.model.LoanApplication;
import com.erp.microfinance.repository.LoanApplicationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDemoApplications(LoanApplicationRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            repository.saveAll(List.of(
                    application("Ирина", "Петрова", "ID-102938", Gender.FEMALE, "Moldova", 31,
                            "58000.00", 24, ApplicationStatus.APPROVED, LocalDateTime.now().minusDays(1)),
                    application("Андрей", "Руссу", "ID-203948", Gender.MALE, "Romania", 42,
                            "120000.00", 36, ApplicationStatus.APPROVED, LocalDateTime.now().minusDays(2)),
                    application("Мария", "Чебан", "ID-394857", Gender.FEMALE, "Moldova", 27,
                            "35000.00", 18, ApplicationStatus.REJECTED, LocalDateTime.now().minusDays(4)),
                    application("Виктор", "Попеску", "ID-485766", Gender.MALE, "Ukraine", 38,
                            "86000.00", 30, ApplicationStatus.APPROVED, LocalDateTime.now().minusDays(6)),
                    application("Елена", "Додон", "ID-576849", Gender.FEMALE, "Moldova", 35,
                            "44000.00", 12, ApplicationStatus.REJECTED, LocalDateTime.now().minusDays(10)),
                    application("Сергей", "Мунтян", "ID-667788", Gender.MALE, "Moldova", 46,
                            "175000.00", 48, ApplicationStatus.APPROVED, LocalDateTime.now().minusDays(13))
            ));
        };
    }

    private LoanApplication application(String firstName,
                                        String lastName,
                                        String identityNumber,
                                        Gender gender,
                                        String country,
                                        int age,
                                        String amount,
                                        int termMonths,
                                        ApplicationStatus status,
                                        LocalDateTime createdAt) {
        LoanApplication application = new LoanApplication();
        application.setFirstName(firstName);
        application.setLastName(lastName);
        application.setIdentityNumber(identityNumber);
        application.setGender(gender);
        application.setCountry(country);
        application.setAge(age);
        application.setAmount(new BigDecimal(amount));
        application.setTermMonths(termMonths);
        application.setStatus(status);
        application.setCreatedAt(createdAt);
        return application;
    }
}
