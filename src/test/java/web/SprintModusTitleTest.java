package web;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SprintModusTitleTest {

    @Test
    public void validarTituloPagina() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();

            driver.get("https://sprintmodus.com/");
            String titulo = driver.getTitle();
            String esperado = "Sprintmodus";

            boolean resultado = titulo.contains(esperado);

            System.out.println(" PRUEBA WEB SELENIUM ");
            System.out.println("Pagina: https://sprintmodus.com/");
            System.out.println("Titulo obtenido: " + titulo);
            System.out.println("Texto esperado: " + esperado);
            System.out.println("Resultado: " + (resultado ? "APROBADO" : "FALLO"));
            assertTrue(resultado, "El titulo no contiene el texto esperado");

        } finally {
            driver.quit();
            System.out.println("Navegador cerrado correctamente.");
        }
    }
}
