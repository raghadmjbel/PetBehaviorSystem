
public class Dog extends Pet {
    private String size;

    public Dog(String name, String size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }

    @Override
    public void play() {
        System.out.println(name + " is fetching a stick!");
    }

    public void climbTree() {
        System.out.println(name + " tried to climb a tree but failed!");
    }
}
    

