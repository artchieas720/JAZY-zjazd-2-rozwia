package pl.pjatk.artszc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class FacadeService {

    private static final String DEFAULT_ENVIRONMENT = "DEV";

    private final Map<String, HandlerServiceInterface> handlerServices;
    private final String environment;

    public FacadeService(
            List<HandlerServiceInterface> handlerServiceInterfaces,
            @Value("${app.environment:DEV}") String environment) {
        this.handlerServices = handlerServiceInterfaces.stream()
                .collect(Collectors.toMap(
                        handler -> handler.key().toUpperCase(Locale.ROOT),
                        Function.identity()
                ));
        this.environment = normalizeEnvironment(environment);
    }

    public String execute() {
        HandlerServiceInterface handlerService = handlerServices.get(environment);
        if (handlerService == null) {
            throw new IllegalArgumentException(
                    "Unsupported app.environment: " + environment + ". Supported values: " +
                            String.join(", ", handlerServices.keySet())
            );
        }
        return handlerService.execute();
    }

    private String normalizeEnvironment(String environment) {
        if (environment == null || environment.isBlank()) {
            return DEFAULT_ENVIRONMENT;
        }
        return environment.trim().toUpperCase(Locale.ROOT);
    }

}
