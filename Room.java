package Hotel_Booking_Management_System;

public class Room {

    private final int number;
    private final int availableBeds;
    private boolean isAvailable;

    public Room(int number, int availableBeds) {
        this.number = number;
        this.availableBeds = availableBeds;
        this.isAvailable = true;
    }

    public int getNumber(){
        return number;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return String.format("""
                Room(%d): %d beds, availability: %b""", number, availableBeds, isAvailable);
    }
}
