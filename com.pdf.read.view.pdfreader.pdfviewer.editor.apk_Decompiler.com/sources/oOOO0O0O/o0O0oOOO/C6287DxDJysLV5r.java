package oOOO0O0O.o0o0OOOO;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OOOO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C6287DxDJysLV5r {
    private static long appOpenAdExpireTime = 4;
    private static long bannerAdExpireTime = 1;
    @NotNull
    private static Function6<? super String, ? super String, ? super Long, ? super String, ? super Integer, ? super String, Unit> eventBundleCallback = new C6289Wja3o2vx62(0);
    @NotNull
    private static Function7<? super String, ? super String, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> eventCallback = new Object();
    @NotNull
    private static Function2<? super String, ? super Long, Unit> facebookEventCallback = new C6290eyd3OXAZgV(0);
    @NotNull
    private static Function1<? super Long, Unit> hltvEventCallback = new HISPj7KHQ7(9);
    private static long intAdExpireTime = 1;
    private static boolean isProductionMode = true;
    private static long nativeAdExpireTime = 1;
    private static long rewardAdExpireTime = 1;

    public static Function2 BsUTWEAMAI() {
        return facebookEventCallback;
    }

    public static Function7 DxDJysLV5r() {
        return eventCallback;
    }

    public static long HISPj7KHQ7() {
        return appOpenAdExpireTime;
    }

    public static boolean OooO00o() {
        return isProductionMode;
    }

    public static void OooO0O0(long j, long j2, long j3, long j4, long j5) {
        nativeAdExpireTime = j;
        rewardAdExpireTime = j2;
        bannerAdExpireTime = j3;
        intAdExpireTime = j4;
        appOpenAdExpireTime = j5;
    }

    public static void OooO0OO(Function6 function6) {
        C8255OooO0o0.OooOOO0(function6, "<set-?>");
        eventBundleCallback = function6;
    }

    public static void OooO0Oo(Function7 function7) {
        C8255OooO0o0.OooOOO0(function7, "<set-?>");
        eventCallback = function7;
    }

    public static void OooO0o(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "<set-?>");
        hltvEventCallback = function1;
    }

    public static void OooO0o0(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "<set-?>");
        facebookEventCallback = function2;
    }

    public static void OooO0oO(boolean z) {
        isProductionMode = z;
    }

    public static long OyIbF7L6XB() {
        return rewardAdExpireTime;
    }

    public static Function1 R7N8DF4OVS() {
        return hltvEventCallback;
    }

    public static long SJowARcXwM() {
        return nativeAdExpireTime;
    }

    public static long Wja3o2vx62() {
        return bannerAdExpireTime;
    }

    public static long cWbN6pumKk() {
        return intAdExpireTime;
    }

    public static Function6 eyd3OXAZgV() {
        return eventBundleCallback;
    }
}
