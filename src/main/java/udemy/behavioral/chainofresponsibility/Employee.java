package udemy.behavioral.chainofresponsibility;

public abstract class Employee implements TicketApprover{
    private String role;
    private TicketApprover successoor;
    public Employee(String role,TicketApprover ticketApprover) {
        this.role = role;
        this.successoor=ticketApprover;
    }

    @Override
    public String getApprover() {
        return this.role;
    }

    protected abstract boolean processRequest(Ticket ticket);


    @Override
    public void processTicket(Ticket ticket) {
        if(!processRequest(ticket) && successoor!=null )
            successoor.processTicket(ticket);
    }
}
