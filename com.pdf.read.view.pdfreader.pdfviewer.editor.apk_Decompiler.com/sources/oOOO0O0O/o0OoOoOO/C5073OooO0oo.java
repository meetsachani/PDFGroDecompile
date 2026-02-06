package oOOO0O0O.o0OoOOoO;

import android.content.Context;
import android.util.DisplayMetrics;
import oOOO0O0O.o00OoO.C2418Oooo0oO;

/* renamed from: oOOO0O0O.o0OoOOoO.OooO0oo  reason: case insensitive filesystem */
public final class C5073OooO0oo extends C2418Oooo0oO {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5073OooO0oo(Context context, int i) {
        super(context);
        this.HISPj7KHQ7 = i;
    }

    public int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        switch (this.HISPj7KHQ7) {
            case 1:
                return (((i4 - i3) / 2) + i3) - (((i2 - i) / 2) + i);
            default:
                return super.calculateDtToFit(i, i2, i3, i4, i5);
        }
    }

    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return 100.0f / ((float) displayMetrics.densityDpi);
            default:
                return super.calculateSpeedPerPixel(displayMetrics);
        }
    }
}
