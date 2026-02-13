package udemy.behavioral.chainofresponsibility;

public class Manager extends Employee {
    public Manager( TicketApprover ticketApprover) {
        super("Manager", ticketApprover);
    }

    @Override
    protected boolean processRequest(Ticket ticket) {
        switch (ticket.getSeverity()) {
            case Ticket.Severity.MID: {
                ticket.getComments().add("processed by manager");
                return true;
            }
            case Ticket.Severity.HIGH: {
                ticket.getComments().add("Manger comments added");
                return false;
            }
        }
        return false;
    }
}
