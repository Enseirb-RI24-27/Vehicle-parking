public abstract class Vehicle {
    private String name;

    public Vehicle(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "name='" + getName() + '\'' +
                '}';
    }

    public String getName() {
        return this.name;
    }

}
