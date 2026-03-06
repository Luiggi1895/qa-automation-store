package com.nttdata.steps;

import com.nttdata.page.MercadoLibreResultsPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ResultsSteps {

    private WebDriver driver;

    public ResultsSteps(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle () { return this.driver.findElement(MercadoLibreResultsPage.productTitle).getText();}

    public int getResultsSize() {return driver.findElements(MercadoLibreResultsPage.productTitles).size();}
}
