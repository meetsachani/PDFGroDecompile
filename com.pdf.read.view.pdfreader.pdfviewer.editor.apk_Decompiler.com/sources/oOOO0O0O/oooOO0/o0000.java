package oOOO0O0O.OoooO0;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;
import oOOO0O0O.Oooo000.C0596OooOo0;

public abstract class o0000 {
    public static void DxDJysLV5r(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }

    public static OnBackInvokedDispatcher HISPj7KHQ7(View view) {
        return view.findOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback Wja3o2vx62(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new C0596OooOo0(runnable, 2);
    }

    public static void eyd3OXAZgV(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }
}
