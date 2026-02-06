package oOOO0O0O.oOO0oo00;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0oo00.SJowARcXwM  reason: case insensitive filesystem */
public final class C9180SJowARcXwM extends C9164OooO0oO {
    private static final int TYPE = 1;
    private final int lTreeAddress;
    private final int treeHeight;
    private final int treeIndex;

    public C9180SJowARcXwM(C9182cWbN6pumKk cwbn6pumkk) {
        super(cwbn6pumkk);
        this.lTreeAddress = cwbn6pumkk.lTreeAddress;
        this.treeHeight = cwbn6pumkk.treeHeight;
        this.treeIndex = cwbn6pumkk.treeIndex;
    }

    public final int BsUTWEAMAI() {
        return this.lTreeAddress;
    }

    public final byte[] DxDJysLV5r() {
        byte[] DxDJysLV5r = super.DxDJysLV5r();
        C4651Wja3o2vx62.OooOoo0(this.lTreeAddress, 16, DxDJysLV5r);
        C4651Wja3o2vx62.OooOoo0(this.treeHeight, 20, DxDJysLV5r);
        C4651Wja3o2vx62.OooOoo0(this.treeIndex, 24, DxDJysLV5r);
        return DxDJysLV5r;
    }

    public final int R7N8DF4OVS() {
        return this.treeHeight;
    }

    public final int cWbN6pumKk() {
        return this.treeIndex;
    }
}
