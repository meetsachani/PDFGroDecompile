package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;

public enum ArrayListSupplier implements Callable<List<Object>>, C7867SJowARcXwM {
    INSTANCE;

    public static <T> Callable<List<T>> asCallable() {
        return INSTANCE;
    }

    public static <T, O> C7867SJowARcXwM asFunction() {
        return INSTANCE;
    }

    public List<Object> apply(Object obj) throws Exception {
        return new ArrayList();
    }

    public List<Object> call() throws Exception {
        return new ArrayList();
    }
}
