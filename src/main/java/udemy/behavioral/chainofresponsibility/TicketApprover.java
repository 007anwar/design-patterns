package udemy.behavioral.chainofresponsibility;

public interface TicketApprover {
     void processTicket(Ticket ticket);

     String getApprover();
}
