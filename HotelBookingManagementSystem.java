package Hotel_Booking_Management_System;

import java.util.Scanner;

public class HotelBookingManagementSystem {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        RoomService roomService = new RoomService();
        boolean status = true;

        while (status){

            System.out.println("""
                    -------------------------------- Hotel Booking --------------------------------
                    1. Book a room
                    2. Cancel booking
                    3. Show Available Rooms
                    4. Create room
                    5. Exit""");
            System.out.print("Choose an operation: ");

            try {

                int choice = scanner.nextInt();

                switch (choice){
                    case 1:
                        System.out.print("Enter room number: ");
                        int numberToBook = scanner.nextInt();
                        System.out.println("============================================");
                        System.out.print("Server: ");
                        roomService.bookRoom(numberToBook);
                        System.out.println("===================================================");
                        break;

                    case 2:
                        System.out.print("Enter room number: ");
                        int numberToCancel = scanner.nextInt();
                        System.out.println("===================================================");
                        System.out.print("Server: ");
                        roomService.cancelRoom(numberToCancel);
                        System.out.println("===================================================");
                        break;

                    case 3:
                        System.out.println("===================================================");
                        System.out.println("Server: ");
                        roomService.getAllAvailableRooms();
                        System.out.println("===================================================");
                        break;

                    case 4:
                        System.out.print("Enter room number: ");
                        int roomNumber = scanner.nextInt();
                        System.out.print("Enter room bed numbers: ");
                        int roomBeds = scanner.nextInt();
                        Room room = new Room(roomNumber, roomBeds);
                        System.out.println("===================================================");
                        System.out.print("Server: ");
                        roomService.createRoom(room);
                        System.out.println("===================================================");
                        break;

                    case 5:
                        status = false;
                        System.out.println("===================================================");
                        System.out.print("Server: ");
                        System.out.println("Good Bye!");
                        System.out.println("===================================================");
                        break;

                    default:
                        System.out.println("===================================================");
                        System.out.print("Server: ");
                        System.out.println("Choose from the provided numbers only!");
                        System.out.println("===================================================");
                }

            }catch (Exception e){
                System.out.print("Error: ");
                System.out.println("Enter a valid number");
                scanner.nextLine();
            }

        }

        scanner.close();

    }

}
