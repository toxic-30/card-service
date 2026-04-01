package com.toxic30.card.mapper;

import com.toxic30.card.dto.CardDTO;
import com.toxic30.card.entity.Card;

public class CardMapper {

    public static CardDTO mapToCardDTO(CardDTO cardDTO, Card card){
        cardDTO.setCardNumber(card.getCardNumber());
        cardDTO.setCardType(card.getCardType());
        cardDTO.setAmountUsed(card.getAmountUsed());
        cardDTO.setTotalLimit(card.getTotalLimit());
        cardDTO.setAvailableAmount(card.getAvailableAmount());
        cardDTO.setMobileNumber(card.getMobileNumber());
        return cardDTO;
    }
    public static Card mapToCard(CardDTO cardDTO, Card card){
        card.setCardNumber(cardDTO.getCardNumber());
        card.setCardType(cardDTO.getCardType());
        card.setAmountUsed(cardDTO.getAmountUsed());
        card.setTotalLimit(cardDTO.getTotalLimit());
        card.setAvailableAmount(cardDTO.getAvailableAmount());
        card.setMobileNumber(cardDTO.getMobileNumber());
        return card;
    }
}
