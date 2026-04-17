public class VehicleFactoryCreator {
    public static TransportVehicle createVehicle(String type) {
        if (type.equalsIgnoreCase("car")) {
            return new CarVehicle();
        } else if (type.equalsIgnoreCase("bike")) {
            return new BikeVehicle();
        }
        return null;
    }
}
