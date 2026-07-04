import java.util.ArrayList;
import java.util.List;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 * @author Hartej Randhawa
 */

public class Building {

    private String buildingName; // The name of the building
    private List<Floor> floors; // List of Floor objects in the building

    /**
     * Constructor for a Building object.
     *
     * @param buildingName The name of the building
     */
    public Building(String buildingName) {
        this.buildingName = buildingName;
        this.floors = new ArrayList<>();
    }

    /**
     * Parse Building objects from a JSON object.
     *
     * @param buildingData The JSON object containing the building data
     * @return A list of Building objects created from the JSON object
     */
    public static List<Building> parseBuildings(JSONObject buildingData) {
        List<Building> buildings = new ArrayList<>();

        // Iterate through each building object in the JSON object
        for (Object buildingObj : buildingData.keySet()) {
            String buildingName = (String) buildingObj;
            JSONObject building = (JSONObject) buildingData.get(buildingName);

            Building buildingObject = new Building(buildingName);

            // Iterate through each floor object in the current building
            JSONArray floorsArray = (JSONArray) building.get("floors");
            for (Object floorObj : floorsArray) {
                JSONObject floorData = (JSONObject) floorObj;

                // Get the floor number for the current floor object
                String floorNum = (String) floorData.get("floor_number");

                Floor floor = new Floor(floorNum);

                // Iterate through each room object in the current floor
                JSONArray roomsArray = (JSONArray) floorData.get("rooms");
                for (Object roomObj : roomsArray) {
                    JSONObject roomData = (JSONObject) roomObj;

                    // Get the room_number and room_type values from the current room object
                    int roomNumber = Integer.parseInt((String) roomData.get("room_number"));
                    String roomType = (String) roomData.get("room_type");

                    // Create a new Room object with the retrieved values and add it to the list of rooms
                    Room room = new Room(roomNumber, roomType);
                    floor.addRoom(room);

                    // Check if the room is a favorite
                    if (room.isFavourite()) {
                        floor.addFavouriteRoom(room);
                    }
                }

                buildingObject.addFloor(floor);
            }

            buildings.add(buildingObject);
        }

        return buildings;
    }
    /**

     Add a Floor object to the list of floors in this Building object.
     @param floor The Floor object to be added
     */
    public void addFloor(Floor floor) {
        floors.add(floor);
    }
    /**

     Get the name of this Building object.
     @return The name of this Building object
     */
    public String getBuildingName() {
        return buildingName;
    }
    /**

     Get the list of Floor objects in this Building object.
     @return The list of Floor objects in this Building object
     */
    public List<Floor> getFloors() {
        return floors;
    }
}
