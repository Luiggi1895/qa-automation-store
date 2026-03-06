package com.nttdata.stepsdefinitions;

import com.nttdata.steps.HomeSteps;
import com.nttdata.steps.ResultsSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class MercLibStepsDef {

    private WebDriver driver;
    private HomeSteps homeSteps;
    private ResultsSteps resultsSteps;

    @Dado("estoy en la página de MercadoLibre")
    public void estoy_en_la_pagina_de_MercadoLibre() {
        driver = getDriver();
        driver.get("https://www.mercadolibre.com.pe/");
        screenShot();
    }

    @Cuando("busco un producto {string}")
    public void busco_un_producto(String producto) {
        homeSteps = new HomeSteps(driver);
        homeSteps.buscarTv(producto);
    }

    @Entonces("una lista de resultados")
    public void una_lista_de_resultados() {
        resultsSteps = new ResultsSteps(driver);
        int totalResultados = resultsSteps.getResultsSize();

        Assertions.assertTrue(
                totalResultados > 0,
                "No se encontraron resultados en la búsqueda"
        );

        screenShot();
    }
    //Sale error porque el resultado actualmente es un TV Samsung
    @Entonces("valido el primer titulo del resultado sea {string}")
    public void valido_primer_titulo(String expectedTitle) {
        resultsSteps = new ResultsSteps(driver);
        String actualTitle = resultsSteps.getTitle();
        Assertions.assertEquals(expectedTitle, actualTitle);
    }
}