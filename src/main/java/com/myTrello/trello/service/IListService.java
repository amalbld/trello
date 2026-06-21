package com.myTrello.trello.service;

import com.myTrello.trello.dto.ListDto;

import java.util.List;


public interface IListService {

    void createList(ListDto listDto);

    ListDto fetchList(Long listId);

    List<ListDto> fetchLists(Long boardId);

    boolean updateList(ListDto listDto);

    boolean deleteList(Long listId);
}
