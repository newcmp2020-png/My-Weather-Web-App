package MyPackage;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.InputStream;
import java.io.InputStreamReader;


/**
 * Servlet implementation class MyServlet
 */
@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MyServlet() {
        super();
        // TODO Auto-generated constructor stub
    }



	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@SuppressWarnings("deprecation")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//API Setup 
		String apiKey = System.getenv("OPENWEATHER_API_KEY");

		if (apiKey == null || apiKey.isBlank()) {
		    throw new ServletException("API key is not configured");
		}
		// Get the city from the form input
        String city = request.getParameter("city"); 
        
        // Format city name properly
        city = city.toLowerCase();
        String[] words = city.split(" ");
        StringBuilder f = new StringBuilder();
        for (String w : words) {
            if (w.length() > 0) {
                f.append(Character.toUpperCase(w.charAt(0)))
                 .append(w.substring(1))
                 .append(" ");
            }
        }
        city = f.toString().trim();

        String cityEncoded = java.net.URLEncoder.encode(city, "UTF-8");

        // ✔ Metric added (°C)
        String apiUrl =
                "https://api.openweathermap.org/data/2.5/weather?q=" +
                cityEncoded +
                "&appid=" + apiKey +
                "&units=metric";
       
       //API Integreation
		URL url = new URL(apiUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        
        //reading the data from network
        InputStream inputStream = connection.getInputStream();
        InputStreamReader reader = new InputStreamReader(inputStream);
        
        //want to store in string 
        StringBuilder responseContent = new StringBuilder();
        
        //Input from reader
        Scanner scanner = new Scanner(reader);
        
        while(scanner.hasNext()) {
        	responseContent.append(scanner.nextLine());
        }
        scanner.close();
        
        //typeCasting = parsing the data into JSON
        Gson gson = new Gson();
        JsonObject jsonObject = gson.fromJson(responseContent.toString(), JsonObject.class);
        //System.out.println(jsonObject);
        
        //Date & Time
     // -------------------- FIXED LOCAL TIME METHOD 2 --------------------

     // 1. Get timezone offset from API (in seconds)
     int timezoneOffset = jsonObject.get("timezone").getAsInt();

     // 2. Get current UTC time of your system
     long currentUTCMillis = System.currentTimeMillis();

     // 3. Convert system time zone to UTC
     long systemOffset = java.util.TimeZone.getDefault().getOffset(currentUTCMillis);
     long utcMillis = currentUTCMillis - systemOffset;

     // 4. Now apply city timezone offset
     long cityLocalMillis = utcMillis + (timezoneOffset * 1000L);

     // 5. Convert to Date
  // --- CLEAN DATE-TIME WITH DAY NAME, WITHOUT TIMEZONE ---
     java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("EEE | dd MMM yyyy | hh:mm a");
     String date = sdf.format(new java.util.Date(cityLocalMillis));


     // -------------------- FIXED LOCAL TIME METHOD 2 --------------------
        // Temperature (already Celsius because of units=metric)
        int temperatureCelsius = jsonObject.getAsJsonObject("main").get("temp").getAsInt();

       
        //Humidity
        int humidity = jsonObject.getAsJsonObject("main").get("humidity").getAsInt();
        
        //Wind Speed
        double windSpeed = jsonObject.getAsJsonObject("wind").get("speed").getAsDouble();
        
        //Weather Condition
        String weatherCondition = jsonObject.getAsJsonArray("weather").get(0).getAsJsonObject().get("main").getAsString();
	
        // Set the data as request attributes (for sending to the jsp page)
        request.setAttribute("date", date);
        request.setAttribute("city", city);
        request.setAttribute("temperature", temperatureCelsius);
        request.setAttribute("weatherCondition", weatherCondition); 
        request.setAttribute("humidity", humidity);    
        request.setAttribute("windSpeed", windSpeed);
        request.setAttribute("weatherData", responseContent.toString());
        
        connection.disconnect();
        
        // Forward the request to the weather.jsp page for rendering
        request.getRequestDispatcher("index.jsp").forward(request, response);
        
	}

}
