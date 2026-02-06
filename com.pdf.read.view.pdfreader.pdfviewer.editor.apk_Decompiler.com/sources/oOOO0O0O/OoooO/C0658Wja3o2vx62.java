package oOOO0O0O.OoooO;

import java.util.Iterator;

/* renamed from: oOOO0O0O.OoooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0658Wja3o2vx62 extends C0654BsUTWEAMAI implements Iterator {
    public C0659eyd3OXAZgV o0000OO;
    public C0659eyd3OXAZgV o0000OO0;
    public final /* synthetic */ int o0000OOO;

    public C0658Wja3o2vx62(C0659eyd3OXAZgV eyd3oxazgv, C0659eyd3OXAZgV eyd3oxazgv2, int i) {
        this.o0000OOO = i;
        this.o0000OO0 = eyd3oxazgv2;
        this.o0000OO = eyd3oxazgv;
    }

    public final void HISPj7KHQ7(C0659eyd3OXAZgV eyd3oxazgv) {
        C0659eyd3OXAZgV eyd3oxazgv2 = null;
        if (this.o0000OO0 == eyd3oxazgv && eyd3oxazgv == this.o0000OO) {
            this.o0000OO = null;
            this.o0000OO0 = null;
        }
        C0659eyd3OXAZgV eyd3oxazgv3 = this.o0000OO0;
        if (eyd3oxazgv3 == eyd3oxazgv) {
            this.o0000OO0 = Wja3o2vx62(eyd3oxazgv3);
        }
        C0659eyd3OXAZgV eyd3oxazgv4 = this.o0000OO;
        if (eyd3oxazgv4 == eyd3oxazgv) {
            C0659eyd3OXAZgV eyd3oxazgv5 = this.o0000OO0;
            if (!(eyd3oxazgv4 == eyd3oxazgv5 || eyd3oxazgv5 == null)) {
                eyd3oxazgv2 = eyd3OXAZgV(eyd3oxazgv4);
            }
            this.o0000OO = eyd3oxazgv2;
        }
    }

    public final C0659eyd3OXAZgV Wja3o2vx62(C0659eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OOO) {
            case 0:
                return eyd3oxazgv.o0000OOo;
            default:
                return eyd3oxazgv.o0000OOO;
        }
    }

    public final C0659eyd3OXAZgV eyd3OXAZgV(C0659eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OOO) {
            case 0:
                return eyd3oxazgv.o0000OOO;
            default:
                return eyd3oxazgv.o0000OOo;
        }
    }

    public final boolean hasNext() {
        return this.o0000OO != null;
    }

    public final Object next() {
        C0659eyd3OXAZgV eyd3oxazgv = this.o0000OO;
        C0659eyd3OXAZgV eyd3oxazgv2 = this.o0000OO0;
        this.o0000OO = (eyd3oxazgv == eyd3oxazgv2 || eyd3oxazgv2 == null) ? null : eyd3OXAZgV(eyd3oxazgv);
        return eyd3oxazgv;
    }
}
