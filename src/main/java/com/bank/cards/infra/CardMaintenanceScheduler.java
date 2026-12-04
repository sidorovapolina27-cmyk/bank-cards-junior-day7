package com.bank.cards.infra;

import com.bank.cards.card.CardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Периодическое обслуживание карт.
 */
@Component
public class CardMaintenanceScheduler {

    private static final Logger log = LoggerFactory.getLogger(CardMaintenanceScheduler.class);

    private final CardService cardService;

    public CardMaintenanceScheduler(CardService cardService) {
        this.cardService = cardService;
    }

    // TODO: реализуйте в рамках задания 7.5 — периодический запуск
    //  expireOverdueCards с аннотациями @Scheduled и @SchedulerLock
    public void expireCardsPeriodically() {
    }
}
