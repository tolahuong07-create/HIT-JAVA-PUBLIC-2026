package Bai1;

import java.util.ArrayList;

public class VehicleServiceImpl {
    private ArrayList<Vehicle> vehicles;

    public VehicleServiceImpl(ArrayList<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }


}
