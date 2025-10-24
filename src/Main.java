public class Main {
    public static void main(String[] args) {
        User user = new User("Raghad", 22, "raghad@example.com");

        Cat cat = new Cat("Mimi", "Persian");
        Dog dog = new Dog("Rocky", "Large");
        Monkey monkey = new Monkey("George");

        user.adoptPet(cat);
        user.adoptPet(dog);
        user.adoptPet(monkey);

        user.playWithPet();

        IMovable walk = new WalkingOnFour();
        IMovable jump = new Jumping();
        walk.move();
        jump.move();

        IFeedable eatBanana = new EatBanana();
        IFeedable eatDry = new EatDryFood();
        eatBanana.eat();
        eatDry.eat();
    }
}
