package com.myTrello.trello.service.impl;

import com.myTrello.trello.dto.CardDto;
import com.myTrello.trello.dto.ListDto;
import com.myTrello.trello.entity.Card;
import com.myTrello.trello.entity.List;
import com.myTrello.trello.entity.mapper.BoardMapper;
import com.myTrello.trello.entity.mapper.ListMapper;
import com.myTrello.trello.exception.AlreadyExistsException;
import com.myTrello.trello.exception.ResourceNotFoundException;
import com.myTrello.trello.repository.CardRepository;
import com.myTrello.trello.repository.ListRepository;
import com.myTrello.trello.service.ICardService;
import com.myTrello.trello.service.IListService;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Optional;

@Service
public class ListServiceImpl implements IListService {

    private ListRepository listRepository;

    private CardRepository cardRepository;

    private ICardService iCardService;

    @Override
    public void createList(ListDto listDto) {
        Optional<List> optionalList = listRepository.findByListId(listDto.getListId());
        if(optionalList.isPresent()){
            throw new AlreadyExistsException("List already registered with given userId");
        }

        List list = ListMapper.mapToList(new List(), listDto);
        listRepository.save(list);

    }

    @Override
    public ListDto fetchList(Long listId) {
        List list = listRepository.findByListId(listId).orElseThrow(
                ()-> new ResourceNotFoundException("List", "listId", listId.toString())
        );
        ListDto listDto = ListMapper.mapToListDto(new ListDto(), list);
        java.util.List<CardDto> cardDtoList = iCardService.fetchCards(listId);
        listDto.setCards(cardDtoList);


        return listDto;
    }

    @Override
    public java.util.List<ListDto> fetchLists(Long boardId) {
        java.util.List<ListDto> listsDto = new LinkedList<ListDto>();
        Optional<List> lists = listRepository.findAllByBoardId(boardId);
        if(lists.isEmpty()){
            throw  new ResourceNotFoundException("List", "boardId", boardId.toString());
        }
        lists.stream()
                .forEach(list -> listsDto.add(fetchList(list.getListId()))
                );

        return listsDto;
    }


    @Override
    public boolean updateList(ListDto listDto) {
        boolean isUpdated = false;
        if(listDto != null){
            List list = listRepository.findByListId(listDto.getListId()).orElseThrow(
                    ()-> new ResourceNotFoundException("List", "listId",listDto.getListId().toString())
            );
            ListMapper.mapToList(list, listDto);
            listRepository.save(list);
            isUpdated=true;
        }

        return isUpdated;
    }

    @Override
    public boolean deleteList(Long listId) {
        List list = listRepository.findByListId(listId).orElseThrow(
                ()-> new ResourceNotFoundException("List", "listId", listId.toString())
        );
        listRepository.deleteById(listId);
        return true;
    }

}
