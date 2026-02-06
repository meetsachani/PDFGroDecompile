package oOOO0O0O.OooO;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: oOOO0O0O.OooO.OooO0o0  reason: case insensitive filesystem */
public final class C0376OooO0o0 extends C0389OooOoOO {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0376OooO0o0() {
        this.o0000OO0 = 3;
    }

    public final void HISPj7KHQ7(C0387OooOoO oooOoO) {
        switch (this.o0000OO0) {
            case 0:
                C0396Oooo0O0.HISPj7KHQ7((ViewGroup) this.o0000OO, false);
                oooOoO.OooOOOo(this);
                return;
            case 1:
                View view = (View) this.o0000OO;
                eyd3OXAZgV.HISPj7KHQ7(view, 1.0f);
                eyd3OXAZgV.OyIbF7L6XB(view);
                oooOoO.OooOOOo(this);
                return;
            case 2:
                ((C0387OooOoO) this.o0000OO).OooOoO0();
                oooOoO.OooOOOo(this);
                return;
            default:
                C0393OooOooo oooOooo = (C0393OooOooo) this.o0000OO;
                int i = oooOooo.o0000OoO - 1;
                oooOooo.o0000OoO = i;
                if (i == 0) {
                    oooOooo.o0000o0 = false;
                    oooOooo.OooOooO();
                }
                oooOoO.OooOOOo(this);
                return;
        }
    }

    public void b() {
        switch (this.o0000OO0) {
            case 0:
                C0396Oooo0O0.HISPj7KHQ7((ViewGroup) this.o0000OO, false);
                return;
            default:
                return;
        }
    }

    public void c() {
        switch (this.o0000OO0) {
            case 0:
                C0396Oooo0O0.HISPj7KHQ7((ViewGroup) this.o0000OO, true);
                return;
            default:
                return;
        }
    }

    public void d() {
        switch (this.o0000OO0) {
            case 3:
                C0393OooOooo oooOooo = (C0393OooOooo) this.o0000OO;
                if (!oooOooo.o0000o0) {
                    oooOooo.OooOoo();
                    oooOooo.o0000o0 = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    public /* synthetic */ C0376OooO0o0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }
}
