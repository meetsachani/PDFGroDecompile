package oOOO0O0O.OoooOOo;

import android.graphics.drawable.Drawable;

/* renamed from: oOOO0O0O.OoooOOo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C0763BsUTWEAMAI extends Drawable {
    private static final double COS_45 = Math.cos(Math.toRadians(45.0d));
    private static final float SHADOW_MULTIPLIER = 1.5f;

    public static float HISPj7KHQ7(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        return (float) (((1.0d - COS_45) * ((double) f2)) + ((double) f));
    }

    public static float Wja3o2vx62(float f, float f2, boolean z) {
        if (!z) {
            return f * SHADOW_MULTIPLIER;
        }
        return (float) (((1.0d - COS_45) * ((double) f2)) + ((double) (f * SHADOW_MULTIPLIER)));
    }
}
