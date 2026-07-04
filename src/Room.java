import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 * @author Nishanth Pirakalathan
 */

public class Room {
  private int room_number; // The room number for this Room object
  private String room_type; // The room type for this Room object
  private boolean favourite; // Whether or not this Room is a favorite

  /**
   * Constructor for a Room object.
   * @param room_number The room number for this Room object
   * @param room_type The room type for this Room object
   */
  public Room(int room_number, String room_type) {
    this.room_number = room_number;
    this.room_type = room_type;
    this.favourite = false; // Initialize the favourite attribute to false by default
  }

  /**
   * Load Room objects from a JSON file.
   * @param filename The name of the JSON file to load from
   * @return A list of Room objects created from the JSON file
   */
  public static List<Room> loadRoomsFromJSON(String filename) {
    List<Room> rooms = new ArrayList<>();

    JSONParser parser = new JSONParser();

    try (FileReader reader = new FileReader(filename)) {
      Object obj = parser.parse(reader);

      JSONArray buildingArray = (JSONArray) obj;

      // Iterate through each building object in the JSON file
      for (Object buildingObj : buildingArray) {
        JSONObject building = (JSONObject) buildingObj;

        // Iterate through each floor object in the current building
        JSONArray floorArray = (JSONArray) building.get("floors");
        for (Object floorObj : floorArray) {
          JSONObject floor = (JSONObject) floorObj;

          // Iterate through each room object in the current floor
          JSONArray roomArray = (JSONArray) floor.get("rooms");
          for (Object roomObj : roomArray) {
            JSONObject roomData = (JSONObject) roomObj;

            // Get the room_number and room_type values from the current room object
            int room_number = ((Long) roomData.get("room_number")).intValue();
            String room_type = (String) roomData.get("room_type");

            // Create a new Room object with the retrieved values and add it to the list of rooms
            Room room = new Room(room_number, room_type);
            rooms.add(room);
          }
        }
      }

    } catch (IOException | ParseException e) {
      e.printStackTrace();
    }

    return rooms;
  }

  /**
   * Get the room number for this Room object.
   * @return The room number for this Room object
   */
  public int getRoomNumber() {
    return room_number;
  }

  /**
   * Get the room type for this Room object.
   * @return The room type for this Room object
   */
  public String getRoomType() {
    return room_type;
  }

  /**
   * Check if this Room is a favorite.
   * @return true if this Room is a favorite, false otherwise
   */
  public boolean isFavourite() {
    return favourite;
  }

  /**
   * Set whether or not this Room is a favorite.
   * @param favourite Whether or not this Room is a favorite
   */
  public void setFavourite(boolean favourite) {
    this.favourite = favourite;
  }
}
