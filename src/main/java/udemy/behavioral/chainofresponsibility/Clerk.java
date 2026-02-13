package udemy.behavioral.chainofresponsibility;

public class Clerk extends Employee{
    public Clerk( TicketApprover successor) {
        super("Clerk", successor);
    }

    @Override
    protected boolean processRequest(Ticket ticket) {
        if(ticket.getSeverity().equals(Ticket.Severity.LOW)) {
            ticket.getComments().add("Processed by clerk");
            return true;
        }else {
            ticket.getComments().add("Clerk comments added");
        return false;
        }
    }
}
