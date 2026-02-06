package oOOO0O0O.Ooooo0o;

import android.widget.Magnifier;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.Ooooo0o.OooOOo  reason: case insensitive filesystem */
public class C0895OooOOo implements C0894OooOOOo {
    private final Magnifier magnifier;

    public C0895OooOOo(Magnifier magnifier2) {
        this.magnifier = magnifier2;
    }

    public final void BsUTWEAMAI() {
        this.magnifier.update();
    }

    public final long DxDJysLV5r() {
        return C9591OooOO0o.eyd3OXAZgV(this.magnifier.getWidth(), this.magnifier.getHeight());
    }

    public void HISPj7KHQ7(long j, float f, long j2) {
        this.magnifier.show(eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j));
    }

    public final void Wja3o2vx62() {
        this.magnifier.dismiss();
    }

    public final Magnifier eyd3OXAZgV() {
        return this.magnifier;
    }
}
