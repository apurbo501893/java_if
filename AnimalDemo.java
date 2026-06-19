interface Animal{
    void bark();
}
class Dog implements Animal{
    @Override
    public void bark(){
        System.out.println("Dog is barking");
    }
}


public class AnimalDemo {
    public static void main(String[] args) {
            Animal a1 = new Dog();
            a1.bark();
    }
}
