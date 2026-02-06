package oOOO0O0O.o0OoOO;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import oOOO0O0O.o000Oo00.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0OoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5032HISPj7KHQ7 {
    private static final int CHROMA_NEUTRAL = 6;
    private static final int TONE_ACCENT_CONTAINER_DARK = 30;
    private static final int TONE_ACCENT_CONTAINER_LIGHT = 90;
    private static final int TONE_ACCENT_DARK = 80;
    private static final int TONE_ACCENT_LIGHT = 40;
    private static final int TONE_ON_ACCENT_CONTAINER_DARK = 90;
    private static final int TONE_ON_ACCENT_CONTAINER_LIGHT = 10;
    private static final int TONE_ON_ACCENT_DARK = 20;
    private static final int TONE_ON_ACCENT_LIGHT = 100;
    private static final int TONE_SURFACE_CONTAINER_DARK = 12;
    private static final int TONE_SURFACE_CONTAINER_HIGH_DARK = 17;
    private static final int TONE_SURFACE_CONTAINER_HIGH_LIGHT = 92;
    private static final int TONE_SURFACE_CONTAINER_LIGHT = 94;

    public static int BsUTWEAMAI(float f, int i, int i2) {
        return Wja3o2vx62.eyd3OXAZgV(Wja3o2vx62.BsUTWEAMAI(i2, Math.round(((float) Color.alpha(i2)) * f)), i);
    }

    public static boolean DxDJysLV5r(int i) {
        return i != 0 && Wja3o2vx62.Wja3o2vx62(i) > 0.5d;
    }

    public static int HISPj7KHQ7(int i, int i2) {
        return Wja3o2vx62.BsUTWEAMAI(i, (Color.alpha(i) * i2) / 255);
    }

    public static int Wja3o2vx62(int i, View view) {
        Context context = view.getContext();
        TypedValue OoooOO0 = C8255OooO0o0.OoooOO0(view.getContext(), i, view.getClass().getCanonicalName());
        int i2 = OoooOO0.resourceId;
        return i2 != 0 ? oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(context, i2) : OoooOO0.data;
    }

    public static int eyd3OXAZgV(Context context, int i, int i2) {
        Integer num;
        TypedValue OoooO0O = C8255OooO0o0.OoooO0O(i, context);
        if (OoooO0O != null) {
            int i3 = OoooO0O.resourceId;
            num = Integer.valueOf(i3 != 0 ? oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(context, i3) : OoooO0O.data);
        } else {
            num = null;
        }
        return num != null ? num.intValue() : i2;
    }
}
