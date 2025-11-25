package lab8_task2;

public class Main {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[6];

        zoo[0] = new Fish("Leonardo", 10, 5, "yellow");
        zoo[1] = new Blowfish("Michelangelo", 13, 8, "green", 10);
        zoo[2] = new Mammal("Rafael", 15, 9, "carnivora");
        zoo[3] = new Dog("Donatelo", 18, 9, "canidae", "german shepherd");
        zoo[4] = new Bird("Splinter", 19, 23, "red");
        zoo[5] = new Pigeon("Casy", 23, 34, "brown", "Rock Pigeon");

        System.out.println("=== move() on all Animal objects (AnimalMove) ===");
        for (Animal animal : zoo) {
            animal.move();
        }

        System.out.println();
        System.out.println("=== AnimalName.name() for all Animal objects ===");
        for (Animal animal : zoo) {
            AnimalName.name(animal.getName());
        }

        System.out.println();
        System.out.println("=== sleep() on AnimalBehavior array ===");
        AnimalBehavior[] behaviors = new AnimalBehavior[3];
        behaviors[0] = new Dog("Rex", "german shepherd");
        behaviors[1] = new Pigeon("Blue", "Rock Dove");
        behaviors[2] = new Blowfish("Bubbles", 5);

        for (AnimalBehavior behavior : behaviors) {
            behavior.sleep();
        }
    }
}
