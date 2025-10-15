package org.example;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Annotations {
    private final Generics<Base, Buffers> generics;
    @Autowired
    private Buffers buffers;
    @Autowired
    private ListMessageOFGet listMessageOFGet;
    @Autowired
    private Base base;
    public Annotations(Generics<Base, Buffers> generics) {
        this.generics = generics;
    }
    public void getLummers(Base base, Buffers buffers) {
        generics.BUFFERS(buffers);
        generics.BASE(base);
        generics.save(base, buffers);
        System.out.println(listMessageOFGet.base());
        System.out.println(listMessageOFGet.buffers());
    }
    public void getNums() {
        buffers.getValues();
        base.message();
    }
}
