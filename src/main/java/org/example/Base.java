package org.example;
import org.springframework.stereotype.Component;
@Component
public class Base {
    String[] messages = new String[5];
    public void message() {
       messages[0] = "BMW";
       messages[1] = "SUPRA";
       messages[2] = "LOTUS";
       messages[3] = "FORMULA";
       messages[4] = "MERCEDES";
        System.out.println(messages[0]);
        System.out.println(messages[1]);
        System.out.println(messages[2]);
        System.out.println(messages[3]);
        System.out.println(messages[4]);
    }
}
