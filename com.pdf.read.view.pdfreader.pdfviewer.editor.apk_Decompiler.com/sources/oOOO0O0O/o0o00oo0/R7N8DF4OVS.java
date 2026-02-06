package oOOO0O0O.o0O00oO0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import oOOO0O0O.o0O00OO.C3625OooOoO0;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0oO0O0o.C4809R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class R7N8DF4OVS implements C3627OooOoo, C3625OooOoO0 {
    public final /* synthetic */ int o0000OO;
    public final Drawable o0000OO0;

    public R7N8DF4OVS(Drawable drawable, int i) {
        this.o0000OO = i;
        C8368OooOo0o.OooOOo0(drawable, "Argument must not be null");
        this.o0000OO0 = drawable;
    }

    private final void DxDJysLV5r() {
    }

    public final void HISPj7KHQ7() {
        switch (this.o0000OO) {
            case 0:
                return;
            default:
                Drawable drawable = this.o0000OO0;
                ((C4809R7N8DF4OVS) drawable).stop();
                ((C4809R7N8DF4OVS) drawable).BsUTWEAMAI();
                return;
        }
    }

    public final void Wja3o2vx62() {
        Drawable drawable = this.o0000OO0;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof C4809R7N8DF4OVS) {
            ((C4809R7N8DF4OVS) drawable).Wja3o2vx62().prepareToDraw();
        }
    }

    public final Class eyd3OXAZgV() {
        switch (this.o0000OO) {
            case 0:
                return this.o0000OO0.getClass();
            default:
                return C4809R7N8DF4OVS.class;
        }
    }

    public final Object get() {
        Drawable drawable = this.o0000OO0;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    public final int getSize() {
        switch (this.o0000OO) {
            case 0:
                Drawable drawable = this.o0000OO0;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                return ((C4809R7N8DF4OVS) this.o0000OO0).eyd3OXAZgV();
        }
    }

    public void initialize() {
        switch (this.o0000OO) {
            case 1:
                ((C4809R7N8DF4OVS) this.o0000OO0).Wja3o2vx62().prepareToDraw();
                return;
            default:
                Wja3o2vx62();
                return;
        }
    }
}
