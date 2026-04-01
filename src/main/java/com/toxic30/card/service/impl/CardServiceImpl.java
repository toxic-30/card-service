package com.toxic30.card.service.impl;

import com.toxic30.card.dto.CardDTO;
import com.toxic30.card.entity.Card;
import com.toxic30.card.exception.CardAlreadyExist;
import com.toxic30.card.exception.ResourceNotFound;
import com.toxic30.card.mapper.CardMapper;
import com.toxic30.card.repository.CardRepository;
import com.toxic30.card.service.CardService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@AllArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;

    @Override
    public void createCard(String mobileNumber) {
        boolean isPresent = cardRepository.findByMobileNumber(mobileNumber).isPresent();
        if(isPresent) {
            throw new CardAlreadyExist("Card already exist with the given mobile number");
        }
        cardRepository.save(createNewCard(mobileNumber));
    }
    @Override
    public CardDTO fetchCardDetails(String mobileNumber) {
        Card card = cardRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFound("Card","MobileNumber",mobileNumber));
        CardDTO cardDto = new CardDTO();
        CardMapper.mapToCardDTO(cardDto, card);
        return cardDto;
    }
    @Override
    public boolean updateCardDetails(CardDTO cardDto) {
        boolean isUpdated = false;
        Card card = new Card();
        CardMapper.mapToCard(cardDto, card);
        cardRepository.findById(card.getCardId())
                .orElseThrow(() -> new ResourceNotFound("Card","CardId",card.getCardId().toString()));
        cardRepository.save(card);
        isUpdated = true;
        return isUpdated;
    }

    @Override
    public boolean deleteCardDetails(String mobileNumber) {
        boolean isDeleted = false;
        Card card = cardRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFound("Card","Mobile number",mobileNumber));
        cardRepository.delete(card);
        isDeleted = true;
        return isDeleted;
    }

    private Card createNewCard(String mobileNumber) {
        Card card = new Card();
        long randomCardNumber = 100000000000L + new Random().nextInt(900000000);
        card.setCardNumber(Long.toString(randomCardNumber));
        card.setCardType("Credit card");
        card.setAmountUsed(0);
        card.setAvailableAmount(100000);
        card.setTotalLimit(100000);
        card.setMobileNumber(mobileNumber);
        return card;
    }
}
