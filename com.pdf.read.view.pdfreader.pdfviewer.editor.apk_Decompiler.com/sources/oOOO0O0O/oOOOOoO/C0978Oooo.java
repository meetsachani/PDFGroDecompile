package oOOO0O0O.OooooOo;

import android.view.ViewConfiguration;

/* renamed from: oOOO0O0O.OooooOo.Oooo  reason: case insensitive filesystem */
public abstract class C0978Oooo {
    /* access modifiers changed from: private */
    public static final double DecelMinusOne;
    /* access modifiers changed from: private */
    public static final double DecelerationRate;
    private static final float EndTension = 1.0f;
    private static final float GravityEarth = 9.80665f;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final float InchesPerMeter = 39.37f;
    private static final float Inflection = 0.35f;
    private static final float P1 = 0.175f;
    private static final float P2 = 0.35000002f;
    /* access modifiers changed from: private */
    public static final float PlatformFlingScrollFriction = ViewConfiguration.getScrollFriction();
    private static final float StartTension = 0.5f;

    static {
        double log = Math.log(0.78d) / Math.log(0.9d);
        DecelerationRate = log;
        DecelMinusOne = log - 1.0d;
    }
}
