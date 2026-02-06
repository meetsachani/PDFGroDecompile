package oOOO0O0O.oO0oooOo;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO0oooOo.OooOO0o  reason: case insensitive filesystem */
public class C8823OooOO0o {
    private OutputStream os;

    public C8823OooOO0o(OutputStream outputStream) {
        this.os = outputStream;
    }

    public static int BsUTWEAMAI(int i) {
        if (i < 31) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 7;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public static int DxDJysLV5r(int i, boolean z) {
        return eyd3OXAZgV(i) + (z ? 1 : 0) + i;
    }

    public static int eyd3OXAZgV(int i) {
        if (i < 128) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 8;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOo.OooOO0o, oOOO0O0O.oO0oooOo.OoooOOo] */
    public C8860OoooOOo HISPj7KHQ7() {
        return new C8823OooOO0o(this.os);
    }

    public final void OooO00o(byte[] bArr, int i, boolean z) {
        OooO0Oo(i, z);
        SJowARcXwM(bArr.length);
        cWbN6pumKk(bArr, 0, bArr.length);
    }

    public final void OooO0O0(boolean z, int i, C8877cWbN6pumKk[] cwbn6pumkkArr) {
        OooO0Oo(i, z);
        R7N8DF4OVS(128);
        OyIbF7L6XB(cwbn6pumkkArr);
        R7N8DF4OVS(0);
        R7N8DF4OVS(0);
    }

    public final void OooO0OO(int i, int i2) {
        if (i2 < 31) {
            R7N8DF4OVS(i | i2);
            return;
        }
        byte[] bArr = new byte[6];
        int i3 = 5;
        bArr[5] = (byte) (i2 & 127);
        while (i2 > 127) {
            i2 >>>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | 128);
        }
        int i4 = i3 - 1;
        bArr[i4] = (byte) (i | 31);
        cWbN6pumKk(bArr, i4, 6 - i4);
    }

    public final void OooO0Oo(int i, boolean z) {
        if (z) {
            R7N8DF4OVS(i);
        }
    }

    public void OooO0o0(C8825OooOOO0[] oooOOO0Arr) {
        for (C8825OooOOO0 OooO0O0 : oooOOO0Arr) {
            OooO0O0.OooO0O0(this, true);
        }
    }

    public void OyIbF7L6XB(C8877cWbN6pumKk[] cwbn6pumkkArr) {
        for (C8877cWbN6pumKk BsUTWEAMAI : cwbn6pumkkArr) {
            BsUTWEAMAI.BsUTWEAMAI().OooO0O0(this, true);
        }
    }

    public final void R7N8DF4OVS(int i) {
        this.os.write(i);
    }

    public final void SJowARcXwM(int i) {
        if (i < 128) {
            R7N8DF4OVS(i);
            return;
        }
        int i2 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i3 = i2 - 1;
            bArr[i3] = (byte) i;
            i >>>= 8;
            if (i == 0) {
                int i4 = i2 - 2;
                bArr[i4] = (byte) ((5 - i3) | 128);
                cWbN6pumKk(bArr, i4, 6 - i3);
                return;
            }
            i2 = i3;
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOo.OooOO0o, oOOO0O0O.oO0oooOo.ooOO] */
    public C8884ooOO Wja3o2vx62() {
        return new C8823OooOO0o(this.os);
    }

    public final void cWbN6pumKk(byte[] bArr, int i, int i2) {
        this.os.write(bArr, i, i2);
    }
}
