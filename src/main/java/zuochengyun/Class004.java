package zuochengyun;

import java.util.LinkedList;
import java.util.Queue;

public class Class004 {
    private Queue<Pet> pets;

    public Class004() {
        pets = new LinkedList<Pet>();
    }

    public void add(Pet pet) {
        pets.add(pet);
    }

    public void pollAll() {

    }
}


 class Pet {
    private String type;

    public Pet(String type) {
        this.type = type;
    }

    public String getPetType() {
        return this.type;
    }
}

class Dog extends Pet {
    public Dog() {
        super("dog");
    }
}

class Cat extends Pet {
    public Cat() {
        super("cat");
    }
}
