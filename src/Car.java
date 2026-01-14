public class Car extends Vehicle implements IParkable{
    public Car(final String name) {
        super(name);
    }

    @Override
    public void park() {
        System.out.println("je me gare");
    }

    @Override
    public void unpark() {

    }
}
