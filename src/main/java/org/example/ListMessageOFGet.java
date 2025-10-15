package org.example;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class ListMessageOFGet {
    List<Generics<Base, Buffers>> ListBase = new ArrayList<>();
    public Generics<Base, Buffers> base() {
        ListBase.add(new Generics<>(100,0));
        return ListBase.get(0);
    }
    public Generics<Base, Buffers> buffers() {
        ListBase.add(new Generics<>(100,0));
        return ListBase.get(1);
    }
}
