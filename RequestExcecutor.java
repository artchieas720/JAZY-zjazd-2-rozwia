package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class RequestExcecutor {
    private final FacadeService facadeService;

    public RequestExcecutor(FacadeService facadeService) {
        this.facadeService = facadeService;
        System.out.println(facadeService.execute());
    }
}
