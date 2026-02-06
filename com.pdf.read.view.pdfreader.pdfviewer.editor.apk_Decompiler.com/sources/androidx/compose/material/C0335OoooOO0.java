package androidx.compose.material;

import androidx.compose.foundation.layout.BsUTWEAMAI;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.Wja3o2vx62;
import androidx.compose.ui.platform.C0348OooO0Oo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000Oo.Oooo000;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.material.OoooOO0  reason: case insensitive filesystem */
public final class C0335OoooOO0 {
    private static final float DividerThickness = ((float) 1);
    public static final C0335OoooOO0 HISPj7KHQ7 = new Object();
    private static final float IndicatorHeight = ((float) 2);
    private static final float ScrollableTabRowPadding = ((float) 52);

    public static OooO0O0 BsUTWEAMAI(C2614o0OoOo0 o0oooo0) {
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        C8255OooO0o0.OooOOO0(o0oooo0, "currentTabPosition");
        return Wja3o2vx62.HISPj7KHQ7(oyIbF7L6XB, C0348OooO0Oo.eyd3OXAZgV() ? new TabRowDefaults$tabIndicatorOffset$$inlined$debugInspectorInfo$1(o0oooo0) : C0348OooO0Oo.HISPj7KHQ7(), new TabRowDefaults$tabIndicatorOffset$2(o0oooo0));
    }

    public static float DxDJysLV5r() {
        return ScrollableTabRowPadding;
    }

    public static float eyd3OXAZgV() {
        return IndicatorHeight;
    }

    public final void HISPj7KHQ7(float f, int i, int i2, long j, OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk) {
        int i3;
        OooO0O0 oooO0O02;
        float f2;
        long j2;
        long j3;
        float f3;
        float f4;
        OooO0O0 oooO0O03;
        int i4;
        int i5 = i;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(910934799);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i5 | 6;
            oooO0O02 = oooO0O0;
        } else if ((i5 & 14) == 0) {
            oooO0O02 = oooO0O0;
            i3 = (dxDJysLV5r.OooO0oO(oooO0O02) ? 4 : 2) | i5;
        } else {
            oooO0O02 = oooO0O0;
            i3 = i5;
        }
        if ((i5 & 112) == 0) {
            if ((i2 & 2) == 0) {
                f2 = f;
                if (dxDJysLV5r.OooO0Oo(f2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                f2 = f;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            f2 = f;
        }
        if ((i5 & 896) == 0) {
            j2 = j;
            i3 |= ((i2 & 4) != 0 || !dxDJysLV5r.OooO0o(j2)) ? 128 : 256;
        } else {
            j2 = j;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else {
            if ((i5 & 7168) == 0) {
                i3 |= dxDJysLV5r.OooO0oO(this) ? 2048 : 1024;
            }
        }
        if ((i3 & 5851) != 1170 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o00O0O();
            if ((i5 & 1) == 0 || dxDJysLV5r.Oooo0oO()) {
                oooO0O03 = i6 != 0 ? OyIbF7L6XB.o0000OO0 : oooO0O02;
                if ((i2 & 2) != 0) {
                    f4 = DividerThickness;
                    i3 &= -113;
                } else {
                    f4 = f2;
                }
                if ((i2 & 4) != 0) {
                    j3 = OooOO0O.OyIbF7L6XB(((OooOO0O) dxDJysLV5r.OooOOOO(OooOO0O.HISPj7KHQ7())).OooO0oo(), 0.12f);
                    i3 &= -897;
                    dxDJysLV5r.OooOoO0();
                    OooOOO.HISPj7KHQ7(f4, 0.0f, (i3 & 14) | ((i3 >> 3) & 112) | ((i3 << 3) & 896), 8, j3, oooO0O03, dxDJysLV5r);
                    f3 = f4;
                    oooO0O02 = oooO0O03;
                }
            } else {
                dxDJysLV5r.o0OoOo0();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                oooO0O03 = oooO0O02;
                f4 = f2;
            }
            j3 = j2;
            dxDJysLV5r.OooOoO0();
            OooOOO.HISPj7KHQ7(f4, 0.0f, (i3 & 14) | ((i3 >> 3) & 112) | ((i3 << 3) & 896), 8, j3, oooO0O03, dxDJysLV5r);
            f3 = f4;
            oooO0O02 = oooO0O03;
        } else {
            dxDJysLV5r.o0OoOo0();
            f3 = f2;
            j3 = j2;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new TabRowDefaults$Divider$1(this, oooO0O02, f3, j3, i, i2));
        }
    }

    public final void Wja3o2vx62(float f, int i, int i2, long j, OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk) {
        int i3;
        OooO0O0 oooO0O02;
        float f2;
        long j2;
        long j3;
        float f3;
        float f4;
        OooO0O0 oooO0O03;
        int i4;
        int i5 = i;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1499002201);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i5 | 6;
            oooO0O02 = oooO0O0;
        } else if ((i5 & 14) == 0) {
            oooO0O02 = oooO0O0;
            i3 = (dxDJysLV5r.OooO0oO(oooO0O02) ? 4 : 2) | i5;
        } else {
            oooO0O02 = oooO0O0;
            i3 = i5;
        }
        if ((i5 & 112) == 0) {
            if ((i2 & 2) == 0) {
                f2 = f;
                if (dxDJysLV5r.OooO0Oo(f)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                f2 = f;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            f2 = f;
        }
        if ((i5 & 896) == 0) {
            j2 = j;
            i3 |= ((i2 & 4) != 0 || !dxDJysLV5r.OooO0o(j2)) ? 128 : 256;
        } else {
            j2 = j;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else {
            if ((i5 & 7168) == 0) {
                i3 |= dxDJysLV5r.OooO0oO(this) ? 2048 : 1024;
            }
        }
        if ((i3 & 5851) != 1170 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o00O0O();
            if ((i5 & 1) == 0 || dxDJysLV5r.Oooo0oO()) {
                oooO0O03 = i6 != 0 ? OyIbF7L6XB.o0000OO0 : oooO0O02;
                f4 = (i2 & 2) != 0 ? IndicatorHeight : f2;
                if ((i2 & 4) != 0) {
                    j2 = ((OooOO0O) dxDJysLV5r.OooOOOO(OooOO0O.HISPj7KHQ7())).OooO0oo();
                }
            } else {
                dxDJysLV5r.o0OoOo0();
                oooO0O03 = oooO0O02;
                f4 = f2;
            }
            dxDJysLV5r.OooOoO0();
            BsUTWEAMAI.HISPj7KHQ7(C4651Wja3o2vx62.OooO0OO(OooO.cWbN6pumKk(OooO.R7N8DF4OVS(oooO0O03), f4), j2, Oooo000.HISPj7KHQ7()), dxDJysLV5r, 0);
            f3 = f4;
            j3 = j2;
            oooO0O02 = oooO0O03;
        } else {
            dxDJysLV5r.o0OoOo0();
            f3 = f2;
            j3 = j2;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new TabRowDefaults$Indicator$1(this, oooO0O02, f3, j3, i, i2));
        }
    }
}
