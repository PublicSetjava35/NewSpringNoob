package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main extends Config {
    public static void main(String[] args) throws InterruptedException {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
        Annotations annotations = context.getBean(Annotations.class);
        annotations.getLummers(new Base(), new Buffers());
        annotations.getNums();
    }
}
