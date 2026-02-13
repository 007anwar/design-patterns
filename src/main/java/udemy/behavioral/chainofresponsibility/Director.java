package udemy.behavioral.chainofresponsibility;

public class Director extends Employee {
    public Director(TicketApprover ticketApprover) {
                super("Director", ticketApprover);
    }

    @Override
    protected boolean processRequest(Ticket ticket) {
        switch (ticket.getSeverity()) {
            case Ticket.Severity.HIGH: {
                ticket.getComments().add("Processed by director");
                return true;
            }
        }
        return false;
    }
}
