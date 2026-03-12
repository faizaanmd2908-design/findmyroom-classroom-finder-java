import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, ArrayList<String>> data = RoomData.getFreeRoomsData();
        HashMap<String, Integer> roomCapacity = RoomData.getRoomCapacity();

        Stack<String> recentSearches = new Stack<>();
        Queue<String> waitingList = new LinkedList<>();

        System.out.println("\n=== Campus Classroom Availability Finder Tool ===");

        while (true) {
            System.out.println("\n1. Search Free Classrooms");
            System.out.println("2. View Recent Search");
            System.out.println("3. Undo Last Search");
            System.out.println("4. View Waiting List");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Cluster (1-4): ");
                    int cluster = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Day (Monday-Saturday): ");
                    String day = sc.nextLine();

                    System.out.print("Enter Hour (1-8): ");
                    int hour = sc.nextInt();
                    sc.nextLine();

                    String key = cluster + "-" + day + "-" + hour;

                    // Stack stores recent searches
                    recentSearches.push(key);

                    if (!data.containsKey(key)) {
                        System.out.println("\nNo free classrooms found.");

                        // Queue stores waiting requests
                        waitingList.offer("Cluster " + cluster + ", Day " + day + ", Hour " + hour);
                        System.out.println("Request added to waiting list.");
                    } else {
                        ArrayList<String> rooms = data.get(key);

                        System.out.println("\nAvailable Classrooms:\n");

                        for (int i = 0; i < rooms.size() && i < 3; i++) {
                            String room = rooms.get(i);
                            int capacity = roomCapacity.get(room);

                            System.out.println("Room " + room + " - Capacity " + capacity);
                        }
                    }
                    break;

                case 2:
                    if (recentSearches.isEmpty()) {
                        System.out.println("\nNo recent searches found.");
                    } else {
                        System.out.println("\nMost Recent Search: " + recentSearches.peek());
                    }
                    break;

                case 3:
                    if (recentSearches.isEmpty()) {
                        System.out.println("\nNo search to undo.");
                    } else {
                        System.out.println("\nRemoved Search: " + recentSearches.pop());
                    }
                    break;

                case 4:
                    if (waitingList.isEmpty()) {
                        System.out.println("\nWaiting list is empty.");
                    } else {
                        System.out.println("\nWaiting List Requests:");
                        for (String request : waitingList) {
                            System.out.println(request);
                        }
                    }
                    break;

                case 5:
                    System.out.println("\nExiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }
        }
    }
}