package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@EqualsAndHashCode
@ToString
@Getter
@Setter

public abstract class User implements Comparable<User> {
    protected String id;
    protected String name;
    protected Gender gender;

    private static int nextID = 1;

    public User(String name, Gender gender) {
        this.id = String.format("04d",nextID++);  //this makes it auto increase
        this.name = name;
        this.gender = gender;
    }

    public void createTicket(String title, String context) {
        //TODO: update when the Ticket class and the ticket queue are created done
        Ticket ticket = new Ticket(title,context, name);
        TicketSystem.openedTickets.add(ticket);

    }

    @Override
    public int compareTo(User o) {
        return this.id.compareTo(o.id);
    }

    public enum Gender{
        FEMALE, MALE
    }
}
