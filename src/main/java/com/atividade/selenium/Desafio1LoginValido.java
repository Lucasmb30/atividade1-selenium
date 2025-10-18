package com.atividade.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Desafio1LoginValido {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            String caminhoWindows = "C:\\Users\\232.955958\\Downloads\\site-teste-simples.html";
            String url = java.nio.file.Paths.get(caminhoWindows).toUri().toString();

            System.out.println("Abrindo: " + url);
            driver.get(url);
            
            org.openqa.selenium.WebElement campoUsuario = driver.findElement(org.openqa.selenium.By.id("username"));
            campoUsuario.clear();
            campoUsuario.sendKeys("admin");

            Thread.sleep(1500);
            
            org.openqa.selenium.WebElement campoSenha = driver.findElement(org.openqa.selenium.By.id("password"));
            campoSenha.clear();
            campoSenha.sendKeys("123");

            org.openqa.selenium.WebElement dropdown = driver.findElement(org.openqa.selenium.By.id("perfil"));
            org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(dropdown);
            select.selectByVisibleText("Administrador");

            Thread.sleep(1500);
            
            org.openqa.selenium.WebElement botaoEntrar = driver.findElement(org.openqa.selenium.By.id("btnLogin"));
            botaoEntrar.click();

            Thread.sleep(1500);

            org.openqa.selenium.WebElement msgSucesso = driver.findElement(org.openqa.selenium.By.id("msgSuccess"));

            if (msgSucesso.isDisplayed()) {
                System.out.println("✅ Login realizado com sucesso!");
            } else {
                System.out.println("❌ Mensagem de sucesso não encontrada.");
            }
            
            try {
                java.nio.file.Path pasta = java.nio.file.Paths.get("screenshots");
                java.nio.file.Files.createDirectories(pasta);

                String nomeArquivo = "desafio1-sucesso-" + java.time.LocalDateTime.now()
                        .toString()
                        .replace(":", "-")
                        .replace(".", "-") + ".png";

                java.nio.file.Path destino = pasta.resolve(nomeArquivo);

                org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
                java.io.File origem = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
                java.nio.file.Files.copy(origem.toPath(), destino);

                System.out.println("📸 Screenshot salvo em: " + destino.toAbsolutePath());
            } catch (Exception e) {
                System.out.println("Falha ao salvar screenshot: " + e.getMessage());
            }

            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) driver.quit();
        }
    }
}
