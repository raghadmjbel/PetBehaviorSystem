import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private int age;
    private String email;
    private List<Pet> pets = new ArrayList<>();

    public User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public boolean adoptPet(Pet pet) {
        return pets.add(pet);
    }

    public void playWithPet() {
        for (Pet p : pets) {
            p.play();
        }
    }

    public void feedPet() {
        System.out.println(name + " is feeding pets...");
    }
}
