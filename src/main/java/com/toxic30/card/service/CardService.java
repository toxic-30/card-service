package com.toxic30.card.service;

import com.toxic30.card.dto.CardDTO;

public interface CardService {

    void createCard(String mobileNumber);
    CardDTO fetchCardDetails(String mobileNumber);
    boolean updateCardDetails(CardDTO cardDto);
    boolean deleteCardDetails(String mobileNumber);
}
