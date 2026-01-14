public class Main {
    public static void main(String[] args) {
        Parking myParking = new Parking();
        Car myCar = new Car("Twingo");
        Bike myBike = new Bike("velo");
        Motorbike myMotorBike = new Motorbike("moto");
        Tank myTank = new Tank("Leclerc");
        TrashBin myTrashBin = new TrashBin();
        myParking.add(myCar);
        myParking.add(myBike);
        myParking.add(myMotorBike);
        myParking.add(myTrashBin);
        myCar.getName();
        // myParking.add(myTank);
        System.out.println(myParking);
        CardinalPoint cardinalPoint = CardinalPoint.EAST;

    }
}