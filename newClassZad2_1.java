package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class newClassZad2_1 {

    private final newClassZad2 newClassZad2;

    public newClassZad2_1(newClassZad2 newClassZad2) {
        this.newClassZad2 = newClassZad2;
        System.out.println(newClassZad2.getLoginUrl() + newClassZad2.getCredentials().getPassword() + newClassZad2.getCredentials().getUser());
    }
}
