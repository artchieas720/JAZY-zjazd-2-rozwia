package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class StagingService implements HandlerServiceInterface {
    @Override
    public String execute() {
        return "Hello from Staging";
    }

    @Override
    public String key() {
        return "STAGING";
    }
}
