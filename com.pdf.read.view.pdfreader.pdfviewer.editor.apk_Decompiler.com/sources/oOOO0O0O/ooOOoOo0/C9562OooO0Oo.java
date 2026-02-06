package oOOO0O0O.oOOoOOO0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOoOOO0.OooO0Oo  reason: case insensitive filesystem */
public final class C9562OooO0Oo extends C9574Wja3o2vx62 implements C9567OooOO0 {
    private C9574Wja3o2vx62 baseObject;
    private boolean dereferencingInProgress = false;
    private int generationNumber;
    private boolean needToBeUpdated;
    private long objectNumber;

    public C9562OooO0Oo(C9574Wja3o2vx62 wja3o2vx62) {
        this.baseObject = wja3o2vx62;
    }

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        C9574Wja3o2vx62 wja3o2vx62 = this.baseObject;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.OooO0O0(oooOO0O);
        }
        C9560OooO0O0.o0000OO.OooO0O0(oooOO0O);
        return null;
    }

    public final boolean OooOOOo() {
        return this.dereferencingInProgress;
    }

    public final void OooOo0o() {
        this.dereferencingInProgress = false;
    }

    public final void OooOoOO() {
        this.dereferencingInProgress = true;
    }

    public final int Oooo000() {
        return this.generationNumber;
    }

    public final C9574Wja3o2vx62 Oooo00O() {
        return this.baseObject;
    }

    public final long Oooo0o0() {
        return this.objectNumber;
    }

    public final void OoooO00(int i) {
        this.generationNumber = i;
    }

    public final void OoooOoO(long j) {
        this.objectNumber = j;
    }

    public final boolean Wja3o2vx62() {
        return this.needToBeUpdated;
    }

    public final void o000oOoO(C9574Wja3o2vx62 wja3o2vx62) {
        this.baseObject = wja3o2vx62;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("COSObject{");
        sb.append(this.objectNumber);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.generationNumber, "}");
    }
}
