package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.service.TicketService;

@RestController
@RequestMapping("/api")
public class TicketController {

    private final TicketService service;
    
    public TicketController(TicketService service){
        this.service = service;
    }
    @PostMapping("/tickets")
    public ResponseEntity<Ticket> createTicket(@RequestBody Ticket ticket)
    {
        try{
            Ticket tik = service.createTicket(ticket);
            return ResponseEntity.status(201).body(tik);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    @PutMapping("/tickets/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable Long id,@RequestBody Ticket tik)
    {
        try{
            Ticket updateTicket = service.updateTicket(id, tik);
            return ResponseEntity.status(HttpStatus.OK).body(updateTicket);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
