package creational.prototype;

public class Test {
    public static void main(String[] args) throws CloneNotSupportedException {
        System.gc();
        Game game = new Game();
        game.setId(1);
        game.setName("PUBG");
        game.setMembership(new Membership());
        Game game2=game.clone();
        System.out.println(game2);
        System.out.println(game);
        Game game3=new Game(game);
        System.out.println(game3);

    }
}
