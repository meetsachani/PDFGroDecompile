package oOOO0O0O.o00o0O00;

import android.util.Log;
import androidx.window.core.VerificationMode;
import androidx.window.extensions.WindowExtensionsProvider;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00o0O00.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C2795cWbN6pumKk {
    private static final String TAG = C8256OooO0oO.Wja3o2vx62(C2795cWbN6pumKk.class).getSimpleName();

    public static int HISPj7KHQ7() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            if (C2784DxDJysLV5r.HISPj7KHQ7() != VerificationMode.LOG) {
                return 0;
            }
            Log.d(TAG, "Embedding extension version not found");
            return 0;
        } catch (UnsupportedOperationException unused2) {
            if (C2784DxDJysLV5r.HISPj7KHQ7() != VerificationMode.LOG) {
                return 0;
            }
            Log.d(TAG, "Stub Extension");
            return 0;
        }
    }
}
