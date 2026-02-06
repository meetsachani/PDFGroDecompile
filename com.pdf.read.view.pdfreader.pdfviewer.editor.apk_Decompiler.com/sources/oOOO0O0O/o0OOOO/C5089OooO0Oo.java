package oOOO0O0O.o0OoOo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOo.OooO0Oo  reason: case insensitive filesystem */
public final class C5089OooO0Oo extends C5093OyIbF7L6XB {
    private C5088OooO0OO animatorDelegate;
    private C5087OooO0O0 drawingDelegate;
    private Drawable staticDummyDrawable;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0OoOo.OooO0Oo, oOOO0O0O.o0OoOo.OyIbF7L6XB] */
    public static C5089OooO0Oo OooO0OO(Context context, OooO oooO, C5090OooO0o0 oooO0o0) {
        C5088OooO0OO oooO0o = oooO.SJowARcXwM == 0 ? new OooO0o(oooO) : new C5092OooO0oo(context, oooO);
        ? oyIbF7L6XB = new C5093OyIbF7L6XB(context, oooO);
        oyIbF7L6XB.drawingDelegate = oooO0o0;
        oyIbF7L6XB.animatorDelegate = oooO0o;
        oooO0o.HISPj7KHQ7 = oyIbF7L6XB;
        return oyIbF7L6XB;
    }

    public final boolean OooO00o(boolean z, boolean z2, boolean z3) {
        Drawable drawable;
        boolean OooO00o = super.OooO00o(z, z2, z3);
        if (this.o0000OOO != null && Settings.Global.getFloat(this.o0000OO0.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (drawable = this.staticDummyDrawable) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.animatorDelegate.HISPj7KHQ7();
        }
        if (z && z3) {
            this.animatorDelegate.BsUTWEAMAI();
        }
        return OooO00o;
    }

    public final C5088OooO0OO OooO0Oo() {
        return this.animatorDelegate;
    }

    public final void OooO0o(C5088OooO0OO oooO0OO) {
        this.animatorDelegate = oooO0OO;
        oooO0OO.HISPj7KHQ7 = this;
    }

    public final C5087OooO0O0 OooO0o0() {
        return this.drawingDelegate;
    }

    public final void draw(Canvas canvas) {
        Drawable drawable;
        Canvas canvas2 = canvas;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas2.getClipBounds(rect)) {
            boolean z = this.o0000OOO != null && Settings.Global.getFloat(this.o0000OO0.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
            C5083BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
            if (!z || (drawable = this.staticDummyDrawable) == null) {
                canvas.save();
                C5087OooO0O0 oooO0O0 = this.drawingDelegate;
                Rect bounds = getBounds();
                float DxDJysLV5r = DxDJysLV5r();
                boolean R7N8DF4OVS = R7N8DF4OVS();
                boolean BsUTWEAMAI = BsUTWEAMAI();
                oooO0O0.HISPj7KHQ7.HISPj7KHQ7();
                oooO0O0.HISPj7KHQ7(canvas, bounds, DxDJysLV5r, R7N8DF4OVS, BsUTWEAMAI);
                int i = bsUTWEAMAI.cWbN6pumKk;
                int alpha = getAlpha();
                Paint paint = this.o0000OOo;
                if (i == 0) {
                    this.drawingDelegate.eyd3OXAZgV(canvas, paint, 0.0f, 1.0f, bsUTWEAMAI.DxDJysLV5r, alpha, 0);
                } else {
                    C5086OooO00o oooO00o = (C5086OooO00o) this.animatorDelegate.Wja3o2vx62.get(0);
                    C5086OooO00o oooO00o2 = (C5086OooO00o) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.animatorDelegate.Wja3o2vx62);
                    C5087OooO0O0 oooO0O02 = this.drawingDelegate;
                    if (oooO0O02 instanceof C5090OooO0o0) {
                        C5087OooO0O0 oooO0O03 = oooO0O02;
                        Canvas canvas3 = canvas;
                        Paint paint2 = paint;
                        int i2 = alpha;
                        int i3 = i;
                        oooO0O03.eyd3OXAZgV(canvas3, paint2, 0.0f, oooO00o.HISPj7KHQ7, bsUTWEAMAI.DxDJysLV5r, i2, i3);
                        this.drawingDelegate.eyd3OXAZgV(canvas3, paint2, oooO00o2.Wja3o2vx62, 1.0f, bsUTWEAMAI.DxDJysLV5r, i2, i3);
                    } else {
                        alpha = 0;
                        oooO0O02.eyd3OXAZgV(canvas, paint, oooO00o2.Wja3o2vx62, oooO00o.HISPj7KHQ7 + 1.0f, bsUTWEAMAI.DxDJysLV5r, 0, i);
                    }
                }
                for (int i4 = 0; i4 < this.animatorDelegate.Wja3o2vx62.size(); i4++) {
                    C5086OooO00o oooO00o3 = (C5086OooO00o) this.animatorDelegate.Wja3o2vx62.get(i4);
                    C5087OooO0O0 oooO0O04 = this.drawingDelegate;
                    int alpha2 = getAlpha();
                    C5090OooO0o0 oooO0o0 = (C5090OooO0o0) oooO0O04;
                    oooO0o0.getClass();
                    int HISPj7KHQ7 = C5032HISPj7KHQ7.HISPj7KHQ7(oooO00o3.eyd3OXAZgV, alpha2);
                    float f = oooO00o3.HISPj7KHQ7;
                    float f2 = oooO00o3.Wja3o2vx62;
                    int i5 = oooO00o3.DxDJysLV5r;
                    oooO0o0.DxDJysLV5r(canvas, paint, f, f2, HISPj7KHQ7, i5, i5);
                    if (i4 > 0 && i > 0) {
                        this.drawingDelegate.eyd3OXAZgV(canvas, paint, ((C5086OooO00o) this.animatorDelegate.Wja3o2vx62.get(i4 - 1)).Wja3o2vx62, oooO00o3.HISPj7KHQ7, bsUTWEAMAI.DxDJysLV5r, alpha, i);
                    }
                }
                canvas.restore();
                return;
            }
            drawable.setBounds(getBounds());
            this.staticDummyDrawable.setTint(bsUTWEAMAI.eyd3OXAZgV[0]);
            this.staticDummyDrawable.draw(canvas2);
        }
    }

    public final int getIntrinsicHeight() {
        return ((OooO) ((C5090OooO0o0) this.drawingDelegate).HISPj7KHQ7).HISPj7KHQ7;
    }

    public final int getIntrinsicWidth() {
        this.drawingDelegate.getClass();
        return -1;
    }
}
