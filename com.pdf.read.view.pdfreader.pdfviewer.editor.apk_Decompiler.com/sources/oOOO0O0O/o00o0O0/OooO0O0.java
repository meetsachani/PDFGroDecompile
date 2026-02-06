package oOOO0O0O.o00o0O0;

import android.util.Log;
import androidx.window.embedding.BsUTWEAMAI;
import androidx.window.embedding.eyd3OXAZgV;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.lang.reflect.Proxy;
import oOOO0O0O.o00o0O00.C2792R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooO0O0 {
    public static ActivityEmbeddingComponent HISPj7KHQ7() {
        if (!eyd3OXAZgV()) {
            return Wja3o2vx62();
        }
        ClassLoader classLoader = eyd3OXAZgV.class.getClassLoader();
        if (classLoader != null) {
            C2792R7N8DF4OVS r7n8df4ovs = new C2792R7N8DF4OVS(classLoader);
            WindowExtensions windowExtensions = WindowExtensionsProvider.getWindowExtensions();
            C8255OooO0o0.OooOO0o(windowExtensions, "getWindowExtensions()");
            ActivityEmbeddingComponent DxDJysLV5r = new BsUTWEAMAI(classLoader, r7n8df4ovs, windowExtensions).DxDJysLV5r();
            if (DxDJysLV5r != null) {
                return DxDJysLV5r;
            }
        }
        return Wja3o2vx62();
    }

    public static ActivityEmbeddingComponent Wja3o2vx62() {
        Object newProxyInstance = Proxy.newProxyInstance(eyd3OXAZgV.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new OooO00o());
        C8255OooO0o0.OooOO0O(newProxyInstance, "null cannot be cast to non-null type androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        return (ActivityEmbeddingComponent) newProxyInstance;
    }

    public static boolean eyd3OXAZgV() {
        try {
            ClassLoader classLoader = eyd3OXAZgV.class.getClassLoader();
            if (classLoader == null) {
                return false;
            }
            C2792R7N8DF4OVS r7n8df4ovs = new C2792R7N8DF4OVS(classLoader);
            WindowExtensions windowExtensions = WindowExtensionsProvider.getWindowExtensions();
            C8255OooO0o0.OooOO0o(windowExtensions, "getWindowExtensions()");
            return new BsUTWEAMAI(classLoader, r7n8df4ovs, windowExtensions).DxDJysLV5r() != null;
        } catch (NoClassDefFoundError unused) {
            Log.d("EmbeddingCompat", "Embedding extension version not found");
            return false;
        } catch (UnsupportedOperationException unused2) {
            Log.d("EmbeddingCompat", "Stub Extension");
            return false;
        }
    }
}
