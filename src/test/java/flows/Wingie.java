package flows;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.google.gson.Gson;

import FlyModules.BrowserContants;
import FlyModules.wingieModule;
import FlyModules.passengersDetails;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pageObjects.BaseClass;
import pageObjects.Database;

public class Wingie {
	static WebDriver driver;
	boolean status;
	private Database PnrDetails;
	String R_monYear;
	
	public static String wingieUrl;
	public static String wegourl;
	
	public static String getRandomUserAgent() {
		List<String> userAgents = Arrays.asList( 
				"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/111.0.0.0 Safari/537.36",
				"Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/110.0.0.0 Safari/537.36",
				"Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/109.0.0.0 Safari/537.36");
		return userAgents.get(new Random().nextInt(userAgents.size()));
	}

	@Test 
	public void test() throws Exception {

		if (BrowserContants.ENV.equals("PRD")) {
			RestAssured.baseURI = BrowserContants.PRD_API_URL;   
			System.out.println(BrowserContants.PRD_API_URL);
			System.out.println("F3 Booking");
		} else if (BrowserContants.ENV.equals("STG")) {
			RestAssured.baseURI = BrowserContants.STG_API_URL;
			System.out.println(BrowserContants.STG_API_URL);
		}
		RequestSpecification request = RestAssured.given();
		request.header("Content-Type", "text/json");
		Response response = request.get("/GetBookingFromQueue?airline=f3&ordercolname=departuredate&orderby=asc");
		System.out.println("Response body: " + response.body().asString());
		String s = response.body().asString();
		System.out.println(s);
		int statusCode = response.getStatusCode();
		System.out.println("The status code recieved: " + statusCode);

		Gson g = new Gson();
		Database[] mcArray = g.fromJson(s, Database[].class);
		List<Database> p = Arrays.asList(mcArray);
		for (Database data : p) {

			PnrDetails = data;
			passengersDetails.readPnrId(PnrDetails);

			// Departure Date
			Date depDate = new SimpleDateFormat("dd-MMM-yyyy").parse(data.DepartureDate);

			// Wingie format -> dd.MM.yyyy
			SimpleDateFormat wingieFormatter = new SimpleDateFormat("dd.MM.yyyy");
			String wingieDepDate = wingieFormatter.format(depDate);

			// Wego format -> yyyy-MM-dd
			SimpleDateFormat wegoFormatter = new SimpleDateFormat("yyyy-MM-dd");
			String wegoDepDate = wegoFormatter.format(depDate);

			System.out.println("Departure Date : " + wingieDepDate);
			

				if (data.TripType.equals("OneWay")) {

					wingieUrl="https://sa.wingie.com/en/flights/search/riyadh-king-khalid-intl-airport-to-jeddah-king-abdulaziz-int-airport-"+data.From.toLowerCase()+"-"+data.To.toLowerCase()+"/?departure="+wingieDepDate +"&adult="+data.Adults+"&child="+data.Childs+"&infant="+data.Infants+"&class=ekonomi&currency=SAR&save=1&direct=1&ref=homepage&stop_counts=0&filter-stop_counts=0&filter-airlines=F3&sort=cheapest";
					
				    wegourl = "https://sa.wego.com/en/flights/searches/c"+data.From.toLowerCase()+"-c"+data.To.toLowerCase()+"-"+ wegoDepDate+"/economy/"+data.Adults+"a:"+data.Childs+"c:"+data.Infants+"i?sort=leg1_departure_time&order=asc&ulang=en&placement_type=integrated_booking&payment_methods=10%2C15%2C152%2C189%2C11%2C9%2C16%2C13%2C3&airlines=F3&provider_codes=wingie.sa";

				} else if (data.TripType.equals("RoundTrip")) {
					
					// Arrival Date
					Date arrDate = new SimpleDateFormat("dd-MMM-yyyy").parse(data.ReturnDate);
					String wingieArrDate = wingieFormatter.format(arrDate);
					String wegoArrDate = wegoFormatter.format(arrDate);

					System.out.println("Return Date : " + wingieArrDate);
					
					wingieUrl="https://sa.wingie.com/en/flights/search/riyadh-king-khalid-intl-airport-to-jeddah-king-abdulaziz-int-airport-"+data.From.toLowerCase()+"-"+data.To.toLowerCase()+"/?departure="+wingieDepDate +"&return="+wingieArrDate +"&adult="+data.Adults+"&child="+data.Childs+"&infant="+data.Infants+"&class=ekonomi&currency=SAR&save=1&direct=1&ref=homepage&stop_counts=0&filter-stop_counts=0&filter-airlines=F3&sort=cheapest";
					
					wegourl = "https://sa.wego.com/en/flights/searches/c" + data.From.toLowerCase() + "-c"+ data.To.toLowerCase() + "-" + wegoDepDate + ":c" + data.To.toLowerCase() + "-c"+ data.From.toLowerCase() + "-" + wegoArrDate + "/economy/" + data.Adults + "a:"+ data.Childs + "c:" + data.Infants + "i?sort=score&order=asc"+ "&payment_methods=10%2C15%2C152%2C189%2C191%2C198%2C206%2C209" + "&stops=0%3A"+ "&airlines=F3%3A" + "&provider_codes=wingie.sa%3A";
					
				}

				System.out.println("API URL: " + wingieUrl);
				System.out.println(wegourl);
				
				System.out.println(PnrDetails.PnrId);
				
				int adults = (data.Adults != null && !data.Adults.isEmpty()) ? Integer.parseInt(data.Adults) : 0;
				int children = (data.Childs != null && !data.Childs.isEmpty()) ? Integer.parseInt(data.Childs) : 0;
				int infants = (data.Infants != null && !data.Infants.isEmpty()) ? Integer.parseInt(data.Infants) : 0;

				int totalPassengers = adults + children + infants;
				System.out.println("Total Passengers: " + totalPassengers);
                // Keep as int for calculations
	            double scaleFactor;
	            // Determine the scale factor based on passenger count
	            switch (totalPassengers) {
	            case 9:
	                scaleFactor = 0.10;
	                break;
	            case 8:
	                scaleFactor = 0.10;
	                break;
	            case 7:
	                scaleFactor = 0.10;
	                break;
	            case 6:
	                scaleFactor = 0.10;
	                break;
	            case 5:
	                scaleFactor = 0.10;
	                break;
	            case 4:
	                scaleFactor = 0.25;
	                break;
	            case 3:
	                scaleFactor = 0.3;
	                break;
	            default:
	                scaleFactor = 0.35; // 1–2 pax
	        }
	            if ((data.From.toUpperCase().equals("RUH") && data.To.toUpperCase().equals("JED")) ||
	            	    (data.From.toUpperCase().equals("JED") && data.To.toUpperCase().equals("RUH"))) {
	            	    scaleFactor = 0.40;
	            	}
	            FirefoxOptions options = new FirefoxOptions();
				options.addPreference("layout.css.devPixelsPerPx", String.valueOf(scaleFactor));
				options.addPreference("permissions.default.image", 2);
				//options.addArguments("--headless");
				driver = new FirefoxDriver(options);
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
				driver.manage().deleteAllCookies();
				
				
				
				
				/*System.setProperty("webdriver.gecko.driver","D:\\Softwares\\geckodriver.exe"); 
				FirefoxOptions options = new
				FirefoxOptions(); 
				options.addPreference("layout.css.devPixelsPerPx", "0.3");
				options.addPreference("permissions.default.image", 2); 
				driver = new FirefoxDriver(options);
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(7, TimeUnit.SECONDS);
				System.out.println(driver.manage().window().getSize());
				driver.manage().deleteAllCookies();*/
				
				
				//driver.get(wegourl);
				driver.get(wingieUrl);
				new BaseClass(driver);
				//Thread.sleep(60000);
				//wingieModule.selectFlight_Wego(driver, PnrDetails, Float.parseFloat(PnrDetails.Amount),Float.parseFloat(PnrDetails.UserPaidAmount));
				wingieModule.selectFlightAndFare_Fly(driver, PnrDetails, Float.parseFloat(PnrDetails.Amount),Float.parseFloat(PnrDetails.UserPaidAmount));
				wingieModule.enterPaxDetails(driver, PnrDetails);
				wingieModule.enterContactDetails(driver, PnrDetails, Float.parseFloat(PnrDetails.Amount),Float.parseFloat(PnrDetails.UserPaidAmount));
				wingieModule.enterCardDetails_NEC(PnrDetails);
                System.out.println("PNR ID:" + PnrDetails.PnrId + "  " + PnrDetails.Domain + " PASS ");
				Thread.sleep(5000);
				wingieModule.browser_Quit(driver, PnrDetails);

			
		}

	}

@AfterMethod
public void stop() throws Exception
 {
	 
	 if (driver != null) {
	        driver.quit();
	    }
}

}	
