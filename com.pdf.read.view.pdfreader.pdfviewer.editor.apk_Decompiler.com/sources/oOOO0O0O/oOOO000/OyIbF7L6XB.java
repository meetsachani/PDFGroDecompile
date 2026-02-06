package oOOO0O0O.Oooo000;

import android.app.Activity;
import android.app.LocaleManager;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.ActivityResult;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OyIbF7L6XB {
    public static LocaleList BsUTWEAMAI(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static boolean DxDJysLV5r(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static OnBackInvokedDispatcher HISPj7KHQ7(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        C8255OooO0o0.OooOO0o(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
        return onBackInvokedDispatcher;
    }

    public static void R7N8DF4OVS(Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(obj, "dispatcher");
        C8255OooO0o0.OooOOO0(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(0, (OnBackInvokedCallback) obj2);
    }

    public static Object Wja3o2vx62(Bundle bundle, String str) {
        return bundle.getParcelable(str, ActivityResult.class);
    }

    public static void cWbN6pumKk(Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(obj, "dispatcher");
        C8255OooO0o0.OooOOO0(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }

    public static String eyd3OXAZgV(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }
}
