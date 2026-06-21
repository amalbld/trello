package com.myTrello.trello.entity.mapper;

import com.myTrello.trello.dto.AssignedDto;
import com.myTrello.trello.dto.CardDto;
import com.myTrello.trello.entity.Card;

public class CardMapper {

    //dto<->entity
    public static Card mapToCard(Card card, CardDto cardDto){
        card.setCardId(cardDto.getCardId());
        card.setTitle(cardDto.getTitle());
        card.setDescription(cardDto.getDescription());
        card.setPosition(cardDto.getPosition());
        card.setDueDate(cardDto.getDueDate());
        card.setPriority(cardDto.getPriority());
        card.setAssignedToId(cardDto.getAssignedDto().getAssignedToId());
        card.setListId(cardDto.getListId());
        card.setCreatedAt(cardDto.getCreatedAt());

        return card;
    }

    public static CardDto mapToCardDto(CardDto cardDto,AssignedDto assignedDto, Card card){
        cardDto.setCardId(card.getCardId());
        cardDto.setTitle(card.getTitle());
        cardDto.setDescription(card.getDescription());
        cardDto.setPosition(card.getPosition());
        cardDto.setDueDate(card.getDueDate());
        cardDto.setPriority(card.getPriority());
        //assignedDto.setAssignedToId(card.getAssignedToId());
        cardDto.setAssignedDto(assignedDto);
        cardDto.setListId(card.getListId());
        cardDto.setCreatedAt(card.getCreatedAt());

        return cardDto;
    }
}
