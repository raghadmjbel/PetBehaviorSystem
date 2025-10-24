
public class Cat extends Pet {
    private String type;

    public Cat(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }

    @Override
    public void play() {
        System.out.println(name + " is playing with a ball!");
    }

    public void purr() {
        System.out.println(name + " is purring...");
    }

    
}
