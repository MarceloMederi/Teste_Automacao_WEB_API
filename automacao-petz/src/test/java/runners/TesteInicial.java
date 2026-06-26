package runners;

import org.junit.jupiter.api.Test;
import utils.DriverFactory;

public class TesteInicial {

    @Test
    public void abrirSitePetz() {

        DriverFactory.getDriver()
                .get("https://www.petz.com.br");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        DriverFactory.fecharDriver();
    }
}