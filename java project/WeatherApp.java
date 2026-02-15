import java.util.Scanner;

// WeatherData class
class WeatherData {
    private final double temperature;
    private final double humidity;
    private final String condition;

    public WeatherData(double temperature, double humidity, String condition) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.condition = condition;
    }

    public double getTemperature() { return temperature; }
    public double getHumidity() { return humidity; }
    public String getCondition() { return condition; }

    @Override
    public String toString() {
        return "Temperature: " + temperature + "°C\n" +
               "Humidity: " + humidity + "%\n" +
               "Condition: " + condition;
    }
}

// City class
class City {
    private final String name;
    private final WeatherData weather;

    public City(String name, WeatherData weather) {
        this.name = name;
        this.weather = weather;
    }

    public String getName() { return name; }
    public WeatherData getWeather() { return weather; }
}

// WeatherService class (simulated data)
class WeatherService {
    public WeatherData getWeatherForCity(String cityName) {
        // Simulated weather data (in real app, fetch from API)
        switch(cityName.toLowerCase()) {
            case "london": return new WeatherData(12.5, 70, "Cloudy");
            case "new york": return new WeatherData(18.0, 60, "Sunny");
            case "tokyo": return new WeatherData(22.3, 65, "Rainy");
            default: return new WeatherData(25.0, 50, "Clear");
        }
    }
}

// Main WeatherApp class
public class WeatherApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WeatherService service = new WeatherService();

        System.out.println("=== Weather App using OOP ===");
        System.out.print("Enter city name: ");
        String cityName = sc.nextLine();

        WeatherData data = service.getWeatherForCity(cityName);
        City city = new City(cityName, data);

        System.out.println("\nWeather Report for " + city.getName() + ":");
        System.out.println(city.getWeather());

        sc.close();
    }
}

