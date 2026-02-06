package io.reactivex.internal.functions;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

enum Functions$HashSetCallable implements Callable<Set<Object>> {
    INSTANCE;

    public Set<Object> call() throws Exception {
        return new HashSet();
    }
}
