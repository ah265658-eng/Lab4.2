package trans;

public class Dog {
    static int number = 1;
    private boolean alive = true;

    void die() {
        System.out.println("Погибла собака " + number++);
        alive = false;
    }
}
