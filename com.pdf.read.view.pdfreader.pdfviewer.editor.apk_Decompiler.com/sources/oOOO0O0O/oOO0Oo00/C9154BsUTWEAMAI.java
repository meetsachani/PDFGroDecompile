package oOOO0O0O.oOO0oo00;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0oo00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9154BsUTWEAMAI extends C9164OooO0oO {
    private static final int PADDING = 0;
    private static final int TYPE = 2;
    private final int padding = 0;
    private final int treeHeight;
    private final int treeIndex;

    public C9154BsUTWEAMAI(C9155DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
        this.treeHeight = dxDJysLV5r.treeHeight;
        this.treeIndex = dxDJysLV5r.treeIndex;
    }

    public final int BsUTWEAMAI() {
        return this.treeHeight;
    }

    public final byte[] DxDJysLV5r() {
        byte[] DxDJysLV5r = super.DxDJysLV5r();
        C4651Wja3o2vx62.OooOoo0(this.padding, 16, DxDJysLV5r);
        C4651Wja3o2vx62.OooOoo0(this.treeHeight, 20, DxDJysLV5r);
        C4651Wja3o2vx62.OooOoo0(this.treeIndex, 24, DxDJysLV5r);
        return DxDJysLV5r;
    }

    public final int R7N8DF4OVS() {
        return this.treeIndex;
    }
}
