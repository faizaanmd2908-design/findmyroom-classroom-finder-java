import java.util.ArrayList;
import java.util.HashMap;

public class RoomData {

    public static ArrayList<Room> getAllRooms() {
        ArrayList<Room> rooms = new ArrayList<>();

        rooms.add(new Room("401", 40));
        rooms.add(new Room("402", 45));
        rooms.add(new Room("403", 50));
        rooms.add(new Room("405", 60));
        rooms.add(new Room("406", 65));
        rooms.add(new Room("407", 70));

        return rooms;
    }

    public static HashMap<String, ArrayList<String>> getFreeRoomsData() {
        HashMap<String, ArrayList<String>> data = new HashMap<>();

        data.put("1-Wednesday-7", makeList("401", "402", "405", "406", "407"));
        data.put("1-Wednesday-8", makeList("401", "402", "405", "406", "407"));

        data.put("1-Thursday-5", makeList("401", "402", "403", "405", "406", "407"));
        data.put("1-Thursday-6", makeList("401", "402", "403", "405", "406", "407"));

        data.put("1-Friday-5", makeList("401", "403", "405", "406", "407"));
        data.put("1-Friday-6", makeList("401", "403", "405", "406", "407"));

        data.put("1-Saturday-5", makeList("401", "402", "403", "405", "406", "407"));
        data.put("1-Saturday-6", makeList("401", "402", "403", "405", "406", "407"));

        data.put("2-Monday-7", makeList("401", "402", "403", "405", "406"));
        data.put("2-Monday-8", makeList("401", "402", "403", "405", "406"));

        data.put("2-Wednesday-7", makeList("401", "402", "405", "406", "407"));
        data.put("2-Wednesday-8", makeList("401", "402", "405", "406", "407"));

        data.put("2-Thursday-7", makeList("401", "402", "403", "405", "406", "407"));
        data.put("2-Thursday-8", makeList("401", "402", "403", "405", "406", "407"));

        data.put("2-Friday-3", makeList("401", "402", "403", "405", "406", "407"));
        data.put("2-Friday-4", makeList("401", "402", "403", "405", "406", "407"));

        data.put("3-Tuesday-7", makeList("401", "403", "405", "406", "407"));
        data.put("3-Tuesday-8", makeList("401", "403", "405", "406", "407"));

        data.put("3-Thursday-5", makeList("401", "402", "403", "405", "406", "407"));
        data.put("3-Thursday-6", makeList("401", "402", "403", "405", "406", "407"));

        data.put("3-Friday-3", makeList("401", "402", "403", "405", "406", "407"));
        data.put("3-Friday-4", makeList("401", "402", "403", "405", "406", "407"));

        data.put("3-Saturday-5", makeList("401", "402", "403", "405", "406", "407"));
        data.put("3-Saturday-6", makeList("401", "402", "403", "405", "406", "407"));

        data.put("4-Monday-5", makeList("401", "403", "405", "406"));
        data.put("4-Monday-6", makeList("401", "403", "405", "406"));

        data.put("4-Wednesday-3", makeList("401", "403", "405", "406", "407"));
        data.put("4-Wednesday-4", makeList("401", "403", "405", "406", "407"));

        data.put("4-Thursday-3", makeList("401", "403", "406", "407"));
        data.put("4-Thursday-4", makeList("401", "403", "406", "407"));

        data.put("4-Friday-7", makeList("401", "402", "405", "406", "407"));
        data.put("4-Friday-8", makeList("401", "402", "405", "406", "407"));

        return data;
    }

    private static ArrayList<String> makeList(String... rooms) {
        ArrayList<String> list = new ArrayList<>();
        for (String room : rooms) {
            list.add(room);
        }
        return list;
    }

    public static HashMap<String, Integer> getRoomCapacity() {
        HashMap<String, Integer> capacity = new HashMap<>();

        capacity.put("401", 40);
        capacity.put("402", 45);
        capacity.put("403", 50);
        capacity.put("405", 60);
        capacity.put("406", 65);
        capacity.put("407", 70);

        return capacity;
    }
}