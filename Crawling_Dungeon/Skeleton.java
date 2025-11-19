// Skeleton enemy subclass

// TODO: Extend Enemy

public class Skeleton extends Enemy{
    // TODO: Create constructor (call super)
    public Skeleton() {
        super(30, 9, "Skeleton");
    }

    // TODO: Implement update()
    @Override
    public void update() {
        System.out.println("Skeleton dusts his its bones off!");
    }

    // TODO: Implement attack()
    @Override
    public void attack() {
        System.out.println("Skeleton swings its sword wildly at you for " + damage + " damage!");
    }
}
