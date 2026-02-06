package androidx.window;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public final ClassLoader loader;

    public HISPj7KHQ7(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    public static final Class Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        Class<?> loadClass = hISPj7KHQ7.loader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
        return loadClass;
    }

    public final boolean DxDJysLV5r() {
        try {
            new SafeWindowExtensionsProvider$isWindowExtensionsPresent$1(this).invoke();
            return C5505OooOOO0.o0000OOO("WindowExtensionsProvider#getWindowExtensions is not valid", new SafeWindowExtensionsProvider$isWindowExtensionsValid$1(this));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
    }

    public final Class eyd3OXAZgV() {
        Class<?> loadClass = this.loader.loadClass("androidx.window.extensions.WindowExtensions");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
        return loadClass;
    }
}
