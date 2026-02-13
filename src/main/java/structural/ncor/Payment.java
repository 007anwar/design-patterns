package structural.ncor;

public class Payment {
    private Long id;
    private Double amount;
    private Long to;
    private Long from;

    public Payment(Long id, Double amount, Long to, Long from) {
        this.id = id;
        this.amount = amount;
        this.to = to;
        this.from = from;
    }

    public Long getId() {
        return id;
    }

    public Double getAmount() {
        return amount;
    }

    public Long getTo() {
        return to;
    }

    public Long getFrom() {
        return from;
    }
}
