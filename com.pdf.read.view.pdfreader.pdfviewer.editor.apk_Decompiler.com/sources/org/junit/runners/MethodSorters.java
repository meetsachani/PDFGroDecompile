package org.junit.runners;

import java.lang.reflect.Method;
import java.util.Comparator;
import oOOO0O0O.oOOO0o0O.C9231HISPj7KHQ7;

public enum MethodSorters {
    NAME_ASCENDING(C9231HISPj7KHQ7.Wja3o2vx62),
    JVM((String) null),
    DEFAULT(C9231HISPj7KHQ7.HISPj7KHQ7);
    
    private final Comparator<Method> comparator;

    private MethodSorters(Comparator<Method> comparator2) {
        this.comparator = comparator2;
    }

    public Comparator<Method> getComparator() {
        return this.comparator;
    }
}
