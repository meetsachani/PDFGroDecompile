package oOOO0O0O.ooooOOo0;

import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0Oo0O.C9046DxDJysLV5r;
import oOOO0O0O.oOO0Oo0O.C9049eyd3OXAZgV;
import oOOO0O0O.oOO0Oo0o.C9050DxDJysLV5r;

/* renamed from: oOOO0O0O.ooooOOo0.OooOoO0  reason: case insensitive filesystem */
public final class C10056OooOoO0 extends C10032HISPj7KHQ7 {
    private final byte[] data;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C10056OooOoO0(byte[] bArr) {
        super(true);
        if (bArr.length == 56) {
            byte[] bArr2 = new byte[56];
            this.data = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, 56);
            return;
        }
        throw new IllegalArgumentException("'buf' must have length 56");
    }

    public final C10055OooOoO HISPj7KHQ7() {
        byte[] bArr = new byte[56];
        byte[] bArr2 = this.data;
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        if (C9049eyd3OXAZgV.INSTANCE != null) {
            byte[] bArr3 = new byte[57];
            C9050DxDJysLV5r.cWbN6pumKk(bArr2, bArr3);
            R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS();
            C9050DxDJysLV5r.SJowARcXwM(bArr3, r7n8df4ovs);
            int[] iArr3 = new int[16];
            int[] iArr4 = new int[16];
            int[] iArr5 = new int[16];
            int[] iArr6 = new int[16];
            C9046DxDJysLV5r.OooO0o((int[]) r7n8df4ovs.o0000OO, iArr4);
            C9046DxDJysLV5r.OooO0o((int[]) r7n8df4ovs.o0000OOO, iArr5);
            C9046DxDJysLV5r.OooO0o((int[]) r7n8df4ovs.o0000OOo, iArr6);
            C9046DxDJysLV5r.OooO0Oo(iArr4, iArr5, iArr3);
            C9046DxDJysLV5r.HISPj7KHQ7(iArr4, iArr5, iArr4);
            C9046DxDJysLV5r.OooO0Oo(iArr4, iArr6, iArr4);
            C9046DxDJysLV5r.OooO0o(iArr6, iArr6);
            C9046DxDJysLV5r.OooO0OO(iArr3, iArr3);
            C9046DxDJysLV5r.OooO0oO(iArr3, iArr6, iArr3);
            C9046DxDJysLV5r.HISPj7KHQ7(iArr3, iArr4, iArr3);
            C9046DxDJysLV5r.OooO0o0(1, iArr3);
            C9046DxDJysLV5r.OooO0o0(-1, iArr3);
            if (C9046DxDJysLV5r.OooO0O0(iArr3) != 0) {
                C9046DxDJysLV5r.DxDJysLV5r(0, 0, (int[]) r7n8df4ovs.o0000OO, iArr);
                C9046DxDJysLV5r.DxDJysLV5r(0, 0, (int[]) r7n8df4ovs.o0000OOO, iArr2);
                C9046DxDJysLV5r.OyIbF7L6XB(iArr, iArr);
                C9046DxDJysLV5r.OooO0Oo(iArr, iArr2, iArr);
                C9046DxDJysLV5r.OooO0o(iArr, iArr);
                C9046DxDJysLV5r.OooO0o0(1, iArr);
                C9046DxDJysLV5r.OooO0o0(-1, iArr);
                C9046DxDJysLV5r.R7N8DF4OVS(bArr, iArr);
                return new C10055OooOoO(bArr, 0);
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("This method is only for use by X448");
    }

    public final byte[] getEncoded() {
        return C3607eyd3OXAZgV.OooO0o(this.data);
    }
}
