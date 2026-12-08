package com.universite.gestion.cucumber;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// Page Object : tout ce qui concerne la page d'accueil est regroupé ici
public class HomePage {

    private static final By CHAMP_NOM = By.id("nom");
    private static final By CHAMP_EMAIL = By.id("email");
    private static final By BOUTON_AJOUTER = By.id("ajouter");
    private static final By MESSAGE = By.id("message");
    private static final By ETUDIANTS = By.cssSelector("#liste .etudiant");

    private final WebDriver driver;
    private final String url;

    public HomePage(WebDriver driver, String url) {
        this.driver = driver;
        this.url = url;
    }

    public void ouvrir() {
        driver.get(url);
    }

    public void recharger() {
        driver.navigate().refresh();
    }

    public void ajouter(String nom, String email) {
        if (!nom.isEmpty()) {
            driver.findElement(CHAMP_NOM).sendKeys(nom);
        }
        if (!email.isEmpty()) {
            driver.findElement(CHAMP_EMAIL).sendKeys(email);
        }
        driver.findElement(BOUTON_AJOUTER).click();
    }

    public List<String> noms() {
        return driver.findElements(ETUDIANTS).stream()
                .map(WebElement::getText)
                .toList();
    }

    public String message() {
        return driver.findElement(MESSAGE).getText();
    }
}