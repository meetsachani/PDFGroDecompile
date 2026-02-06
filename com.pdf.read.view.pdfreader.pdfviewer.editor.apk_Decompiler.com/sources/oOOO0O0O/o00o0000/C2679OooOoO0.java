package oOOO0O0O.o00o0000;

import android.os.Build;
import android.view.ViewGroup;
import java.lang.reflect.Method;

/* renamed from: oOOO0O0O.o00o0000.OooOoO0  reason: case insensitive filesystem */
public abstract class C2679OooOoO0 {
    private static Method sGetChildDrawingOrderMethod = null;
    private static boolean sGetChildDrawingOrderMethodFetched = false;
    private static boolean sTryHiddenSuppressLayout = true;

    public static void HISPj7KHQ7(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooOo.Wja3o2vx62(viewGroup, z);
        } else if (sTryHiddenSuppressLayout) {
            try {
                OooOo.Wja3o2vx62(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                sTryHiddenSuppressLayout = false;
            }
        }
    }
}
