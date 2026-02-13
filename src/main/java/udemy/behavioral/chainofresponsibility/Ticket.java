package udemy.behavioral.chainofresponsibility;

import java.util.List;

public class Ticket {
    public String getProcessedBy() {
        return processedBy;
    }

    public void setProcessedBy(String processedBy) {
        this.processedBy = processedBy;
    }

    public enum Severity {HIGH,MID,LOW};

    public enum Status{Pending,Rejected,Approved}

    private List<String> comments;

    private Severity severity;

    private Status status;

    private String processedBy;

    public Ticket(List<String> comments, Severity severity, Status status) {
        this.comments = comments;
        this.severity = severity;
        this.status = Status.Pending;
    }

    public List<String> getComments() {
        return comments;
    }

    public void setComments(List<String> comments) {
        this.comments = comments;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "comments=" + comments +
                ", severity=" + severity +
                ", status=" + status +
                ", processedBy='" + processedBy + '\'' +
                '}';
    }
}
