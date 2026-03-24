package Hotel_Booking_Management_System;

import java.util.ArrayList;

public class RoomService {

    private final ArrayList<Room> rooms = new ArrayList<>();

    public void getAllAvailableRooms(){
        if (rooms.isEmpty()){
            System.out.println("No rooms yet");
            return;
        }

        long x = rooms.stream().filter(Room::isAvailable).count();
        if (x != 0) {
            rooms.stream().filter(Room::isAvailable).forEach(System.out::println);
            return;
        }

        System.out.println("No available rooms right now!");
    }

    public void createRoom(Room room){

        if (room != null) {
            if (!isRoomExist(room.getNumber())){
                rooms.add(room);
                System.out.println("Room added successfully");
                return;
            }

            System.out.println("Room already Exists");
            return;
        }

        System.out.print("Error: ");
        System.out.println("Enter the room info...");
    }

    public void bookRoom(int number){
        if (isRoomExist(number)) {
                if (isRoomAvailable(number)) {
                    rooms.stream().filter(room -> room.getNumber() == number).findFirst().ifPresent(r -> r.setAvailable(false));
                    System.out.println("Successfully booked");
                    return;
                }

            System.out.println("Room is not available (Already booked)");
                return;
        }

        System.out.println("This room number doesn't exist");
    }

    public void cancelRoom(int number){

        if (isRoomExist(number)){
            if (!isRoomAvailable(number)) {
                rooms.stream().filter(room -> room.getNumber() == number).findFirst().ifPresent(room -> room.setAvailable(true));
                System.out.println("Room cancelled successfully");
                return;
            }

            System.out.println("Room already available and didn't be booked");
            return;
        }

        System.out.println("Room doesn't exist");

    }

    public boolean isRoomExist(int number){
        return rooms.stream().anyMatch(room -> room.getNumber() == number);
    }

    public boolean isRoomAvailable(int number){
        return rooms.stream().anyMatch(room -> room.getNumber() == number && room.isAvailable());
    }


}
