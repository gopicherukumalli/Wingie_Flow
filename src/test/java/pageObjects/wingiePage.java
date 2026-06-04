package pageObjects;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.HtmlEmail;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import FlyModules.BrowserContants;
import FlyModules.passengersDetails;

public class wingiePage extends BaseClass {

	private static WebElement element;

    public wingiePage(WebDriver driver) {
        super(driver);
    }

	public static WebElement btn_Continue_Srp() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//button[@data-testid='flight-bff-confirm-button']"));                                                                                                                                                                                           Thread.sleep(3000);                                                                                                                         // driver.navigate().to("https://www.flyadeal.com/en/500");
		} catch (Exception e) {
			throw (e);
		}
		return element;
	}
	
	public static WebElement btn_Continue() throws Exception {
		element = null;
		PageUtils.isElementLocated(driver, By.xpath("//button[@id='continue-button']"));
		try {
			element = driver.findElement(By.xpath("//button[@id='continue-button']"));
		} catch (Exception e) {
			throw (e);
		}
		return element;
	}

	
	public static WebElement btn_basic_support() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//span[@data-testid='free-support-title']"));                                                                                                                                                                                           Thread.sleep(3000);                                                                                                                         // driver.navigate().to("https://www.flyadeal.com/en/500");
		} catch (Exception e) {
			throw (e);
		}
		return element;
	}
	
	public static WebElement btn_basic_support2() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//span[contains(text(),'Basic Support')]"));                                                                                                                                                                                           Thread.sleep(3000);                                                                                                                         // driver.navigate().to("https://www.flyadeal.com/en/500");
		} catch (Exception e) {
			throw (e);
		}
		return element;
	}
	
	public static WebElement btn_prime_support() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//span[@data-testid='tapas-title']"));                                                                                                                                                                                           Thread.sleep(3000);                                                                                                                         // driver.navigate().to("https://www.flyadeal.com/en/500");
		} catch (Exception e) {
			throw (e);
		}
		return element;
	}
	
	public static WebElement btn_deselect_smscheckbox() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='whatsapp_package_check']"));                                                                                                                                                                                           Thread.sleep(3000);                                                                                                                         // driver.navigate().to("https://www.flyadeal.com/en/500");
		} catch (Exception e) {
			throw (e);
		}
		return element;
	}
	

	public static WebElement total_Amount() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("priceInfoGrandTotal"));			
			
		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement paymentPage_total_Amount() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//span[@id='total-price']"));
			// PageUtils.getScreenShot(PnrDetails.PnrId, driver);
		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement pnrpage_total_Amount() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//strong[@data-testid='success-flight-general-total']"));
		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement drp_title_Male1() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_0']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female1() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_0']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male2() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_1']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female2() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_1']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male3() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_2']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female3() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_2']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male4() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_3']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female4() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_3']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male5() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_4']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female5() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_4']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male6() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_5']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female6() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_5']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male7() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_6']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female7() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_6']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male8() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_7']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female8() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_7']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Male9() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_M_8']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement drp_title_Female9() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("label[for='gender_F_8']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}


	
	public static WebElement country_code() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.name("countryCode"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement country_code_search() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.cssSelector("input.phone-country-search"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	

	
	// First Names
	public static WebElement firstname_1() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_0']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}


	public static WebElement firstname_2() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_1']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement firstname_3() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_2']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement firstname_4() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_3']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement firstname_5() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_4']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement firstname_6() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_5']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement firstname_7() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_6']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement firstname_8() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_7']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement firstname_9() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='firstName_8']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	// LastNames
	
	public static WebElement lastname_1() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_0']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_2() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_1']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_3() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_2']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_4() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_3']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_5() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_4']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_6() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_5']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_7() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_6']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_8() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_7']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement lastname_9() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='lastName_8']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	// DOB Date
	
	public static WebElement drp_date_1(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_0"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement drp_date_2(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_1"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_date_3(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_2"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_date_4(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_3"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_date_5(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_4"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_date_6(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_5"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_date_7(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_6"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_date_8(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_7"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_date_9(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("birthDateDay_8"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	// Months dob
	public static WebElement drp_month_1(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_0"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement drp_month_2(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_1"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_month_3(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_2"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_month_4(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_3"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_month_5(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_4"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_month_6(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_5"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_month_7(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_6"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_month_8(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_7"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_month_9(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateMonth_8"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	// Year DOB
	
	public static WebElement drp_year_1(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_0"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	

	
	public static WebElement drp_year_2(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_1"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_year_3(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_2"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_year_4(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_3"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_year_5(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_4"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_year_6(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_5"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_year_7(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_6"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_year_8(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_7"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_year_9(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("birthDateYear_8"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	//SA National ID
	
	public static WebElement NationalityID_1() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_0']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_2() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_1']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_3() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_2']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_4() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_3']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_5() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_4']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_6() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_5']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_7() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_6']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_8() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_7']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NationalityID_9() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='_8']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	//Not a Saudi Arabian Citizen
	public static WebElement NotSA_Citizen_1() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_0' and @name='foreignCheckbox_0']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement NotSA_Citizen_2() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_1' and @name='foreignCheckbox_1']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NotSA_Citizen_3() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_2' and @name='foreignCheckbox_2']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NotSA_Citizen_4() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_3' and @name='foreignCheckbox_3']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NotSA_Citizen_5() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_4' and @name='foreignCheckbox_4']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NotSA_Citizen_6() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_5' and @name='foreignCheckbox_5']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NotSA_Citizen_7() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_6' and @name='foreignCheckbox_6']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NotSA_Citizen_8() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_7' and @name='foreignCheckbox_7']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement NotSA_Citizen_9() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@id='foreignCheckbox_8' and @name='foreignCheckbox_8']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	//Passport (OR) Iqama Number
	public static WebElement passport_number1() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_0"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement passport_number2() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_1"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement passport_number3() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_2"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement passport_number4() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_3"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement passport_number5() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_4"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement passport_number6() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_5"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement passport_number7() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_6"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement passport_number8() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_7"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	public static WebElement passport_number9() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportNoAll_8"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	
	// Passport Expiry Date
	
	public static WebElement drp_expdate_1(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_0"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement drp_expdate_2(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_1"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expdate_3(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_2"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expdate_4(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_3"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expdate_5(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_4"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expdate_6(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_5"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expdate_7(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_6"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expdate_8(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_7"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expdate_9(String date) throws Exception {
		element = null;
		try {

			element = driver.findElement(By.id("passportDay_8"));
			new Select(element).selectByValue(date);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	// Passport Expiry Month
	public static WebElement drp_expmonth_1(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_0"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement drp_expmonth_2(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_1"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expmonth_3(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_2"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expmonth_4(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_3"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expmonth_5(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_4"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expmonth_6(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_5"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expmonth_7(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_6"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expmonth_8(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_7"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expmonth_9(String month) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportMonth_8"));
			new Select(element).selectByValue(month);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	// Passport Expiry Year
	
	public static WebElement drp_expyear_1(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_0"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	

	
	public static WebElement drp_expyear_2(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_1"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expyear_3(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_2"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expyear_4(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_3"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expyear_5(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_4"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expyear_6(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_5"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expyear_7(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_6"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expyear_8(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_7"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_expyear_9(String year) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("passportYear_8"));
			new Select(element).selectByValue(year);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	// Nationality
	
	public static void drp_Nationality_1(String nationality) throws Exception {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Open pax nationality dropdown
	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[1]")));

	    dropdown.click();

	    // Enter nationality in search box
	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[1]")));

	    search.clear();
	    search.sendKeys(nationality);

	    // Select nationality from list
	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searchable-select__option in-optgroup' and text()='" + nationality + "']")));

	    option.click();
	}
	

	public static void drp_Nationality_2(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[2]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[2]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[2]")));

	    option.click();
	}

	public static void drp_Nationality_3(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[3]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[3]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[3]")));

	    option.click();
	}
	
	
	public static void drp_Nationality_4(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[4]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[4]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[4]")));

	    option.click();
	}

	public static void drp_Nationality_5(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[5]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[5]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[5]")));

	    option.click();
	}

	public static void drp_Nationality_6(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[6]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[6]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[6]")));

	    option.click();
	}

	public static void drp_Nationality_7(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[7]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[7]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[7]")));

	    option.click();
	}

	public static void drp_Nationality_8(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[8]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[8]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[8]")));

	    option.click();
	}

	public static void drp_Nationality_9(String nationality) throws Exception {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__selection'])[9]")));

	    dropdown.click();

	    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//input[@class='searchable-select__search'])[9]")));

	    search.clear();
	    search.sendKeys(nationality);

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='searchable-select__option in-optgroup' and text()='" 
	                    + nationality + "'])[9]")));

	    option.click();
	}
	public static WebElement txt_Mobile_Number() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='contact_cellphone']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement txt_email() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@id='contact_email']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement regularcheckin() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//div[contains(text(),'Proceed with regular check-in')]"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement select_creditCard(Database PnrDetails) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//div[contains(text(),'Debit / Credit Card')]"));
			PageUtils.getScreenShot(PnrDetails.PnrId, driver);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}


	public static WebElement txt_CardNumber() throws Exception {
		element = null;
		try {

			element = driver.findElement(By.xpath("//input[@data-testid='cardNumber']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement txt_Cardholder_Name() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.id("creditCardHolderName"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement drp_ExpMonth() throws Exception {
		element = null;
		try {
			// element =
			// driver.findElement(By.xpath("//*[@id='tabs-with-dropdown-pane-CC']/div/div[2]/div[3]/div/div/div[1]/div/div/div/span[3]/span"));
			element = driver.findElement(By.xpath("//input[@data-testid='cardMonth-input']"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static void card_select_Month(String month) throws Exception {


	        //Get all month options
	        List<WebElement> options = driver.findElements(
	            By.xpath("//ul[@data-testid='cardMonth-options']//button")
	        );

	        //Loop and select
	        for (WebElement e : options) {
	            String text = e.getText().trim();

	            if (text.equals(month)) {
	                e.click();
	                break;
	            }
	        }
	}
	public static WebElement drp_ExpYear() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//input[@data-testid='cardYear-input']"));
			// element = driver.findElement(By.xpath("(.//*[normalize-space(text()) and
			// normalize-space(.)='Year'])[1]/following::span[1]"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static void card_select_Year(String Year) throws Exception {


        //Get all Year options
        List<WebElement> options = driver.findElements(
            By.xpath("//ul[@data-testid='cardYear-options']//button")
        );

        //Loop and select
        for (WebElement e : options) {
            String text = e.getText().trim();

            if (text.equals(Year)) {
                e.click();
                break;
            }
        }
}

	public static WebElement txt_CVV_Number() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.name("cvcCode"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}


	public static WebElement btn_Pay(Database PnrDetails) throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath("//button[@data-testid='payment-form-submit-button']"));
			PageUtils.getScreenShot(PnrDetails.PnrId, driver);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}


	public static WebElement btn_PaymentDeclined() throws Exception {
		element = null;
		try {
			element = driver.findElement(By.xpath(
					"(.//*[normalize-space(text()) and normalize-space(.)='Payment error'])[1]/following::button[1]"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}


	public static WebElement btn_Pay_screenShot(Database PnrDetails) throws Exception {
		element = null;
		try {

			PageUtils.getScreenShot(PnrDetails.PnrId, driver);

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement Confirmation() throws Exception {
		element = null;
		try {
			element = driver.findElement(
					By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Print'])[1]/following::span[1]"));

		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement PNR_ID(Database PnrDetails) throws Exception {
		element = null;
		PageUtils.isElementLocated(driver, By.xpath("//span[contains(@data-testid,'success-flight0-departure-pnr')]"));
		try {
			element = driver.findElement(By.xpath("//span[contains(@data-testid,'success-flight0-departure-pnr')]"));
			PageUtils.getScreenShot(PnrDetails.PnrId, driver);
		} catch (Exception e) {

			throw (e);
		}
		return element;
	}

	public static WebElement PNR_ID_return(Database PnrDetails) throws Exception {
		element = null;
		PageUtils.isElementLocated(driver, By.xpath("//span[contains(@data-testid,'success-flight0-return-pnr')]"));
		try {
			element = driver.findElement(By.xpath("//span[contains(@data-testid,'success-flight0-return-pnr')]"));
			PageUtils.getScreenShot(PnrDetails.PnrId, driver);
		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	
	public static WebElement PNR_Confirm_Text(Database PnrDetails) throws Exception {
		element = null;
		PageUtils.isElementLocated(driver, By.xpath("//span[@class='success-page__what-is-next-first-partial-title']"));
		PageUtils.scrollDown(driver);
		// PageUtils.isElementLocated(driver,
		// By.xpath("//main[@id='maincontent']/div/div/div/div/itinerary-custom-container/div/div/ibe-action-message/div/div/div/div[2]/span"));
		try {
			element = driver.findElement(By.xpath("//span[@class='success-page__what-is-next-first-partial-title']"));
			PageUtils.getScreenShot(PnrDetails.PnrId, driver);
		} catch (Exception e) {

			throw (e);
		}
		return element;
	}
	



	public static void popup_pnr_page() {
		
		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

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
		} catch (Exception e) {
            
        }
	}




	public static void FlightSoldout_Mail(WebDriver driver, Database pnrDetails) throws Exception {
		StringBuilder htmlStringBuilder = new StringBuilder();
		HtmlEmail email = new HtmlEmail();
		email.setHostName("smtp.googlemail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator("gopi.cherukumalli@rehlat.com", "kcgp vrlc siod uwxb"));
		email.setSSLOnConnect(true);
		email.setFrom("gopich3889@gmail.com");
		email.setSubject("REG: Flight Soldout - " + pnrDetails.Domain + " Booking ID - " + pnrDetails.PnrId + "");
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>Dear Team,</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>The below booking resulted in a Flight soldout.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append(
				"<tr>Please check with the customer and do the needful either to proceed for alternate flight option (or) refund so that this case can be closed.</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr></tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr>--</tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr> Thanks & Regards  </tr>"));
		email.setHtmlMsg("" + htmlStringBuilder.append("<tr><b> Gopi Cherukumalli  </b></tr>"));
		email.addTo("api.operations@rehlat.com");
		email.addCc("tariqraza@rehlat.com");
		email.addCc("sreenivas.bodige@rehlat.com");
		// email.addTo("gopi.cherukumalli@rehlat.com");
		email.send();

	}
}
