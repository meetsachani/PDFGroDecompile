package oOOO0O0O.o000OOo0;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.Icon;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.ext.SdkExtensions;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;

public abstract class HISPj7KHQ7 {
    public static void BsUTWEAMAI(int i) {
        SdkExtensions.getExtensionVersion(i);
    }

    public static Display DxDJysLV5r(Context context) {
        try {
            return context.getDisplay();
        } catch (UnsupportedOperationException unused) {
            Log.w("ContextCompat", "The context:" + context + " is not associated with any display. Return a fallback display instead.");
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
        }
    }

    public static Context HISPj7KHQ7(Context context, String str) {
        return context.createAttributionContext(str);
    }

    public static void OooO00o(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    public static void OooO0O0(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }

    public static void OyIbF7L6XB(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    public static CharSequence R7N8DF4OVS(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void SJowARcXwM(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & -257 : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }

    public static Icon Wja3o2vx62(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static Insets cWbN6pumKk(DisplayCutout displayCutout) {
        return displayCutout.getWaterfallInsets();
    }

    public static String eyd3OXAZgV(Context context) {
        return context.getAttributionTag();
    }
}
