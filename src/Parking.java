import java.util.ArrayList;
import java.util.List;

public class Parking {
    private List<IParkable> vehicles = new ArrayList<>();

    public void add(IParkable vehicle) {
        this.vehicles.add(vehicle);
        vehicle.park();
        System.out.println(vehicle.getName());
    }

    @Override
    public String toString() {
        return "Parking{" +
                "vehicles=" + vehicles +
                '}';
    }
}
