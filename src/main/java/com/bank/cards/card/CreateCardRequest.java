package com.bank.cards.card;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Запрос на выпуск новой карты.
 * Статус и дата создания не передаются: новая карта всегда NEW,
 * createdAt проставляет сервер. Валюту можно не передавать —
 * она подставится по платёжной системе.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateCardRequest {

    @NotNull
    private Long clientId;

    @NotBlank
    @Pattern(regexp = "\\d{16}", message = "pan должен состоять ровно из 16 цифр")
    private String pan;

    @NotBlank
    private String cardHolderName;

    @NotNull
    private CardType cardType;

    @NotNull
    private PaymentSystem paymentSystem;

    @PastOrPresent
    private LocalDate validFrom;

    @Future
    private LocalDate validTo;

    @NotBlank
    private String productName;

    private String currencyCode;
}
