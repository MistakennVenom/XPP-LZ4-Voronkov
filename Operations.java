import java.io.Serializable;
import java.util.*;

class MetroCardBank {
    private List<MetroCard> store = new ArrayList<>();
    public synchronized void addCard(MetroCard c) { store.add(c); }
    public synchronized MetroCard find(String id) {
        return store.stream().filter(c -> c.getSerNum().equals(id)).findFirst().orElse(null);
    }
}

abstract class CardOperation implements Serializable {
    public abstract String execute(MetroCardBank bank);
}

class AddCardOp extends CardOperation {
    private MetroCard card;
    public AddCardOp(MetroCard c) { this.card = c; }
    public String execute(MetroCardBank b) { b.addCard(card); return "Card registered"; }
}

class AddMoneyOp extends CardOperation {
    private String id; private double m;
    public AddMoneyOp(String id, double m) { this.id = id; this.m = m; }
    public String execute(MetroCardBank b) {
        MetroCard c = b.find(id);
        if (c != null) { c.setBalance(c.getBalance() + m); return "Success. New balance: " + c.getBalance(); }
        return "Card not found";
    }
}

class StopOp extends CardOperation {
    public String execute(MetroCardBank b) { return "Session closed"; }
}
