class Animal { public String toString() { return "Animal"; } }
class Dog extends Animal { public String toString() { return "Dog"; } }
class Cat extends Animal { public String toString() { return "Cat"; } }

class AnimalUtil {
    public static void printAnimals(java.util.List<? extends Animal> animals) {
        for (Animal a : animals) System.out.println(a);
    }

    public static void main(String[] args) {
        java.util.List<Dog> dogs = java.util.Arrays.asList(new Dog(), new Dog());
        java.util.List<Cat> cats = java.util.Arrays.asList(new Cat(), new Cat());
        printAnimals(dogs);
        printAnimals(cats);
    }
}
