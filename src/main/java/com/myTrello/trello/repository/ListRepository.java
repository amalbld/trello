package com.myTrello.trello.repository;

import com.myTrello.trello.entity.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ListRepository extends JpaRepository<List, Long> {

    Optional<List> findByListId(Long listId);

    Optional<List> findAllByBoardId(Long boardId);
}
