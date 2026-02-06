package oOOO0O0O.o0O000oo;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.o0O000oo.SJowARcXwM  reason: case insensitive filesystem */
public final class C3604SJowARcXwM {
    private final Map<Class<?>, Object> experiments;

    public C3604SJowARcXwM(C3606cWbN6pumKk cwbn6pumkk) {
        this.experiments = Collections.unmodifiableMap(new HashMap(cwbn6pumkk.experiments));
    }

    public final boolean HISPj7KHQ7(Class cls) {
        return this.experiments.containsKey(cls);
    }
}
