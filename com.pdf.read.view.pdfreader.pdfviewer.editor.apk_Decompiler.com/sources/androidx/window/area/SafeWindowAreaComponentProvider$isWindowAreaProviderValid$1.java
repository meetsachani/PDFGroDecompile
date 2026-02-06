package androidx.window.area;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00o00oo.C2768HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeWindowAreaComponentProvider$isWindowAreaProviderValid$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Object $windowExtensions;
    final /* synthetic */ C2768HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeWindowAreaComponentProvider$isWindowAreaProviderValid$1(Object obj, C2768HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.$windowExtensions = obj;
    }

    public final Boolean invoke() {
        Method method = this.$windowExtensions.getClass().getMethod("getWindowAreaComponent", (Class[]) null);
        C8255OooO0o0.OooOO0o(method, "getWindowAreaComponentMethod");
        if (!Modifier.isPublic(method.getModifiers())) {
            return Boolean.FALSE;
        }
        throw null;
    }
}
