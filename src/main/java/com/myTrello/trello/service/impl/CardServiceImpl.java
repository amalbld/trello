package com.myTrello.trello.service.impl;

import com.myTrello.trello.dto.AssignedDto;
import com.myTrello.trello.dto.CardDto;
import com.myTrello.trello.entity.Card;
import com.myTrello.trello.entity.User;
import com.myTrello.trello.entity.mapper.CardMapper;
import com.myTrello.trello.exception.AlreadyExistsException;
import com.myTrello.trello.exception.ResourceNotFoundException;
import com.myTrello.trello.repository.CardRepository;
import com.myTrello.trello.repository.UserRepository;
import com.myTrello.trello.service.ICardService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CardServiceImpl implements ICardService {

    private CardRepository cardRepository;

    private UserRepository userRepository;

    @Override
    public void createCard(CardDto cardDto){
        Optional<Card> optionalCard = cardRepository.findByCardId(cardDto.getCardId());
        if(optionalCard.isPresent()){
            throw new AlreadyExistsException("Card already registered with given cardId");
        }
        Card card = CardMapper.mapToCard(new Card(), cardDto);
        cardRepository.save(card);
    }

    @Override
    public CardDto fetchCard(Long cardId) {
        Card card = cardRepository.findByCardId(cardId).orElseThrow(
                ()-> new ResourceNotFoundException("Card", "cardId", cardId.toString())
        );
        AssignedDto assignedDto = fillAssignedDto(card.getAssignedToId());

        CardDto cardDto = CardMapper.mapToCardDto(new CardDto(), assignedDto ,card);

        return cardDto;
    }

    @Override
    public boolean updateCard(CardDto cardDto) {
        boolean isUpdated = false;
        if(cardDto != null){
            Card card = cardRepository.findByCardId(cardDto.getCardId()).orElseThrow(
                    ()-> new ResourceNotFoundException("Card", "cardId", cardDto.getCardId().toString())
            );
            CardMapper.maptoCard(card, cardDto);
            cardRepository.save(card);

            isUpdated=true;
        }
        return isUpdated;
    }

    @Override
    public boolean deleteCard(Long cardId) {
        Card card = cardRepository.findByCardId(cardId).orElseThrow(
                ()-> new ResourceNotFoundException("Card", "cardId", cardId.toString())
        );
        cardRepository.deleteById(cardId);
        return true;
    }

    public AssignedDto fillAssignedDto(Long assignedToId){
        AssignedDto assignedDto = new AssignedDto();
        assignedDto.setAssignetToId(assignedToId);
        User user = userRepository.findByUserId(assignedToId).orElseThrow(
                ()-> new ResourceNotFoundException("User", "userId", assignedToId.toString())
        );
        assignedDto.setEmail(user.getEmail());
        return assignedDto;
    }


}
