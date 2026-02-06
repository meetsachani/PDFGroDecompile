package oOOO0O0O.oOO0oo00;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0oo00.OooO00o  reason: case insensitive filesystem */
public final class C9158OooO00o extends C9164OooO0oO {
    private static final int TYPE = 0;
    private final int chainAddress;
    private final int hashAddress;
    private final int otsAddress;

    public C9158OooO00o(C9178OyIbF7L6XB oyIbF7L6XB) {
        super(oyIbF7L6XB);
        this.otsAddress = oyIbF7L6XB.otsAddress;
        this.chainAddress = oyIbF7L6XB.chainAddress;
        this.hashAddress = oyIbF7L6XB.hashAddress;
    }

    public final int BsUTWEAMAI() {
        return this.chainAddress;
    }

    public final byte[] DxDJysLV5r() {
        byte[] DxDJysLV5r = super.DxDJysLV5r();
        C4651Wja3o2vx62.OooOoo0(this.otsAddress, 16, DxDJysLV5r);
        C4651Wja3o2vx62.OooOoo0(this.chainAddress, 20, DxDJysLV5r);
        C4651Wja3o2vx62.OooOoo0(this.hashAddress, 24, DxDJysLV5r);
        return DxDJysLV5r;
    }

    public final int R7N8DF4OVS() {
        return this.hashAddress;
    }

    public final int cWbN6pumKk() {
        return this.otsAddress;
    }
}
