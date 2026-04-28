public class WeatherData {
    public double temperature;
    public double pressure;
    public double humidity;
    public double windSpeed;
    public double windDirection;

    public WeatherData(double temperature, double pressure,
                       double humidity, double windSpeed,
                       double windDirection) {
        this.temperature   = temperature;
        this.pressure      = pressure;
        this.humidity      = humidity;
        this.windSpeed     = windSpeed;
        this.windDirection = windDirection;
    }

    @Override
    public String toString() {
        return "Temp: " + temperature + "°C | " +
                "Pressure: " + pressure + " hPa | " +
                "Humidity: " + humidity + "% | " +
                "Wind: " + windSpeed + " km/h @ " + windDirection + "°";
    }
}