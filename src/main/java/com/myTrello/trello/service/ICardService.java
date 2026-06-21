package com.myTrello.trello.service;

import com.myTrello.trello.dto.CardDto;

import java.util.List;

public interface ICardService {

    void createCard(CardDto cardDto);

    CardDto fetchCard(Long cardId);

    List<CardDto> fetchCards(Long listId);

    boolean updateCard(CardDto cardDto);

    boolean deleteCard(Long cardId);


}
