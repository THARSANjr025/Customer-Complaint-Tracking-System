package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.repository.TicketRepo;

@Service
public class TicketService {
    
    private final TicketRepo repo;

    public TicketService(TicketRepo repo){
        this.repo=repo;

    }
    public Ticket createTicket(Ticket t){
        return repo.save(t);
        
    }
    public Ticket updateTicket(Long id,Ticket updateTicket)
    {
        Ticket existingTicket = repo.findById(id).orElseThrow(()->new RuntimeException("Ticket not found"));
        existingTicket.setAssignedTo(updateTicket.getAssignedTo());
        existingTicket.setDescription(updateTicket.getDescription());
        existingTicket.setSubject(updateTicket.getSubject());
        existingTicket.setStatus(updateTicket.getStatus());
        return repo.save(existingTicket);
    }
    public List<Ticket> getAllTickets()
    {
        List<Ticket> tickets = repo.findAll();
        if(tickets.isEmpty())
        {
            throw new RuntimeException("Not Found");
        }
        return tickets;
    }
    public Ticket getTicketByid(Long id)
    {
        Optional<Ticket> ticket = repo.findById(id);
        if(!ticket.isPresent())
        {
            throw new RuntimeException("Not Found");
        }
        return ticket.get();
    }

}
