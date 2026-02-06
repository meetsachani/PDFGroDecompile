package oOOO0O0O.o000o00O;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;

/* renamed from: oOOO0O0O.o000o00O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1583BsUTWEAMAI {
    private final EdgeEffect mEdgeEffect;

    public C1583BsUTWEAMAI(Context context) {
        this.mEdgeEffect = new EdgeEffect(context);
    }

    public static float cWbN6pumKk(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C1584DxDJysLV5r.eyd3OXAZgV(edgeEffect, f, f2);
        }
        C1593eyd3OXAZgV.HISPj7KHQ7(edgeEffect, f, f2);
        return f;
    }

    public static float eyd3OXAZgV(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C1584DxDJysLV5r.Wja3o2vx62(edgeEffect);
        }
        return 0.0f;
    }

    public final void BsUTWEAMAI(int i) {
        this.mEdgeEffect.onAbsorb(i);
    }

    public final boolean DxDJysLV5r() {
        return this.mEdgeEffect.isFinished();
    }

    public final boolean HISPj7KHQ7(Canvas canvas) {
        return this.mEdgeEffect.draw(canvas);
    }

    public final void OyIbF7L6XB(int i, int i2) {
        this.mEdgeEffect.setSize(i, i2);
    }

    public final void R7N8DF4OVS(float f) {
        this.mEdgeEffect.onPull(f);
    }

    public final boolean SJowARcXwM() {
        this.mEdgeEffect.onRelease();
        return this.mEdgeEffect.isFinished();
    }

    public final void Wja3o2vx62() {
        this.mEdgeEffect.finish();
    }
}
