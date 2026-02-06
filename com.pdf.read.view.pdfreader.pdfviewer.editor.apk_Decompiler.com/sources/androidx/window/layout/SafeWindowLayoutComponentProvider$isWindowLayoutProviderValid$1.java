package androidx.window.layout;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final Boolean invoke() {
        Method method = this.this$0.safeWindowExtensionsProvider.eyd3OXAZgV().getMethod("getWindowLayoutComponent", (Class[]) null);
        Class DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r(this.this$0);
        C8255OooO0o0.OooOO0o(method, "getWindowLayoutComponentMethod");
        return Boolean.valueOf(Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(DxDJysLV5r));
    }
}
