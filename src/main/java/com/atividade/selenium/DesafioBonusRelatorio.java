package com.atividade.selenium;

import java.util.ArrayList;
import java.util.List;

public class DesafioBonusRelatorio {
	
	private static final String CAMINHO_HTML = "C:\\Users\\232.955958\\Downloads\\site-teste-simples.html";

	private static Resultado testeLoginValido() {
	 org.openqa.selenium.WebDriver driver = null;
	 try {
	     driver = new org.openqa.selenium.chrome.ChromeDriver();
	     driver.manage().window().maximize();

	     String url = java.nio.file.Paths.get(CAMINHO_HTML).toUri().toString();
	     driver.get(url);
	     Thread.sleep(800);

	     org.openqa.selenium.WebElement campoUsuario = driver.findElement(org.openqa.selenium.By.id("username"));
	     campoUsuario.clear();
	     campoUsuario.sendKeys("admin");
	     Thread.sleep(800);

	     org.openqa.selenium.WebElement campoSenha = driver.findElement(org.openqa.selenium.By.id("password"));
	     campoSenha.clear();
	     campoSenha.sendKeys("123");
	     Thread.sleep(800);

	     org.openqa.selenium.WebElement dropdown = driver.findElement(org.openqa.selenium.By.id("perfil"));
	     org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(dropdown);
	     select.selectByVisibleText("Administrador");
	     Thread.sleep(800);

	     org.openqa.selenium.WebElement botaoEntrar = driver.findElement(org.openqa.selenium.By.id("btnLogin"));
	     botaoEntrar.click();

	     Thread.sleep(800);

	     org.openqa.selenium.WebElement msgSucesso = driver.findElement(org.openqa.selenium.By.id("msgSuccess"));
	     boolean ok = msgSucesso.isDisplayed();

	     try {
	         java.nio.file.Path pasta = java.nio.file.Paths.get("screenshots");
	         java.nio.file.Files.createDirectories(pasta);
	         String nome = "bonus-login-valido-" + java.time.LocalDateTime.now().toString()
	                 .replace(":", "-").replace(".", "-") + ".png";
	         java.nio.file.Path destino = pasta.resolve(nome);
	         org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
	         java.io.File origem = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
	         java.nio.file.Files.copy(origem.toPath(), destino);
	     } catch (Exception ignore) {}

	     return new Resultado("Login válido", ok, ok ? "Sucesso exibido" : "Sucesso NÃO exibido");
	 } catch (Exception e) {
	     return new Resultado("Login válido", false, "Falha: " + e.getMessage());
	 } finally {
	     if (driver != null) driver.quit();
	 }
	}
	
	private static Resultado testeLoginInvalido() {
	    org.openqa.selenium.WebDriver driver = null;
	    try {
	        driver = new org.openqa.selenium.chrome.ChromeDriver();
	        driver.manage().window().maximize();

	        String url = java.nio.file.Paths.get(CAMINHO_HTML).toUri().toString();
	        driver.get(url);
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement campoUsuario = driver.findElement(org.openqa.selenium.By.id("username"));
	        campoUsuario.clear();
	        campoUsuario.sendKeys("usuario_errado");
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement campoSenha = driver.findElement(org.openqa.selenium.By.id("password"));
	        campoSenha.clear();
	        campoSenha.sendKeys("senha_errada");
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement dropdown = driver.findElement(org.openqa.selenium.By.id("perfil"));
	        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(dropdown);
	        select.selectByVisibleText("Cliente");
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement botaoEntrar = driver.findElement(org.openqa.selenium.By.id("btnLogin"));
	        botaoEntrar.click();

	        Thread.sleep(800);

	        org.openqa.selenium.WebElement msgErro = driver.findElement(org.openqa.selenium.By.id("msgError"));
	        boolean ok = msgErro.isDisplayed();

	        try {
	            java.nio.file.Path pasta = java.nio.file.Paths.get("screenshots");
	            java.nio.file.Files.createDirectories(pasta);
	            String nome = "bonus-login-invalido-" + java.time.LocalDateTime.now().toString()
	                    .replace(":", "-").replace(".", "-") + ".png";
	            java.nio.file.Path destino = pasta.resolve(nome);
	            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
	            java.io.File origem = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
	            java.nio.file.Files.copy(origem.toPath(), destino);
	        } catch (Exception ignore) {}

	        return new Resultado("Login inválido", ok, ok ? "Erro exibido" : "Erro NÃO exibido");
	    } catch (Exception e) {
	        return new Resultado("Login inválido", false, "Falha: " + e.getMessage());
	    } finally {
	        if (driver != null) driver.quit();
	    }
	}

	private static Resultado testeCamposVazios() {
	    org.openqa.selenium.WebDriver driver = null;
	    try {
	        driver = new org.openqa.selenium.chrome.ChromeDriver();
	        driver.manage().window().maximize();

	        String url = java.nio.file.Paths.get(CAMINHO_HTML).toUri().toString();
	        driver.get(url);
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement botaoEntrar = driver.findElement(org.openqa.selenium.By.id("btnLogin"));
	        botaoEntrar.click();
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement msgErro = driver.findElement(org.openqa.selenium.By.id("msgError"));
	        boolean ok = msgErro.isDisplayed();

	        try {
	            java.nio.file.Path pasta = java.nio.file.Paths.get("screenshots");
	            java.nio.file.Files.createDirectories(pasta);
	            String nome = "bonus-campos-vazios-" + java.time.LocalDateTime.now().toString()
	                    .replace(":", "-").replace(".", "-") + ".png";
	            java.nio.file.Path destino = pasta.resolve(nome);
	            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
	            java.io.File origem = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
	            java.nio.file.Files.copy(origem.toPath(), destino);
	        } catch (Exception ignore) {}

	        return new Resultado("Campos vazios", ok, ok ? "Erro exibido" : "Erro NÃO exibido");
	    } catch (Exception e) {
	        return new Resultado("Campos vazios", false, "Falha: " + e.getMessage());
	    } finally {
	        if (driver != null) driver.quit();
	    }
	}

	private static Resultado testeSemPerfil() {
	    org.openqa.selenium.WebDriver driver = null;
	    try {
	        driver = new org.openqa.selenium.chrome.ChromeDriver();
	        driver.manage().window().maximize();

	        String url = java.nio.file.Paths.get(CAMINHO_HTML).toUri().toString();
	        driver.get(url);
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement campoUsuario = driver.findElement(org.openqa.selenium.By.id("username"));
	        campoUsuario.clear();
	        campoUsuario.sendKeys("admin");
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement campoSenha = driver.findElement(org.openqa.selenium.By.id("password"));
	        campoSenha.clear();
	        campoSenha.sendKeys("123");
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement botaoEntrar = driver.findElement(org.openqa.selenium.By.id("btnLogin"));
	        botaoEntrar.click();
	        Thread.sleep(800);

	        org.openqa.selenium.WebElement msgErro = driver.findElement(org.openqa.selenium.By.id("msgError"));
	        boolean ok = msgErro.isDisplayed();

	        try {
	            java.nio.file.Path pasta = java.nio.file.Paths.get("screenshots");
	            java.nio.file.Files.createDirectories(pasta);
	            String nome = "bonus-sem-perfil-" + java.time.LocalDateTime.now().toString()
	                    .replace(":", "-").replace(".", "-") + ".png";
	            java.nio.file.Path destino = pasta.resolve(nome);
	            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
	            java.io.File origem = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
	            java.nio.file.Files.copy(origem.toPath(), destino);
	        } catch (Exception ignore) {}

	        return new Resultado("Sem perfil", ok, ok ? "Erro exibido" : "Erro NÃO exibido");
	    } catch (Exception e) {
	        return new Resultado("Sem perfil", false, "Falha: " + e.getMessage());
	    } finally {
	        if (driver != null) driver.quit();
	    }
	}

    static class Resultado {
        String nome;
        boolean sucesso;
        String mensagem;

        Resultado(String nome, boolean sucesso, String mensagem) {
            this.nome = nome;
            this.sucesso = sucesso;
            this.mensagem = mensagem;
        }
    }

    public static void main(String[] args) {
        List<Resultado> resultados = new ArrayList<>();

        System.out.println("🧪 Iniciando bateria de testes automáticos...");

        resultados.add(testeLoginValido());
        resultados.add(testeLoginInvalido());
        resultados.add(testeCamposVazios());
        resultados.add(testeSemPerfil());

        long sucesso = resultados.stream().filter(r -> r.sucesso).count();
        long falhas = resultados.size() - sucesso;

        System.out.println("\n===== RELATÓRIO FINAL =====");
        for (Resultado r : resultados) {
            System.out.println((r.sucesso ? "✅" : "❌") + " " + r.nome + " — " + r.mensagem);
        }
        System.out.println("----------------------------");
        System.out.println("Total de testes: " + resultados.size());
        System.out.println("Sucessos: " + sucesso + " | Falhas: " + falhas);
        System.out.println("============================");
    }
}
