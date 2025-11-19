// Slime enemy subclass

// TODO: Extend Enemy

public class Slime extends Enemy{
    // TODO: Create constructor
    public Slime() {
        super(100, 4, "Slime");
    }

    // TODO: Implement update()
    @Override
    public void update() {
        System.out.println("Slime bounces aggressively!");
    }

    // TODO: Implement attack()
    @Override
    public void attack() {
        System.out.println("Slime flings its body at you, dealing " + damage + " damage!");
    }
}

