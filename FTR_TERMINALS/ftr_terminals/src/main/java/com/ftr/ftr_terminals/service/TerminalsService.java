package com.ftr.ftr_terminals.service;

import com.ftr.ftr_terminals.dto.TerminalsDTO;
import com.ftr.ftr_terminals.exception.TerminalsException;

import java.util.List;

public interface TerminalsService {
    String createTerminal(TerminalsDTO dto) throws TerminalsException;

    List<TerminalsDTO> getAllTerminals() throws TerminalsException;
    String updateTerminalCapacity(Long terminalId, Long newCapacity) throws TerminalsException;
    List<TerminalsDTO> fetchTerminalByItemType(String itemType) throws TerminalsException;
    String deleteTerminal(Long terminalId) throws TerminalsException;
    TerminalsDTO fetchTerminalById(Long terminalId) throws TerminalsException;
}
