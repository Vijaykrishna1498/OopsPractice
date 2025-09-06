public class Main {
    public static void main(String[] args) {
        Person person = new Person("Alice", 30);
        Dog  dog = new Dog();
        Circle c = new Circle();
        Sqaure s = new Sqaure();
        Car c1 =  new Car();
        Bus b1 = new Bus();
        Guitar g = new Guitar();
        Drums d = new Drums();  

        g.play();
        d.play();
        c1.start();         
        c1.stop();
        b1.start(); 
        b1.stop();
                s.draw();
        c.draw();
                dog.bark();
        dog.eat();
        System.out.println(person);
    }
    
}
