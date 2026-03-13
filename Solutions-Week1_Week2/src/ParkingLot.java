import java.util.*;

class ParkingLot {

    static class Spot {
        String license;
        long entryTime;
    }

    private Spot[] table;
    private int size;

    public ParkingLot(int capacity) {
        table = new Spot[capacity];
        size = capacity;
    }

    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }

    public void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index] != null) {
            index = (index + 1) % size;
            probes++;
        }

        table[index] = new Spot();
        table[index].license = plate;
        table[index].entryTime = System.currentTimeMillis();

        System.out.println("Parked at spot " + index + " probes: " + probes);
    }

    public void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index] != null) {

            if (table[index].license.equals(plate)) {

                long duration = System.currentTimeMillis() - table[index].entryTime;
                table[index] = null;

                System.out.println("Vehicle exited. Duration: " + duration / 60000 + " minutes");
                return;
            }

            index = (index + 1) % size;
        }
    }

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot(500);

        lot.parkVehicle("ABC1234");
        lot.parkVehicle("ABC1235");

        lot.exitVehicle("ABC1234");
    }
}