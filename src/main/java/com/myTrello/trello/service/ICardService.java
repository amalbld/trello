package com.myTrello.trello.service;

import com.myTrello.trello.dto.CardDto;

public interface ICardService {

    void createCard(CardDto cardDto);

    CardDto fetchCard(Long cardId);

    boolean updateCard(CardDto cardDto);

    boolean deleteCard(Long cardId);


}
