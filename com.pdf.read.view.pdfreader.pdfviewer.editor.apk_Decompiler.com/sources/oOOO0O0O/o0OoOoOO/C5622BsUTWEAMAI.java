package oOOO0O0O.o0oOoOoo;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5167cWbN6pumKk;

/* renamed from: oOOO0O0O.o0oOoOoo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5622BsUTWEAMAI extends C5167cWbN6pumKk {
    /* access modifiers changed from: private */
    @NonNull
    public final RectF cutoutBounds;

    public C5622BsUTWEAMAI(C5148OooO0OO oooO0OO, RectF rectF) {
        super(oooO0OO);
        this.cutoutBounds = rectF;
    }

    public final Drawable newDrawable() {
        C5643R7N8DF4OVS r7n8df4ovs = new C5643R7N8DF4OVS(this);
        r7n8df4ovs.invalidateSelf();
        return r7n8df4ovs;
    }

    public C5622BsUTWEAMAI(C5622BsUTWEAMAI bsUTWEAMAI) {
        super((C5167cWbN6pumKk) bsUTWEAMAI);
        this.cutoutBounds = bsUTWEAMAI.cutoutBounds;
    }
}
