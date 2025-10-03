import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
public class ShineJobAutomation {
private static final String CHROME_DRIVER_PATH = "D:\\chrome2\\chromedriver.exe";
private static final String SHINE_URL = "https://www.shine.com";
private static final String USER_EMAIL = "tsaranpraveen@gmail.com";
private static final String USER_PASSWORD = "Saran12345@";
private static final int WAIT_TIMEOUT = 30;
public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", CHROME_DRIVER_PATH);
WebDriver driver = new ChromeDriver();
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
try {
// Launch Shine.com
driver.get(SHINE_URL);
driver.manage().window().maximize();
// Click on Login
WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//button[normalize-space()='Login']")));
loginButton.click();
// Enter credentials
WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(
By.id("id_email_login")));
emailField.sendKeys(USER_EMAIL);
WebElement passwordField = driver.findElement(By.id("id_password"));
passwordField.sendKeys(USER_PASSWORD);
// Submit login form
WebElement submitButton = driver.findElement(By.cssSelector(
"button.cls_base_1_pw_login_btn.btn.btn-secondary.w-100.mt-30"));
submitButton.click();
// Wait for login to complete
Thread.sleep(3000); // Prefer WebDriverWait for better control
// Fill job search form
WebElement jobTitleField =
wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_q")));
jobTitleField.sendKeys("Software Tester");
WebElement locationField = driver.findElement(By.id("id_loc"));
locationField.sendKeys("Hyderabad");
WebElement experienceField = driver.findElement(By.id("searchBar_experience"));
experienceField.sendKeys("2");
// Submit search
WebElement searchButton = driver.findElement(By.id("id_new_search_submit_button"));
searchButton.click();
// Wait for search results and apply to the first job if available
wait.until(ExpectedConditions.presenceOfElementLocated(By.className("jdbigCardBottomApp
ly")));
List<WebElement> applyButtons =
driver.findElements(By.className("jdbigCardBottomApply"));
if (!applyButtons.isEmpty()) {
applyButtons.get(0).click();
wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("application-success")))
System.out.println("Successfully applied for the job.");
} else {
System.out.println("No job listings found to apply.");
}
} catch (Exception e) {
    System.err.println("An error occurred during automation:");
e.printStackTrace();
} finally {
driver.quit(); // Ensure the browser closes after execution
}
}
}