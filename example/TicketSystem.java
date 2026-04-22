package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class TicketSystem {
    public static Deque<Ticket> openedTickets;
    public static List<Ticket> completedTickets;

    public static void initializeTickets(String path) {
        //textIO
        String openedTicketPath = path + "/openedTicket.csv";
        File file = new File(openedTicketPath);
        openedTickets = new LinkedList<>();


       try (Scanner scanner = new Scanner(file)) {
           while(scanner.hasNext()) {
               String line = scanner.nextLine();
               String[] elements = line.split(",");
               String id = elements[0];
               String name = elements[1];

               Ticket Ticket = new Ticket(id, name, ...)
               openedTickets.add(ticket);
               //TODO: Update the nextId of Ticket class based on the id of the last openedTicket
           }
    } catch (FileNotFoundException e) {
        throw new RuntimeException(e);
    }catch(IOException e){
           throw new RuntimeException();
       }
}
//textIO will be on he final exam projet but isnt here

}
