package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class ProdService implements HandlerServiceInterface {
    @Override
    public String execute() {
        return "Hello from Prod";
    }

    @Override
    public String key() {
        return "PROD";
    }
}
