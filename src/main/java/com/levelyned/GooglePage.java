package com.levelyned;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GooglePage {

    private WebDriver webDriver;

    public GooglePage (WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public void openPeriplus () {
        webDriver.get("https://www.periplus.com/");
    }
}
