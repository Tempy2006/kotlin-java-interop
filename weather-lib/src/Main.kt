import java.io.File
import java.net.HttpURLConnection
import java.net.URI

fun loadSettings(): Map<String, String> {
    val text = File("appsettings.json").readText()
    val map = mutableMapOf<String, String>()
    val regex = Regex(""""(\w+)"\s*:\s*"([^"]+)"""")
    regex.findAll(text).forEach { match ->
        map[match.groupValues[1]] = match.groupValues[2]
    }
    return map
}

fun saveToSupabase(data: WeatherData, url: String, key: String) {
    val endpoint = "$url/rest/v1/weather_readings"
    val json = """{"temperature":${data.temperature},"pressure":${data.pressure},"humidity":${data.humidity},"wind_speed":${data.windSpeed},"wind_direction":${data.windDirection}}"""

    val connection = URI(endpoint).toURL().openConnection() as HttpURLConnection
    connection.apply {
        requestMethod = "POST"
        setRequestProperty("Content-Type", "application/json")
        setRequestProperty("apikey", key)
        setRequestProperty("Authorization", "Bearer $key")
        setRequestProperty("Prefer", "return=minimal")
        doOutput = true
        outputStream.write(json.toByteArray())
    }

    val responseCode = connection.responseCode
    if (responseCode !in 200..299) {
        val errorMsg = connection.errorStream?.bufferedReader()?.readText() ?: "nessun dettaglio"
        println("  ✗ Errore: $responseCode — $errorMsg")
    }
    connection.disconnect()
}

fun printWeather(index: Int, data: WeatherData) {
    val separator = "─".repeat(50)
    println(separator)
    println("  Lettura #$index")
    println(separator)
    println("  🌡  Temperatura  : ${"%.2f".format(data.temperature)} °C")
    println("  🔵  Pressione    : ${"%.2f".format(data.pressure)} hPa")
    println("  💧  Umidità      : ${"%.2f".format(data.humidity)} %")
    println("  💨  Vento        : ${"%.2f".format(data.windSpeed)} km/h")
    println("  🧭  Direzione    : ${"%.2f".format(data.windDirection)} °")
    println()
}

fun main() {
    val settings = loadSettings()
    val supabaseUrl = settings["supabaseUrl"] ?: error("supabaseUrl mancante")
    val supabaseKey = settings["supabaseKey"] ?: error("supabaseKey mancante")

    println()
    println("  ══════════════════════════════════════════════════")
    println("           🌤  WEATHER DATA GENERATOR 🌤           ")
    println("  ══════════════════════════════════════════════════")
    println()

    repeat(5) { i ->
        val data = WeatherGenerator.generate()
        printWeather(i + 1, data)
        saveToSupabase(data, supabaseUrl, supabaseKey)
        println("  ✅ Lettura ${i + 1} salvata su Supabase!")
        println()
        Thread.sleep(500)
    }

    println("  ══════════════════════════════════════════════════")
    println("   ✔  Fatto! Controlla il tuo Supabase dashboard.")
    println("  ══════════════════════════════════════════════════")
    println()
}