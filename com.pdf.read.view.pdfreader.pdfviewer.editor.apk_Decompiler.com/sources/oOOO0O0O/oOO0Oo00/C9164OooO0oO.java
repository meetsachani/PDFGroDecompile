package oOOO0O0O.oOO0oo00;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0oo00.OooO0oO  reason: case insensitive filesystem */
public abstract class C9164OooO0oO {
    private final int keyAndMask;
    private final int layerAddress;
    private final long treeAddress;
    private final int type;

    public C9164OooO0oO(C9162OooO0o oooO0o) {
        this.layerAddress = oooO0o.layerAddress;
        this.treeAddress = oooO0o.treeAddress;
        this.type = oooO0o.type;
        this.keyAndMask = oooO0o.keyAndMask;
    }

    public byte[] DxDJysLV5r() {
        byte[] bArr = new byte[32];
        C4651Wja3o2vx62.OooOoo0(this.layerAddress, 0, bArr);
        C4651Wja3o2vx62.Oooo0o0(this.treeAddress, bArr, 4);
        C4651Wja3o2vx62.OooOoo0(this.type, 12, bArr);
        C4651Wja3o2vx62.OooOoo0(this.keyAndMask, 28, bArr);
        return bArr;
    }

    public final int HISPj7KHQ7() {
        return this.keyAndMask;
    }

    public final int Wja3o2vx62() {
        return this.layerAddress;
    }

    public final long eyd3OXAZgV() {
        return this.treeAddress;
    }
}
