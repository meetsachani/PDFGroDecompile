package oOOO0O0O.oOO;

import java.security.spec.KeySpec;

/* renamed from: oOOO0O0O.oOO.OooO0Oo  reason: case insensitive filesystem */
public final class C8889OooO0Oo implements KeySpec {
    private short[][] coeffquadratic;
    private short[] coeffscalar;
    private short[][] coeffsingular;
    private int docLength;

    public C8889OooO0Oo(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.docLength = i;
        this.coeffquadratic = sArr;
        this.coeffsingular = sArr2;
        this.coeffscalar = sArr3;
    }

    public final int DxDJysLV5r() {
        return this.docLength;
    }

    public final short[][] HISPj7KHQ7() {
        return this.coeffquadratic;
    }

    public final short[] Wja3o2vx62() {
        return this.coeffscalar;
    }

    public final short[][] eyd3OXAZgV() {
        return this.coeffsingular;
    }
}
