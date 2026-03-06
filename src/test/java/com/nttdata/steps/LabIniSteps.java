package com.nttdata.steps;

import com.nttdata.page.QaLabInicioSesion;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LabIniSteps {

    private WebDriver driver;

    public LabIniSteps(WebDriver driver){
        this.driver = driver;
    }

    public void clickCrearCuenta(){


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(QaLabInicioSesion.CreaCuenta));
        this.driver.findElement(QaLabInicioSesion.CreaCuenta).click();

    }
}