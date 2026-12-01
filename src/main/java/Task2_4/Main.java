package Task2_4;

public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog("Ричи");
        Cat cat = new Cat("Бакс");

        System.out.println(dog.getName());
        System.out.println(cat.getName());

        dog.run(150);
        dog.run(600);
        cat.run(150);
        cat.run(300);

        dog.swim(20);
        cat.swim(0);

        Dog dog2 = new Dog("Бобик");
        Cat cat2 = new Cat("Тигр");

        System.out.println(dog2.getName());
        System.out.println(cat2.getName());

        System.out.println("Всего животных: " + Animal.animalCount);
        System.out.println("Всего собак: " + Dog.dogCount);
        System.out.println("Всего котов: " + Cat.catCount);

        Bowl bowl = new Bowl(50);

        Cat[] cats = new Cat[2];
        cats[0] = cat2;
        cats[1] = cat;

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl, 30);
        }

        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].getName() + ": " + cats[i].isFull());
        }

        System.out.println("Остаток еды: " + bowl.getFood());

        Circle circle = new Circle(5, "Red", "Black");
        Rectangle rectangle = new Rectangle(5, 10, "Blue", "Black");
        Triangle triangle = new Triangle(3, 4, 5, "Green", "Black");

        System.out.println("\n--- Круг ---");
        circle.printInfo();

        System.out.println("\n--- Прямоугольник ---");
        rectangle.printInfo();

        System.out.println("\n--- Треугольник ---");
        triangle.printInfo();
    }
}