package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Technician  extends User{
    private List<Ticket> onGoingTickets;

    public Technician(String name, Gender gender, List<Ticket> onGoingTickets) {
        super(name, gender);
        this.onGoingTickets = new ArrayList<>();
    }
    public void fetchTicket() {
        //TODO: Update after the ticket queue is created done
        Ticket ticket = TicketSystem.openedTickets.poll();
        ticket.setTechnician(this.name);
        onGoingTickets.add(ticket);
    }
    public void closedTicket(Ticket ticket) {
        //TODO: Update after the completeTicket is created done
        ticket.setStatus(Ticket.Status.CLOSED);
        onGoingTickets.remove(ticket);
        TicketSystem.completedTickets.add(ticket);
    }
    public void reassignTo(Ticket ticket, Technician technician) {
        onGoingTickets.remove(ticket);
        technician.onGoingTickets.add(ticket);
        //TODO: Update the technician filled of the ticket after the ticket class is created done
        ticket.setTechnician(technician.name);
    }
    public List<Ticket> searchCompleted(String keyword) {
        List<Ticket> results = new ArrayList<>();
        //TODO; Update after the completeTicket is created done
        for(Ticket ticket : TicketSystem.completedTickets){
            if(ticket.getTitle().toLowerCase().contains(keyword.toLowerCase())){
                results.add(ticket);
            }
        }

        return results;
        /*
        TicketSystem.completedTickets.stream()
                    .filter(Ticket -> ticket.getTitle().toLowerCase().contains(keyword.toLowercase()))
                    .toList();
         */
    }
 }
