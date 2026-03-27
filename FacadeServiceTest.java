package pl.pjatk.artszc;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FacadeServiceTest {

    private final List<HandlerServiceInterface> handlers = List.of(
            new DevService(),
            new ProdService(),
            new QaService(),
            new StagingService()
    );

    @Test
    void shouldReturnDevMessageWhenEnvironmentIsDev() {
        FacadeService facadeService = new FacadeService(handlers, "DEV");

        String result = facadeService.execute();

        assertEquals("Hello from Dev", result);
    }

    @Test
    void shouldReturnProdMessageWhenEnvironmentIsProd() {
        FacadeService facadeService = new FacadeService(handlers, "PROD");

        String result = facadeService.execute();

        assertEquals("Hello from Prod", result);
    }

    @Test
    void shouldReturnQaMessageWhenEnvironmentIsQa() {
        FacadeService facadeService = new FacadeService(handlers, "QA");

        String result = facadeService.execute();

        assertEquals("Hello from Qa", result);
    }

    @Test
    void shouldReturnStagingMessageWhenEnvironmentIsStaging() {
        FacadeService facadeService = new FacadeService(handlers, "STAGING");

        String result = facadeService.execute();

        assertEquals("Hello from Staging", result);
    }

    @Test
    void shouldUseDevWhenEnvironmentIsMissing() {
        FacadeService facadeService = new FacadeService(handlers, null);

        String result = facadeService.execute();

        assertEquals("Hello from Dev", result);
    }

    @Test
    void shouldUseDevWhenEnvironmentIsBlank() {
        FacadeService facadeService = new FacadeService(handlers, "   ");

        String result = facadeService.execute();

        assertEquals("Hello from Dev", result);
    }

    @Test
    void shouldThrowExceptionForUnsupportedEnvironment() {
        FacadeService facadeService = new FacadeService(handlers, "LOCAL");

        assertThrows(IllegalArgumentException.class, facadeService::execute);
    }
}
