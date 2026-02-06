package androidx.window;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeWindowExtensionsProvider$isWindowExtensionsValid$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeWindowExtensionsProvider$isWindowExtensionsValid$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final Boolean invoke() {
        Method declaredMethod = HISPj7KHQ7.Wja3o2vx62(this.this$0).getDeclaredMethod("getWindowExtensions", (Class[]) null);
        Class eyd3OXAZgV = this.this$0.eyd3OXAZgV();
        C8255OooO0o0.OooOO0o(declaredMethod, "getWindowExtensionsMethod");
        return Boolean.valueOf(declaredMethod.getReturnType().equals(eyd3OXAZgV) && Modifier.isPublic(declaredMethod.getModifiers()));
    }
}
