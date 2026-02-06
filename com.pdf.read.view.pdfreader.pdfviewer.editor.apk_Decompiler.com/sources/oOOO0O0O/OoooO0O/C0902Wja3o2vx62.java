package oOOO0O0O.Ooooo0o;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0902Wja3o2vx62 {
    public static final C0902Wja3o2vx62 HISPj7KHQ7 = new Object();

    public final EdgeEffect HISPj7KHQ7(Context context, AttributeSet attributeSet) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            return new EdgeEffect(context, attributeSet);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public final float Wja3o2vx62(EdgeEffect edgeEffect) {
        C8255OooO0o0.OooOOO0(edgeEffect, "edgeEffect");
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public final float eyd3OXAZgV(EdgeEffect edgeEffect, float f, float f2) {
        C8255OooO0o0.OooOOO0(edgeEffect, "edgeEffect");
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }
}
