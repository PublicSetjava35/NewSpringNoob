package org.example;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Generics<T, L> {
    public int number;
    public int base;
    public Generics(@Value("${num.number}") int number, @Value("${num.buffers}") int base) {
        this.number = number;
        this.base = base;
    }
    public void save(T base, L buffers) {
        BASE(base);
        BUFFERS(buffers);
    }
    public void BASE(T BASE) {
        System.out.println(BASE);
    }
    public void BUFFERS(L buffers) {
        System.out.println(buffers);

    }
}
