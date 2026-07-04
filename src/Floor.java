import java.util.ArrayList;
import java.util.List;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 * @author Nishanth Pirakalathan
 */

public class Floor {
  private String floorNum; // The floor number
  private List<Room> rooms; // List of Room objects on this floor
  private List<Room> favouriteRooms; // List of favourite Room objects on this floor

  /**
   * Constructor for a Floor object.
   * @param floorNum The floor number for this Floor object
   */
  public Floor(String floorNum) {
    this.floorNum = floorNum;
    this.rooms = new ArrayList<>();
    this.favouriteRooms = new ArrayList<>();
  }

  /**
   * Parse Floor objects from a JSON object.
   * @param floorData The JSON object containing the floor data
   * @return A list of Floor objects created from the JSON object
   */
  public static List<Floor> parseFloors(JSONObject floorData) {
    List<Floor> floors = new ArrayList<>();

    // Iterate through each floor object in the JSON object
    for (Object floorObj : floorData.keySet()) {
      String floorName = (String) floorObj;
      JSONObject floor = (JSONObject) floorData.get(floorName);
      String floorNum = (String) floorName;

      Floor floorObject = new Floor(floorNum);

      // Iterate through each room object in the current floor
      for (Object roomObj : floor.keySet()) {
        String roomName = (String) roomObj;
        JSONObject roomData = (JSONObject) floor.get(roomName);

        // Get the room_number and room_type values from the current room object
        int room_number = Integer.parseInt((String) roomData.get("room_number"));
        String room_type = (String) roomData.get("room_type");

        // Create a new Room object with the retrieved values and add it to the list of rooms
        Room room = new Room(room_number, room_type);
        floorObject.addRoom(room);

        // Check if the room is a favorite
        if (room.isFavourite()) {
          floorObject.addFavouriteRoom(room);
        }
      }

      floors.add(floorObject);
    }

    return floors;
  }

  /**
   * Add a Room object to the list of rooms on this floor.
   * @param room The Room object to be added
   */
  public void addRoom(Room room) {
    rooms.add(room);
  }

  /**
   * Add a Room object to the list of favourite rooms on this floor.
   * @param room The Room object to be added
   */
  public void addFavouriteRoom(Room room) {
    favouriteRooms.add(room);
  }

  /**
   * Get the floor number for this Floor object.
   * @return The floor number for this Floor object
   */
  public String getFloorNum() {
    return floorNum;
  }

  /**
   * Get the list of Room objects on this floor.
   * @return The list of Room objects on this floor
   */
  public List<Room> getRooms() {
    return rooms;
  }

  /**
   * Get the list of favourite Room objects on this floor.
   * @return The list of favourite Room objects on this floor
   */
  public List<Room> getFavouriteRooms() {
    return favouriteRooms;
  }
}
