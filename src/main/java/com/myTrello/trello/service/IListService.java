package com.myTrello.trello.service;

import com.myTrello.trello.dto.ListDto;

public interface IListService {

    void createList(ListDto listDto);

    ListDto fetchList(Long listId);

    boolean updateList(ListDto listDto);

    boolean deleteList(Long listId);
}
