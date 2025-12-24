import java.util.*;

class Train {
    int trainNumber;
    String name;
    String source;
    String destination;
    int totalSeats;
    int availableSeats;

    Train(int trainNumber, String name, String source, String destination, int totalSeats) {
        this.trainNumber = trainNumber;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    void displayTrainInfo() {
        System.out.println("Train Number: " + trainNumber);
        System.out.println("Train Name: " + name);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Available Seats: " + availableSeats + "/" + totalSeats);
    }
}

class Passenger {
    String name;
    int age;
    String contact;

    Passenger(String name, int age, String contact) {
        this.name = name;
        this.age = age;
        this.contact = contact;
    }
}

class Ticket {
    int ticketNumber;
    Train train;
    Passenger passenger;
    int seatNumber;

    Ticket(int ticketNumber, Train train, Passenger passenger, int seatNumber) {
        this.ticketNumber = ticketNumber;
        this.train = train;
        this.passenger = passenger;
        this.seatNumber = seatNumber;
    }

    void displayTicketInfo() {
        System.out.println("Ticket Number: " + ticketNumber);
        System.out.println("Train: " + train.name);
        System.out.println("Passenger: " + passenger.name);
        System.out.println("Seat Number: " + seatNumber);
    }
}

class BookingSystem {
    List<Train> trains = new ArrayList<>();
    List<Ticket> tickets = new ArrayList<>();
    int ticketCounter = 1;

    void addTrain(Train train) {
        trains.add(train);
    }

    Train searchTrain(String source, String destination) {
        for (Train train : trains) {
            if (train.source.equals(source) && train.destination.equals(destination)) {
                return train;
            }
        }
        return null;
    }

    boolean checkAvailability(Train train) {
        return train.availableSeats > 0;
    }

    Ticket bookTicket(Train train, Passenger passenger) {
        if (checkAvailability(train)) {
            Ticket ticket = new Ticket(ticketCounter++, train, passenger, train.totalSeats - train.availableSeats + 1);
            tickets.add(ticket);
            train.availableSeats--;
            return ticket;
        }
        return null;
    }

    boolean cancelTicket(int ticketNumber) {
        for (Ticket ticket : tickets) {
            if (ticket.ticketNumber == ticketNumber) {
                ticket.train.availableSeats++;
                tickets.remove(ticket);
                return true;
            }
        }
        return false;
    }
}

public class TrainBookingApp {
    public static void main(String[] args) {
        BookingSystem bookingSystem = new BookingSystem();

        // Adding some trains
        bookingSystem.addTrain(new Train(101, "Express Train", "City A", "City B", 100));
        bookingSystem.addTrain(new Train(102, "Fast Train", "City A", "City C", 50));

        Scanner scanner = new Scanner(System.in);

        // Simulating booking process
        System.out.println("Enter source:");
        String source = scanner.nextLine();
        System.out.println("Enter destination:");
        String destination = scanner.nextLine();

        Train train = bookingSystem.searchTrain(source, destination);
        if (train != null) {
            train.displayTrainInfo();

            if (bookingSystem.checkAvailability(train)) {
                System.out.println("Enter passenger name:");
                String name = scanner.nextLine();
                System.out.println("Enter passenger age:");
                int age = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                System.out.println("Enter contact number:");
                String contact = scanner.nextLine();

                Passenger passenger = new Passenger(name, age, contact);
                Ticket ticket = bookingSystem.bookTicket(train, passenger);

                if (ticket != null) {
                    System.out.println("Ticket booked successfully!");
                    ticket.displayTicketInfo();
                } else {
                    System.out.println("Failed to book ticket. No available seats.");
                }
            } else {
                System.out.println("No available seats on this train.");
            }
        } else {
            System.out.println("No train found for the given source and destination.");
        }

        scanner.close();
    }
}



 /*
 *  Enter source: City A
 *  Enter destination: City B
 * 
 * 
 *  Train Number: 101
 *  Train Name: Express Train
 *  Source: City A
 *  Destination: City B
 *  Available Seats: 100/100
 * 
 * 
 *  Enter passenger name: BHAVIIK
 *  Enter passenger age: 18
 *  Enter contact number: 63537***57
 * 
 * 
 *  Ticket booked successfully!
 *  Ticket Number: 1
 *  Train: Express Train
 *  Passenger: BHAVIIK
 *  Seat Number: 1

 */
