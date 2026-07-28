import java.sql.*;
import java.util.Scanner;

public class WeatherApp {

    static final String URL = "jdbc:mysql://localhost:3306/weatherdb";
    static final String USER = "root";
    static final String PASSWORD = "root"; // Change to your MySQL password

    public WeatherApp() {
        System.out.println("===== Java Weather App with SQL =====");
    }

    public void displayWeather(double temp, String rain) {

        String weather;
        String advice;

        System.out.println("\n----- Weather Report -----");

        if (temp >= 35) {
            weather = "Very Hot";
        } else if (temp >= 25) {
            weather = "Warm";
        } else if (temp >= 15) {
            weather = "Pleasant";
        } else {
            weather = "Cold";
        }

        if (rain.equalsIgnoreCase("yes")) {
            advice = "Carry an Umbrella";
        } else {
            advice = "Enjoy your day!";
        }

        System.out.println("Weather: " + weather);
        System.out.println("Advice: " + advice);

        saveToDatabase(temp, rain, weather, advice);
    }

    public void saveToDatabase(double temp, String rain, String weather, String advice) {

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO weather(temperature, rain, weather, advice) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, temp);
            ps.setString(2, rain);
            ps.setString(3, weather);
            ps.setString(4, advice);

            ps.executeUpdate();

            System.out.println("Weather data saved successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        WeatherApp app = new WeatherApp();

        System.out.print("Enter Temperature (°C): ");
        double temp = sc.nextDouble();

        System.out.print("Is it raining? (yes/no): ");
        String rain = sc.next();

        app.displayWeather(temp, rain);

        sc.close();
    }
}
