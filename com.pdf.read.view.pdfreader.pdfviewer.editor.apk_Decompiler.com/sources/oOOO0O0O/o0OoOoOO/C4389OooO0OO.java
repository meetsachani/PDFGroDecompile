package oOOO0O0O.o0OOoOOO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o00OO0O.C2251OooOOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOOO.OooO0OO  reason: case insensitive filesystem */
public final class C4389OooO0OO {
    private static final int SINGLE_SUBSAMPLE_ENCRYPTION_DATA_LENGTH = 8;
    public C4387OooO00o BsUTWEAMAI;
    public C4400OooOOOO DxDJysLV5r;
    public final C4336OooOoO0 HISPj7KHQ7;
    public int OyIbF7L6XB;
    public int R7N8DF4OVS;
    public int SJowARcXwM;
    public final C2251OooOOo Wja3o2vx62 = new C2251OooOOo(1);
    public int cWbN6pumKk;
    /* access modifiers changed from: private */
    public boolean currentlyInFragment;
    private final C4643OooOoo0 defaultInitializationVector = new C4643OooOoo0();
    private final C4643OooOoo0 encryptionSignalByte = new C4643OooOoo0(1);
    public final C4643OooOoo0 eyd3OXAZgV = new C4643OooOoo0();

    public C4389OooO0OO(C4336OooOoO0 oooOoO0, C4400OooOOOO oooOOOO, C4387OooO00o oooO00o) {
        this.HISPj7KHQ7 = oooOoO0;
        this.DxDJysLV5r = oooOOOO;
        this.BsUTWEAMAI = oooO00o;
        this.DxDJysLV5r = oooOOOO;
        this.BsUTWEAMAI = oooO00o;
        oooOoO0.Wja3o2vx62(oooOOOO.HISPj7KHQ7.R7N8DF4OVS);
        OooO00o();
    }

    public final long BsUTWEAMAI() {
        if (!this.currentlyInFragment) {
            return this.DxDJysLV5r.R7N8DF4OVS[this.R7N8DF4OVS];
        }
        return this.Wja3o2vx62.SJowARcXwM[this.R7N8DF4OVS];
    }

    public final long DxDJysLV5r() {
        return !this.currentlyInFragment ? this.DxDJysLV5r.eyd3OXAZgV[this.R7N8DF4OVS] : this.Wja3o2vx62.BsUTWEAMAI[this.SJowARcXwM];
    }

    public final void OooO00o() {
        C2251OooOOo oooOOo = this.Wja3o2vx62;
        oooOOo.eyd3OXAZgV = 0;
        oooOOo.OooO0Oo = 0;
        oooOOo.OooO0o0 = false;
        oooOOo.OooO00o = false;
        oooOOo.OooO0OO = false;
        oooOOo.OooO0oO = null;
        this.R7N8DF4OVS = 0;
        this.SJowARcXwM = 0;
        this.cWbN6pumKk = 0;
        this.OyIbF7L6XB = 0;
        this.currentlyInFragment = false;
    }

    public final int OyIbF7L6XB(int i, int i2) {
        C4643OooOoo0 oooOoo0;
        C4398OooOOO cWbN6pumKk2 = cWbN6pumKk();
        if (cWbN6pumKk2 == null) {
            return 0;
        }
        C2251OooOOo oooOOo = this.Wja3o2vx62;
        int i3 = cWbN6pumKk2.DxDJysLV5r;
        if (i3 != 0) {
            oooOoo0 = (C4643OooOoo0) oooOOo.OooO0oo;
        } else {
            int i4 = C4650Oooo0o0.HISPj7KHQ7;
            C4643OooOoo0 oooOoo02 = this.defaultInitializationVector;
            byte[] bArr = cWbN6pumKk2.BsUTWEAMAI;
            oooOoo02.OooOoO0(bArr, bArr.length);
            C4643OooOoo0 oooOoo03 = this.defaultInitializationVector;
            i3 = bArr.length;
            oooOoo0 = oooOoo03;
        }
        boolean z = oooOOo.OooO00o && oooOOo.OooO0O0[this.R7N8DF4OVS];
        boolean z2 = z || i2 != 0;
        this.encryptionSignalByte.DxDJysLV5r()[0] = (byte) ((z2 ? 128 : 0) | i3);
        this.encryptionSignalByte.OooOoOO(0);
        C4643OooOoo0 oooOoo04 = this.encryptionSignalByte;
        C4336OooOoO0 oooOoO0 = this.HISPj7KHQ7;
        oooOoO0.DxDJysLV5r(1, oooOoo04);
        oooOoO0.DxDJysLV5r(i3, oooOoo0);
        if (!z2) {
            return i3 + 1;
        }
        C4643OooOoo0 oooOoo05 = this.eyd3OXAZgV;
        if (!z) {
            oooOoo05.OooOo(8);
            byte[] DxDJysLV5r2 = oooOoo05.DxDJysLV5r();
            DxDJysLV5r2[0] = 0;
            DxDJysLV5r2[1] = 1;
            DxDJysLV5r2[2] = (byte) 0;
            DxDJysLV5r2[3] = (byte) (i2 & 255);
            DxDJysLV5r2[4] = (byte) ((i >> 24) & 255);
            DxDJysLV5r2[5] = (byte) ((i >> 16) & 255);
            DxDJysLV5r2[6] = (byte) ((i >> 8) & 255);
            DxDJysLV5r2[7] = (byte) (i & 255);
            oooOoO0.DxDJysLV5r(8, oooOoo05);
            return i3 + 9;
        }
        C4643OooOoo0 oooOoo06 = (C4643OooOoo0) oooOOo.OooO0oo;
        int OooOo0O = oooOoo06.OooOo0O();
        oooOoo06.OooOoo0(-2);
        int i5 = (OooOo0O * 6) + 2;
        if (i2 != 0) {
            oooOoo05.OooOo(i5);
            byte[] DxDJysLV5r3 = oooOoo05.DxDJysLV5r();
            oooOoo06.OyIbF7L6XB(DxDJysLV5r3, 0, i5);
            int i6 = (((DxDJysLV5r3[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (DxDJysLV5r3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + i2;
            DxDJysLV5r3[2] = (byte) ((i6 >> 8) & 255);
            DxDJysLV5r3[3] = (byte) (i6 & 255);
        } else {
            oooOoo05 = oooOoo06;
        }
        oooOoO0.DxDJysLV5r(i5, oooOoo05);
        return i3 + 1 + i5;
    }

    public final int R7N8DF4OVS() {
        return !this.currentlyInFragment ? this.DxDJysLV5r.DxDJysLV5r[this.R7N8DF4OVS] : this.Wja3o2vx62.cWbN6pumKk[this.R7N8DF4OVS];
    }

    public final boolean SJowARcXwM() {
        this.R7N8DF4OVS++;
        if (!this.currentlyInFragment) {
            return false;
        }
        int i = this.cWbN6pumKk + 1;
        this.cWbN6pumKk = i;
        int[] iArr = this.Wja3o2vx62.R7N8DF4OVS;
        int i2 = this.SJowARcXwM;
        if (i != iArr[i2]) {
            return true;
        }
        this.SJowARcXwM = i2 + 1;
        this.cWbN6pumKk = 0;
        return false;
    }

    public final C4398OooOOO cWbN6pumKk() {
        if (!this.currentlyInFragment) {
            return null;
        }
        C2251OooOOo oooOOo = this.Wja3o2vx62;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        int i2 = ((C4387OooO00o) oooOOo.OooO0o).HISPj7KHQ7;
        C4398OooOOO oooOOO = (C4398OooOOO) oooOOo.OooO0oO;
        if (oooOOO == null) {
            oooOOO = this.DxDJysLV5r.HISPj7KHQ7.HISPj7KHQ7(i2);
        }
        if (oooOOO == null || !oooOOO.HISPj7KHQ7) {
            return null;
        }
        return oooOOO;
    }

    public final int eyd3OXAZgV() {
        int i = !this.currentlyInFragment ? this.DxDJysLV5r.cWbN6pumKk[this.R7N8DF4OVS] : this.Wja3o2vx62.OyIbF7L6XB[this.R7N8DF4OVS] ? 1 : 0;
        return cWbN6pumKk() != null ? i | 1073741824 : i;
    }
}
