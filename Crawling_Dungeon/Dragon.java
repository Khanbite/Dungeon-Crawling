// Dragon enemy subclass

// TODO: Extend Enemy

public class Dragon extends Enemy{
    // TODO: Create constructor (call super)
    public Dragon() {
        super(200, 35, "Dragon");
    }

    // TODO: Implement update()
    @Override
    public void update() {
        System.out.println("Dragon sits happily atop its pile of gold!");
    }

    // TODO: Implement attack()
    public void attack() {
        System.out.println("Dragon bares its teeth, launching fire at you for " + damage + " damage!");
    }
}
