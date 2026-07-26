package com.ftr.ftr_terminals.repository;

import com.ftr.ftr_terminals.entity.Terminals;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TerminalsRepository extends JpaRepository<Terminals, Long> {

    List<Terminals> findByItemType(String itemType);
}
