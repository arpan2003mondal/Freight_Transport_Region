package com.ftr.ftr_terminals.service;

import com.ftr.ftr_terminals.dto.TerminalsDTO;
import com.ftr.ftr_terminals.entity.Terminals;
import com.ftr.ftr_terminals.repository.TerminalsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service(value = "terminalsService")
public class TerminalsServiceImpl extends TerminalsService{

    @Autowired
    private TerminalsRepository terminalsRepository;


    @Override
    public String createTerminal(TerminalsDTO dto) {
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
}
