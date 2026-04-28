import java.util.Random;
public class WeatherGenerator {
    private static final Random random = new Random();

    public static WeatherData generate  (){

        double temperature = -10 + random.nextDouble()*50;
        double pressure = 950 + random.nextDouble()*100;
        double humidity = random.nextDouble() *100;
        double windSpeed = random.nextDouble() *120;
        double windDirection= random.nextDouble()*360;

        return new WeatherData(temperature,pressure,humidity,windDirection,windSpeed);

    }

}
