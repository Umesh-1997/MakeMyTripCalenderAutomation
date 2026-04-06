package com.makemytrip;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MakeMyTripAutomation {

	public static void main(String[] args) {
		
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		chromeOptions.addArguments("--disable-quic");
		chromeOptions.addArguments("--ignore-certificate-errors");
		chromeOptions.addArguments("--enable-features=NetworkService");
			
		WebDriver wd = new ChromeDriver(chromeOptions);
		
		wd.get("https://www.makemytrip.com/");
		
		// Explicit Wait
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10));
		
		By closeModalLocator = By.xpath("//span[@data-cy='closeModal']");
		WebElement closeModal = wait.until(ExpectedConditions.elementToBeClickable(closeModalLocator));
		closeModal.click();
		
		By closeChatLocator = By.xpath("//img[@alt='minimize']");
		WebElement closeChat = wait.until(ExpectedConditions.elementToBeClickable(closeChatLocator));
		closeChat.click();
		
		// For City Code
		By forCityLabelLocator = By.xpath("//label[@for='fromCity']");
		WebElement forCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(forCityLabelLocator));
		forCityLabel.click();
		
		// City Input TextBox
		By forCityInputTextBoxLocator = By.xpath("//input[@placeholder='From']");
		WebElement forCityInputTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(forCityInputTextBoxLocator));
		forCityInputTextBox.sendKeys("Mumbai");
		
		// Auto Suggestion of From City DropDown (IMP Code Block)
		By fromCitySuggestionListLocator = By.xpath("//p[contains(text(),'SUGGESTIONS')]/ancestor::div[contains(@class,\"react-autosuggest\")]/ul/li");
		boolean state = wait.until(ExpectedConditions.and(ExpectedConditions.invisibilityOfElementLocated(fromCitySuggestionListLocator),ExpectedConditions.numberOfElementsToBeLessThan(forCityInputTextBoxLocator, 12)));
		 
		List<WebElement> forCitySuggestionList = null;
		
		if(state) {
			forCitySuggestionList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(fromCitySuggestionListLocator));
		}  
		
		for(WebElement suggestion : forCitySuggestionList) {
			System.out.println(suggestion.getText());
		}
		
		forCitySuggestionList.get(0).click();
		
		// To City Code
		By toCityLabelLocator = By.xpath("//label[@for='toCity']");
		WebElement toCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityLabelLocator));
		toCityLabel.click();
		
		// City Name to be entered in TextBox
		By toCityInputTextBoxLocator = By.xpath("//input[@placeholder='To']");
		WebElement toCityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityInputTextBoxLocator));
		toCityTextBox.sendKeys("GOA");
		
		
		// Atuo Suggestion of To City Dropdown (IMP Code Block)
		By toCitySuggestionLocator = By.xpath("//font[contains(text(),'*This visa information applies')]/../../../ul/li");
		boolean toState =wait.until(ExpectedConditions.and(ExpectedConditions.invisibilityOfElementLocated(toCitySuggestionLocator),ExpectedConditions.numberOfElementsToBeLessThan(toCitySuggestionLocator, 11)));
		
		List<WebElement> toCitySuggestionList = null;
		if(toState) {
			toCitySuggestionList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(toCitySuggestionLocator)); 
		}
		
		for(WebElement toCityName : toCitySuggestionList) {
			System.out.println(toCityName.getText());
		}
		
		toCitySuggestionList.get(0).click();
		
		LocalDate targetDate = LocalDate.now();
		targetDate = targetDate.plusDays(5);
		System.out.println("As Per out requirement this date should be selected in calender "+targetDate);
		String targetMonth = targetDate.getMonth().getDisplayName(TextStyle.FULL,Locale.ENGLISH);
		int targetYear = targetDate.getYear();
		int targetDay = targetDate.getDayOfMonth();
		
		System.out.println("//div[contains(text(),'"+targetMonth+" "+targetYear+"')]/ancestor::div[@class='DayPicker-Month']");
		
		// Xpath for Calender Month
		By calenderMonthLocator = By.xpath("//div[contains(text(),'"+targetMonth+" "+targetYear+"')]/ancestor::div[@class='DayPicker-Month']");
		WebElement calenderMonth = wait.until(ExpectedConditions.visibilityOfElementLocated(calenderMonthLocator));
		
		By dateLocator = By.xpath(".//p[contains(text(),'"+targetDay+"')]/ancestor::div[contains(@class,'DayPicker-Day')]");
		
		WebElement date = calenderMonth.findElement(dateLocator);  // Xpath Chaining
		date.click();
		
		
		wd.quit();
		
		// End of Assignment
		
		
		
		
		
		
		
	}

}
