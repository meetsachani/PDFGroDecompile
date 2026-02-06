package oOOO0O0O.Oooo0o0;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;
import oOOO0O0O.Oooo000.C0589OooO0oO;
import oOOO0O0O.Oooo000.C0596OooOo0;

/* renamed from: oOOO0O0O.Oooo0o0.OooOOOo  reason: case insensitive filesystem */
public abstract class C0624OooOOOo {
    public static OnBackInvokedDispatcher HISPj7KHQ7(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback Wja3o2vx62(Object obj, OooOo oooOo) {
        Objects.requireNonNull(oooOo);
        C0596OooOo0 oooOo0 = new C0596OooOo0(oooOo, 1);
        C0589OooO0oO.OooO0O0(obj).registerOnBackInvokedCallback(1000000, oooOo0);
        return oooOo0;
    }

    public static void eyd3OXAZgV(Object obj, Object obj2) {
        C0589OooO0oO.OooO0O0(obj).unregisterOnBackInvokedCallback(C0589OooO0oO.SJowARcXwM(obj2));
    }
}
