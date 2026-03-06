package com.nttdata.steps;

import com.nttdata.core.DriverManager;
import com.nttdata.page.InventoryPage;
import com.nttdata.page.LoginPage;
import com.nttdata.page.MercadoLibreHomePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.nttdata.core.DriverManager.*;

public class HomeSteps {

    private WebDriver driver;

    //constructor
    public HomeSteps(WebDriver driver){
        this.driver=driver;
    }

    public void buscadorInput(String input){
        WebElement userInputElement= driver.findElement(MercadoLibreHomePage.buscadorInput);
        userInputElement.sendKeys(input);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        wait.until(ExpectedConditions.visibilityOfElementLocated(MercadoLibreHomePage.buscadorButton));

    }

    public void buscar() {
        this.driver.findElement(MercadoLibreHomePage.buscadorButton).click();

    }

    public void buscarTv(String input){

        buscadorInput(input);
        buscar();
    }
}
