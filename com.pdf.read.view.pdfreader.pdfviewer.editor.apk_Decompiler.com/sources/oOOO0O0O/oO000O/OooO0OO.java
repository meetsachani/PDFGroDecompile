package oOOO0O0O.oo000o;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import java.lang.reflect.Method;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0OO extends RippleDrawable {
    private static boolean setMaxRadiusFetched;
    private static Method setMaxRadiusMethod;
    private final boolean bounded;
    private boolean projected;
    private OooOO0O rippleColor;
    private Integer rippleRadius;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0OO(boolean z) {
        super(ColorStateList.valueOf(-16777216), (Drawable) null, z ? new ColorDrawable(-1) : null);
        this.bounded = z;
    }

    public final void HISPj7KHQ7(long j, float f) {
        long OyIbF7L6XB = OooOO0O.OyIbF7L6XB(j, C6676OooO0o.Oooo0o(f, 1.0f));
        OooOO0O oooOO0O = this.rippleColor;
        if (!(oooOO0O == null ? false : OooOO0O.OooO00o(oooOO0O.OooO0oo(), OyIbF7L6XB))) {
            this.rippleColor = new OooOO0O(OyIbF7L6XB);
            setColor(ColorStateList.valueOf(C6676OooO0o.o0000O00(OyIbF7L6XB)));
        }
    }

    public final void Wja3o2vx62(int i) {
        Integer num = this.rippleRadius;
        if (num == null || num.intValue() != i) {
            this.rippleRadius = Integer.valueOf(i);
            OooO0O0.HISPj7KHQ7.HISPj7KHQ7(this, i);
        }
    }

    public final Rect getDirtyBounds() {
        if (!this.bounded) {
            this.projected = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        C8255OooO0o0.OooOO0o(dirtyBounds, "super.getDirtyBounds()");
        this.projected = false;
        return dirtyBounds;
    }

    public final boolean isProjected() {
        return this.projected;
    }
}
