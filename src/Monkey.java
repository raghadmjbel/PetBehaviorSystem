
public class Monkey extends Pet {
    public Monkey(String name) {
        this.name = name;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Oo-oo-aa-aa!");
    }

    @Override
    public void play() {
        System.out.println(name + " is swinging on trees!");
    }

    public void fetch() {
        System.out.println(name + " fetched a banana!");
    }   
}
