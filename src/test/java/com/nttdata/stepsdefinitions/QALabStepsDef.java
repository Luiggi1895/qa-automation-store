package com.nttdata.stepsdefinitions;

import com.nttdata.steps.LabCrearStep;
import com.nttdata.steps.LabHomeStep;
import com.nttdata.steps.LabIniSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class QALabStepsDef {

    private WebDriver driver;

    private LabHomeStep labHomeStep;
    private LabIniSteps labIniSteps;
    private LabCrearStep labCrearStep;

    @Dado("estoy en la página de la tienda")
    public void estoy_en_la_pagina_de_la_tienda() {

        driver = getDriver();
        driver.get("https://qalab.bensg.com/store");

        screenShot();
    }

    @Cuando("doy click en la opción iniciar sesión")
    public void doy_click_en_iniciar_sesion() {

        labHomeStep = new LabHomeStep(driver);
        labHomeStep.clickIniciarSesion();

        screenShot();
    }

    @Cuando("doy click en el link text cree una cuenta aquí")
    public void doy_click_en_crear_cuenta() {

        labIniSteps = new LabIniSteps(driver);
        labIniSteps.clickCrearCuenta();

        screenShot();
    }

    @Cuando("lleno los campos del formulario para el registro")
    public void lleno_formulario_registro() {

        labCrearStep = new LabCrearStep(driver);

        labCrearStep.registrarUsuario(
                "Luis",
                "Fernandez",
                "qa" + System.currentTimeMillis() + "@mail.com",
                "123456"
        );

        screenShot();
    }

    @Cuando("doy click en el botón guardar")
    public void doy_click_guardar() {

        labCrearStep.guardarCuenta();

        screenShot();
    }

    @Entonces("debería visualizar mi usuario logeado en la pantalla")
    public void validar_usuario_logeado() {

        labHomeStep = new LabHomeStep(driver);

        boolean estado = labHomeStep.usuarioLogeado();

        Assertions.assertTrue(
                estado,
                "El usuario no aparece logeado en la pantalla"
        );

        screenShot();
    }
}