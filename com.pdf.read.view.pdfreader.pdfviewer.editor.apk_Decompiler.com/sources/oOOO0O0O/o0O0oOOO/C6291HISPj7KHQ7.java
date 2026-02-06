package oOOO0O0O.o0o0OOOo;

import android.content.Context;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OOOO.C6289Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6291HISPj7KHQ7 {
    private static boolean canShowOpenAd = true;
    private static boolean canShowOpenAdAfterAd = true;
    @NotNull
    private static Function6<? super String, ? super String, ? super Context, ? super String, ? super String, ? super String, Unit> openAdEventCallback = new C6289Wja3o2vx62(1);
    private static boolean preventOpenAdForSystemDialogAndShare;
    private static boolean showOpenAdAnyTime;
    private static boolean wantToShowLogOfOpenAd;

    public static boolean BsUTWEAMAI() {
        return showOpenAdAnyTime;
    }

    public static boolean DxDJysLV5r() {
        return preventOpenAdForSystemDialogAndShare;
    }

    public static boolean HISPj7KHQ7() {
        return canShowOpenAd;
    }

    public static void OooO00o(boolean z) {
        preventOpenAdForSystemDialogAndShare = z;
        if (wantToShowLogOfOpenAd) {
            String str = "appopen setPreventOpenAdForSystemDialogAndShare: " + z;
            C8255OooO0o0.OooOOO0(str, "message");
            if (C6287DxDJysLV5r.OooO00o()) {
                Log.i("firebaseEvents", str);
            }
        }
    }

    public static void OooO0O0(boolean z) {
        wantToShowLogOfOpenAd = z;
        if (z) {
            String str = "appopen setWantToShowLogOfOpenAd: " + z;
            C8255OooO0o0.OooOOO0(str, "message");
            if (C6287DxDJysLV5r.OooO00o()) {
                Log.i("firebaseEvents", str);
            }
        }
    }

    public static void OyIbF7L6XB(Function6 function6) {
        C8255OooO0o0.OooOOO0(function6, "<set-?>");
        openAdEventCallback = function6;
    }

    public static boolean R7N8DF4OVS() {
        return wantToShowLogOfOpenAd;
    }

    public static void SJowARcXwM(boolean z) {
        canShowOpenAdAfterAd = z;
    }

    public static boolean Wja3o2vx62() {
        return canShowOpenAdAfterAd;
    }

    public static void cWbN6pumKk(boolean z) {
        canShowOpenAd = z;
        if (wantToShowLogOfOpenAd) {
            String str = "appopen setCanShowOpenAd: " + z;
            C8255OooO0o0.OooOOO0(str, "message");
            if (C6287DxDJysLV5r.OooO00o()) {
                Log.i("firebaseEvents", str);
            }
        }
    }

    public static Function6 eyd3OXAZgV() {
        return openAdEventCallback;
    }
}
