package org.example;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Buffers {
    @Autowired
    private Base base;
    public void getValues() {
        System.out.println("??: " + base.messages.length);
    }
}
