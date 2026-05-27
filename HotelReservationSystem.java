import java.util.Scanner;

class Room {
    int roomNumber;
    boolean booked;

    Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.booked = false;
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Room[] rooms = new Room[5];

        for (int i = 0; i < rooms.length; i++) {
            rooms[i] = new Room(i + 1);
        }

        int choice;

        do {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Room r : rooms) {
                        System.out.println("Room " + r.roomNumber +
                                (r.booked ? " - Booked" : " - Available"));
                    }
                    break;

                case 2:
                    System.out.print("Enter room number to book: ");
                    int bookRoom = sc.nextInt();

                    if (!rooms[bookRoom - 1].booked) {
                        rooms[bookRoom - 1].booked = true;
                        System.out.println("Room booked successfully.");
                    } else {
                        System.out.println("Room already booked.");
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel booking: ");
                    int cancelRoom = sc.nextInt();

                    if (rooms[cancelRoom - 1].booked) {
                        rooms[cancelRoom - 1].booked = false;
                        System.out.println("Booking cancelled.");
                    } else {
                        System.out.println("Room was not booked.");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}