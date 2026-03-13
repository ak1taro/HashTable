class ParkingLot {

    String[] spots;
    int size;

    ParkingLot(int size) {
        this.size = size;
        spots = new String[size];
    }

    int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }

    public int parkVehicle(String plate) {

        int index = hash(plate);

        while (spots[index] != null) {
            index = (index + 1) % size;
        }

        spots[index] = plate;
        return index;
    }

    public void exitVehicle(String plate) {

        for (int i = 0; i < size; i++) {
            if (plate.equals(spots[i])) {
                spots[i] = null;
                break;
            }
        }
    }
}