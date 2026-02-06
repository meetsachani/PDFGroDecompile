package androidx.window.layout;

import android.util.Log;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00o0O00.C2792R7N8DF4OVS;
import oOOO0O0O.o00o0O00.C2795cWbN6pumKk;
import oOOO0O0O.o00o0O0O.C2800eyd3OXAZgV;
import oOOO0O0O.o00o0OO.C2801HISPj7KHQ7;
import oOOO0O0O.o00o0OO.C2802Wja3o2vx62;
import oOOO0O0O.o00o0OO0.C2803HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class WindowInfoTracker$Companion$extensionBackend$2 extends Lambda implements Function0<C2803HISPj7KHQ7> {
    public static final WindowInfoTracker$Companion$extensionBackend$2 INSTANCE = new WindowInfoTracker$Companion$extensionBackend$2();

    public WindowInfoTracker$Companion$extensionBackend$2() {
        super(0);
    }

    public final C2803HISPj7KHQ7 invoke() {
        WindowLayoutComponent BsUTWEAMAI;
        C2803HISPj7KHQ7 oooO0o0;
        try {
            ClassLoader classLoader = C2800eyd3OXAZgV.class.getClassLoader();
            HISPj7KHQ7 hISPj7KHQ7 = classLoader != null ? new HISPj7KHQ7(classLoader, new C2792R7N8DF4OVS(classLoader)) : null;
            if (hISPj7KHQ7 == null || (BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI()) == null) {
                return null;
            }
            C8255OooO0o0.OooOO0o(classLoader, "loader");
            C2792R7N8DF4OVS r7n8df4ovs = new C2792R7N8DF4OVS(classLoader);
            int HISPj7KHQ7 = C2795cWbN6pumKk.HISPj7KHQ7();
            if (HISPj7KHQ7 >= 2) {
                oooO0o0 = new C2802Wja3o2vx62(BsUTWEAMAI);
            } else if (HISPj7KHQ7 == 1) {
                oooO0o0 = new C2801HISPj7KHQ7(BsUTWEAMAI, r7n8df4ovs);
            } else {
                oooO0o0 = new C2264OooO0o0(11);
            }
            return oooO0o0;
        } catch (Throwable unused) {
            if (!Wja3o2vx62.DEBUG) {
                return null;
            }
            Log.d(Wja3o2vx62.TAG, "Failed to load WindowExtensions");
            return null;
        }
    }
}
