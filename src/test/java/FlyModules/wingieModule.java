package FlyModules;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.HtmlEmail;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import flows.Wingie;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pageObjects.Database;
import pageObjects.PageUtils;
import pageObjects.Pax;
import pageObjects.wingiePage;

public class wingieModule extends passengersDetails {
	public static String status;
	public static String wegowingieurl;
	public static String wingie_url;
	static String WebSiteAmount;
	static String wego_WebSiteAmount;
	static String wingie_WebSiteAmount;
	static float WEBAMOUNT;
	static float Wego_WEBAMOUNT;
	static float Wingie_WEBAMOUNT;
	static String PnrId;
	static String F_phoneNumber;
	static String F_FirstName;
	static String F_LastName;
	static String F_emailId;
	static String F_CustomeremailId;
	static String F_emailWithCustomerName;
	static String F_Customer_Email;
	static String F_email_Random;
	static String F_mobileCode;
	
	public static void selectFlight_Wego(WebDriver driver, Database PnrDetails, double Amount, double UserPaidAmount) throws Exception {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

	    boolean isPageLoaded = false;
	    int maxAttempts = 4;
	    int attempt = 1;

	    while (!isPageLoaded && attempt <= maxAttempts) {
	        try {

	            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h3[contains(text(),'Payment method')]")));

	            boolean filterPresent = driver.findElements(By.xpath("//div[@data-testid='trip-card']")).size() > 0;

	            if (filterPresent) {
	                isPageLoaded = true;
	                System.out.println("Page loaded successfully");
	                break;
	            }

	        } catch (Exception e) {
	            System.out.println("Attempt " + attempt + " failed. Reloading page...");
	            driver.get(Wingie.wingieUrl);

	            try {
	                Thread.sleep(3000);
	            } catch (InterruptedException ignored) {}
	        }

	        attempt++;
	    }

	    PageUtils.isElementLocated(driver, By.xpath("//div[@data-testid='trip-card']"));

	    TimeUnit.SECONDS.sleep(10); // reduced from 50 (critical fix)
	    
	    WebElement checkbox = driver.findElement(By.xpath("//div[@data-testid='checkbox-Book with Airlines']//div[@role='checkbox']"));

	    	String state = checkbox.getAttribute("aria-checked");

	    	if ("true".equalsIgnoreCase(state)) {
	    	    System.out.println("Checkbox is SELECTED");
	    	    TimeUnit.SECONDS.sleep(20);
	    	    WebElement clearfilter = driver.findElement(By.xpath("//div[contains(text(),'Clear')]"));
	    	    clearfilter.click();

	    	    WebElement DirectFlights = driver.findElement(By.xpath("//*/text()[normalize-space(.)='Direct']/parent::*"));
	    	    DirectFlights.click();
	    	    TimeUnit.SECONDS.sleep(10);
	    	} else {
	    	    System.out.println("Checkbox is NOT selected");
	    	}


	        if ("OneWay".equals(PnrDetails.TripType)) {

	            System.out.println("TRIP:ONEWAY");

	            String FlightNum = PnrDetails.DepartureFlightNumber;
	            System.out.println("FlightNum:" + FlightNum);

	            try {
	               
	                
	                List<WebElement> flights = driver.findElements(By.xpath("//div[contains(@data-trip-id,'" + FlightNum + "')]"));

	                	if (flights.size() == 1) {
	                	    flights.get(0).click();
	                	} 
	                	else if (flights.size() >= 2) {
	                	    flights.get(1).click();   // 👈 click SECOND flight
	                	}

	            } catch (Exception e) {
	                WebElement flightSelect = driver.findElement(
	                        By.xpath("//div[@data-testid='trip-card'][.//div[text()='"
	                                + PnrDetails.DepartureStartTime + "'] and .//div[text()='"
	                                + PnrDetails.DepartureEndTime + "']]"));
	                flightSelect.click();
	            }

	            PageUtils.waitForFixedTime(BrowserContants.WAIT_5_SEC);
	        }

	        else if ("RoundTrip".equals(PnrDetails.TripType)) {

	            System.out.println("TRIP:ROUNDTRIP");

	            String FlightNum = PnrDetails.DepartureFlightNumber;
	            String ReturnFlightNum = PnrDetails.ReturnFlightNumber;

	            WebElement targetFlight = null;

	            int attempts = 0;
	            boolean found = false;

	            while (attempts < 10) {

	                List<WebElement> flights = driver.findElements(By.xpath(
	                        "//div[@data-testid='trip-card' and " +
	                        "contains(@data-trip-id,'" + FlightNum + "') and " +
	                        "contains(@data-trip-id,'" + ReturnFlightNum + "')]"
	                ));

	                if (!flights.isEmpty()) {
	                    targetFlight = flights.get(0);
	                    found = true;
	                    break;
	                }

	                // scroll down slowly
	                ((JavascriptExecutor) driver).executeScript(
	                        "window.scrollBy(0, 1200);"
	                );

	                PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);
	                attempts++;
	            }

	            if (found && targetFlight != null) {

	                // ✅ scroll EXACT element into view
	                ((JavascriptExecutor) driver).executeScript(
	                        "arguments[0].scrollIntoView({block:'center'});",
	                        targetFlight
	                );

	                PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);

	                targetFlight.click();

	            } else {

	                // fallback
	                WebElement fallback = driver.findElement(By.xpath(
	                        "//div[@data-testid='trip-card' and " +
	                        ".//div[text()='" + PnrDetails.DepartureStartTime + "'] and " +
	                        ".//div[text()='" + PnrDetails.DepartureEndTime + "'] and " +
	                        ".//div[text()='" + PnrDetails.ReturnStartTime + "'] and " +
	                        ".//div[text()='" + PnrDetails.ReturnEndTime + "']]"
	                ));

	                ((JavascriptExecutor) driver).executeScript(
	                        "arguments[0].scrollIntoView(true);", fallback
	                );

	                fallback.click();
	            }

	            PageUtils.waitForFixedTime(BrowserContants.WAIT_5_SEC);
	        }

	        // =========================
	        // HANDLE NEW TAB FLOW
	        // =========================
	        

	        String mainWindow = driver.getWindowHandle();
	        
	        PageUtils.isElementLocated(driver, By.xpath("//img[contains(@src,'wingie.sa.png')]/ancestor::div[@data-pw='tripFares_fareContainer']//div[text()='Select']"));

	        WebElement wingieSelect = driver.findElement(By.xpath("//img[contains(@src,'wingie.sa.png')]/ancestor::div[@data-pw='tripFares_fareContainer']//div[text()='Select']"));

	        wingieSelect.click();

	        // wait for new tab (OLD STYLE SAFE)
	        int count = 0;
	        while (driver.getWindowHandles().size() == 1 && count < 10) {
	            Thread.sleep(2000);
	            count++;
	        }

	        // switch to new tab
	        for (String handle : driver.getWindowHandles()) {
	            if (!handle.equals(mainWindow)) {
	                driver.switchTo().window(handle);
	                break;
	            }
	        }

	        // wait for page load (old style)
	        TimeUnit.SECONDS.sleep(15);

	        wegowingieurl = driver.getCurrentUrl();
	        System.out.println("New Tab URL: " + wegowingieurl);

	        // IMPORTANT: copy URL BEFORE closing tab
	        driver.close();

	        // switch back
	        driver.switchTo().window(mainWindow);

	        // open in same tab
	        driver.get(wegowingieurl);

	        // =========================
	        // CONTACT DETAILS SECTION
	        // =========================

	        PageUtils.isElementLocated(driver,By.xpath("//div[contains(@class,'card-header') and contains(.,'Contact details')]"));

	        if (wingiePage.btn_deselect_smscheckbox().isSelected()) {
	            wingiePage.btn_deselect_smscheckbox().click();
	            System.out.println("SMS checkbox deselected");
	        } else {
	            System.out.println("SMS checkbox already deselected");
	        }

	        TimeUnit.SECONDS.sleep(2);

	        wego_WebSiteAmount = wingiePage.total_Amount().getText().replaceAll("[^0-9.]", "");
	        Wego_WEBAMOUNT = Float.parseFloat(wego_WebSiteAmount);

	        wingiePage.btn_Pay_screenShot(PnrDetails);

	       
	            if (UserPaidAmount >= Wego_WEBAMOUNT) {

	                System.out.println("Wego WebSite Amount:" + wego_WebSiteAmount);

	            } else {

	                if (UserPaidAmount >= Wego_WEBAMOUNT) {

	                	System.out.println("Wego WebSite Amount:" + wego_WebSiteAmount);

	                } else {

	                    passengersDetails.returnStatus_fail(PnrDetails.Domain,PnrDetails.PnrId, " " + wego_WebSiteAmount + " Website amount is greater than " + PnrDetails.UserPaidAmount + " UserPaid amount");

	                    System.out.println(wego_WebSiteAmount + " Website amount is greater than " + PnrDetails.UserPaidAmount);

	                    fareHikeMail_FlyadealTeam(driver, PnrDetails);

	                    driver.quit();
	                }
	            }
	            
	            selectFlight_Wingie(driver, PnrDetails, UserPaidAmount, UserPaidAmount);
	    }
	
	
	public static void selectFlight_Wingie(WebDriver driver, Database PnrDetails, double Amount,double UserPaidAmount) throws Exception {

		
		driver.get(Wingie.wingieUrl);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25)); // Set the maximum wait time to 60 seconds
		boolean isPageLoaded = false;
		int maxAttempts = 4;
		int attempt = 1;

		while (!isPageLoaded && attempt <= maxAttempts) {
		    try {
		        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-testid='flight-results-header']")));

		        // Check filter header
		        boolean filterPresent = driver.findElements(By.xpath("//h2[@data-testid='filter-header-title']")).size() > 0;

		        if (filterPresent) {
		            isPageLoaded = true;
		            System.out.println("Page loaded successfully");
		            break;
		        }

		    } catch (Exception e) {
		        System.out.println("Attempt " + attempt + " failed. Reloading page...");

		        driver.get(Wingie.wingieUrl);

		        try {
		            Thread.sleep(3000);
		        } catch (InterruptedException ignored) {}
		    }

		    attempt++;
		}
		
		PageUtils.isElementLocated(driver,	By.xpath("//h2[@data-testid='filter-header-title']"));
		
		
		wingiePage.btn_Pay_screenShot(PnrDetails);
		try {
			String NoFlights = driver.findElement(By.xpath("//p[contains(text(),'No options match your selected criteria')]")).getText();
			System.out.println(NoFlights);
			wingiePage.FlightSoldout_Mail(driver, PnrDetails);
			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
			driver.quit();
		} catch (Exception ee) {

			if ("OneWay".equals(PnrDetails.TripType)) {
				System.out.println("TRIP:ONEWAY");
				wingiePage.btn_Pay_screenShot(PnrDetails);
				String FlightNum = PnrDetails.DepartureFlightNumber;
				System.out.println("FlightNum:" + FlightNum);
				
				try {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-testid,'flight-card-departure-" + FlightNum + "')]"));
					flightSelect.click();
				} catch (Exception e) {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-flight-id,'" + FlightNum + "')]"));
					flightSelect.click();
				}

				int bag = Integer.parseInt(PnrDetails.Baggage);

				// ✅ CAI 15kg → treat as 0
				if (("CAI".equals(PnrDetails.From) || "CAI".equals(PnrDetails.To))&& bag == 15) {

				    bag = 0;
				    
				}

				String fare = "fly"; // default

				if (bag > 0 && bag <= 20) {
				    fare = "fly+";
				} else if (bag > 20 && bag <= 32) {
				    fare = "flyMax";
				}

				try {
				    driver.findElement(By.xpath("//h3[@data-testid='provider-package-name' and text()='"+fare+"']")).click();
				} catch (Exception e) {
				    System.out.println("ONEWAY::FLIGHT NOT FOUND/SOLD OUT");
				    wingiePage.FlightSoldout_Mail(driver, PnrDetails);
				    passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
				}
				
				PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);
				

			}

			else if ("RoundTrip".equals(PnrDetails.TripType)) {
				System.out.println("TRIP:ROUNDTRIP");
				
				wingiePage.btn_Pay_screenShot(PnrDetails);
				String FlightNum = PnrDetails.DepartureFlightNumber;
				System.out.println("FlightNum:" + FlightNum);
				
				try {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-testid,'flight-card-departure-" + FlightNum + "')]"));
					flightSelect.click();
				} catch (Exception e) {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-flight-id,'" + FlightNum + "')]"));
					flightSelect.click();
				}

				int bag = Integer.parseInt(PnrDetails.Baggage);

				// ✅ CAI 15kg → treat as 0
				if (("CAI".equals(PnrDetails.From) || "CAI".equals(PnrDetails.To))&& bag == 15) {

				    bag = 0;
				}

				String fare = "fly"; // default

				if (bag > 0 && bag <= 20) {
				    fare = "fly+";
				} else if (bag > 20 && bag <= 32) {
				    fare = "flyMax";
				}

				try {
				    driver.findElement(By.xpath("//h3[@data-testid='provider-package-name' and text()='"+fare+"']")).click();
				} catch (Exception e) {
				    System.out.println("Roundtrip::FLIGHT NOT FOUND/SOLD OUT");
				    wingiePage.FlightSoldout_Mail(driver, PnrDetails);
				    passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
				}
				
				PageUtils.waitForFixedTime(BrowserContants.WAIT_10_SEC);
				wingiePage.btn_Continue_Srp().click();
				PageUtils.waitForFixedTime(BrowserContants.WAIT_3_SEC);
				
				
				String ReturnFlightNum = PnrDetails.ReturnFlightNumber;
				System.out.println("ReturnFlightNum:"+ReturnFlightNum);
				Thread.sleep(3000);
				WebElement ReturnflightSelect = driver.findElement(By.xpath("//div[contains(@data-testid,'flight-card-return-"+ReturnFlightNum +"')]"));
				ReturnflightSelect.click();

				
				int R_bag = Integer.parseInt(PnrDetails.InBaggage);

				// ✅ CAI 15kg → treat as 0
				if (("CAI".equals(PnrDetails.From) || "CAI".equals(PnrDetails.To))&& R_bag == 15) {

					R_bag = 0;
				}

				String Returnfare = "fly"; // default

				if (R_bag > 0 && R_bag <= 20) {
				    fare = "fly+";
				} else if (R_bag > 20 && R_bag <= 32) {
				    fare = "flyMax";
				}

				try {
				    driver.findElement(By.xpath("//h3[@data-testid='provider-package-name' and text()='"+Returnfare+"']")).click();
				} catch (Exception e) {
				    System.out.println("ONEWAY::FLIGHT NOT FOUND/SOLD OUT");
				    wingiePage.FlightSoldout_Mail(driver, PnrDetails);
				    passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
				}
				
				PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);


			}
			
			try {		
		        
				System.out.println("Click on Continue");
				wingiePage.btn_Continue_Srp().click();
				PageUtils.waitForFixedTime(BrowserContants.WAIT_3_SEC);
			} catch (Exception e) {

			}
			PageUtils.isElementLocated(driver,	By.xpath("//div[contains(@class,'card-header') and contains(.,'Contact details')]"));
					
			if (wingiePage.btn_deselect_smscheckbox().isSelected()) {
				//wingiePage.btn_deselect_smscheckbox().click();
				System.out.println("SMS checkbox deselected");
			}
			else {
				System.out.println("SMS checkbox already deselected");
			}
			
			wingie_url = driver.getCurrentUrl();
	        System.out.println("New Tab URL: " + wingie_url);
	        
			PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);
			wingie_WebSiteAmount = wingiePage.total_Amount().getText().replaceAll("[^0-9.]", "");
			Wingie_WEBAMOUNT = Float.parseFloat(wingie_WebSiteAmount);
			
			wingiePage.btn_Pay_screenShot(PnrDetails);
			try {

				//WebElement Dep = driver.findElement(By.xpath("//span[contains(text(),'Departure')]"));

				if (Amount >= Wingie_WEBAMOUNT) {

					System.out.println("Wingie WebSite Amount:" + wingie_WebSiteAmount);
				} else {
					if (UserPaidAmount >= Wingie_WEBAMOUNT) {
						System.out.println("Wingie WebSite Amount:" + wingie_WebSiteAmount);
					} else {
						passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, " " + wingie_WebSiteAmount+ " Website amount is greater than " + PnrDetails.UserPaidAmount + " UserPaid amount");
						System.out.println(wingie_WebSiteAmount + " Website amount is greater than "+ PnrDetails.UserPaidAmount + " User Paid amount");
						fareHikeMail_FlyadealTeam(driver, PnrDetails);
						driver.quit();
					}
				}
			} catch (Exception e) {
				System.out.println("--------------------");
			}
			
			
			if (Wego_WEBAMOUNT <= Wingie_WEBAMOUNT) {
			    driver.navigate().to(wegowingieurl);
			    System.out.println("Opening WEGO - Lower fare: " + Wego_WEBAMOUNT);
			} else {
			    driver.navigate().to(wingie_url);
			    System.out.println("Opening WINGIE - Lower fare: " + Wingie_WEBAMOUNT);
			}
		}
	}

	
	
	public static void selectFlightAndFare_Fly(WebDriver driver, Database PnrDetails, double Amount,double UserPaidAmount) throws Exception {

		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25)); // Set the maximum wait time to 60 seconds
		boolean isPageLoaded = false;
		int maxAttempts = 4;
		int attempt = 1;

		while (!isPageLoaded && attempt <= maxAttempts) {
		    try {
		        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-testid='flight-results-header']")));

		        // Check filter header
		        boolean filterPresent = driver.findElements(By.xpath("//h2[@data-testid='filter-header-title']")).size() > 0;

		        if (filterPresent) {
		            isPageLoaded = true;
		            System.out.println("Page loaded successfully");
		            break;
		        }

		    } catch (Exception e) {
		        System.out.println("Attempt " + attempt + " failed. Reloading page...");

		        driver.get(Wingie.wingieUrl);

		        try {
		            Thread.sleep(3000);
		        } catch (InterruptedException ignored) {}
		    }

		    attempt++;
		}
		
		PageUtils.isElementLocated(driver,	By.xpath("//h2[@data-testid='filter-header-title']"));
		
		
		wingiePage.btn_Pay_screenShot(PnrDetails);
		try {
			String NoFlights = driver.findElement(By.xpath("//p[contains(text(),'No options match your selected criteria')]")).getText();
			System.out.println(NoFlights);
			wingiePage.FlightSoldout_Mail(driver, PnrDetails);
			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
			driver.quit();
		} catch (Exception ee) {

			if ("OneWay".equals(PnrDetails.TripType)) {
				System.out.println("TRIP:ONEWAY");
				wingiePage.btn_Pay_screenShot(PnrDetails);
				String FlightNum = PnrDetails.DepartureFlightNumber;
				System.out.println("FlightNum:" + FlightNum);
				
				try {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-testid,'flight-card-departure-" + FlightNum + "')]"));
					flightSelect.click();
				} catch (Exception e) {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-flight-id,'" + FlightNum + "')]"));
					flightSelect.click();
				}

				int bag = Integer.parseInt(PnrDetails.Baggage);

				// ✅ CAI 15kg → treat as 0
				if (("CAI".equals(PnrDetails.From) || "CAI".equals(PnrDetails.To))&& bag == 15) {

				    bag = 0;
				    
				}

				String fare = "fly"; // default

				if (bag > 0 && bag <= 20) {
				    fare = "fly+";
				} else if (bag > 20 && bag <= 32) {
				    fare = "flyMax";
				}

				try {
				    driver.findElement(By.xpath("//h3[@data-testid='provider-package-name' and text()='"+fare+"']")).click();
				} catch (Exception e) {
				    System.out.println("ONEWAY::FLIGHT NOT FOUND/SOLD OUT");
				    wingiePage.FlightSoldout_Mail(driver, PnrDetails);
				    passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
				}
				
				PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);
				

			}

			else if ("RoundTrip".equals(PnrDetails.TripType)) {
				System.out.println("TRIP:ROUNDTRIP");
				
				wingiePage.btn_Pay_screenShot(PnrDetails);
				String FlightNum = PnrDetails.DepartureFlightNumber;
				System.out.println("FlightNum:" + FlightNum);
				
				try {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-testid,'flight-card-departure-" + FlightNum + "')]"));
					flightSelect.click();
				} catch (Exception e) {
					WebElement flightSelect = driver.findElement(By.xpath("//div[contains(@data-flight-id,'" + FlightNum + "')]"));
					flightSelect.click();
				}

				int bag = Integer.parseInt(PnrDetails.Baggage);

				// ✅ CAI 15kg → treat as 0
				if (("CAI".equals(PnrDetails.From) || "CAI".equals(PnrDetails.To))&& bag == 15) {

				    bag = 0;
				}

				String fare = "fly"; // default

				if (bag > 0 && bag <= 20) {
				    fare = "fly+";
				} else if (bag > 20 && bag <= 32) {
				    fare = "flyMax";
				}

				try {
				    driver.findElement(By.xpath("//h3[@data-testid='provider-package-name' and text()='"+fare+"']")).click();
				} catch (Exception e) {
				    System.out.println("Roundtrip::FLIGHT NOT FOUND/SOLD OUT");
				    wingiePage.FlightSoldout_Mail(driver, PnrDetails);
				    passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
				}
				
				PageUtils.waitForFixedTime(BrowserContants.WAIT_10_SEC);
				wingiePage.btn_Continue_Srp().click();
				PageUtils.waitForFixedTime(BrowserContants.WAIT_3_SEC);
				
				
				String ReturnFlightNum = PnrDetails.ReturnFlightNumber;
				System.out.println("ReturnFlightNum:"+ReturnFlightNum);
				Thread.sleep(3000);
				WebElement ReturnflightSelect = driver.findElement(By.xpath("//div[contains(@data-testid,'flight-card-return-"+ReturnFlightNum +"')]"));
				ReturnflightSelect.click();

				
				int R_bag = Integer.parseInt(PnrDetails.InBaggage);

				// ✅ CAI 15kg → treat as 0
				if (("CAI".equals(PnrDetails.From) || "CAI".equals(PnrDetails.To))&& R_bag == 15) {

					R_bag = 0;
				}

				String Returnfare = "fly"; // default

				if (R_bag > 0 && R_bag <= 20) {
				    fare = "fly+";
				} else if (R_bag > 20 && R_bag <= 32) {
				    fare = "flyMax";
				}

				try {
				    driver.findElement(By.xpath("//h3[@data-testid='provider-package-name' and text()='"+Returnfare+"']")).click();
				} catch (Exception e) {
				    System.out.println("ONEWAY::FLIGHT NOT FOUND/SOLD OUT");
				    wingiePage.FlightSoldout_Mail(driver, PnrDetails);
				    passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "FLIGHT NOT FOUND/SOLD OUT");
				}
				
				PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);


			}
			
			try {		
		        
				System.out.println("Click on Continue");
				wingiePage.btn_Continue_Srp().click();
				PageUtils.waitForFixedTime(BrowserContants.WAIT_3_SEC);
			} catch (Exception e) {

			}
			PageUtils.isElementLocated(driver,	By.xpath("//div[contains(@class,'card-header') and contains(.,'Contact details')]"));
					
			if (wingiePage.btn_deselect_smscheckbox().isSelected()) {
				wingiePage.btn_deselect_smscheckbox().click();
				System.out.println("SMS checkbox deselected");
			}
			else {
				System.out.println("SMS checkbox already deselected");
			}
			
			PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);
			WebSiteAmount = wingiePage.total_Amount().getText().replaceAll("[^0-9.]", "");
			WEBAMOUNT = Float.parseFloat(WebSiteAmount);
			System.out.println("WEBAMOUNT Is:"+WEBAMOUNT);
			wingiePage.btn_Pay_screenShot(PnrDetails);
			try {

				//WebElement Dep = driver.findElement(By.xpath("//span[contains(text(),'Departure')]"));

				if (Amount >= WEBAMOUNT) {

					System.out.println("API Amount:" + PnrDetails.Amount);
					System.out.println("WebSite Amount:" + WebSiteAmount);
				} else {
					if (UserPaidAmount >= WEBAMOUNT) {
						System.out.println("UserPaid Amount:" + PnrDetails.UserPaidAmount);
						System.out.println("WebSite Amount:" + WebSiteAmount);
					} else {
						passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, " " + WebSiteAmount+ " Website amount is greater than " + PnrDetails.UserPaidAmount + " UserPaid amount");
						System.out.println(WebSiteAmount + " Website amount is greater than "+ PnrDetails.UserPaidAmount + " User Paid amount");
						fareHikeMail_FlyadealTeam(driver, PnrDetails);
						driver.quit();
					}
				}
			} catch (Exception e) {
				System.out.println("--------------------");
			}
		}
	}

	
	public static void enterPaxDetails(WebDriver driver, Database PnrDetails) throws Exception {
	
		
		
		PageUtils.scrollUp(driver);
		if(BrowserContants.ENV.equals("PRD"))
		{
			RestAssured.baseURI =BrowserContants.PRD_API_URL;
		}
		else if(BrowserContants.ENV.equals("STG"))
		{
			RestAssured.baseURI =BrowserContants.STG_API_URL;
		}
		//RestAssured.baseURI ="http://stageapi.rehlat.com/v1/Rehlat/flights";
		
		RequestSpecification request = RestAssured.given();
		//request.accept("text/xml");
		JSONObject requestParams = new JSONObject();
		request.header("Content-Type", "text/json");
		requestParams.put("Domain", PnrDetails.Domain);
		requestParams.put("PnrId", PnrDetails.PnrId);
		requestParams.put("ProcessId",  ProcessIdValue);
		request.body(requestParams.toJSONString());
		System.out.println("Before Response:"+requestParams.toJSONString());
		Thread.sleep(2000);
		Response response = request.post("/GetPaxDetailsForScraping");
		Thread.sleep(5000);
		System.out.println("Response body: " + response.body().asString());
		String s=response.body().asString();
		int statusCode = response.getStatusCode();
		System.out.println("The status code recieved: " + statusCode);
		
		
		
		Gson g = new Gson();
		Pax[] mcArray = g.fromJson(s, Pax[].class);
		List<Pax> p1 = Arrays.asList(mcArray);

		int adultPaxCount = 1;
		int childPaxCount = 1;
		int infantPaxCount = 1;
		String totalPassengersString = null;

		for (Pax pax : p1) {
		    // pax.DobStr = pax.DobStr.toUpperCase();
		    //pax.PassportExpiryDateStr = pax.PassportExpiryDateStr.toUpperCase();

		    String numofAdults = PnrDetails.Adults;
		    String numofChilds = PnrDetails.Childs;
		    String numofInfants = PnrDetails.Infants;

		    int adults = Integer.parseInt(numofAdults);
		    int children = Integer.parseInt(numofChilds);
		    int infants = Integer.parseInt(numofInfants);

		    // Calculate the total
		    int totalPassengers = adults + children + infants;
		    totalPassengersString = String.valueOf(totalPassengers);
		}

		Gson gson = new Gson();
		Type type = new TypeToken<List<Pax>>() {}.getType();
		List<Pax> paxList = gson.fromJson(s, type);

		//--------------------Passenger reordering as per your requested format---------------------------//

		List<Pax> reorderedList = new ArrayList<>();
		List<Pax> adultsList = new ArrayList<>();
		List<Pax> infantsList = new ArrayList<>();
		List<Pax> childrenList = new ArrayList<>();

		for (Pax pax : paxList) {
		    if ("ADULT".equalsIgnoreCase(pax.PaxType)) {
		        adultsList.add(pax);
		    } else if ("INFANT".equalsIgnoreCase(pax.PaxType)) {
		        infantsList.add(pax);
		    } else if ("CHILD".equalsIgnoreCase(pax.PaxType)) {
		        childrenList.add(pax);
		    }
		}

		
		reorderedList.addAll(adultsList);
		reorderedList.addAll(childrenList);
		reorderedList.addAll(infantsList);

		// Assign Adults, Childs and Infants order
		paxList = reorderedList;
		
		/*// Interleave adults and infants: 1 adult + 1 infant
		int pairs = Math.min(adultsList.size(), infantsList.size());
		for (int i = 0; i < pairs; i++) {
		    reorderedList.add(adultsList.get(i));
		    reorderedList.add(infantsList.get(i));
		}

		// Add remaining adults (if any)
		for (int i = pairs; i < adultsList.size(); i++) {
		    reorderedList.add(adultsList.get(i));
		}

		// Add remaining infants (if any)
		for (int i = pairs; i < infantsList.size(); i++) {
		    reorderedList.add(infantsList.get(i));
		}

		// Add children at the end
		reorderedList.addAll(childrenList);

		// Assign reordered list back to paxList for further processing
		paxList = reorderedList;  */
		
		//-------------------------------------End Passenger reordering ----------------------------------------------------//

		Pax FirstName1 = null;
		Pax FirstName2 = null;
		Pax FirstName3 = null;
		Pax FirstName4 = null;
		Pax FirstName5 = null;
		Pax FirstName6 = null;
		Pax FirstName7 = null;
		Pax FirstName8 = null;
		Pax FirstName9 = null;
        
        
      
		// Check if the list has at least two elements
		if (paxList.size() >= 2) {
			// Retrieve the second element's first name
			if (totalPassengersString.equals("1")) {
				FirstName1 = paxList.get(0);
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = FirstName1.PhoneNumber;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}
			if (totalPassengersString.equals("2")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = FirstName1.PhoneNumber;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}
			if (totalPassengersString.equals("3")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				FirstName3 = paxList.get(2);
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = FirstName1.PhoneNumber;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}
			if (totalPassengersString.equals("4")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				FirstName3 = paxList.get(2);
				FirstName4 = paxList.get(3);
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = FirstName1.PhoneNumber;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}
			if (totalPassengersString.equals("5")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				FirstName3 = paxList.get(2);
				FirstName4 = paxList.get(3);
				FirstName5 = paxList.get(4);
				F_phoneNumber = FirstName1.PhoneNumber;
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}

			if (totalPassengersString.equals("6")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				FirstName3 = paxList.get(2);
				FirstName4 = paxList.get(3);
				FirstName5 = paxList.get(4);
				FirstName6 = paxList.get(5);
				F_phoneNumber = FirstName1.PhoneNumber;
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}

			if (totalPassengersString.equals("7")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				FirstName3 = paxList.get(2);
				FirstName4 = paxList.get(3);
				FirstName5 = paxList.get(4);
				FirstName6 = paxList.get(5);
				FirstName7 = paxList.get(6);
				F_phoneNumber = FirstName1.PhoneNumber;
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}

			if (totalPassengersString.equals("8")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				FirstName3 = paxList.get(2);
				FirstName4 = paxList.get(3);
				FirstName5 = paxList.get(4);
				FirstName6 = paxList.get(5);
				FirstName7 = paxList.get(6);
				FirstName8 = paxList.get(7);
				F_phoneNumber = FirstName1.PhoneNumber;
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}

			if (totalPassengersString.equals("9")) {
				FirstName1 = paxList.get(0);
				FirstName2 = paxList.get(1);
				FirstName3 = paxList.get(2);
				FirstName4 = paxList.get(3);
				FirstName5 = paxList.get(4);
				FirstName6 = paxList.get(5);
				FirstName7 = paxList.get(6);
				FirstName8 = paxList.get(7);
				FirstName9 = paxList.get(8);
				F_phoneNumber = FirstName1.PhoneNumber;
				F_FirstName = FirstName1.FirstName;
				F_LastName = FirstName1.LastName;
				F_phoneNumber = F_phoneNumber.replaceAll("\\s", "");
				randomMail();
				F_CustomeremailId = FirstName1.Email;
				String[] Customeremail = F_CustomeremailId.split("@");
				String customerName = Customeremail[0].replaceAll("[-.]", "");
				F_emailWithCustomerName = customerName + "@" + F_email_Random;
				F_Customer_Email = customerName + ".@" + F_email_Random;
				F_mobileCode = FirstName1.MobileCode;
			}
   
			
            
           // Index 1 corresponds to the second element
            if (totalPassengersString.equals("1")) {
            	
				System.out.println("totalPassengers1:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				}
			else if (totalPassengersString.equals("2")) {
				System.out.println("totalPassengers2:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			}
			else if (totalPassengersString.equals("3")) {
				System.out.println("totalPassengers3:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			    passengersDetails.adult_D3(PnrDetails,FirstName3.TitleF3,FirstName3.FirstName,FirstName3.LastName,FirstName3.DobStr,FirstName3.Nationality,FirstName3.DocumentType,FirstName3.IssuingCountryName,FirstName3.DocumentNumber,FirstName3.PassportExpiryDateStr);
			}
			else if (totalPassengersString.equals("4")) {
				System.out.println("totalPassengers:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			    passengersDetails.adult_D3(PnrDetails,FirstName3.TitleF3,FirstName3.FirstName,FirstName3.LastName,FirstName3.DobStr,FirstName3.Nationality,FirstName3.DocumentType,FirstName3.IssuingCountryName,FirstName3.DocumentNumber,FirstName3.PassportExpiryDateStr);
			    passengersDetails.adult_D4(PnrDetails,FirstName4.TitleF3,FirstName4.FirstName,FirstName4.LastName,FirstName4.DobStr,FirstName4.Nationality,FirstName4.DocumentType,FirstName4.IssuingCountryName,FirstName4.DocumentNumber,FirstName4.PassportExpiryDateStr);
			}
			
			else if (totalPassengersString.equals("5")) {
				System.out.println("totalPassengers5:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			    passengersDetails.adult_D3(PnrDetails,FirstName3.TitleF3,FirstName3.FirstName,FirstName3.LastName,FirstName3.DobStr,FirstName3.Nationality,FirstName3.DocumentType,FirstName3.IssuingCountryName,FirstName3.DocumentNumber,FirstName3.PassportExpiryDateStr);
			    passengersDetails.adult_D4(PnrDetails,FirstName4.TitleF3,FirstName4.FirstName,FirstName4.LastName,FirstName4.DobStr,FirstName4.Nationality,FirstName4.DocumentType,FirstName4.IssuingCountryName,FirstName4.DocumentNumber,FirstName4.PassportExpiryDateStr);
			    passengersDetails.adult_D5(PnrDetails,FirstName5.TitleF3,FirstName5.FirstName,FirstName5.LastName,FirstName5.DobStr,FirstName5.Nationality,FirstName5.DocumentType,FirstName5.IssuingCountryName,FirstName5.DocumentNumber,FirstName5.PassportExpiryDateStr);
			}
			
			else if (totalPassengersString.equals("6")) {
				System.out.println("totalPassengers5:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			    passengersDetails.adult_D3(PnrDetails,FirstName3.TitleF3,FirstName3.FirstName,FirstName3.LastName,FirstName3.DobStr,FirstName3.Nationality,FirstName3.DocumentType,FirstName3.IssuingCountryName,FirstName3.DocumentNumber,FirstName3.PassportExpiryDateStr);
			    passengersDetails.adult_D4(PnrDetails,FirstName4.TitleF3,FirstName4.FirstName,FirstName4.LastName,FirstName4.DobStr,FirstName4.Nationality,FirstName4.DocumentType,FirstName4.IssuingCountryName,FirstName4.DocumentNumber,FirstName4.PassportExpiryDateStr);
			    passengersDetails.adult_D5(PnrDetails,FirstName5.TitleF3,FirstName5.FirstName,FirstName5.LastName,FirstName5.DobStr,FirstName5.Nationality,FirstName5.DocumentType,FirstName5.IssuingCountryName,FirstName5.DocumentNumber,FirstName5.PassportExpiryDateStr);
			    passengersDetails.adult_D6(PnrDetails,FirstName6.TitleF3,FirstName6.FirstName,FirstName6.LastName,FirstName6.DobStr,FirstName6.Nationality,FirstName6.DocumentType,FirstName6.IssuingCountryName,FirstName6.DocumentNumber,FirstName6.PassportExpiryDateStr);
			   	
			}
			
			else if (totalPassengersString.equals("7")) {
				System.out.println("totalPassengers5:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			    passengersDetails.adult_D3(PnrDetails,FirstName3.TitleF3,FirstName3.FirstName,FirstName3.LastName,FirstName3.DobStr,FirstName3.Nationality,FirstName3.DocumentType,FirstName3.IssuingCountryName,FirstName3.DocumentNumber,FirstName3.PassportExpiryDateStr);
			    passengersDetails.adult_D4(PnrDetails,FirstName4.TitleF3,FirstName4.FirstName,FirstName4.LastName,FirstName4.DobStr,FirstName4.Nationality,FirstName4.DocumentType,FirstName4.IssuingCountryName,FirstName4.DocumentNumber,FirstName4.PassportExpiryDateStr);
			    passengersDetails.adult_D5(PnrDetails,FirstName5.TitleF3,FirstName5.FirstName,FirstName5.LastName,FirstName5.DobStr,FirstName5.Nationality,FirstName5.DocumentType,FirstName5.IssuingCountryName,FirstName5.DocumentNumber,FirstName5.PassportExpiryDateStr);
			    passengersDetails.adult_D6(PnrDetails,FirstName6.TitleF3,FirstName6.FirstName,FirstName6.LastName,FirstName6.DobStr,FirstName6.Nationality,FirstName6.DocumentType,FirstName6.IssuingCountryName,FirstName6.DocumentNumber,FirstName6.PassportExpiryDateStr);
			    passengersDetails.adult_D7(PnrDetails,FirstName7.TitleF3,FirstName7.FirstName,FirstName7.LastName,FirstName7.DobStr,FirstName7.Nationality,FirstName7.DocumentType,FirstName7.IssuingCountryName,FirstName7.DocumentNumber,FirstName7.PassportExpiryDateStr);
			   	
			}
			
			else if (totalPassengersString.equals("8")) {
				System.out.println("totalPassengers5:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			    passengersDetails.adult_D3(PnrDetails,FirstName3.TitleF3,FirstName3.FirstName,FirstName3.LastName,FirstName3.DobStr,FirstName3.Nationality,FirstName3.DocumentType,FirstName3.IssuingCountryName,FirstName3.DocumentNumber,FirstName3.PassportExpiryDateStr);
			    passengersDetails.adult_D4(PnrDetails,FirstName4.TitleF3,FirstName4.FirstName,FirstName4.LastName,FirstName4.DobStr,FirstName4.Nationality,FirstName4.DocumentType,FirstName4.IssuingCountryName,FirstName4.DocumentNumber,FirstName4.PassportExpiryDateStr);
			    passengersDetails.adult_D5(PnrDetails,FirstName5.TitleF3,FirstName5.FirstName,FirstName5.LastName,FirstName5.DobStr,FirstName5.Nationality,FirstName5.DocumentType,FirstName5.IssuingCountryName,FirstName5.DocumentNumber,FirstName5.PassportExpiryDateStr);
			    passengersDetails.adult_D6(PnrDetails,FirstName6.TitleF3,FirstName6.FirstName,FirstName6.LastName,FirstName6.DobStr,FirstName6.Nationality,FirstName6.DocumentType,FirstName6.IssuingCountryName,FirstName6.DocumentNumber,FirstName6.PassportExpiryDateStr);
			    passengersDetails.adult_D7(PnrDetails,FirstName7.TitleF3,FirstName7.FirstName,FirstName7.LastName,FirstName7.DobStr,FirstName7.Nationality,FirstName7.DocumentType,FirstName7.IssuingCountryName,FirstName7.DocumentNumber,FirstName7.PassportExpiryDateStr);
			    passengersDetails.adult_D8(PnrDetails,FirstName8.TitleF3,FirstName8.FirstName,FirstName8.LastName,FirstName8.DobStr,FirstName8.Nationality,FirstName8.DocumentType,FirstName8.IssuingCountryName,FirstName8.DocumentNumber,FirstName8.PassportExpiryDateStr);
			    	
			}
			
			else if (totalPassengersString.equals("9")) {
				System.out.println("totalPassengers5:"+totalPassengersString);
				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				passengersDetails.adult_D2(PnrDetails,FirstName2.TitleF3,FirstName2.FirstName,FirstName2.LastName,FirstName2.DobStr,FirstName2.Nationality,FirstName2.DocumentType,FirstName2.IssuingCountryName,FirstName2.DocumentNumber,FirstName2.PassportExpiryDateStr);
			    passengersDetails.adult_D3(PnrDetails,FirstName3.TitleF3,FirstName3.FirstName,FirstName3.LastName,FirstName3.DobStr,FirstName3.Nationality,FirstName3.DocumentType,FirstName3.IssuingCountryName,FirstName3.DocumentNumber,FirstName3.PassportExpiryDateStr);
			    passengersDetails.adult_D4(PnrDetails,FirstName4.TitleF3,FirstName4.FirstName,FirstName4.LastName,FirstName4.DobStr,FirstName4.Nationality,FirstName4.DocumentType,FirstName4.IssuingCountryName,FirstName4.DocumentNumber,FirstName4.PassportExpiryDateStr);
			    passengersDetails.adult_D5(PnrDetails,FirstName5.TitleF3,FirstName5.FirstName,FirstName5.LastName,FirstName5.DobStr,FirstName5.Nationality,FirstName5.DocumentType,FirstName5.IssuingCountryName,FirstName5.DocumentNumber,FirstName5.PassportExpiryDateStr);
			    passengersDetails.adult_D6(PnrDetails,FirstName6.TitleF3,FirstName6.FirstName,FirstName6.LastName,FirstName6.DobStr,FirstName6.Nationality,FirstName6.DocumentType,FirstName6.IssuingCountryName,FirstName6.DocumentNumber,FirstName6.PassportExpiryDateStr);
			    passengersDetails.adult_D7(PnrDetails,FirstName7.TitleF3,FirstName7.FirstName,FirstName7.LastName,FirstName7.DobStr,FirstName7.Nationality,FirstName7.DocumentType,FirstName7.IssuingCountryName,FirstName7.DocumentNumber,FirstName7.PassportExpiryDateStr);
			    passengersDetails.adult_D8(PnrDetails,FirstName8.TitleF3,FirstName8.FirstName,FirstName8.LastName,FirstName8.DobStr,FirstName8.Nationality,FirstName8.DocumentType,FirstName8.IssuingCountryName,FirstName8.DocumentNumber,FirstName8.PassportExpiryDateStr);
			    passengersDetails.adult_D9(PnrDetails,FirstName9.TitleF3,FirstName9.FirstName,FirstName9.LastName,FirstName9.DobStr,FirstName9.Nationality,FirstName9.DocumentType,FirstName9.IssuingCountryName,FirstName9.DocumentNumber,FirstName9.PassportExpiryDateStr);
					
			}
			
           
        } 
        else if (paxList.size() == 1) {
        	 if (totalPassengersString.equals("1")) {
                 FirstName1 = paxList.get(0); 
                 F_phoneNumber=FirstName1.PhoneNumber;
                 F_FirstName=FirstName1.FirstName;
                 F_LastName=FirstName1.LastName;
    		     F_phoneNumber = F_phoneNumber.replaceAll("\\s", ""); 
    			 randomMail();
    			  F_CustomeremailId=FirstName1.Email;
    			  String [] Customeremail=F_CustomeremailId.split("@");
    			 F_emailWithCustomerName=Customeremail[0]+"@"+F_email_Random;
    			 F_Customer_Email=Customeremail[0]+".@"+F_email_Random; 
    			 F_mobileCode=FirstName1.MobileCode;
          	 }
        	 
        	 if (totalPassengersString.equals("1")) {
        		
 				System.out.println("totalPassengers1:"+totalPassengersString);
 				passengersDetails.adult_D1(PnrDetails,FirstName1.TitleF3,FirstName1.FirstName,FirstName1.LastName,FirstName1.DobStr,FirstName1.Nationality,FirstName1.DocumentType,FirstName1.IssuingCountryName,FirstName1.DocumentNumber,FirstName1.PassportExpiryDateStr);
				}
          
        } 
        else {
            System.out.println("There are not enough elements in the list.");
        }
		

		 
	}
	
	
	public static void randomMail() {
		F_email_Random = PageUtils.MailRandom();
		
	}

	public static void enterContactDetails(WebDriver driver, Database PnrDetails, double Amount, double UserPaidAmount)
			throws Exception {

		int Bag = Integer.parseInt(PnrDetails.Baggage);
		int InBag = Integer.parseInt(PnrDetails.InBaggage);
		wingiePage.btn_Pay_screenShot(PnrDetails);
		
		wingiePage.country_code().click(); 

		wingiePage.country_code_search().clear();
		wingiePage.country_code_search().sendKeys(F_mobileCode);
	    Thread.sleep(1000);
	    wingiePage.country_code_search().sendKeys(Keys.ENTER);
		if (F_phoneNumber.startsWith("0")) {
			F_phoneNumber = F_phoneNumber.substring(1); // Remove leading zero
        }
        System.out.println(F_phoneNumber);
		wingiePage.txt_Mobile_Number().sendKeys(F_phoneNumber);
		//wingiePage.txt_email().clear();
		wingiePage.txt_email().sendKeys(F_emailWithCustomerName);
		System.out.println(F_emailWithCustomerName);
		Thread.sleep(1000);
		try {
		   wingiePage.regularcheckin().click();
		}catch (Exception e) {
			wingiePage.btn_Continue().click();
		}
		
		
		wingiePage.btn_Pay_screenShot(PnrDetails);
		Thread.sleep(1000);
		
		
		ContinuePassengerPage(driver, PnrDetails, Amount, UserPaidAmount);

	}
	


	public static void ContinuePassengerPage(WebDriver driver, Database PnrDetails, double Amount,double UserPaidAmount) throws Exception {

		wingiePage.btn_Continue().click();
		
		System.out.println("ENTER PASSENGER DETAILS AND CLICK ON CONTINUE BUTTON");
		PageUtils.waitForFixedTime(BrowserContants.WAIT_10_SEC);

		try {
			//wingiePage.txt_skip_bag_Page();
			PageUtils.isElementLocated(driver,	By.xpath("//span[contains(text(),'Basic Support')]"));
			Thread.sleep(3000);
			System.out.println("✅ Addons Page Displayed");
			//addons_service_Option(driver);
			
			String WingieAmount = wingiePage.total_Amount().getText().replaceAll("[^0-9.]", "");
			Wingie_WEBAMOUNT = Float.parseFloat(WingieAmount);
			if (WEBAMOUNT >= Wingie_WEBAMOUNT) {
				addons_service_Option(driver);
				} 
			else {
				addons_service_Option(driver);
			}
			
			wingiePage.btn_Continue().click();
			PageUtils.waitForFixedTime(BrowserContants.WAIT_3_SEC);
			Payment_Page(driver, PnrDetails, Amount, UserPaidAmount);
		} catch (Exception e) {
			
		}
	}
	public static void addons_service_Option(WebDriver driver) throws Exception {
		
		try {
			
			WebElement radio_btn_basic = wingiePage.btn_basic_support();
			WebElement radio_btn_prime = wingiePage.btn_prime_support();
			radio_btn_basic.click();
		    radio_btn_prime.click();
		    radio_btn_basic.click();
		    radio_btn_basic.click();
		    radio_btn_basic.click();
		    System.out.println("Basic Support Addon selected");
		    Thread.sleep(3000);

		    
		}catch (Exception ee) {
			
			try {
				
				WebElement radio_btn_basic = wingiePage.btn_basic_support2();
				WebElement radio_btn_prime = wingiePage.btn_prime_support();
				radio_btn_basic.click();
			    radio_btn_prime.click();
			    radio_btn_basic.click();
			    radio_btn_basic.click();
			    radio_btn_basic.click();
			    System.out.println("Basic Support Addon selected");
			    Thread.sleep(3000);

			    
			}catch (Exception e) {
				
				System.out.println("Basic Support Addon not selected");
				Thread.sleep(3000);
			}
		}
		
		
	}

	

public static void Payment_Page(WebDriver driver, Database PnrDetails, double Amount, double UserPaidAmount) throws Exception
{
	try {
	PageUtils.isElementLocated(driver,	By.xpath("//h1[contains(text(),'Payment Options')]"));
	}
	catch (Exception e) {
		wingiePage.btn_Continue().click();
		PageUtils.waitForFixedTime(BrowserContants.WAIT_3_SEC);
		PageUtils.isElementLocated(driver,	By.xpath("//h1[contains(text(),'Payment Options')]"));
		
	}
	
	checkFlightDepartureDate(driver, PnrDetails);
	checkFlightTimings(driver, PnrDetails);
	checkFlightNumber(driver, PnrDetails);
	PageUtils.waitForFixedTime(BrowserContants.WAIT_3_SEC);
	WebSiteAmount = wingiePage.paymentPage_total_Amount().getText().replaceAll("[^0-9.]", "");
	String WEB = WebSiteAmount.replaceAll(",", "");
	WEBAMOUNT = Float.parseFloat(WEB);
	System.out.println("WebSite Amount is SAR :" + WEBAMOUNT);
  
	if (UserPaidAmount >= WEBAMOUNT) {

		System.out.println("API Amount:" + PnrDetails.Amount);
		System.out.println("WebSite Amount:" + WebSiteAmount);
		wingiePage.select_creditCard(PnrDetails).click();
		enetCardApi(PnrDetails);
		PageUtils.waitForFixedTime(BrowserContants.WAIT_2_SEC);
	} else {
			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, " " + WebSiteAmount+ " Website amount is greater than " + PnrDetails.UserPaidAmount + " UserPaidAmount");
			System.out.println(WEBAMOUNT + " Website amount is greater than "+ PnrDetails.UserPaidAmount + " UserPaidAmount");
			driver.quit();
		
	}
}

	public static void checkFlightNumber2(WebDriver driver, Database PnrDetails)throws InterruptedException, IOException {
		if ("OneWay".equals(PnrDetails.TripType)) {
			
			List<WebElement> flights = driver.findElements(By.cssSelector("[data-testid='flightNumber']"));

				String FlightNumberDep = "";

				if (!flights.isEmpty()) {
				    FlightNumberDep = flights.get(0).getAttribute("data-flight-number");
				    
				} else {
				    System.out.println("❌ No flights found");
				}

			if (PnrDetails.DepartureFlightNumber.equals(FlightNumberDep)) {
				System.out.println("REHLAT FLIGHT NUMBER:" + PnrDetails.DepartureFlightNumber+ " Wingie F3 FLIGHT NUMBER:" + FlightNumberDep);
			} else {
				System.out.println("REHLAT FLIGHT NUMBER:" + PnrDetails.DepartureFlightNumber+ " Wingie F3 FLIGHT NUMBER:" + FlightNumberDep);
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT NO & Wingie F3 FLIGHT DOES NOT MATCH");
				System.out.println("REHLAT FLIGHT NO & Wingie F3 FLIGHT NO DOES NOT MATCH");
				driver.quit();
			}
		}

		else if ("RoundTrip".equals(PnrDetails.TripType)) {
			List<WebElement> flights = driver.findElements(By.cssSelector("[data-testid='flightNumber']"));

				String FlightNumberDep = "";
				String FlightNumberRet = "";

				if (!flights.isEmpty()) {
				    FlightNumberDep = flights.get(0).getAttribute("data-flight-number");
				    FlightNumberRet = flights.get(1).getAttribute("data-flight-number");
				    
				    System.out.println("Departure Flight: " + FlightNumberDep);
				} else {
				    System.out.println("❌ No flights found");
				}


			if (PnrDetails.DepartureFlightNumber.equals(FlightNumberDep)) {
				System.out.println("REHLAT FLIGHT1 NUMBER:" + PnrDetails.DepartureFlightNumber+ " Wingie F3 FLIGHT1 NUMBER:" + FlightNumberDep);
			} else {
				System.out.println("REHLAT FLIGHT1 NUMBER:" + PnrDetails.DepartureFlightNumber+ " Wingie F3 FLIGHT1 NUMBER:" + FlightNumberDep);
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT1 NO & Wingie F3 FLIGHT1 DOES NOT MATCH");
				System.out.println("REHLAT FLIGHT1 NO & FLYADEAL FLIGHT1 NO DOES NOT MATCH");
				driver.quit();
			}

			if (PnrDetails.ReturnFlightNumber.equals(FlightNumberRet)) {
				System.out.println("REHLAT FLIGHT2 NUMBER:" + PnrDetails.ReturnFlightNumber+ " Wingie F3 FLIGHT2 NUMBER:" + FlightNumberRet);
			} else {
				System.out.println("REHLAT FLIGHT2 NUMBER:" + PnrDetails.ReturnFlightNumber+ " Wingie F3 FLIGHT2 NUMBER:" + FlightNumberRet);
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT2 NO & Wingie F3 FLIGHT2 DOES NOT MATCH");
				System.out.println("REHLAT FLIGHT2 NO & FLYADEAL FLIGHT2 NO DOES NOT MATCH");
				driver.quit();
			}
		}

	}
	
	
	public static void checkFlightNumber(WebDriver driver, Database PnrDetails)
			throws InterruptedException, IOException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> flights = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("[data-testid='flightNumber']")));

		if (flights.isEmpty()) {
			System.out.println("❌ No flights found");
			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "NO FLIGHTS FOUND");
			return;
		}

		// Get departure
		String depFlight = flights.get(0).getAttribute("data-flight-number");

		// Get return (if exists)
		String retFlight = flights.size() > 1 ? flights.get(1).getAttribute("data-flight-number") : "";

		//System.out.println("Departure: " + depFlight);
		//System.out.println("Return: " + retFlight);

		// 🔹 Validate Departure
		if (!PnrDetails.DepartureFlightNumber.equals(depFlight)) {
			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "DEPARTURE FLIGHT MISMATCH");
			System.out.println("❌ Departure flight mismatch");
			driver.quit();
			return;
		} else {
			System.out.println("✅ Departure flight matched");
		}

		// 🔹 Validate Return (only for RoundTrip)
		if ("RoundTrip".equalsIgnoreCase(PnrDetails.TripType)) {

			if (retFlight.isEmpty()) {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "RETURN FLIGHT NOT FOUND");
				System.out.println("❌ Return flight missing");
				driver.quit();
				return;
			}

			if (!PnrDetails.ReturnFlightNumber.equals(retFlight)) {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "RETURN FLIGHT MISMATCH");
				System.out.println("❌ Return flight mismatch");
				driver.quit();
			} else {
				System.out.println("✅ Return flight matched");
			}
		}
	}

	public static void checkFlightTimings2(WebDriver driver, Database PnrDetails)
			throws InterruptedException, IOException {
		if ("OneWay".equals(PnrDetails.TripType)) {
			
			String FlightDepartureStartTime = driver.findElement(By.cssSelector("[data-testid='departureFlightTime']")).getAttribute("data-time");


			if (PnrDetails.DepartureStartTime.equals(FlightDepartureStartTime)) {
				System.out.println("REHLAT FLIGHT TIME:" + PnrDetails.DepartureStartTime + " Wingie F3 FLIGHT TIME:"
						+ FlightDepartureStartTime);
			} else {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT TIMING & Wingie F3 FLIGHT TIMING DOES NOT MATCH(document details element not found)");
				System.out.println("REHLAT FLIGHT TIMING & Wingie F3 FLIGHT TIMING DOES NOT MATCH");
				driver.quit();
			}
		}

		else if ("RoundTrip".equals(PnrDetails.TripType)) {
			List<WebElement> times = driver.findElements(
				    By.cssSelector("[data-testid='departureFlightTime']")
				);

				for (WebElement time : times) {
				    //System.out.println(time.getText());  
				}
				String FlightDepartureStartTime = driver.findElements(By.cssSelector("[data-testid='departureFlightTime']")).get(0).getText();
				String FlightReturnStartTime = driver.findElements(By.cssSelector("[data-testid='departureFlightTime']")).get(1).getText();

			if (PnrDetails.DepartureStartTime.equals(FlightDepartureStartTime)) {
				System.out.println("REHLAT FLIGHT2 TIME:" + PnrDetails.DepartureStartTime + " Wingie F3 FLIGHT2 TIME:"
						+ FlightDepartureStartTime);
			} else {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT TIMING & Wingie F3 FLIGHT TIMING DOES NOT MATCH(document details element not found)");
				System.out.println("REHLAT FLIGHT TIMING & Wingie F3 FLIGHT TIMING DOES NOT MATCH");
				driver.quit();
			}

			if (PnrDetails.ReturnStartTime.equals(FlightReturnStartTime)) {
				System.out.println("REHLAT FLIGHT2 ReturnStartTime:" + PnrDetails.ReturnStartTime
						+ " Wingie F3 FLIGHT2 ReturnStartTime:" + FlightReturnStartTime);
			} else {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,
						"REHLAT FLIGHT2 TIMING & Wingie F3 FLIGHT2 TIMING DOES NOT MATCH(document details element not found)");
				System.out.println("REHLAT FLIGHT2 TIMING & Wingie F3 FLIGHT2 TIMING DOES NOT MATCH");
				driver.quit();
			}

		}

	}

	public static void checkFlightTimings(WebDriver driver, Database PnrDetails)throws InterruptedException, IOException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> times = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.cssSelector("[data-testid='departureFlightTime']")));

		if (times.isEmpty()) {
			System.out.println("❌ No flight timings found");
			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "NO FLIGHT TIMINGS FOUND");
			return;
		}

		// Always use attribute (more stable)
		String depTime = times.get(0).getAttribute("data-time");

		String retTime = (times.size() > 1) ? times.get(1).getAttribute("data-time") : "";

		//System.out.println("Departure Time: " + depTime);
		//System.out.println("Return Time: " + retTime);

		// 🔹 Validate Departure
		if (!PnrDetails.DepartureStartTime.equals(depTime)) {
			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "DEPARTURE TIME MISMATCH");
			System.out.println("❌ Departure time mismatch");
			driver.quit();
			return;
		} else {
			System.out.println("✅ Departure time matched");
		}

		// 🔹 Validate Return (only RoundTrip)
		if ("RoundTrip".equalsIgnoreCase(PnrDetails.TripType)) {

			if (retTime.isEmpty()) {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "RETURN TIME NOT FOUND");
				System.out.println("❌ Return time missing");
				driver.quit();
				return;
			}

			if (!PnrDetails.ReturnStartTime.equals(retTime)) {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "RETURN TIME MISMATCH");
				System.out.println("❌ Return time mismatch");
				driver.quit();
			} else {
				System.out.println("✅ Return time matched");
			}
		}
	}
	
	public static void checkFlightDepartureDate2(WebDriver driver, Database PnrDetails)throws InterruptedException, IOException, ParseException {

		

		if ("OneWay".equals(PnrDetails.TripType)) {
			
			String depDateTime = driver.findElement(By.cssSelector("[data-testid='DepartureFlightDateTime']")).getAttribute("data-date");
			String Flight_DeptDate = depDateTime.split(" ")[0];

			LocalDate date = LocalDate.parse(Flight_DeptDate);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

			String FlightDeptDate = date.format(formatter);

			System.out.println(FlightDeptDate);
			

			if (PnrDetails.DepartureDate.equals(FlightDeptDate)) {
				System.out.println("REHLAT FLIGHT Dept Date: " + PnrDetails.DepartureDate+ " FLYADEAL FLIGHT Dept Date: " + FlightDeptDate);
			} else {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT DEPARTURE DATE & Wingie F3 FLIGHT DEPARTURE DATE DOES NOT MATCH");
				System.out.println("REHLAT FLIGHT DEPARTURE DATE & Wingie F3 FLIGHT DEPARTURE DATE DOES NOT MATCH");
				driver.quit();
			}
		}

		else if ("RoundTrip".equals(PnrDetails.TripType)) {
			
			List<WebElement> dates = driver.findElements(By.cssSelector("[data-testid='DepartureFlightDateTime']"));

			String Flight1_DeptDate = dates.get(0).getAttribute("data-date");
			String Flight2_DeptDate = (dates.size() > 1) ? dates.get(1).getAttribute("data-date") : "";

			// Formatters
			DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
			DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

			// Flight 1
			String Flight1DeptDate = LocalDateTime.parse(Flight1_DeptDate, inputFormat).format(outputFormat);

			// Flight 2 (safe)
			String Flight2DeptDate = Flight2_DeptDate.isEmpty() ? "": LocalDateTime.parse(Flight2_DeptDate, inputFormat).format(outputFormat);
	
            
			if (PnrDetails.DepartureDate.equals(Flight1DeptDate)) {
				System.out.println("REHLAT FLIGHT1 Dept Date: " +PnrDetails.DepartureDate.replaceAll("-", "")
						+ " FLYADEAL FLIGHT1 Dept Date:" + Flight1DeptDate);
			} else {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT DEPARTURE DATE & Wingie F3 FLIGHT DEPARTURE DATE DOES NOT MATCH");
				System.out.println("REHLAT FLIGHT DEPARTURE DATE & Wingie F3 FLIGHT DEPARTURE DATE DOES NOT MATCH");
				driver.quit();
			}

			
			if (PnrDetails.ReturnDate.equals(Flight2DeptDate)) {
				System.out.println("REHLAT FLIGHT2 Dept Date:" +PnrDetails.ReturnDate+ " Wingie F3 FLIGHT2 Dept Date:" + Flight2DeptDate);
			} else {
				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId,"REHLAT FLIGHT RETURN DATE & FLYADEAL FLIGHT RETURN DATE DOES NOT MATCH");
				System.out.println("REHLAT FLIGHT2 DEPARTURE DATE & Wingie F3 FLIGHT2 DEPARTURE DATE DOES NOT MATCH");
				driver.quit();
			}
		}

	}
	
	public static void checkFlightDepartureDate(WebDriver driver, Database PnrDetails)
			throws InterruptedException, IOException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> dates = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.cssSelector("[data-testid='DepartureFlightDateTime']")));

		if (dates.isEmpty()) {

			System.out.println("❌ No flight dates found");

			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "NO FLIGHT DATES FOUND");

			return;
		}

		// 🔹 INPUT FORMAT
		DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd-MMMM-yyyy", Locale.ENGLISH);

		// =====================================================
		// FLIGHT 1
		// =====================================================

		String flight1Raw = dates.get(0).getAttribute("data-date");

		
		LocalDate depDate = LocalDateTime.parse(flight1Raw, inputFormat).toLocalDate();

		String flight1Date = depDate.format(outputFormat);

		// =====================================================
		// FLIGHT 2
		// =====================================================

		String flight2Date = "";

		if (dates.size() > 1) {

			String flight2Raw = dates.get(1).getAttribute("data-date");

			// 🔹 CHANGED HERE
			// Added .toLocalDate()
			LocalDate retDate = LocalDateTime.parse(flight2Raw, inputFormat).toLocalDate();

			flight2Date = retDate.format(outputFormat);
		}

		// =====================================================
		// PRINT VALUES
		// =====================================================

		System.out.println("Expected Departure Date : " + PnrDetails.DepartureDate);

		System.out.println("Actual Departure Date   : " + flight1Date);

		System.out.println("Expected Return Date    : " + PnrDetails.ReturnDate);

		System.out.println("Actual Return Date      : " + flight2Date);

		// =====================================================
		// VALIDATE DEPARTURE
		// =====================================================

		if (!PnrDetails.DepartureDate.equalsIgnoreCase(flight1Date)) {

			passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "DEPARTURE DATE MISMATCH");

			System.out.println("❌ Departure date mismatch");

			driver.quit();
			return;

		} else {

			System.out.println("✅ Departure date matched");
		}

		// =====================================================
		// VALIDATE RETURN
		// =====================================================

		if ("RoundTrip".equalsIgnoreCase(PnrDetails.TripType)) {

			if (flight2Date.isEmpty()) {

				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "RETURN DATE NOT FOUND");

				System.out.println("❌ Return date missing");

				driver.quit();
				return;
			}

			if (!PnrDetails.ReturnDate.equalsIgnoreCase(flight2Date)) {

				passengersDetails.returnStatus_fail(PnrDetails.Domain, PnrDetails.PnrId, "RETURN DATE MISMATCH");

				System.out.println("❌ Return date mismatch");

				driver.quit();

			} else {

				System.out.println("✅ Return date matched");
			}
		}
	}

	public static void enterCardDetails_NEC(Database PnrDetails) throws Exception {

		
        try {
			wingiePage.select_creditCard(PnrDetails).click();
			wingiePage.txt_CardNumber().sendKeys(cardNumber);
			wingiePage.drp_ExpMonth().click();
			Thread.sleep(1000);
			wingiePage.card_select_Month(expiryMonth);
			wingiePage.drp_ExpYear().click();
			wingiePage.card_select_Year(expiryYear);
			wingiePage.txt_CVV_Number().sendKeys(CVV);
			wingiePage.btn_Pay_screenShot(PnrDetails);
			wingiePage.btn_Pay(PnrDetails).click();
			System.out.println("CLICK ON PAY BUTTON");
			PageUtils.waitForFixedTime(BrowserContants.WAIT_5_SEC);
			wingiePage.btn_Pay_screenShot(PnrDetails);
			// TimeUnit.MINUTES.sleep(1);
		} catch (Exception e) {

			
		}
        
		String PnrNum = GetPnr(driver, PnrDetails);
		PnrId = PnrNum;
		try {

			returnStatus(PnrDetails, PnrNum, WebSiteAmount);
			System.out.println("PNR Updated Succeesfully");
		} catch (Exception e) {

		}

		generateMail(PnrDetails);

		try {
			TimeUnit.SECONDS.sleep(2);
			returnStatus(PnrDetails, PnrNum, WebSiteAmount);
			System.out.println("2nd Time PNR Updated Succeesfully");
		} catch (Exception e) {

		}
	}



	public static String GetPnr(WebDriver driver, Database PnrDetails) throws Exception {

		System.out.println("CurrencyCode:" + currencyCode);
		Thread.sleep(20000);
		//wingiePage.btn_Pay_screenShot(PnrDetails);
		try {
			wingiePage.select_creditCard(PnrDetails).click();
			wingiePage.txt_CardNumber().sendKeys(cardNumber);
			wingiePage.drp_ExpMonth().click();
			Thread.sleep(1000);
			wingiePage.card_select_Month(expiryMonth);
			Thread.sleep(500);
			wingiePage.drp_ExpYear().click();
			Thread.sleep(500);
			wingiePage.card_select_Year(expiryYear);
			Thread.sleep(1000);
			wingiePage.txt_CVV_Number().sendKeys(CVV);
			wingiePage.btn_Pay(PnrDetails).click();
			Thread.sleep(30000);
			
			
		}
		catch (Exception e) {
			
		}
		
			
		
		
		wingiePage.popup_pnr_page();
		//waitAndCloseQRModal(driver);

		try {
			String BookingStatus = wingiePage.PNR_Confirm_Text(PnrDetails).getText();
			String BookingReference = BookingStatus.split(" ")[0];
			if ("Flight".equals(BookingReference)) {
				
				
				if ("OneWay".equals(PnrDetails.TripType)) {
					//success-flight0-return-pnr
					PnrId = wingiePage.PNR_ID(PnrDetails).getText().replaceAll(" ", "");
					System.out.println("Booking Reference:" + PnrId);
					System.out.println(BookingStatus);
					PageUtils.waitForFixedTime(BrowserContants.WAIT_1_SEC);
				}
				else {
					String Dep_PnrId = wingiePage.PNR_ID(PnrDetails).getText().replaceAll(" ", "");
					String Ret_PnrId = wingiePage.PNR_ID_return(PnrDetails).getText().replaceAll(" ", "");
					PnrId=Dep_PnrId+" - "+Ret_PnrId;
					System.out.println("Booking Reference:" + PnrId);
					System.out.println(BookingStatus);
					PageUtils.waitForFixedTime(BrowserContants.WAIT_1_SEC);
				}
				
				wingiePage.pnrpage_total_Amount().click();
				WebSiteAmount = wingiePage.pnrpage_total_Amount().getText().replaceAll("[^0-9.]", "").replaceAll(",", "").replace("SAR", "");
				
				
			}

			else {
				
			}

		} catch (Exception e3) {
			
			try {
				PnrId = driver.findElement(By.xpath("//span[contains(@data-testid,'departure-pnr')]")).getText().replaceAll(" ", "");
				System.out.println("Booking Reference:" + PnrId);
				PageUtils.waitForFixedTime(BrowserContants.WAIT_1_SEC);
			}
			catch (Exception e) {
				
			}
			wingiePage.btn_Pay_screenShot(PnrDetails);
			generateMail_PNR_NotUpdated(driver, PnrDetails);
			wingiePage.btn_Pay_screenShot(PnrDetails);
			browser_Quit(driver, PnrDetails);

		}

		return PnrId;
	}

	public static void waitAndCloseQRModal(WebDriver driver) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

	    // Page load
	    wait.until(d -> ((JavascriptExecutor) d)
	            .executeScript("return document.readyState")
	            .equals("complete"));

	    // URL check
	    wait.until(ExpectedConditions.urlContains("payment-success"));

	    // Popup close
	    try {
	        WebElement closeBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.cssSelector("[data-testid='success-qr-modal-close']")
	            )
	        );

	        ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", closeBtn);

	        System.out.println("✅ QR Modal closed");

	    } catch (Exception e) {
	        System.out.println("⚠ QR Modal not displayed");
	    }
	}
	
	public static void browser_Quit(WebDriver driver, Database PnrDetails) throws Exception {
		driver.quit();
		System.out.println("Browser Closed");
	}



    
	public static void fareHikeMail_FlyadealTeam(WebDriver driver, Database pnrDetails) throws Exception {

		StringBuilder htmlStringBuilder = new StringBuilder();
		System.out.println("Started");
		HtmlEmail email = new HtmlEmail();
		email.setHostName("smtp.googlemail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator("gopi.cherukumalli@rehlat.com", "kcgp vrlc siod uwxb"));
		email.setSSLOnConnect(true);
		email.setFrom("gopich3889@gmail.com");
		email.setSubject("REG: Fare Hike - " + pnrDetails.Domain + " Booking ID - " + pnrDetails.PnrId + "");
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Dear Team,</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>The below booking resulted in a Fare hike.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append(
				"<tr>Please collect the fare hike amount from the customer through an additional payment link.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder
				.append("<tr><b>Customer Paid Amount : " + pnrDetails.UserPaidAmount + "</b> </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder
				.append("<tr><b>Current Flight Available Price      : " + wingieModule.WebSiteAmount + "</b> </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>--</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr> Thanks & Regards  </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr><b> Gopi Cherukumalli  </b></tr>"));

		email.addTo("api.operations@rehlat.com");
		email.addCc("tariqraza@rehlat.com");
		email.addCc("sreenivas.bodige@rehlat.com");
		// email.addCc("gopi.cherukumalli@rehlat.com");
		email.send();

	}


	public static void generateMail_PNR_NotUpdated(WebDriver driver, Database pnrDetails) throws Exception {
		
		if ("true".equals(VCNIsSuccessful)) {
		
		generateMail_GmailPNR(driver, pnrDetails);
		StringBuilder htmlStringBuilder = new StringBuilder();
		System.out.println("Started");
		HtmlEmail email = new HtmlEmail();
		email.setHostName("smtp.googlemail.com");
		email.setSmtpPort(465);
		System.out.println("PNR Not Updated :Sending Mail to OPS Team");
		email.setAuthenticator(new DefaultAuthenticator("gopi.cherukumalli@rehlat.com", "kcgp vrlc siod uwxb"));
		email.setSSLOnConnect(true);
		email.setFrom("gopich3889@gmail.com");
		email.setSubject("FlyaDeal Booking PNR Issue " + pnrDetails.Domain + " " + pnrDetails.PnrId);
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Dear Team,</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Please check PNR for " + pnrDetails.Domain + "_"
				+ pnrDetails.PnrId + " from flyadeal emails because NEC Card is generated for this booking. </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Please check with below Email ID in your Inbox.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder
				.append("<tr>Customer Email ID: <b>" +F_emailWithCustomerName+"</b> </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>--</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr> Thanks & Regards  </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr><b> Gopi Cherukumalli  </b></tr>"));
		email.addTo("qainterns@rehlat.com");
		//email.addCc("sreenivas.bodige@rehlat.com");
		email.addCc("gopi.cherukumalli@rehlat.com");
		email.send();

	 }
		else {
			System.out.println("Card not generated for this booking");
		}
	}
	public static void generateMail_GmailPNR(WebDriver driver, Database pnrDetails) throws Exception {

		Date depDate = new SimpleDateFormat("dd-MMM-yyyy").parse(pnrDetails.DepartureDate);
		SimpleDateFormat formatter = new SimpleDateFormat("d MMM yyyy");
		String strDate = formatter.format(depDate);
		System.out.println("strDate :" + strDate);

		StringBuilder htmlStringBuilder = new StringBuilder();
		System.out.println("Started");
		HtmlEmail email = new HtmlEmail();
		email.setHostName("smtp.googlemail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator("gopi.cherukumalli@rehlat.com", "kcgp vrlc siod uwxb"));
		email.setSSLOnConnect(true);
		email.setFrom("gopich3889@gmail.com");
		String s = F_FirstName.replaceAll(" ", "") + F_LastName.replaceAll(" ", "");
		email.setSubject("" + pnrDetails.Domain + " " + pnrDetails.PnrId + " " + passengersDetails.ProcessIdValue + " "
				+ s + " " + pnrDetails.DepartureFlightNumber + " " + pnrDetails.DepartureStartTime + " " + strDate + " "
				+ F_emailWithCustomerName + " " + transactionID + " " + currencyCode + "");
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Dear Team,</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Please check</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>--</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr> Thanks & Regards  </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr><b> Gopi Cherukumalli  </b></tr>"));

		email.addTo("automation@rehlat.com");
		email.send();

	}

	public static void sendMail_FlyadealTeam(WebDriver driver, Database pnrDetails) throws Exception {

		StringBuilder htmlStringBuilder = new StringBuilder();
		System.out.println("Started");
		HtmlEmail email = new HtmlEmail();
		email.setHostName("smtp.googlemail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator("gopi.cherukumalli@rehlat.com", "kcgp vrlc siod uwxb"));
		email.setSSLOnConnect(true);
		email.setFrom("gopich3889@gmail.com");
		email.setSubject("REG: Travel Document Error- " + pnrDetails.Domain + " Booking ID - " + pnrDetails.PnrId + "");
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Dear Team,</tr>"));
		email.setHtmlMsg(
				"" + htmlStringBuilder.append("<tr>The below booking resulted in a travel document error.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append(
				"<tr>Please collect the document from the customer and correct the pax details to confirm this booking.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append(
				"<tr>Kindly acknowledge back this email once the pax details are corrected and updated in the call center tool for this booking <b>"
						+ pnrDetails.PnrId + "</b>.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>--</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr> Thanks & Regards  </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr><b> Gopi Cherukumalli  </b></tr>"));

		email.addTo("api.operations@rehlat.com");
		email.addCc("team.operations@rehlat.com");
		email.addCc("tariqraza@rehlat.com");
		email.addCc("sreenivas.bodige@rehlat.com");
		// email.addCc("gopi.cherukumalli@rehlat.com");

		email.send();

	}
}
