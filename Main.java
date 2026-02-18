package oop.lsp;

public class Main {

    public static void makeBirdMove(Moveable bird) {
        bird.move();
    }

    public static void makeBirdFly(Flyable bird) {
        bird.fly();
    }

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow();
        Eagle eagle = new Eagle();
        Penguin penguin = new Penguin();
        Ostrich ostrich = new Ostrich();

        Moveable[] birds = { sparrow, eagle, penguin, ostrich };

        System.out.println(" - All birds moving -");

        for (Moveable bird : birds) {
            bird.move();
        }

        System.out.println("\n - Flyable used as Moveable -");

        makeBirdMove(sparrow);
        makeBirdMove(eagle);

        System.out.println("\n- Flying birds -");

        Flyable[] flyingBirds = { sparrow, eagle };

        for (Flyable bird : flyingBirds) {
            bird.fly();
        }

    }
}