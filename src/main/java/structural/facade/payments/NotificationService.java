package structural.facade.payments;

public class NotificationService {
    public void notifyUser(String email,String tnxId){
        System.out.println("Notifying user....");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Notification send to user.....");
    }
}
