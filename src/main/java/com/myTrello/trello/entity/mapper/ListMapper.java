package com.myTrello.trello.entity.mapper;

import com.myTrello.trello.dto.ListDto;
import com.myTrello.trello.entity.List;

public class ListMapper {

    public List mapToList(List list, ListDto listDto){
        list.setListId(listDto.getListId());
        list.setTitle(listDto.getTitle());
        list.setPosition(listDto.getPosition());
        list.setBoardId(listDto.getBoardId());
        list.setCreatedAt(listDto.getCreatedAt());
        return list;
    }

    public ListDto mapToListDto( ListDto listDto, List list){
        listDto.setListId(list.getListId());
        listDto.setTitle(list.getTitle());
        listDto.setPosition(list.getPosition());
        listDto.setBoardId(list.getBoardId());
        listDto.setCreatedAt(list.getCreatedAt());
        return listDto;
    }
}
