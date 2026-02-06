package oOOO0O0O.o00oO0o;

/* renamed from: oOOO0O0O.o00oO0o.Oooo0oo  reason: case insensitive filesystem */
public final class C3037Oooo0oo implements C2996DxDJysLV5r {
    private final C2996DxDJysLV5r applier;
    private int nesting;
    private final int offset;

    public C3037Oooo0oo(C2996DxDJysLV5r dxDJysLV5r, int i) {
        this.applier = dxDJysLV5r;
        this.offset = i;
    }

    public final void DxDJysLV5r(int i, Object obj) {
        this.applier.DxDJysLV5r(i + (this.nesting == 0 ? this.offset : 0), obj);
    }

    public final void HISPj7KHQ7(int i, int i2, int i3) {
        int i4 = this.nesting == 0 ? this.offset : 0;
        this.applier.HISPj7KHQ7(i + i4, i2 + i4, i3);
    }

    public final void R7N8DF4OVS(int i, Object obj) {
        this.applier.R7N8DF4OVS(i + (this.nesting == 0 ? this.offset : 0), obj);
    }

    public final void SJowARcXwM() {
        int i = this.nesting;
        if (i > 0) {
            this.nesting = i - 1;
            this.applier.SJowARcXwM();
            return;
        }
        C3000OooO0O0.DxDJysLV5r("OffsetApplier up called with no corresponding down");
        throw null;
    }

    public final Object Wja3o2vx62() {
        return this.applier.Wja3o2vx62();
    }

    public final void cWbN6pumKk(Object obj) {
        this.nesting++;
        this.applier.cWbN6pumKk(obj);
    }

    public final void clear() {
        C3000OooO0O0.DxDJysLV5r("Clear is not valid on OffsetApplier");
        throw null;
    }

    public final void eyd3OXAZgV(int i, int i2) {
        this.applier.eyd3OXAZgV(i + (this.nesting == 0 ? this.offset : 0), i2);
    }
}
