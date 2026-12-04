package com.bank.cards.task;

import com.bank.cards.infra.CardMaintenanceScheduler;
import com.bank.cards.support.BaseIntegrationTest;
import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Method;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Задание 7.5. Шедулер обслуживания карт с блокировкой ShedLock.
 */
@Tag("task-7-5")
@DisplayName("Задание 7.5: @Scheduled + @SchedulerLock")
class Task_7_5_SchedulerTest extends BaseIntegrationTest {

    @Autowired
    private CardMaintenanceScheduler scheduler;

    @Test
    @Sql("/sql/insert-expired-card.sql")
    @Transactional
    @DisplayName("Метод шедулера истекает просроченные карты")
    void schedulerExpiresOverdueCards() throws Exception {
        scheduler.expireCardsPeriodically();

        mockMvc.perform(get("/api/cards/2099"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("EXPIRED"));
    }

    @Test
    @DisplayName("Метод помечен @Scheduled и @SchedulerLock(name = \"expireCards\")")
    void scheduledMethodIsLocked() throws Exception {
        Method method = CardMaintenanceScheduler.class.getMethod("expireCardsPeriodically");

        assertThat(method.getAnnotation(org.springframework.scheduling.annotation.Scheduled.class))
                .as("нужна аннотация @Scheduled")
                .isNotNull();
        SchedulerLock lock = method.getAnnotation(SchedulerLock.class);
        assertThat(lock).as("нужна аннотация @SchedulerLock").isNotNull();
        assertThat(lock.name()).isEqualTo("expireCards");
    }

    @Test
    @DisplayName("Бин LockProvider зарегистрирован")
    void lockProviderBeanExists() {
        assertThat(applicationContext.getBean(LockProvider.class)).isNotNull();
    }

    @Test
    @Transactional
    @DisplayName("Таблица shedlock создана миграцией")
    void shedlockTableExists() {
        Integer count = jdbcTemplate.queryForObject("select count(*) from shedlock", Integer.class);
        assertThat(count).isGreaterThanOrEqualTo(0);
    }
}
