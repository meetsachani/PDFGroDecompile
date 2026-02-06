package androidx.window;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeWindowExtensionsProvider$isWindowExtensionsPresent$1 extends Lambda implements Function0<Class<?>> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeWindowExtensionsProvider$isWindowExtensionsPresent$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final Class<?> invoke() {
        Class<?> loadClass = this.this$0.loader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
        return loadClass;
    }
}
