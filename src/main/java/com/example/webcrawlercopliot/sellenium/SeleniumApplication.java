package com.example.webcrawlercopliot.sellenium;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;



import java.time.Duration;
import java.time.temporal.TemporalUnit;

public class SeleniumApplication {

    public static void teste() {

        // Configura o WebDriver para usar o Chrome
        //System.setProperty("webdriver.chrome.driver", "/home/ext-zoran.miranda/projetos/webcrawler-copliot/libs/chrome-linux64/chrome");

        //WebDriver driver = new ChromeDriver();

        System.setProperty("webdriver.chrome.driver", "/home/ext-zoran.miranda/projetos/webcrawler-copliot/libs/geckodriver-v0.34.0-linux64/geckodriver");



        FirefoxOptions firefoxOptions = new FirefoxOptions();

        //Tira o proxy
        //firefoxOptions.addPreference("network.proxy.type", 0);
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("192.168.100.234:3128");
        //firefoxOptions.setProxy(proxy);

        WebDriver driver = new FirefoxDriver(firefoxOptions);

        // Navega para a página desejada
        driver.get("https://siscondj-tjpe-lab.bbts.com.br/portalsiscondj/");
        //driver.get("http://www.example.com");

        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(60000));


        // Pausa a execução por um tempo especificado (em milissegundos)
        try {
            Thread.sleep(60000);  // Pausa por 60 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        // Aqui você pode adicionar o código para interagir com a página,
        // como preencher formulários, clicar em botões, etc.

        // Lembre-se de fechar o driver no final
        //driver.quit();
    }
}
