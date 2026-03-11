package com.example.ticket.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.example.ticket.model.Ticket;
import com.example.ticket.model.User;
import com.example.ticket.repository.TicketRepository;
import com.example.ticket.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketController(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    private User getConnectedUser(Authentication auth) {
        String email = (String) auth.getPrincipal();
        return userRepository.findByEmail(email).orElseThrow();
    }

    @GetMapping
    public List<Ticket> getMyTickets(Authentication auth) {
        User user = getConnectedUser(auth);
        return ticketRepository.findByUserId(user.getId());
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket, Authentication auth) {
        User user = getConnectedUser(auth);
        ticket.setUser(user);
         if (ticket.getStatus() == null){
            ticket.setStatus(Ticket.Status.EN_COURS);
         }
        return ticketRepository.save(ticket);
    }

    @PutMapping("/{id}")
    public Ticket updateTicket(@PathVariable Long id,
                                @RequestBody Ticket ticketDetails,
                                Authentication auth) {
        User user = getConnectedUser(auth);
        Ticket ticket = ticketRepository.findById(id).orElseThrow();

       
        if (!ticket.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Accès refusé");
        }

        ticket.setTitle(ticketDetails.getTitle());
        ticket.setDescription(ticketDetails.getDescription());
        ticket.setStatus(ticketDetails.getStatus());
        return ticketRepository.save(ticket);
    }

        
    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Long id, Authentication auth) {
        User user = getConnectedUser(auth);
        Ticket ticket = ticketRepository.findById(id).orElseThrow();

        
        if (!ticket.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Accès refusé");
        }

        ticketRepository.deleteById(id);
    }
}