package com.google.firebase.components;

import java.util.List;
import oOOO0O0O.o0OOoOo.C4430OooOo0;

public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = new C4430OooOo0(18);

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}
