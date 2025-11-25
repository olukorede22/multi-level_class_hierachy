package lab7_task2;

public class Main {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[6];


        zoo[0] = new Fish("Bubbly", 10, 5, "yellow");
        zoo[1] = new Blowfish("Spike", 13, 8, "green", 10);
        zoo[2] = new Mammal("Luna", 15, 9, "carnivora");
        zoo[3] = new Dog("Max", 18, 9, "canidae", "Golden Retriever");
        zoo[4] = new Bird("Skye", 19, 23, "red");
        zoo[5] = new Pigeon("Pebbles", 23, 34, "brown", "Rock Pigeon");

        for (Animal animal : zoo) {
            System.out.println(animal);
            System.out.println(  animal.getVoice());
            System.out.println();
        }

        System.out.println();

        zoo[0].eat("corn");
        zoo[1].eat("bread");
        zoo[2].eat("meat");
        zoo[3].eat("bond");
        zoo[4].eat("seeds");
        zoo[5].eat("peaces of bread");

        System.out.println();

        ((Fish) zoo[0]).swim();
        ((Blowfish) zoo[1]).puffUp();
        ((Mammal) zoo[2]).hunt();
        ((Dog) zoo[3]).bark();
        ((Bird) zoo[4]).fly();
        ((Pigeon) zoo[5]).coo();


    }
}