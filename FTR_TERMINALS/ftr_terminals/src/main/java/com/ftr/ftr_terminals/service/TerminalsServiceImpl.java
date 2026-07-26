package com.ftr.ftr_terminals.service;

import com.ftr.ftr_terminals.dto.TerminalsDTO;
import com.ftr.ftr_terminals.entity.Terminals;
import com.ftr.ftr_terminals.exception.TerminalsException;
import com.ftr.ftr_terminals.repository.TerminalsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service(value = "terminalsService")
public class TerminalsServiceImpl implements TerminalsService {

    @Autowired
    private TerminalsRepository terminalsRepository;


    @Override
    public String createTerminal(TerminalsDTO dto) throws TerminalsException {
        Terminals terminals = new Terminals();

        terminals.setTerminalName(dto.getTerminalName());
        terminals.setCountry(dto.getCountry());
        terminals.setItemType(dto.getItemType());
        terminals.setTerminalDescription(dto.getTerminalDescription());
        terminals.setCapacity(dto.getCapacity());
        terminals.setAvailableCapacity(dto.getAvailableCapacity());
        terminals.setStatus(dto.getStatus());
        terminals.setHarborLocation(dto.getHarborLocation());

        Terminals savedTerminals = terminalsRepository.save(terminals);
        return "Terminal created successfully with ID: " + savedTerminals.getTerminalId();
    }

    @Override
    public List<TerminalsDTO> getAllTerminals() throws
            TerminalsException {
        List<Terminals> terminalsList = terminalsRepository.findAll();

        if(terminalsList.isEmpty()) {
            throw new TerminalsException("No terminals found");
        }
        List<TerminalsDTO> terminalsDTOList = new ArrayList<>();
        for (Terminals terminals : terminalsList) {
            TerminalsDTO dto = new TerminalsDTO();
            dto.setTerminalId(terminals.getTerminalId());
            dto.setTerminalName(terminals.getTerminalName());
            dto.setCountry(terminals.getCountry());
            dto.setItemType(terminals.getItemType());
            dto.setTerminalDescription(terminals.getTerminalDescription());
            dto.setCapacity(terminals.getCapacity());
            dto.setAvailableCapacity(terminals.getAvailableCapacity());
            dto.setStatus(terminals.getStatus());
            dto.setHarborLocation(terminals.getHarborLocation());
            terminalsDTOList.add(dto);
        }
        return terminalsDTOList;
    }

    @Override
    public String updateTerminalCapacity(Long terminalId, Long newCapacity) throws TerminalsException {
        Terminals terminals = terminalsRepository.findById(terminalId)
                .orElseThrow(() -> new TerminalsException("Terminal not found with ID: " + terminalId));

        terminals.setCapacity(newCapacity);
        terminalsRepository.save(terminals);

        return "Terminal capacity updated successfully for ID: " + terminalId;
    }
    @Override
    public List<TerminalsDTO> fetchTerminalByItemType(String itemType) throws TerminalsException {
        List<Terminals> terminalsList = terminalsRepository.findByItemType(itemType);

        if(terminalsList.isEmpty()) {
            throw new TerminalsException("No terminals found for item type: " + itemType);
        }

        List<TerminalsDTO> terminalsDTOList = new ArrayList<>();
        for (Terminals terminals : terminalsList) {
            TerminalsDTO dto = new TerminalsDTO();
            dto.setTerminalId(terminals.getTerminalId());
            dto.setTerminalName(terminals.getTerminalName());
            dto.setCountry(terminals.getCountry());
            dto.setItemType(terminals.getItemType());
            dto.setTerminalDescription(terminals.getTerminalDescription());
            dto.setCapacity(terminals.getCapacity());
            dto.setAvailableCapacity(terminals.getAvailableCapacity());
            dto.setStatus(terminals.getStatus());
            dto.setHarborLocation(terminals.getHarborLocation());
            terminalsDTOList.add(dto);
        }
        return terminalsDTOList;
    }

    @Override
    public String deleteTerminal(Long terminalId) throws TerminalsException {
        Terminals terminals = terminalsRepository.findById(terminalId)
                .orElseThrow(() -> new TerminalsException("Terminal not found with ID: " + terminalId));

        terminalsRepository.delete(terminals);
        return "Terminal deleted successfully with ID: " + terminalId;
    }
    @Override
    public TerminalsDTO fetchTerminalById(Long terminalId) throws TerminalsException {
        Terminals terminals = terminalsRepository.findById(terminalId)
                .orElseThrow(() -> new TerminalsException("Terminal not found with ID: " + terminalId));

        TerminalsDTO dto = new TerminalsDTO();
        dto.setTerminalId(terminals.getTerminalId());
        dto.setTerminalName(terminals.getTerminalName());
        dto.setCountry(terminals.getCountry());
        dto.setItemType(terminals.getItemType());
        dto.setTerminalDescription(terminals.getTerminalDescription());
        dto.setCapacity(terminals.getCapacity());
        dto.setAvailableCapacity(terminals.getAvailableCapacity());
        dto.setStatus(terminals.getStatus());
        dto.setHarborLocation(terminals.getHarborLocation());
        return dto;
    }

}
