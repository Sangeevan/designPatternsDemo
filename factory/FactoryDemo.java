public class FactoryDemo {
    public static void main(String[] args) {
        TransportVehicle v1 = VehicleFactoryCreator.createVehicle("car");
        v1.move();

        TransportVehicle v2 = VehicleFactoryCreator.createVehicle("bike");
        v2.move();
    }
}
