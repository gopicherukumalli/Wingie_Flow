package FlyModules;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.HtmlEmail;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pageObjects.CardDetails;
import pageObjects.Database;
import pageObjects.PageUtils;
import pageObjects.Pax;
import pageObjects.wingiePage;




public class passengersDetails {
	
	static String email_Random;
	static String Nationality_I;
	
	
	static String phoneNumber;
	static String emailId;
	static String CountryCode;
	static String mobileCode;
	static String CityName;
	static int OneWayBag;
	static int RoundBag;
	static String AddAdditionalBag;
	static String Cvv;
	static WebDriver driver;
	
	static String CustomeremailId;
	static String ProcessIdValue="01";
	static String emailWithCustomerName;
	static String Customer_Email;
	
	static String cardNumber;
	static String CVV;
	static String expiryMonth;
	static String expiryYear;
	static String transactionID;
	static String currencyCode;
	static String VCNType;
	static String VCNIsSuccessful;
	
	
	
	public static void ENTER() throws AWTException, InterruptedException {

		Robot robot = new Robot();

		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
	}
	
	public static String getMonthNumber(String monthName) {

	    Map<String, String> monthMap = new HashMap<>();

	    monthMap.put("January", "01");
	    monthMap.put("February", "02");
	    monthMap.put("March", "03");
	    monthMap.put("April", "04");
	    monthMap.put("May", "05");
	    monthMap.put("June", "06");
	    monthMap.put("July", "07");
	    monthMap.put("August", "08");
	    monthMap.put("September", "09");
	    monthMap.put("October", "10");
	    monthMap.put("November", "11");
	    monthMap.put("December", "12");

	    return monthMap.get(monthName);
	}
	
	public static String normalizeNationality(String Nationality) {

	    if (Nationality == null) return Nationality;

	    if ("Bangladesch".equals(Nationality))
	        Nationality = "Bangladesh";

	    if ("Palestinian Territories".equals(Nationality))
	        Nationality = "Palestine";

	    if ("Britain".equals(Nationality))
	        Nationality = "United Kingdom";

	    if ("USA".equals(Nationality))
	        Nationality = "United States Of America";

	    if ("United States Minor Outlying Islands".equals(Nationality))
	        Nationality = "United States";

	    if ("Curaçao".equals(Nationality))
	        Nationality = "Curacao";

	    if ("Bosnia and Herzigovina".equals(Nationality))
	        Nationality = "Bosnia and Herzegovina";

	    if ("Democratic Republic of the Congo".equals(Nationality))
	        Nationality = "Congo";

	    if ("Cote d'Ivoire".equals(Nationality))
	        Nationality = "Ivory Coast";

	    if ("Macedonia(FYROM)".equals(Nationality))
	        Nationality = "Macedonia";

	    if ("East Timor".equals(Nationality))
	        Nationality = "Timor-Leste";

	    if ("Falkland Islands".equals(Nationality))
	        Nationality = "Falkland Islands (Malvinas)";

	    if ("Sint Maarten".equals(Nationality) || "Saint Maarten".equals(Nationality))
	        Nationality = "Saint Martin";

	    if ("Northern Cyprus".equals(Nationality))
	        Nationality = "Cyprus";

	    if ("Israel".equals(Nationality))
	        Nationality = "Palestine";

	    if ("Netherlands Antilles".equals(Nationality))
	        Nationality = "Netherlands";

	    if ("Swaziland".equals(Nationality))
	        Nationality = "Eswatini";

	    if ("Federated States of Micronesia".equals(Nationality))
	        Nationality = "Micronesia";

	    if ("Brunei Darussalam".equals(Nationality))
	        Nationality = "Brunei";

	    if ("Virgin Islands, British".equals(Nationality))
	        Nationality = "British Virgin Islands";

	    if ("Virgin Islands, U.S.".equals(Nationality))
	        Nationality = "United States Virgin Islands";

	    if ("Hong Kong SAR".equals(Nationality))
	        Nationality = "Hong Kong";

	    if ("Macau".equals(Nationality))
	        Nationality = "Macao";

	    if ("Republic of Kosovo".equals(Nationality))
	        Nationality = "Kosovo";

	    if ("Syrian Arab Republic".equals(Nationality))
	        Nationality = "Syria";

	    return Nationality;
	}
	
	public static void adult_D1(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		Nationality = normalizeNationality(Nationality);

		if (DocumentType.equals("National ID number")) {
			DocumentType = "National ID";
		}
		if (DocumentNumber.startsWith("1") && DocumentNumber.length() == 10) {
			DocumentType = "National ID";
			System.out.println("DocumentType - National ID");
		} else if (DocumentNumber.startsWith("2") && DocumentNumber.length() == 10) {
			DocumentType = "Iqama";
			System.out.println("DocumentType - Iqama");
		} else {
			DocumentType = "Passport";
			System.out.println("DocumentType - Passport");
		}
		System.out.println("p.TitleF3:-" + FirstName);
		System.out.println("Document number is:" + DocumentNumber);

		wingiePage.firstname_1().sendKeys(FirstName);
		wingiePage.lastname_1().sendKeys(LastName);
		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];
		String monthNumber = getMonthNumber(m);
		wingiePage.drp_year_1(y);
		Thread.sleep(500);
		wingiePage.drp_month_1(monthNumber);
		Thread.sleep(500);
		wingiePage.drp_date_1(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {
			wingiePage.drp_title_Male1().click();
			wingiePage.drp_title_Male1().click();
			System.out.println("Adult Type - " + Title);
		} else {
			wingiePage.drp_title_Female1().click();
			wingiePage.drp_title_Female1().click();
			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_1().sendKeys(DocumentNumber);
		

			Thread.sleep(500);

		} else {
			try {
				wingiePage.NotSA_Citizen_1().click();
				Thread.sleep(500);
			} catch (Exception e) {

			}
			wingiePage.passport_number1().sendKeys(DocumentNumber);
			String[] passportexpiry = PassportExpiryDate.split("-");
			String expirydate = passportexpiry[0];
			String expirymonth = passportexpiry[1];
			String expiryyear = passportexpiry[2];
			String expirymonthNumber = getMonthNumber(expirymonth);
			wingiePage.drp_expdate_1(expirydate);
			Thread.sleep(500);
			wingiePage.drp_expmonth_1(expirymonthNumber);
			Thread.sleep(500);
			wingiePage.drp_expyear_1(expiryyear);
			Thread.sleep(500);

			if (!Nationality.contains("Saudi")) {

				wingiePage.drp_Nationality_1(Nationality);
				System.out.println(Nationality);
				Thread.sleep(500);

			}

		}

	}

	public static void adult_D2(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		Nationality = normalizeNationality(Nationality);
		
		wingiePage.firstname_2().sendKeys(FirstName);
		wingiePage.lastname_2().sendKeys(LastName);
		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];
		String monthNumber = getMonthNumber(m);
		wingiePage.drp_year_2(y);
		Thread.sleep(500);
		wingiePage.drp_month_2(monthNumber);
		Thread.sleep(500);
		wingiePage.drp_date_2(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {
			wingiePage.drp_title_Male2().click();
			wingiePage.drp_title_Male2().click();
			System.out.println("Adult Type - " + Title);
		} else {
			wingiePage.drp_title_Female2().click();
			wingiePage.drp_title_Female2().click();
			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_2().sendKeys(DocumentNumber);
			

			Thread.sleep(500);

		} else {
			try {
				wingiePage.NotSA_Citizen_2().click();
				Thread.sleep(500);
			} catch (Exception e) {

			}
			wingiePage.passport_number2().sendKeys(DocumentNumber);
			String[] passportexpiry = PassportExpiryDate.split("-");
			String expirydate = passportexpiry[0];
			String expirymonth = passportexpiry[1];
			String expiryyear = passportexpiry[2];
			String expirymonthNumber = getMonthNumber(expirymonth);
			wingiePage.drp_expdate_2(expirydate);
			Thread.sleep(500);
			wingiePage.drp_expmonth_2(expirymonthNumber);
			Thread.sleep(500);
			wingiePage.drp_expyear_2(expiryyear);
			Thread.sleep(500);
			if (!Nationality.contains("Saudi")) {

				wingiePage.drp_Nationality_2(Nationality);
				System.out.println(Nationality);
				Thread.sleep(500);

			}

		}

	}

	public static void adult_D3(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		Nationality = normalizeNationality(Nationality);
		
		wingiePage.firstname_3().sendKeys(FirstName);
		wingiePage.lastname_3().sendKeys(LastName);

		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];

		String monthNumber = getMonthNumber(m);

		wingiePage.drp_year_3(y);
		Thread.sleep(500);

		wingiePage.drp_month_3(monthNumber);
		Thread.sleep(500);

		wingiePage.drp_date_3(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {

			wingiePage.drp_title_Male3().click();
			wingiePage.drp_title_Male3().click();

			System.out.println("Adult Type - " + Title);

		} else {

			wingiePage.drp_title_Female3().click();
			wingiePage.drp_title_Female3().click();

			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_3().sendKeys(DocumentNumber);


			Thread.sleep(500);

		} else {

			try {

				wingiePage.NotSA_Citizen_3().click();

				Thread.sleep(500);

				wingiePage.passport_number3().sendKeys(DocumentNumber);

				String[] passportexpiry = PassportExpiryDate.split("-");

				String expirydate = passportexpiry[0];
				String expirymonth = passportexpiry[1];
				String expiryyear = passportexpiry[2];

				String expirymonthNumber = getMonthNumber(expirymonth);

				wingiePage.drp_expdate_3(expirydate);

				Thread.sleep(500);

				wingiePage.drp_expmonth_3(expirymonthNumber);

				Thread.sleep(500);

				wingiePage.drp_expyear_3(expiryyear);

				Thread.sleep(500);
				if (!Nationality.contains("Saudi")) {

					wingiePage.drp_Nationality_3(Nationality);
					System.out.println(Nationality);
					Thread.sleep(500);

				}

			} catch (Exception e) {

			}
		}
	}

	public static void adult_D4(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {
		
		Nationality = normalizeNationality(Nationality);

		wingiePage.firstname_4().sendKeys(FirstName);
		wingiePage.lastname_4().sendKeys(LastName);

		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];

		String monthNumber = getMonthNumber(m);

		wingiePage.drp_year_4(y);
		Thread.sleep(500);

		wingiePage.drp_month_4(monthNumber);
		Thread.sleep(500);

		wingiePage.drp_date_4(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {

			wingiePage.drp_title_Male4().click();
			wingiePage.drp_title_Male4().click();

			System.out.println("Adult Type - " + Title);

		} else {

			wingiePage.drp_title_Female4().click();
			wingiePage.drp_title_Female4().click();

			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_4().sendKeys(DocumentNumber);

		
			Thread.sleep(500);

		} else {

			try {

				wingiePage.NotSA_Citizen_4().click();

				Thread.sleep(500);

				wingiePage.passport_number4().sendKeys(DocumentNumber);

				String[] passportexpiry = PassportExpiryDate.split("-");

				String expirydate = passportexpiry[0];
				String expirymonth = passportexpiry[1];
				String expiryyear = passportexpiry[2];

				String expirymonthNumber = getMonthNumber(expirymonth);

				wingiePage.drp_expdate_4(expirydate);

				Thread.sleep(500);

				wingiePage.drp_expmonth_4(expirymonthNumber);

				Thread.sleep(500);

				wingiePage.drp_expyear_4(expiryyear);

				Thread.sleep(500);
				if (!Nationality.contains("Saudi")) {

					wingiePage.drp_Nationality_4(Nationality);
					System.out.println(Nationality);
					Thread.sleep(500);

				}

			} catch (Exception e) {

			}
		}
	}

	public static void adult_D5(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		wingiePage.firstname_5().sendKeys(FirstName);
		wingiePage.lastname_5().sendKeys(LastName);

		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];

		String monthNumber = getMonthNumber(m);

		wingiePage.drp_year_5(y);
		Thread.sleep(500);

		wingiePage.drp_month_5(monthNumber);
		Thread.sleep(500);

		wingiePage.drp_date_5(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {

			wingiePage.drp_title_Male5().click();
			wingiePage.drp_title_Male5().click();

			System.out.println("Adult Type - " + Title);

		} else {

			wingiePage.drp_title_Female5().click();
			wingiePage.drp_title_Female5().click();

			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_5().sendKeys(DocumentNumber);


			Thread.sleep(500);

		} else {

			try {

				wingiePage.NotSA_Citizen_5().click();

				Thread.sleep(500);

				wingiePage.passport_number5().sendKeys(DocumentNumber);

				String[] passportexpiry = PassportExpiryDate.split("-");

				String expirydate = passportexpiry[0];
				String expirymonth = passportexpiry[1];
				String expiryyear = passportexpiry[2];

				String expirymonthNumber = getMonthNumber(expirymonth);

				wingiePage.drp_expdate_5(expirydate);

				Thread.sleep(500);

				wingiePage.drp_expmonth_5(expirymonthNumber);

				Thread.sleep(500);

				wingiePage.drp_expyear_5(expiryyear);

				Thread.sleep(500);
				if (!Nationality.contains("Saudi")) {

					wingiePage.drp_Nationality_5(Nationality);
					System.out.println(Nationality);
					Thread.sleep(500);

				}

			} catch (Exception e) {

			}
		}
	}

	public static void adult_D6(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		wingiePage.firstname_6().sendKeys(FirstName);
		wingiePage.lastname_6().sendKeys(LastName);

		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];

		String monthNumber = getMonthNumber(m);

		wingiePage.drp_year_6(y);
		Thread.sleep(500);

		wingiePage.drp_month_6(monthNumber);
		Thread.sleep(500);

		wingiePage.drp_date_6(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {

			wingiePage.drp_title_Male6().click();
			wingiePage.drp_title_Male6().click();

			System.out.println("Adult Type - " + Title);

		} else {

			wingiePage.drp_title_Female6().click();
			wingiePage.drp_title_Female6().click();

			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_6().sendKeys(DocumentNumber);


			Thread.sleep(500);

		} else {

			try {

				wingiePage.NotSA_Citizen_6().click();

				Thread.sleep(500);

				wingiePage.passport_number6().sendKeys(DocumentNumber);

				String[] passportexpiry = PassportExpiryDate.split("-");

				String expirydate = passportexpiry[0];
				String expirymonth = passportexpiry[1];
				String expiryyear = passportexpiry[2];

				String expirymonthNumber = getMonthNumber(expirymonth);

				wingiePage.drp_expdate_6(expirydate);

				Thread.sleep(500);

				wingiePage.drp_expmonth_6(expirymonthNumber);

				Thread.sleep(500);

				wingiePage.drp_expyear_6(expiryyear);

				Thread.sleep(500);
				if (!Nationality.contains("Saudi")) {

					wingiePage.drp_Nationality_6(Nationality);
					System.out.println(Nationality);
					Thread.sleep(500);

				}

			} catch (Exception e) {

			}
		}
	}

	public static void adult_D7(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		wingiePage.firstname_7().sendKeys(FirstName);
		wingiePage.lastname_7().sendKeys(LastName);

		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];

		String monthNumber = getMonthNumber(m);

		wingiePage.drp_year_7(y);
		Thread.sleep(500);

		wingiePage.drp_month_7(monthNumber);
		Thread.sleep(500);

		wingiePage.drp_date_7(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {

			wingiePage.drp_title_Male7().click();
			wingiePage.drp_title_Male7().click();

			System.out.println("Adult Type - " + Title);

		} else {

			wingiePage.drp_title_Female7().click();
			wingiePage.drp_title_Female7().click();

			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_7().sendKeys(DocumentNumber);


			Thread.sleep(500);

		} else {

			try {

				wingiePage.NotSA_Citizen_7().click();

				Thread.sleep(500);

				wingiePage.passport_number7().sendKeys(DocumentNumber);

				String[] passportexpiry = PassportExpiryDate.split("-");

				String expirydate = passportexpiry[0];
				String expirymonth = passportexpiry[1];
				String expiryyear = passportexpiry[2];

				String expirymonthNumber = getMonthNumber(expirymonth);

				wingiePage.drp_expdate_7(expirydate);

				Thread.sleep(500);

				wingiePage.drp_expmonth_7(expirymonthNumber);

				Thread.sleep(500);

				wingiePage.drp_expyear_7(expiryyear);

				Thread.sleep(500);
				if (!Nationality.contains("Saudi")) {

					wingiePage.drp_Nationality_7(Nationality);
					System.out.println(Nationality);
					Thread.sleep(500);

				}

			} catch (Exception e) {

			}
		}
	}

	public static void adult_D8(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		wingiePage.firstname_8().sendKeys(FirstName);
		wingiePage.lastname_8().sendKeys(LastName);

		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];

		String monthNumber = getMonthNumber(m);

		wingiePage.drp_year_8(y);
		Thread.sleep(500);

		wingiePage.drp_month_8(monthNumber);
		Thread.sleep(500);

		wingiePage.drp_date_8(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {

			wingiePage.drp_title_Male8().click();
			wingiePage.drp_title_Male8().click();

			System.out.println("Adult Type - " + Title);

		} else {

			wingiePage.drp_title_Female8().click();
			wingiePage.drp_title_Female8().click();

			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_8().sendKeys(DocumentNumber);


			Thread.sleep(500);

		} else {

			try {

				wingiePage.NotSA_Citizen_8().click();

				Thread.sleep(500);

				wingiePage.passport_number8().sendKeys(DocumentNumber);

				String[] passportexpiry = PassportExpiryDate.split("-");

				String expirydate = passportexpiry[0];
				String expirymonth = passportexpiry[1];
				String expiryyear = passportexpiry[2];

				String expirymonthNumber = getMonthNumber(expirymonth);

				wingiePage.drp_expdate_8(expirydate);

				Thread.sleep(500);

				wingiePage.drp_expmonth_8(expirymonthNumber);

				Thread.sleep(500);

				wingiePage.drp_expyear_8(expiryyear);

				Thread.sleep(500);
				if (!Nationality.contains("Saudi")) {

					wingiePage.drp_Nationality_8(Nationality);
					System.out.println(Nationality);
					Thread.sleep(500);

				}

			} catch (Exception e) {

			}
		}
	}

	public static void adult_D9(Database Pnrdetails, String Title, String FirstName, String LastName, String DOB, String Nationality, String DocumentType,
			String IssuingCountry, String DocumentNumber, String PassportExpiryDate) throws Exception {

		wingiePage.firstname_9().sendKeys(FirstName);
		wingiePage.lastname_9().sendKeys(LastName);

		String[] Dh = DOB.split("-");
		String d = Dh[0];
		String m = Dh[1];
		String y = Dh[2];

		String monthNumber = getMonthNumber(m);

		wingiePage.drp_year_9(y);
		Thread.sleep(500);

		wingiePage.drp_month_9(monthNumber);
		Thread.sleep(500);

		wingiePage.drp_date_9(d);
		Thread.sleep(500);

		if (Title.equals("MR.") || Title.equals("MASTER.")) {

			wingiePage.drp_title_Male9().click();
			wingiePage.drp_title_Male9().click();

			System.out.println("Adult Type - " + Title);

		} else {

			wingiePage.drp_title_Female9().click();
			wingiePage.drp_title_Female9().click();

			System.out.println("Adult Type - " + Title);
		}

		if (DocumentType.equals("National ID")) {

			wingiePage.NationalityID_9().sendKeys(DocumentNumber);


			Thread.sleep(500);

		} else {

			try {

				wingiePage.NotSA_Citizen_9().click();

				Thread.sleep(500);

				wingiePage.passport_number9().sendKeys(DocumentNumber);

				String[] passportexpiry = PassportExpiryDate.split("-");

				String expirydate = passportexpiry[0];
				String expirymonth = passportexpiry[1];
				String expiryyear = passportexpiry[2];

				String expirymonthNumber = getMonthNumber(expirymonth);

				wingiePage.drp_expdate_9(expirydate);

				Thread.sleep(500);

				wingiePage.drp_expmonth_9(expirymonthNumber);

				Thread.sleep(500);

				wingiePage.drp_expyear_9(expiryyear);

				Thread.sleep(500);
				if (!Nationality.contains("Saudi")) {

					wingiePage.drp_Nationality_9(Nationality);
					System.out.println(Nationality);
					Thread.sleep(500);

				}

			} catch (Exception e) {

			}
		}
	}

public static void enetCardApi(Database pnrDetails) throws InterruptedException, IOException
{		
	
	if(BrowserContants.ENV.equals("PRD"))
	{
		RestAssured.baseURI =BrowserContants.PRD_API_URL;
	}
	else if(BrowserContants.ENV.equals("STG"))
	{
		RestAssured.baseURI =BrowserContants.STG_API_URL;
	}
	//RestAssured.baseURI ="http://commonrehlat.azurewebsites.net/v1/scraping";
	RequestSpecification request = RestAssured.given();
	request.header("Content-Type", "text/json");
	JSONObject requestParams = new JSONObject();
	requestParams.put("Domain",  pnrDetails.Domain);
	requestParams.put("PnrId",  pnrDetails.PnrId);
	requestParams.put("ProcessId",  ProcessIdValue);
	requestParams.put("Amount",  wingieModule.WEBAMOUNT);
	request.body(requestParams.toJSONString());
	Response response = request.post("/GetEnettCard");
	System.out.println("Response body: " + response.body().asString());
	String s=response.body().asString();
	//System.out.println("Out Side Loop:"+s);
	
	if("Invalid".equals(s.replace("\"", "")))
	{
		//System.out.println("In Side Loop:"+s);
		if(BrowserContants.ENV.equals("PRD"))
		{
			RestAssured.baseURI =BrowserContants.PRD_API_URL;
		}
		else if(BrowserContants.ENV.equals("STG"))
		{
			RestAssured.baseURI =BrowserContants.STG_API_URL;
		}
		//RestAssured.baseURI ="http://commonrehlat.azurewebsites.net/v1/scraping";
		RequestSpecification request1 = RestAssured.given();
		request1.header("Content-Type", "text/json");
		JSONObject requestParams1 = new JSONObject();
		requestParams1.put("Domain",  pnrDetails.Domain);
		requestParams1.put("PnrId",  pnrDetails.PnrId);
		requestParams1.put("ProcessId",  ProcessIdValue);
		requestParams1.put("Amount",  wingieModule.WebSiteAmount);
		request1.body(requestParams1.toJSONString());
		Response response1 = request1.post("/GetEnettCard");
		System.out.println("Response body: " + response1.body().asString());
		String s1=response1.body().asString();
	}
	
	int statusCode = response.getStatusCode();
	System.out.println("The status code recieved: " + statusCode);
	
	Gson g = new Gson();
	
	 CardDetails card = g.fromJson(s, CardDetails.class);
	
	//System.out.println(card.VirtualAccountNumber); 
			
	 cardNumber=card.VirtualAccountNumber;
	 expiryMonth=card.ExpiryMonth;
	 expiryYear=card.ExpiryYear;
	 CVV=card.CardSecurityCode;
	 transactionID=card.VNettTransactionID;
	 currencyCode= card.CurrencyCode;
	 VCNType= card.IntegratorReference;
	 Cvv=card.Cardsecuritycode;
	 VCNIsSuccessful=card.IsSuccessful;

	}

public static void randomCountry() {
	Nationality_I = PageUtils.getCountry();
	
}

public static void randomMail() {
	email_Random = PageUtils.MailRandom();
	
}

public static void returnStatus(Database pnrDetails,String PnrID,String WebSiteAmount) throws InterruptedException, IOException
{		
	
	if(BrowserContants.ENV.equals("PRD"))
	{
		RestAssured.baseURI =BrowserContants.PRD_API_URL;
	}
	else if(BrowserContants.ENV.equals("STG"))
	{
		RestAssured.baseURI =BrowserContants.STG_API_URL;
	}
	//RestAssured.baseURI ="http://commonrehlat.azurewebsites.net/v1/scraping";
	RequestSpecification request = RestAssured.given();
	request.header("Content-Type", "text/json");
	JSONObject requestParams = new JSONObject();
	requestParams.put("Domain",  pnrDetails.Domain);
	requestParams.put("PnrId",  pnrDetails.PnrId);
	requestParams.put("ProcessId",  ProcessIdValue);
	requestParams.put("Status",  "1");
	requestParams.put("Remarks",  PnrID);
	requestParams.put("WebSiteTotalBookingAmount",  WebSiteAmount);
	request.body(requestParams.toJSONString());
	System.out.println("Before Response body:"+requestParams.toJSONString());
	Thread.sleep(2000);
	Response response = request.post("/UpdatePnrStatus");
	System.out.println("Response body: " + response.body().asString());
	String s=response.body().asString();
	System.out.println(s);
	int statusCode = response.getStatusCode();
	System.out.println("The status code recieved: " + statusCode);
	
}


public static void returnStatus_fail(String domain,String pnrId,String remarks) throws InterruptedException, IOException
{		
	
	if(BrowserContants.ENV.equals("PRD"))
	{
		RestAssured.baseURI =BrowserContants.PRD_API_URL;
	}
	else if(BrowserContants.ENV.equals("STG"))
	{
		RestAssured.baseURI =BrowserContants.STG_API_URL;
	}
	//RestAssured.baseURI ="http://commonrehlat.azurewebsites.net/v1/scraping";
	RequestSpecification request = RestAssured.given();
	request.header("Content-Type", "text/json");
	JSONObject requestParams = new JSONObject();
	requestParams.put("Domain", domain);
	requestParams.put("PnrId",  pnrId);
	requestParams.put("ProcessId",  ProcessIdValue);
	requestParams.put("Status",  "0");
	requestParams.put("Remarks",  remarks);
	request.body(requestParams.toJSONString());
	Response response = request.post("/UpdatePnrStatus");
	System.out.println("Response body: " + response.body().asString());
	String s=response.body().asString();
	System.out.println(s);
	int statusCode = response.getStatusCode();
	System.out.println("The status code recieved: " + statusCode);
	
}

public static void readPnrId(Database pnrDetails) throws InterruptedException, IOException
{		
	
	if(BrowserContants.ENV.equals("PRD"))
	{
		RestAssured.baseURI =BrowserContants.PRD_API_URL;
	}
	else if(BrowserContants.ENV.equals("STG"))
	{
		RestAssured.baseURI =BrowserContants.STG_API_URL;
	}
	//RestAssured.baseURI ="http://commonrehlat.azurewebsites.net/v1/scraping";
	RequestSpecification request = RestAssured.given();
	request.header("Content-Type", "text/json");
	JSONObject requestParams = new JSONObject();
	requestParams.put("Domain",  pnrDetails.Domain);
	requestParams.put("PnrId",  pnrDetails.PnrId);
	requestParams.put("ProcessId",  ProcessIdValue);
	request.body(requestParams.toJSONString());
	Response response = request.post("/SetPnrReadStatus");
	System.out.println("Response body: " + response.body().asString());
	String s=response.body().asString();
	System.out.println(s);
	int statusCode = response.getStatusCode();
	System.out.println("The status code recieved: " + statusCode);
	
	
}

public static void generateMail(Database pnrDetails) throws Exception
{
	
	String BookingStatus = wingiePage.PNR_Confirm_Text(pnrDetails).getText();
	String BookingReference = BookingStatus.split(" ")[0];
	if ("Flight".equals(BookingReference)) {
	  System.out.println("Mail Sending:"+BookingStatus);
	  StringBuilder htmlStringBuilder=new StringBuilder();
	

	System.out.println("Started");
	HtmlEmail email = new HtmlEmail();
	
	email.setHostName("smtp.googlemail.com");
	email.setSmtpPort(465);
	System.out.println("1");
	email.setAuthenticator(new DefaultAuthenticator("gopi.cherukumalli@rehlat.com", "kcgp vrlc siod uwxb"));
	email.setSSLOnConnect(true);
	email.setFrom("gopich3889@gmail.com");
	
	 Date mDate = new Date();
	 DateFormat date = new SimpleDateFormat("dd-MMMM-yyyy");
	 String Date=date.format(mDate);
	 System.out.println(Date);
		if (Date.equals(pnrDetails.DepartureDate)) {
			email.setSubject(
					"FlyaDeal Booking Using ENETT  " + pnrDetails.Domain + "_" + pnrDetails.PnrId);
		} else {
			email.setSubject("FlyaDeal Booking Using ENETT  " + pnrDetails.Domain + "_" + pnrDetails.PnrId);
		}
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>Dear Team,</tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>FlyaDeal transaction completed successful for BookingId <b> "+pnrDetails.PnrId+"</b>  with PNR <b> "+wingieModule.PnrId+"</b>  in <b> "+pnrDetails.Domain+"</b>  domain using enett card with transactionId <b>"+transactionID+"</b> </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>API Amount     :<b> "+wingieModule.WebSiteAmount+"</b> </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>UserPaidAmount :<b> "+pnrDetails.UserPaidAmount+"</b> </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr></tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr></tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>--</tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr> Thanks & Regards  </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr><b> Gopi Cherukumalli  </b></tr>"));
	//email.addTo("sreenivas.bodige@rehlat.com");
	email.addBcc("f3bookings@gmail.com");
	
	System.out.println("2");
	email.send();
	System.out.println("END");
}

else
{
	System.out.println("Mail not Sent Booking is not Confirmed");
}
}

public static void generateMail_AUBCC(Database pnrDetails) throws Exception
{
	
	String BookingStatus = wingiePage.PNR_Confirm_Text(pnrDetails).getText();
    String BookingReference=BookingStatus.split(" ")[0];
    if("Booking".equals(BookingReference))
	{
	  System.out.println("Mail Sending:"+BookingStatus);
	  StringBuilder htmlStringBuilder=new StringBuilder();
	

	System.out.println("Started");
	HtmlEmail email = new HtmlEmail();
	
	email.setHostName("smtp.googlemail.com");
	email.setSmtpPort(465);
	System.out.println("1");
	email.setAuthenticator(new DefaultAuthenticator("gopi.cherukumalli@rehlat.com", "kcgp vrlc siod uwxb"));
	email.setSSLOnConnect(true);
	email.setFrom("gopich3889@gmail.com");
	
	 Date mDate = new Date();
	 DateFormat date = new SimpleDateFormat("dd-MMMM-yyyy");
	 String Date=date.format(mDate);
	 System.out.println(Date);
		if (Date.equals(pnrDetails.DepartureDate)) {
			email.setSubject(
					"FlyaDeal Booking Using AUB Card  " + pnrDetails.Domain + "_" + pnrDetails.PnrId);
		} else {
			email.setSubject("FlyaDeal Booking Using AUB Card  " + pnrDetails.Domain + "_" + pnrDetails.PnrId);
		}
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>Dear Team,</tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>FlyaDeal transaction completed successful for BookingId <b> "+pnrDetails.PnrId+"</b>  with PNR <b> "+wingieModule.PnrId+"</b>  in <b> "+pnrDetails.Domain+"</b>  domain using AUB Card</b> </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>API Amount     :<b> "+wingieModule.WebSiteAmount+"</b> </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>UserPaidAmount :<b> "+pnrDetails.UserPaidAmount+"</b> </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr></tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr></tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr>--</tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr> Thanks & Regards  </tr>"));
	email.setHtmlMsg(""+htmlStringBuilder.append("<tr><b> Gopi Cherukumalli  </b></tr>"));
	//email.addTo("refundreissue@rehlat.com");
	email.addBcc("f3bookings@gmail.com");
	System.out.println("2");
	email.send();
	System.out.println("END");
}

else
{
	System.out.println("Mail not Sent Booking is not Confirmed");
}
}

}


