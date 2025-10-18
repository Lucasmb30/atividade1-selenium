package com.atividade.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Desafio4SemPerfil {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            String caminhoWindows = "C:\\Users\\232.955958\\Downloads\\site-teste-simples.html";
            String url = java.nio.file.Paths.get(caminhoWindows).toUri().toString();

            System.out.println("Abrindo: " + url);
            driver.get(url);
            
            Thread.sleep(1500);

            org.openqa.selenium.WebElement campoUsuario = driver.findElement(org.openqa.selenium.By.id("username"));
            campoUsuario.clear();
            campoUsuario.sendKeys("admin");

            org.openqa.selenium.WebElement campoSenha = driver.findElement(org.openqa.selenium.By.id("password"));
            campoSenha.clear();
            campoSenha.sendKeys("123");

            org.openqa.selenium.WebElement botaoEntrar = driver.findElement(org.openqa.selenium.By.id("btnLogin"));
            botaoEntrar.click();

            Thread.sleep(1500);

            org.openqa.selenium.WebElement msgErro = driver.findElement(org.openqa.selenium.By.id("msgError"));
            if (msgErro.isDisplayed()) {
                System.out.println("✅ Erro exibido corretamente quando o perfil não é selecionado: " + msgErro.getText());
            } else {
                System.out.println("❌ O sistema não bloqueou o login sem perfil!");
            }

            try {
                java.nio.file.Path pasta = java.nio.file.Paths.get("screenshots");
                java.nio.file.Files.createDirectories(pasta);

                String nomeArquivo = "desafio4-sem-perfil-" + java.time.LocalDateTime.now()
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
