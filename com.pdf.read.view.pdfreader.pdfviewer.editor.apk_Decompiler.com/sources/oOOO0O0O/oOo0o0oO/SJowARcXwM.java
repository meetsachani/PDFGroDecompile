package oOOO0O0O.oOO0o0Oo;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOOO00.HISPj7KHQ7;

public final class SJowARcXwM extends C8817OooO0o {
    private byte[] b1;
    private byte[] b2;
    private byte[][] invA1;
    private byte[][] invA2;
    private HISPj7KHQ7[] layers;
    private C8812OooO oid;
    private C8816OooO0Oo version = new C8816OooO0Oo(1);
    private byte[] vi;

    public SJowARcXwM(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, HISPj7KHQ7[] hISPj7KHQ7Arr) {
        this.invA1 = Wja3o2vx62.OooOO0o(sArr);
        this.b1 = Wja3o2vx62.OooOO0(sArr2);
        this.invA2 = Wja3o2vx62.OooOO0o(sArr3);
        this.b2 = Wja3o2vx62.OooOO0(sArr4);
        byte[] bArr = new byte[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            bArr[i] = (byte) iArr[i];
        }
        this.vi = bArr;
        this.layers = hISPj7KHQ7Arr;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOO0o0Oo.SJowARcXwM, java.lang.Object] */
    public static SJowARcXwM OooO0OO(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        int i = 0;
        if (OooOOO0.OooOOOO(0) instanceof C8816OooO0Oo) {
            obj.version = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(0));
        } else {
            obj.oid = C8812OooO.OooOOOO(OooOOO0.OooOOOO(0));
        }
        C8827OooOOOo oooOOOo = (C8827OooOOOo) OooOOO0.OooOOOO(1);
        obj.invA1 = new byte[oooOOOo.size()][];
        for (int i2 = 0; i2 < oooOOOo.size(); i2++) {
            obj.invA1[i2] = ((C8821OooOO0) oooOOOo.OooOOOO(i2)).o0000OO0;
        }
        obj.b1 = ((C8821OooOO0) ((C8827OooOOOo) OooOOO0.OooOOOO(2)).OooOOOO(0)).o0000OO0;
        C8827OooOOOo oooOOOo2 = (C8827OooOOOo) OooOOO0.OooOOOO(3);
        obj.invA2 = new byte[oooOOOo2.size()][];
        for (int i3 = 0; i3 < oooOOOo2.size(); i3++) {
            obj.invA2[i3] = ((C8821OooOO0) oooOOOo2.OooOOOO(i3)).o0000OO0;
        }
        obj.b2 = ((C8821OooOO0) ((C8827OooOOOo) OooOOO0.OooOOOO(4)).OooOOOO(0)).o0000OO0;
        obj.vi = ((C8821OooOO0) ((C8827OooOOOo) OooOOO0.OooOOOO(5)).OooOOOO(0)).o0000OO0;
        C8827OooOOOo oooOOOo3 = (C8827OooOOOo) OooOOO0.OooOOOO(6);
        byte[][][][] bArr = new byte[oooOOOo3.size()][][][];
        byte[][][][] bArr2 = new byte[oooOOOo3.size()][][][];
        byte[][][] bArr3 = new byte[oooOOOo3.size()][][];
        byte[][] bArr4 = new byte[oooOOOo3.size()][];
        int i4 = 0;
        while (i4 < oooOOOo3.size()) {
            C8827OooOOOo oooOOOo4 = (C8827OooOOOo) oooOOOo3.OooOOOO(i4);
            C8827OooOOOo oooOOOo5 = (C8827OooOOOo) oooOOOo4.OooOOOO(i);
            bArr[i4] = new byte[oooOOOo5.size()][][];
            for (int i5 = i; i5 < oooOOOo5.size(); i5++) {
                C8827OooOOOo oooOOOo6 = (C8827OooOOOo) oooOOOo5.OooOOOO(i5);
                bArr[i4][i5] = new byte[oooOOOo6.size()][];
                for (int i6 = 0; i6 < oooOOOo6.size(); i6++) {
                    bArr[i4][i5][i6] = ((C8821OooOO0) oooOOOo6.OooOOOO(i6)).o0000OO0;
                }
            }
            C8827OooOOOo oooOOOo7 = (C8827OooOOOo) oooOOOo4.OooOOOO(1);
            bArr2[i4] = new byte[oooOOOo7.size()][][];
            for (int i7 = 0; i7 < oooOOOo7.size(); i7++) {
                C8827OooOOOo oooOOOo8 = (C8827OooOOOo) oooOOOo7.OooOOOO(i7);
                bArr2[i4][i7] = new byte[oooOOOo8.size()][];
                for (int i8 = 0; i8 < oooOOOo8.size(); i8++) {
                    bArr2[i4][i7][i8] = ((C8821OooOO0) oooOOOo8.OooOOOO(i8)).o0000OO0;
                }
            }
            C8827OooOOOo oooOOOo9 = (C8827OooOOOo) oooOOOo4.OooOOOO(2);
            bArr3[i4] = new byte[oooOOOo9.size()][];
            for (int i9 = 0; i9 < oooOOOo9.size(); i9++) {
                bArr3[i4][i9] = ((C8821OooOO0) oooOOOo9.OooOOOO(i9)).o0000OO0;
            }
            bArr4[i4] = ((C8821OooOO0) oooOOOo4.OooOOOO(3)).o0000OO0;
            i4++;
            i = 0;
        }
        int length = obj.vi.length - 1;
        obj.layers = new HISPj7KHQ7[length];
        int i10 = 0;
        while (i10 < length) {
            byte[] bArr5 = obj.vi;
            int i11 = i10 + 1;
            obj.layers[i10] = new HISPj7KHQ7(bArr5[i10], bArr5[i11], Wja3o2vx62.OooOOOO(bArr[i10]), Wja3o2vx62.OooOOOO(bArr2[i10]), Wja3o2vx62.OooOOO0(bArr3[i10]), Wja3o2vx62.OooOO0O(bArr4[i10]));
            i10 = i11;
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        C8877cWbN6pumKk cwbn6pumkk = this.version;
        if (cwbn6pumkk == null) {
            cwbn6pumkk = this.oid;
        }
        sJowARcXwM.HISPj7KHQ7(cwbn6pumkk);
        C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM();
        for (byte[] oooOO0 : this.invA1) {
            sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(oooOO0));
        }
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM2));
        C8875SJowARcXwM sJowARcXwM3 = new C8875SJowARcXwM();
        sJowARcXwM3.HISPj7KHQ7(new C8821OooOO0(this.b1));
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM3));
        C8875SJowARcXwM sJowARcXwM4 = new C8875SJowARcXwM();
        for (byte[] oooOO02 : this.invA2) {
            sJowARcXwM4.HISPj7KHQ7(new C8821OooOO0(oooOO02));
        }
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM4));
        C8875SJowARcXwM sJowARcXwM5 = new C8875SJowARcXwM();
        sJowARcXwM5.HISPj7KHQ7(new C8821OooOO0(this.b2));
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM5));
        C8875SJowARcXwM sJowARcXwM6 = new C8875SJowARcXwM();
        sJowARcXwM6.HISPj7KHQ7(new C8821OooOO0(this.vi));
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM6));
        C8875SJowARcXwM sJowARcXwM7 = new C8875SJowARcXwM();
        for (int i = 0; i < this.layers.length; i++) {
            C8875SJowARcXwM sJowARcXwM8 = new C8875SJowARcXwM();
            byte[][][] OooOOO = Wja3o2vx62.OooOOO(this.layers[i].HISPj7KHQ7());
            C8875SJowARcXwM sJowARcXwM9 = new C8875SJowARcXwM();
            for (int i2 = 0; i2 < OooOOO.length; i2++) {
                C8875SJowARcXwM sJowARcXwM10 = new C8875SJowARcXwM();
                for (byte[] oooOO03 : OooOOO[i2]) {
                    sJowARcXwM10.HISPj7KHQ7(new C8821OooOO0(oooOO03));
                }
                sJowARcXwM9.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM10));
            }
            sJowARcXwM8.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM9));
            byte[][][] OooOOO2 = Wja3o2vx62.OooOOO(this.layers[i].Wja3o2vx62());
            C8875SJowARcXwM sJowARcXwM11 = new C8875SJowARcXwM();
            for (int i3 = 0; i3 < OooOOO2.length; i3++) {
                C8875SJowARcXwM sJowARcXwM12 = new C8875SJowARcXwM();
                for (byte[] oooOO04 : OooOOO2[i3]) {
                    sJowARcXwM12.HISPj7KHQ7(new C8821OooOO0(oooOO04));
                }
                sJowARcXwM11.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM12));
            }
            sJowARcXwM8.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM11));
            byte[][] OooOO0o = Wja3o2vx62.OooOO0o(this.layers[i].DxDJysLV5r());
            C8875SJowARcXwM sJowARcXwM13 = new C8875SJowARcXwM();
            for (byte[] oooOO05 : OooOO0o) {
                sJowARcXwM13.HISPj7KHQ7(new C8821OooOO0(oooOO05));
            }
            sJowARcXwM8.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM13));
            sJowARcXwM8.HISPj7KHQ7(new C8821OooOO0(Wja3o2vx62.OooOO0(this.layers[i].eyd3OXAZgV())));
            sJowARcXwM7.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM8));
        }
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM7));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final short[] OooO00o() {
        return Wja3o2vx62.OooOO0O(this.b1);
    }

    public final short[] OooO0O0() {
        return Wja3o2vx62.OooOO0O(this.b2);
    }

    public final short[][] OooO0Oo() {
        return Wja3o2vx62.OooOOO0(this.invA1);
    }

    public final HISPj7KHQ7[] OooO0o() {
        return this.layers;
    }

    public final short[][] OooO0o0() {
        return Wja3o2vx62.OooOOO0(this.invA2);
    }

    public final int[] OooO0oO() {
        byte[] bArr = this.vi;
        int[] iArr = new int[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            iArr[i] = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        return iArr;
    }
}
