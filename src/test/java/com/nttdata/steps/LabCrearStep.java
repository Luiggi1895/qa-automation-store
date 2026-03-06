package com.nttdata.steps;

import com.nttdata.page.QaLabCrearCuenta;
import org.openqa.selenium.WebDriver;

public class LabCrearStep {

    private WebDriver driver;

    // constructor
    public LabCrearStep(WebDriver driver){
        this.driver = driver;
    }

    public void seleccionarGenero(){
        driver.findElement(QaLabCrearCuenta.generoSr).click();
    }

    public void escribirNombre(String nombre){
        driver.findElement(QaLabCrearCuenta.nombreInput).sendKeys(nombre);
    }

    public void escribirApellido(String apellido){
        driver.findElement(QaLabCrearCuenta.apellidoInput).sendKeys(apellido);
    }

    public void escribirCorreo(String correo){
        driver.findElement(QaLabCrearCuenta.correoInput).clear();
        driver.findElement(QaLabCrearCuenta.correoInput).sendKeys(correo);
    }

    public void escribirPassword(String password){
        driver.findElement(QaLabCrearCuenta.contraInput).sendKeys(password);
    }

    public void aceptarTerminos(){
        driver.findElement(QaLabCrearCuenta.termClick).click();
    }

    public void guardarCuenta(){
        driver.findElement(QaLabCrearCuenta.guardarButton).click();
    }

    public void registrarUsuario(String nombre, String apellido, String correo, String password){

        seleccionarGenero();
        escribirNombre(nombre);
        escribirApellido(apellido);
        escribirCorreo(correo);
        escribirPassword(password);
        aceptarTerminos();
        guardarCuenta();
    }
}