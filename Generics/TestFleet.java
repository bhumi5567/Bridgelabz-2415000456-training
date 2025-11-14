class Vehicle { public String toString() { return "Vehicle"; } }
class Truck extends Vehicle { public String toString() { return "Truck"; } }
class Bike extends Vehicle { public String toString() { return "Bike"; } }

class FleetManager<T extends Vehicle> {
    java.util.List<T> list = new java.util.ArrayList<>();
    void addVehicle(T vehicle) { list.add(vehicle); }
    void showFleet() { for (T v : list) System.out.println(v); }
}

class TestFleet {
    public static void main(String[] args) {
        FleetManager<Truck> ft = new FleetManager<>();
        ft.addVehicle(new Truck());
        ft.showFleet();

        FleetManager<Bike> fb = new FleetManager<>();
        fb.addVehicle(new Bike());
        fb.showFleet();
    }
}
