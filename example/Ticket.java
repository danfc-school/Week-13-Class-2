package org.example;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor // for textIO
@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Ticket {
    private String id;
    private String title;
    private String detail;
    private String creator;
    private LocalDateTime createdTime;
    private Status status;
    private String technician;

    private static int nextId = 1;

    public Ticket(String title, String detail, String creator) {
        this.id = String.format("%04d", nextId++);
        this.title = title;
        this.detail = detail;
        this.creator = creator;
        this.createdTime = LocalDateTime.now();
        this.status = Status.OPEN;
        this.technician = "";
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public enum Status {
        OPEN, PROCESSING, CLOSED
    }
}
