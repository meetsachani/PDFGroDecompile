package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOo0o.OooO0oO  reason: case insensitive filesystem */
public final class C9266OooO0oO extends DxDJysLV5r {
    private final Executor callbackExecutor;

    public C9266OooO0oO(Executor executor) {
        this.callbackExecutor = executor;
    }

    public final BsUTWEAMAI HISPj7KHQ7(Type type, Annotation[] annotationArr) {
        Executor executor = null;
        if (C9298OoooOOo.BsUTWEAMAI(type) != C9300eyd3OXAZgV.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type DxDJysLV5r = C9298OoooOOo.DxDJysLV5r(0, (ParameterizedType) type);
            if (!C9298OoooOOo.SJowARcXwM(C9295OoooO0O.class, annotationArr)) {
                executor = this.callbackExecutor;
            }
            return new C4022HISPj7KHQ7(14, DxDJysLV5r, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
