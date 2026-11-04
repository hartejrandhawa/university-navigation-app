// import necessary libraries
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.net.*;
import java.io.*;

/**
 * Weather API Handler class
 */
public class Weather {
    // OpenWeatherMap api key, read from the environment so it is never committed
    // to the repo. Set it before running: export OPENWEATHER_API_KEY=...
    private static final String API_KEY = System.getenv("OPENWEATHER_API_KEY");
    // date, weather, and description private variables
    private String date, weather, weatherDesc;
    // temperatuere private variable
    private double temp;

    /**
     * constructor method for weather`
     */
    public Weather() {

        // set date to current date
        LocalDateTime curDate = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.date = curDate.format(formatter);

        // no key set: skip the weather request instead of sending a bad one
        if (API_KEY == null || API_KEY.isEmpty()) {
            return;
        }

        // declare Westrern University's latidude and longitude
        double lat = 43.00, lon = -81.27;

        try {
            URL apiUrl = new URL("https://api.openweathermap.org/data/2.5/weather?lat=" + lat + "&lon=" + lon + "&appid=" + API_KEY);
            HttpURLConnection connection = (HttpURLConnection) apiUrl.openConnection();
            // get response header
            connection.setRequestMethod("GET");
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line = reader.readLine();
            while (line != null) {
                response.append(line);
                line = reader.readLine();
            }
            reader.close();
            connection.disconnect();
            String json = response.toString();
            decodeJson(json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * decodes json and sets private variables 
     * @param json The json string
     */
    private void decodeJson(String json) {
       String[] jsonArr = json.split(",");
       this.weather = jsonArr[3].split(":")[1];
       this.weatherDesc = jsonArr[4].split(":")[1];
       this.temp = Double.parseDouble(jsonArr[7].split(":")[2]);
    }  

    /**
     * gets date
     * @return date
     */
    public String getDate() {
        return this.date;
    }

    /**
     * gets weather
     * @return weather
     */
    public String getWeather() {
        return this.weather;
    }

    /**
     * gets weather description
     * @return weatherDesc
     */
    public String getWeatherDesc() {
        return this.weatherDesc;
    }

    /**
     * gets temp
     * @return temp
     */
    public double getTemp() {
        return this.temp - 273.15;
    }

}
