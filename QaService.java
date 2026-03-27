package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class QaService implements HandlerServiceInterface {
    @Override
    public String execute() {
        return "Hello from Qa";
    }

    @Override
    public String key() {
        return "QA";
    }
}
