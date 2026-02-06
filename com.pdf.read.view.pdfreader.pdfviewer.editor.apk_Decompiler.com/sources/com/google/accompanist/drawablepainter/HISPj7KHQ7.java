package com.google.accompanist.drawablepainter;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o0OOOo0.C4050HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 extends androidx.compose.ui.graphics.painter.HISPj7KHQ7 implements C3055OoooooO {
    @NotNull
    private final C8218SJowARcXwM callback$delegate;
    @NotNull
    private final C3036Oooo0oO drawInvalidateTick$delegate;
    @NotNull
    private final Drawable drawable;
    @NotNull
    private final C3036Oooo0oO drawableIntrinsicSize$delegate;

    public HISPj7KHQ7(Drawable drawable2) {
        C8255OooO0o0.OooOOO0(drawable2, "drawable");
        this.drawable = drawable2;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.drawInvalidateTick$delegate = BsUTWEAMAI.cWbN6pumKk(0, oooo00o);
        int i = Wja3o2vx62.HISPj7KHQ7;
        this.drawableIntrinsicSize$delegate = BsUTWEAMAI.cWbN6pumKk(new R7N8DF4OVS((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? R7N8DF4OVS.Unspecified : oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM((float) drawable2.getIntrinsicWidth(), (float) drawable2.getIntrinsicHeight())), oooo00o);
        this.callback$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new DrawablePainter$callback$2(this));
        if (drawable2.getIntrinsicWidth() >= 0 && drawable2.getIntrinsicHeight() >= 0) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        }
    }

    public static final void OooO00o(HISPj7KHQ7 hISPj7KHQ7, int i) {
        hISPj7KHQ7.drawInvalidateTick$delegate.setValue(Integer.valueOf(i));
    }

    public static final void OooO0O0(HISPj7KHQ7 hISPj7KHQ7, long j) {
        hISPj7KHQ7.drawableIntrinsicSize$delegate.setValue(new R7N8DF4OVS(j));
    }

    public final void BsUTWEAMAI(C1093OooOO0o oooOO0o) {
        this.drawable.setColorFilter(oooOO0o != null ? oooOO0o.HISPj7KHQ7() : null);
    }

    public final void DxDJysLV5r() {
        Drawable drawable2 = this.drawable;
        if (drawable2 instanceof Animatable) {
            ((Animatable) drawable2).stop();
        }
        this.drawable.setVisible(false, false);
        this.drawable.setCallback((Drawable.Callback) null);
    }

    public final void HISPj7KHQ7() {
        this.drawable.setCallback((Drawable.Callback) this.callback$delegate.getValue());
        this.drawable.setVisible(true, true);
        Drawable drawable2 = this.drawable;
        if (drawable2 instanceof Animatable) {
            ((Animatable) drawable2).start();
        }
    }

    public final int OooO0OO() {
        return ((Number) this.drawInvalidateTick$delegate.getValue()).intValue();
    }

    public final Drawable OooO0Oo() {
        return this.drawable;
    }

    public final void OyIbF7L6XB(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        OooO0o HISPj7KHQ7 = ((C1287Wja3o2vx62) sJowARcXwM.OoooO0()).HISPj7KHQ7();
        OooO0OO();
        this.drawable.setBounds(0, 0, C8275HISPj7KHQ7.OoooOO0(R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM())), C8275HISPj7KHQ7.OoooOO0(R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM())));
        try {
            HISPj7KHQ7.OooO0OO();
            this.drawable.draw(C1123eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7));
        } finally {
            HISPj7KHQ7.OyIbF7L6XB();
        }
    }

    public final void R7N8DF4OVS(LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        Drawable drawable2 = this.drawable;
        int i = C4050HISPj7KHQ7.HISPj7KHQ7[layoutDirection.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        drawable2.setLayoutDirection(i2);
    }

    public final long SJowARcXwM() {
        return ((R7N8DF4OVS) this.drawableIntrinsicSize$delegate.getValue()).OooO00o();
    }

    public final void Wja3o2vx62() {
        DxDJysLV5r();
    }

    public final void eyd3OXAZgV(float f) {
        this.drawable.setAlpha(C6676OooO0o.OoooO00(C8275HISPj7KHQ7.OoooOO0(f * ((float) 255)), 0, 255));
    }
}
