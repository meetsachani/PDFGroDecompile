package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

public final class OooO0OO extends DxDJysLV5r {
    public static final OooO0OO HISPj7KHQ7 = new Object();

    public final BsUTWEAMAI HISPj7KHQ7(Type type, Annotation[] annotationArr) {
        if (C9298OoooOOo.BsUTWEAMAI(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type DxDJysLV5r = C9298OoooOOo.DxDJysLV5r(0, (ParameterizedType) type);
            if (C9298OoooOOo.BsUTWEAMAI(DxDJysLV5r) != C9290Oooo0oO.class) {
                return new SJowARcXwM(DxDJysLV5r);
            }
            if (DxDJysLV5r instanceof ParameterizedType) {
                return new OooO0O0(C9298OoooOOo.DxDJysLV5r(0, (ParameterizedType) DxDJysLV5r));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
