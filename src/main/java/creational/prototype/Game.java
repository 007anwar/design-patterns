package creational.prototype;

public class Game implements Cloneable {
    private int id;
    private String name;
    private Membership membership;

    public Game(Game game) {
        this.id=game.id;
        this.name=game.name;
        this.membership=game.getMembership();
    }

    public Game() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    protected Game clone() throws CloneNotSupportedException {
        Game clone = (Game) super.clone();
       // clone.setMembership(new Membership());
        return clone;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", membership=" + membership +
                '}';
    }
}
