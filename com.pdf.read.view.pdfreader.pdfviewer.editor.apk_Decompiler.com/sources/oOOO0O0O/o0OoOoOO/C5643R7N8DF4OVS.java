package oOOO0O0O.o0oOoOoo;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0OoOooO.C5167cWbN6pumKk;

/* renamed from: oOOO0O0O.o0oOoOoo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5643R7N8DF4OVS extends C5165SJowARcXwM {
    public static final /* synthetic */ int o0000OOO = 0;
    public C5622BsUTWEAMAI o0000OO;

    public C5643R7N8DF4OVS(C5622BsUTWEAMAI bsUTWEAMAI) {
        super((C5167cWbN6pumKk) bsUTWEAMAI);
        this.o0000OO = bsUTWEAMAI;
    }

    public final void OooO0Oo(Canvas canvas) {
        if (this.o0000OO.cutoutBounds.isEmpty()) {
            super.OooO0Oo(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.o0000OO.cutoutBounds);
        super.OooO0Oo(canvas);
        canvas.restore();
    }

    public final void Oooo000(float f, float f2, float f3, float f4) {
        if (f != this.o0000OO.cutoutBounds.left || f2 != this.o0000OO.cutoutBounds.top || f3 != this.o0000OO.cutoutBounds.right || f4 != this.o0000OO.cutoutBounds.bottom) {
            this.o0000OO.cutoutBounds.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    public final Drawable mutate() {
        this.o0000OO = new C5622BsUTWEAMAI(this.o0000OO);
        return this;
    }
}
