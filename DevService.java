package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class DevService implements HandlerServiceInterface {
    @Override
    public String execute() {
        return "Hello from Dev";
    }

    @Override
    public String key() {
        return "DEV";
    }
}
