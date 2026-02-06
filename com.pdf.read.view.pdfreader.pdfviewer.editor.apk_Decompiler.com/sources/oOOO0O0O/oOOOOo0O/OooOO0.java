package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OooOO0 {
    private final List<?> arguments;
    private final Method method;

    public OooOO0(Method method2, ArrayList arrayList) {
        this.method = method2;
        this.arguments = Collections.unmodifiableList(arrayList);
    }

    public final Method HISPj7KHQ7() {
        return this.method;
    }

    public final String toString() {
        return String.format("%s.%s() %s", new Object[]{this.method.getDeclaringClass().getName(), this.method.getName(), this.arguments});
    }
}
