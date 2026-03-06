package com.nttdata.steps;

import com.nttdata.page.QaLabHome;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LabHomeStep {

    private WebDriver driver;

    public LabHomeStep(WebDriver driver){
        this.driver=driver;
    }

    public void clickIniciarSesion(){


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(QaLabHome.loginButton));
        this.driver.findElement(QaLabHome.loginButton).click();
    }

    public boolean usuarioLogeado(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(QaLabHome.usuarioLogeado)
        ).isDisplayed();

    }
}
