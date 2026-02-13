package udemy.behavioral.chainofresponsibility;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        Ticket tk=new Ticket(new ArrayList(),Ticket.Severity.MID,Ticket.Status.Pending);
        getEmployeeChan().processTicket(tk);
        System.out.println(tk);
    }

    private static Employee getEmployeeChan()
    {
       Director dt= new Director(null);
       Manager mg= new Manager(dt);
       Clerk ck=new Clerk(mg);
       return ck;
    }
}
