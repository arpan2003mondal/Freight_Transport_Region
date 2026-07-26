package com.ftr.ftr_terminals.controller;

import com.ftr.ftr_terminals.dto.TerminalsDTO;
import com.ftr.ftr_terminals.exception.TerminalsException;
import com.ftr.ftr_terminals.service.TerminalsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/terminals")
public class TerminalsController {

    @Autowired
    private TerminalsService terminalsService;

    @PostMapping()
    ResponseEntity<String> createTerminal( @RequestBody TerminalsDTO dto) throws
            TerminalsException {
        // Logic to create a terminal using terminalsService
        // For now, just return the received DTO as a placeholder
        String result = terminalsService.createTerminal(dto);

        return ResponseEntity.ok(result);
    }

    @GetMapping
    ResponseEntity<List<TerminalsDTO>> getAllTerminals() throws TerminalsException {
        List<TerminalsDTO> terminals = terminalsService.getAllTerminals();
        return ResponseEntity.ok(terminals);
    }

    @PutMapping("/{terminalId}/{newCapacity}")
    ResponseEntity<String> updateTerminalCapacity(@PathVariable Long terminalId, @PathVariable Long newCapacity) throws TerminalsException {
        String result = terminalsService.updateTerminalCapacity(terminalId, newCapacity);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/fetchTerminalByItemType/{itemType}")
    ResponseEntity<List<TerminalsDTO>> fetchTerminalByItemType(@PathVariable String itemType) throws TerminalsException {
        List<TerminalsDTO> terminals = terminalsService.fetchTerminalByItemType(itemType);
        return ResponseEntity.ok(terminals);
    }

    @DeleteMapping("/{terminalId}")
    ResponseEntity<String> deleteTerminal(@PathVariable Long terminalId) throws TerminalsException {
        String result = terminalsService.deleteTerminal(terminalId);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/fetchTerminalById/{terminalId}")
    ResponseEntity<TerminalsDTO> fetchTerminalById(@PathVariable Long terminalId) throws TerminalsException {
        TerminalsDTO terminal = terminalsService.fetchTerminalById(terminalId);
        return ResponseEntity.ok(terminal);
    }

}
