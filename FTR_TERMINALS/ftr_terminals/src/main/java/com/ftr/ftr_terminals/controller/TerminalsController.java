package com.ftr.ftr_terminals.controller;

import com.ftr.ftr_terminals.dto.TerminalsDTO;
import com.ftr.ftr_terminals.service.TerminalsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/terminals")
public class TerminalsController {

    @Autowired
    private TerminalsService terminalsService;

    @PostMapping("/")
    ResponseEntity<String> createTerminal(TerminalsDTO dto) {
        // Logic to create a terminal using terminalsService
        // For now, just return the received DTO as a placeholder
        String result = terminalsService.createTerminal(dto);

        return ResponseEntity.ok(result);
    }


}
