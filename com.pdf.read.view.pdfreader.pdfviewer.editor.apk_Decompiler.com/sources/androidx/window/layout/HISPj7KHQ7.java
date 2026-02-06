package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import oOOO0O0O.o00o0O00.C2792R7N8DF4OVS;
import oOOO0O0O.o00o0O00.C2795cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public final C2792R7N8DF4OVS consumerAdapter;
    private final ClassLoader loader;
    /* access modifiers changed from: private */
    public final androidx.window.HISPj7KHQ7 safeWindowExtensionsProvider;

    public HISPj7KHQ7(ClassLoader classLoader, C2792R7N8DF4OVS r7n8df4ovs) {
        this.loader = classLoader;
        this.consumerAdapter = r7n8df4ovs;
        this.safeWindowExtensionsProvider = new androidx.window.HISPj7KHQ7(classLoader);
    }

    public static final Class DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7) {
        Class<?> loadClass = hISPj7KHQ7.loader.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
        return loadClass;
    }

    public static final Class Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        Class<?> loadClass = hISPj7KHQ7.loader.loadClass("androidx.window.extensions.layout.FoldingFeature");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
        return loadClass;
    }

    public final WindowLayoutComponent BsUTWEAMAI() {
        boolean z = false;
        if (this.safeWindowExtensionsProvider.DxDJysLV5r() && C5505OooOOO0.o0000OOO("WindowExtensions#getWindowLayoutComponent is not valid", new SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1(this)) && C5505OooOOO0.o0000OOO("FoldingFeature class is not valid", new SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1(this))) {
            int HISPj7KHQ7 = C2795cWbN6pumKk.HISPj7KHQ7();
            if (HISPj7KHQ7 == 1) {
                z = R7N8DF4OVS();
            } else if (2 <= HISPj7KHQ7 && HISPj7KHQ7 <= Integer.MAX_VALUE && R7N8DF4OVS()) {
                if (C5505OooOOO0.o0000OOO("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerWindowConsumerValid$1(this))) {
                    z = true;
                }
            }
        }
        if (!z) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean R7N8DF4OVS() {
        return C5505OooOOO0.o0000OOO("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerJavaConsumerValid$1(this));
    }
}
