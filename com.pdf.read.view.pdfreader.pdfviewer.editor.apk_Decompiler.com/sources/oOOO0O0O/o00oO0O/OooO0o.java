package oOOO0O0O.o00OO0O;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class OooO0o {
    private static final int SINGLE_SUBSAMPLE_ENCRYPTION_DATA_LENGTH = 8;
    public OooO0OO BsUTWEAMAI;
    public C2253OooOOoo DxDJysLV5r;
    public final C2210OoooO00 HISPj7KHQ7;
    public int OyIbF7L6XB;
    public int R7N8DF4OVS;
    public int SJowARcXwM;
    public final C2251OooOOo Wja3o2vx62 = new C2251OooOOo(0);
    public int cWbN6pumKk;
    /* access modifiers changed from: private */
    public boolean currentlyInFragment;
    private final C1913OooOOOo defaultInitializationVector = new C1913OooOOOo();
    private final C1913OooOOOo encryptionSignalByte = new C1913OooOOOo(1);
    public final C1913OooOOOo eyd3OXAZgV = new C1913OooOOOo();

    public OooO0o(C2210OoooO00 ooooO00, C2253OooOOoo oooOOoo, OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = ooooO00;
        this.DxDJysLV5r = oooOOoo;
        this.BsUTWEAMAI = oooO0OO;
        this.DxDJysLV5r = oooOOoo;
        this.BsUTWEAMAI = oooO0OO;
        ooooO00.Wja3o2vx62(oooOOoo.HISPj7KHQ7.R7N8DF4OVS);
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
        C1913OooOOOo oooOOOo;
        C2252OooOOo0 cWbN6pumKk2 = cWbN6pumKk();
        if (cWbN6pumKk2 == null) {
            return 0;
        }
        C2251OooOOo oooOOo = this.Wja3o2vx62;
        int i3 = cWbN6pumKk2.DxDJysLV5r;
        if (i3 != 0) {
            oooOOOo = (C1913OooOOOo) oooOOo.OooO0oo;
        } else {
            int i4 = C1919OooOo0o.HISPj7KHQ7;
            C1913OooOOOo oooOOOo2 = this.defaultInitializationVector;
            byte[] bArr = cWbN6pumKk2.BsUTWEAMAI;
            oooOOOo2.OooOoo0(bArr, bArr.length);
            C1913OooOOOo oooOOOo3 = this.defaultInitializationVector;
            i3 = bArr.length;
            oooOOOo = oooOOOo3;
        }
        boolean z = oooOOo.OooO00o && oooOOo.OooO0O0[this.R7N8DF4OVS];
        boolean z2 = z || i2 != 0;
        this.encryptionSignalByte.DxDJysLV5r()[0] = (byte) ((z2 ? 128 : 0) | i3);
        this.encryptionSignalByte.OooOooO(0);
        C1913OooOOOo oooOOOo4 = this.encryptionSignalByte;
        C2210OoooO00 ooooO00 = this.HISPj7KHQ7;
        ooooO00.eyd3OXAZgV(oooOOOo4, 1, 1);
        ooooO00.eyd3OXAZgV(oooOOOo, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        C1913OooOOOo oooOOOo5 = this.eyd3OXAZgV;
        if (!z) {
            oooOOOo5.OooOoOO(8);
            byte[] DxDJysLV5r2 = oooOOOo5.DxDJysLV5r();
            DxDJysLV5r2[0] = 0;
            DxDJysLV5r2[1] = 1;
            DxDJysLV5r2[2] = (byte) 0;
            DxDJysLV5r2[3] = (byte) (i2 & 255);
            DxDJysLV5r2[4] = (byte) ((i >> 24) & 255);
            DxDJysLV5r2[5] = (byte) ((i >> 16) & 255);
            DxDJysLV5r2[6] = (byte) ((i >> 8) & 255);
            DxDJysLV5r2[7] = (byte) (i & 255);
            ooooO00.eyd3OXAZgV(oooOOOo5, 8, 1);
            return i3 + 9;
        }
        C1913OooOOOo oooOOOo6 = (C1913OooOOOo) oooOOo.OooO0oo;
        int OooOo = oooOOOo6.OooOo();
        oooOOOo6.OooOooo(-2);
        int i5 = (OooOo * 6) + 2;
        if (i2 != 0) {
            oooOOOo5.OooOoOO(i5);
            byte[] DxDJysLV5r3 = oooOOOo5.DxDJysLV5r();
            oooOOOo6.OooO00o(DxDJysLV5r3, 0, i5);
            int i6 = (((DxDJysLV5r3[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (DxDJysLV5r3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + i2;
            DxDJysLV5r3[2] = (byte) ((i6 >> 8) & 255);
            DxDJysLV5r3[3] = (byte) (i6 & 255);
        } else {
            oooOOOo5 = oooOOOo6;
        }
        ooooO00.eyd3OXAZgV(oooOOOo5, i5, 1);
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

    public final C2252OooOOo0 cWbN6pumKk() {
        if (!this.currentlyInFragment) {
            return null;
        }
        C2251OooOOo oooOOo = this.Wja3o2vx62;
        int i = C1919OooOo0o.HISPj7KHQ7;
        int i2 = ((OooO0OO) oooOOo.OooO0o).HISPj7KHQ7;
        C2252OooOOo0 oooOOo0 = (C2252OooOOo0) oooOOo.OooO0oO;
        if (oooOOo0 == null) {
            oooOOo0 = this.DxDJysLV5r.HISPj7KHQ7.HISPj7KHQ7(i2);
        }
        if (oooOOo0 == null || !oooOOo0.HISPj7KHQ7) {
            return null;
        }
        return oooOOo0;
    }

    public final int eyd3OXAZgV() {
        int i = !this.currentlyInFragment ? this.DxDJysLV5r.cWbN6pumKk[this.R7N8DF4OVS] : this.Wja3o2vx62.OyIbF7L6XB[this.R7N8DF4OVS] ? 1 : 0;
        return cWbN6pumKk() != null ? i | 1073741824 : i;
    }
}
