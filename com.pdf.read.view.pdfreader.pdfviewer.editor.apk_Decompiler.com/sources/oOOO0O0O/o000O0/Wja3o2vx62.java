package oOOO0O0O.o000O0;

import androidx.constraintlayout.core.SolverVariable$Type;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.ArrayList;

public class Wja3o2vx62 implements eyd3OXAZgV {
    private static final boolean DEBUG = false;
    private static final boolean FULL_NEW_CHECK = false;
    public boolean BsUTWEAMAI = false;
    public final HISPj7KHQ7 DxDJysLV5r;
    public SJowARcXwM HISPj7KHQ7 = null;
    public float Wja3o2vx62 = 0.0f;
    public final ArrayList eyd3OXAZgV = new ArrayList();

    public Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        this.DxDJysLV5r = new HISPj7KHQ7(this, r7n8df4ovs);
    }

    public final void BsUTWEAMAI(SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, SJowARcXwM sJowARcXwM3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.Wja3o2vx62 = (float) i;
        }
        if (!z) {
            this.DxDJysLV5r.OooO00o(sJowARcXwM, -1.0f);
            this.DxDJysLV5r.OooO00o(sJowARcXwM2, 1.0f);
            this.DxDJysLV5r.OooO00o(sJowARcXwM3, -1.0f);
            return;
        }
        this.DxDJysLV5r.OooO00o(sJowARcXwM, 1.0f);
        this.DxDJysLV5r.OooO00o(sJowARcXwM2, -1.0f);
        this.DxDJysLV5r.OooO00o(sJowARcXwM3, 1.0f);
    }

    public final void DxDJysLV5r(SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, SJowARcXwM sJowARcXwM3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.Wja3o2vx62 = (float) i;
        }
        if (!z) {
            this.DxDJysLV5r.OooO00o(sJowARcXwM, -1.0f);
            this.DxDJysLV5r.OooO00o(sJowARcXwM2, 1.0f);
            this.DxDJysLV5r.OooO00o(sJowARcXwM3, 1.0f);
            return;
        }
        this.DxDJysLV5r.OooO00o(sJowARcXwM, 1.0f);
        this.DxDJysLV5r.OooO00o(sJowARcXwM2, -1.0f);
        this.DxDJysLV5r.OooO00o(sJowARcXwM3, -1.0f);
    }

    public void HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        int i = sJowARcXwM.o0000OOo;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.DxDJysLV5r.OooO00o(sJowARcXwM, f);
    }

    public void OyIbF7L6XB(DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62, boolean z) {
        float OooO0OO = this.DxDJysLV5r.OooO0OO(wja3o2vx62, z);
        this.Wja3o2vx62 = (wja3o2vx62.Wja3o2vx62 * OooO0OO) + this.Wja3o2vx62;
        if (z) {
            wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV(this);
        }
        if (this.HISPj7KHQ7 != null && this.DxDJysLV5r.R7N8DF4OVS() == 0) {
            this.BsUTWEAMAI = true;
            dxDJysLV5r.HISPj7KHQ7 = true;
        }
    }

    public final SJowARcXwM R7N8DF4OVS(boolean[] zArr, SJowARcXwM sJowARcXwM) {
        SolverVariable$Type solverVariable$Type;
        int R7N8DF4OVS = this.DxDJysLV5r.R7N8DF4OVS();
        SJowARcXwM sJowARcXwM2 = null;
        float f = 0.0f;
        for (int i = 0; i < R7N8DF4OVS; i++) {
            float SJowARcXwM = this.DxDJysLV5r.SJowARcXwM(i);
            if (SJowARcXwM < 0.0f) {
                SJowARcXwM cWbN6pumKk = this.DxDJysLV5r.cWbN6pumKk(i);
                if ((zArr == null || !zArr[cWbN6pumKk.o0000OO]) && cWbN6pumKk != sJowARcXwM && (((solverVariable$Type = cWbN6pumKk.o0000o0O) == SolverVariable$Type.SLACK || solverVariable$Type == SolverVariable$Type.ERROR) && SJowARcXwM < f)) {
                    f = SJowARcXwM;
                    sJowARcXwM2 = cWbN6pumKk;
                }
            }
        }
        return sJowARcXwM2;
    }

    public final void SJowARcXwM(DxDJysLV5r dxDJysLV5r, SJowARcXwM sJowARcXwM, boolean z) {
        if (sJowARcXwM != null && sJowARcXwM.o0000Oo) {
            float BsUTWEAMAI2 = this.DxDJysLV5r.BsUTWEAMAI(sJowARcXwM);
            this.Wja3o2vx62 = (sJowARcXwM.o0000Oo0 * BsUTWEAMAI2) + this.Wja3o2vx62;
            this.DxDJysLV5r.OooO0O0(sJowARcXwM, z);
            if (z) {
                sJowARcXwM.eyd3OXAZgV(this);
            }
            if (this.DxDJysLV5r.R7N8DF4OVS() == 0) {
                this.BsUTWEAMAI = true;
                dxDJysLV5r.HISPj7KHQ7 = true;
            }
        }
    }

    public SJowARcXwM Wja3o2vx62(boolean[] zArr) {
        return R7N8DF4OVS(zArr, (SJowARcXwM) null);
    }

    public final void cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        SJowARcXwM sJowARcXwM2 = this.HISPj7KHQ7;
        if (sJowARcXwM2 != null) {
            this.DxDJysLV5r.OooO00o(sJowARcXwM2, -1.0f);
            this.HISPj7KHQ7.o0000OOO = -1;
            this.HISPj7KHQ7 = null;
        }
        float OooO0O0 = this.DxDJysLV5r.OooO0O0(sJowARcXwM, true) * -1.0f;
        this.HISPj7KHQ7 = sJowARcXwM;
        if (OooO0O0 != 1.0f) {
            this.Wja3o2vx62 /= OooO0O0;
            this.DxDJysLV5r.DxDJysLV5r(OooO0O0);
        }
    }

    public void clear() {
        this.DxDJysLV5r.Wja3o2vx62();
        this.HISPj7KHQ7 = null;
        this.Wja3o2vx62 = 0.0f;
    }

    public final void eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, int i) {
        this.DxDJysLV5r.OooO00o(dxDJysLV5r.OooO00o(i), 1.0f);
        this.DxDJysLV5r.OooO00o(dxDJysLV5r.OooO00o(i), -1.0f);
    }

    public boolean isEmpty() {
        return this.HISPj7KHQ7 == null && this.Wja3o2vx62 == 0.0f && this.DxDJysLV5r.R7N8DF4OVS() == 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0047, code lost:
        r7 = r10.DxDJysLV5r.SJowARcXwM(r4);
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r10 = this;
            oOOO0O0O.o000O0.SJowARcXwM r0 = r10.HISPj7KHQ7
            if (r0 != 0) goto L_0x0007
            java.lang.String r0 = "0"
            goto L_0x0017
        L_0x0007:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            oOOO0O0O.o000O0.SJowARcXwM r1 = r10.HISPj7KHQ7
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0017:
            java.lang.String r1 = " = "
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r0, r1)
            float r1 = r10.Wja3o2vx62
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0035
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r0)
            float r1 = r10.Wja3o2vx62
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r3
            goto L_0x0036
        L_0x0035:
            r1 = r4
        L_0x0036:
            oOOO0O0O.o000O0.HISPj7KHQ7 r5 = r10.DxDJysLV5r
            int r5 = r5.R7N8DF4OVS()
        L_0x003c:
            if (r4 >= r5) goto L_0x009c
            oOOO0O0O.o000O0.HISPj7KHQ7 r6 = r10.DxDJysLV5r
            oOOO0O0O.o000O0.SJowARcXwM r6 = r6.cWbN6pumKk(r4)
            if (r6 != 0) goto L_0x0047
            goto L_0x0099
        L_0x0047:
            oOOO0O0O.o000O0.HISPj7KHQ7 r7 = r10.DxDJysLV5r
            float r7 = r7.SJowARcXwM(r4)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L_0x0052
            goto L_0x0099
        L_0x0052:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0066
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0076
            java.lang.String r1 = "- "
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r0, r1)
        L_0x0064:
            float r7 = r7 * r9
            goto L_0x0076
        L_0x0066:
            if (r8 <= 0) goto L_0x006f
            java.lang.String r1 = " + "
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r0, r1)
            goto L_0x0076
        L_0x006f:
            java.lang.String r1 = " - "
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r0, r1)
            goto L_0x0064
        L_0x0076:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0081
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r0, r6)
            goto L_0x0098
        L_0x0081:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L_0x0098:
            r1 = r3
        L_0x0099:
            int r4 = r4 + 1
            goto L_0x003c
        L_0x009c:
            if (r1 != 0) goto L_0x00a4
            java.lang.String r1 = "0.0"
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r0, r1)
        L_0x00a4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0.Wja3o2vx62.toString():java.lang.String");
    }
}
