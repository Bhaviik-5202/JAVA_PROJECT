import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

class Train {
    private int trainNumber;
    private String source, destination;
    private HashMap<String, Integer> coachSeats; // Stores available seats for each coach

    // Constructor
    public Train(int trainNumber, String source, String destination, HashMap<String, Integer> coachSeats) {
        this.trainNumber = trainNumber;
        this.source = source;
        this.destination = destination;
        this.coachSeats = coachSeats;
    }

    // Getter Methods
    public int getTrainNumber() { return trainNumber; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public HashMap<String, Integer> getCoachSeats() { return coachSeats; }

    // Method to display train details
    public void displayTrainInfo() {
        System.out.println("\nTrain Number: " + trainNumber + " | " + source + " ➝ " + destination);
        System.out.println("Available Seats: " + coachSeats);
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create train list with specific coaches
        HashMap<String, Integer> trainSeats1 = new HashMap<>();
        trainSeats1.put("S1", 72);
        trainSeats1.put("S2", 72);
        trainSeats1.put("B1", 72);
        trainSeats1.put("A1", 48);
        trainSeats1.put("H1", 24);

        Train train1 = new Train(17726, "Rajkot", "Mumbai", trainSeats1);

        HashMap<String, Integer> trainSeats2 = new HashMap<>();
        trainSeats2.put("S1", 60);
        trainSeats2.put("S2", 65);
        trainSeats2.put("B1", 50);
        trainSeats2.put("A1", 40);
        trainSeats2.put("H1", 20);

        Train train2 = new Train(17728, "Rajkot", "Mumbai", trainSeats2);

        List<Train> trains = Arrays.asList(train1, train2);

        

        // Display available trains
        System.out.println("Available Trains:");
        for (Train train : trains) {
            train.displayTrainInfo();
        }

        scanner.close();
    }
}
