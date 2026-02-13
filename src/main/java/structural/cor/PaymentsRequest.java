package structural.cor;

import java.util.UUID;

public class PaymentsRequest {
    public UUID uuid;
    public boolean isFraud;
    public Float amount;
    public int from;
    public int to;

    public PaymentsRequest(UUID uuid, boolean isFraud, Float amount, int from, int to) {
        this.uuid = uuid;
        this.isFraud = isFraud;
        this.amount = amount;
        this.from = from;
        this.to = to;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public boolean isFraud() {
        return isFraud;
    }

    public void setFraud(boolean fraud) {
        isFraud = fraud;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public int getFrom() {
        return from;
    }

    public void setFrom(int from) {
        this.from = from;
    }

    public int getTo() {
        return to;
    }

    public void setTo(int to) {
        this.to = to;
    }
}
