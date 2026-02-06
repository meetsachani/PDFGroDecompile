package oOOO0O0O.o0OoOo;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import oOOO0O0O.o000oo0O.OooO00o;
import oOOO0O0O.o000oo0O.OooO0O0;
import oOOO0O0O.o000oo0O.OyIbF7L6XB;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0OoOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5097cWbN6pumKk extends C5093OyIbF7L6XB {
    private static final OyIbF7L6XB INDICATOR_LENGTH_IN_LEVEL = new Object();
    private static final int MAX_DRAWABLE_LEVEL = 10000;
    private static final float SPRING_FORCE_STIFFNESS = 50.0f;
    private final C5086OooO00o activeIndicator;
    private C5087OooO0O0 drawingDelegate;
    private boolean skipAnimationOnLevelChange = false;
    private final OooO00o springAnimation;
    private final OooO0O0 springForce;

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0OoOo.OooO00o, java.lang.Object] */
    public C5097cWbN6pumKk(Context context, OooO oooO, C5090OooO0o0 oooO0o0) {
        super(context, oooO);
        this.drawingDelegate = oooO0o0;
        this.activeIndicator = new Object();
        OooO0O0 oooO0O0 = new OooO0O0();
        this.springForce = oooO0O0;
        oooO0O0.eyd3OXAZgV();
        oooO0O0.BsUTWEAMAI(SPRING_FORCE_STIFFNESS);
        OooO00o oooO00o = new OooO00o(this, INDICATOR_LENGTH_IN_LEVEL);
        this.springAnimation = oooO00o;
        oooO00o.R7N8DF4OVS(oooO0O0);
        SJowARcXwM(1.0f);
    }

    public static float OooO0OO(C5097cWbN6pumKk cwbn6pumkk) {
        return cwbn6pumkk.activeIndicator.Wja3o2vx62;
    }

    public final boolean OooO00o(boolean z, boolean z2, boolean z3) {
        boolean OooO00o = super.OooO00o(z, z2, z3);
        C5085HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOO;
        ContentResolver contentResolver = this.o0000OO0.getContentResolver();
        hISPj7KHQ7.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            this.skipAnimationOnLevelChange = true;
        } else {
            this.skipAnimationOnLevelChange = false;
            this.springForce.BsUTWEAMAI(SPRING_FORCE_STIFFNESS / f);
        }
        return OooO00o;
    }

    public final C5087OooO0O0 OooO0Oo() {
        return this.drawingDelegate;
    }

    public final void OooO0o0(float f) {
        this.activeIndicator.Wja3o2vx62 = f;
        invalidateSelf();
    }

    public final void draw(Canvas canvas) {
        int i;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            C5087OooO0O0 oooO0O0 = this.drawingDelegate;
            Rect bounds = getBounds();
            float DxDJysLV5r = DxDJysLV5r();
            boolean R7N8DF4OVS = R7N8DF4OVS();
            boolean BsUTWEAMAI = BsUTWEAMAI();
            oooO0O0.HISPj7KHQ7.HISPj7KHQ7();
            oooO0O0.HISPj7KHQ7(canvas, bounds, DxDJysLV5r, R7N8DF4OVS, BsUTWEAMAI);
            Paint paint = this.o0000OOo;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            C5086OooO00o oooO00o = this.activeIndicator;
            C5083BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
            oooO00o.eyd3OXAZgV = bsUTWEAMAI.eyd3OXAZgV[0];
            int i2 = bsUTWEAMAI.cWbN6pumKk;
            if (i2 > 0) {
                if (this.drawingDelegate instanceof C5090OooO0o0) {
                    i = i2;
                } else {
                    i = (int) ((C8252OooO0OO.OooO00o(oooO00o.Wja3o2vx62, 0.0f, 0.01f) * ((float) i2)) / 0.01f);
                }
                this.drawingDelegate.eyd3OXAZgV(canvas, paint, this.activeIndicator.Wja3o2vx62, 1.0f, bsUTWEAMAI.DxDJysLV5r, getAlpha(), i);
            } else {
                this.drawingDelegate.eyd3OXAZgV(canvas, paint, 0.0f, 1.0f, bsUTWEAMAI.DxDJysLV5r, getAlpha(), 0);
            }
            C5087OooO0O0 oooO0O02 = this.drawingDelegate;
            C5086OooO00o oooO00o2 = this.activeIndicator;
            int alpha = getAlpha();
            C5090OooO0o0 oooO0o0 = (C5090OooO0o0) oooO0O02;
            oooO0o0.getClass();
            int HISPj7KHQ7 = C5032HISPj7KHQ7.HISPj7KHQ7(oooO00o2.eyd3OXAZgV, alpha);
            float f = oooO00o2.HISPj7KHQ7;
            float f2 = oooO00o2.Wja3o2vx62;
            int i3 = oooO00o2.DxDJysLV5r;
            oooO0o0.DxDJysLV5r(canvas, paint, f, f2, HISPj7KHQ7, i3, i3);
            this.drawingDelegate.Wja3o2vx62(canvas, paint, bsUTWEAMAI.eyd3OXAZgV[0], getAlpha());
            canvas.restore();
        }
    }

    public final int getIntrinsicHeight() {
        return ((OooO) ((C5090OooO0o0) this.drawingDelegate).HISPj7KHQ7).HISPj7KHQ7;
    }

    public final int getIntrinsicWidth() {
        this.drawingDelegate.getClass();
        return -1;
    }

    public final void jumpToCurrentState() {
        this.springAnimation.cWbN6pumKk();
        OooO0o0(((float) getLevel()) / 10000.0f);
    }

    public final boolean onLevelChange(int i) {
        if (this.skipAnimationOnLevelChange) {
            this.springAnimation.cWbN6pumKk();
            OooO0o0(((float) i) / 10000.0f);
        } else {
            OooO00o oooO00o = this.springAnimation;
            oooO00o.Wja3o2vx62 = this.activeIndicator.Wja3o2vx62 * 10000.0f;
            oooO00o.eyd3OXAZgV = true;
            oooO00o.BsUTWEAMAI((float) i);
        }
        return true;
    }
}
