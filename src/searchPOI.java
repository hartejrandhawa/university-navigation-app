import java.io.FileReader;
import java.util.Scanner;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

/**
 * @author Nishanth Pirakalathan
 * @version 1 (backend, generic data parsing flow)
 * This class provides a Java program that allows users to search for POIs
 * information by room number in a JSON file.
 */
public class searchPOI {
    /**
     * The main method that is executed when the program is run.
     *
     * @param args Command-line arguments (not used in this program).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the room number to search: ");
        String roomNumber = sc.nextLine();

        JSONParser parser = new JSONParser();
        try {
            // Parsing the JSON file
            Object obj = parser.parse(new FileReader("roomData.json"));
            JSONObject floors = (JSONObject) obj;

            // Looping through the floors
            for (Object buildingObj : floors.keySet()) {
                JSONObject building = (JSONObject) floors.get(buildingObj);

                // Looping through the floors
                for (Object floorObj : floors.keySet()) {
                    JSONObject floor = (JSONObject) floors.get(floorObj);

                    // Looping through the rooms in the floor
                    for (Object roomObj : floor.keySet()) {
                        JSONObject room = (JSONObject) floor.get(roomObj);

                        // Checking if the room number matches the search term
                        String currentRoomNumber = (String) room.get("room_number");
                        if (currentRoomNumber.equals(roomNumber)) {
                            // If the room number matches, print out the room information
                            String roomType = (String) room.get("room_type");
                            System.out.println("Room number: " + currentRoomNumber);
                            System.out.println("Room type: " + roomType);
                            System.out.println("Floor number: " + floorObj);
                            return; // Stop searching after finding the first match
                        }
                    }
                }
            }
            System.out.println("Room number not found.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
