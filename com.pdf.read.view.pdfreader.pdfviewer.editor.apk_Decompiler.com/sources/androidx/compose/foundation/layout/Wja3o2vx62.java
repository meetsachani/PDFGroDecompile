package androidx.compose.foundation.layout;

import oOOO0O0O.OooooOo.C0944BsUTWEAMAI;
import oOOO0O0O.OooooOo.C0945DxDJysLV5r;
import oOOO0O0O.OooooOo.C0948OooO00o;
import oOOO0O0O.OooooOo.C0949OooO0O0;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0991OyIbF7L6XB;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.OooooOo.C0993SJowARcXwM;
import oOOO0O0O.OooooOo.C0995cWbN6pumKk;
import oOOO0O0O.OooooOo.C0996eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public abstract class Wja3o2vx62 {
    private static final C0950OooO0OO Bottom = new C0996eyd3OXAZgV(0);
    private static final C0995cWbN6pumKk Center = new C0945DxDJysLV5r();
    private static final C0992R7N8DF4OVS End = new C0944BsUTWEAMAI(0);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C0995cWbN6pumKk SpaceAround = new C0993SJowARcXwM();
    private static final C0995cWbN6pumKk SpaceBetween = new C0991OyIbF7L6XB();
    private static final C0995cWbN6pumKk SpaceEvenly = new C0948OooO00o();
    private static final C0992R7N8DF4OVS Start = new C0944BsUTWEAMAI(1);
    private static final C0950OooO0OO Top = new C0996eyd3OXAZgV(1);

    public static C0992R7N8DF4OVS BsUTWEAMAI() {
        return Start;
    }

    public static C0995cWbN6pumKk DxDJysLV5r() {
        return SpaceBetween;
    }

    public static C0950OooO0OO HISPj7KHQ7() {
        return Bottom;
    }

    public static void OooO00o(int i, int[] iArr, int[] iArr2, boolean z) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = (iArr.length == 0) ^ true ? ((float) (i - i3)) / ((float) iArr.length) : 0.0f;
        float f = length / ((float) 2);
        if (!z) {
            int length2 = iArr.length;
            int i5 = 0;
            while (i2 < length2) {
                int i6 = iArr[i2];
                iArr2[i5] = C8275HISPj7KHQ7.OoooOO0(f);
                f += ((float) i6) + length;
                i2++;
                i5++;
            }
            return;
        }
        for (int length3 = iArr.length - 1; -1 < length3; length3--) {
            int i7 = iArr[length3];
            iArr2[length3] = C8275HISPj7KHQ7.OoooOO0(f);
            f += ((float) i7) + length;
        }
    }

    public static void OooO0O0(int i, int[] iArr, int[] iArr2, boolean z) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = 0.0f;
        float length = iArr.length > 1 ? ((float) (i - i3)) / ((float) (iArr.length - 1)) : 0.0f;
        if (!z) {
            int length2 = iArr.length;
            int i5 = 0;
            while (i2 < length2) {
                int i6 = iArr[i2];
                iArr2[i5] = C8275HISPj7KHQ7.OoooOO0(f);
                f += ((float) i6) + length;
                i2++;
                i5++;
            }
            return;
        }
        for (int length3 = iArr.length - 1; -1 < length3; length3--) {
            int i7 = iArr[length3];
            iArr2[length3] = C8275HISPj7KHQ7.OoooOO0(f);
            f += ((float) i7) + length;
        }
    }

    public static void OooO0OO(int i, int[] iArr, int[] iArr2, boolean z) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = ((float) (i - i3)) / ((float) (iArr.length + 1));
        if (!z) {
            int length2 = iArr.length;
            float f = length;
            int i5 = 0;
            while (i2 < length2) {
                int i6 = iArr[i2];
                iArr2[i5] = C8275HISPj7KHQ7.OoooOO0(f);
                f += ((float) i6) + length;
                i2++;
                i5++;
            }
            return;
        }
        float f2 = length;
        for (int length3 = iArr.length - 1; -1 < length3; length3--) {
            int i7 = iArr[length3];
            iArr2[length3] = C8275HISPj7KHQ7.OoooOO0(f2);
            f2 += ((float) i7) + length;
        }
    }

    public static C0949OooO0O0 OooO0Oo(float f) {
        return new C0949OooO0O0(f, Arrangement$spacedBy$1.INSTANCE);
    }

    public static void OyIbF7L6XB(int i, int[] iArr, int[] iArr2, boolean z) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int i5 = i - i3;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i2 < length) {
                int i7 = iArr[i2];
                iArr2[i6] = i5;
                i5 += i7;
                i2++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 < length2) {
                int i8 = iArr[length2];
                iArr2[length2] = i5;
                i5 += i8;
            } else {
                return;
            }
        }
    }

    public static C0950OooO0OO R7N8DF4OVS() {
        return Top;
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2, boolean z) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        int i = 0;
        if (!z) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = iArr[i];
                iArr2[i2] = i3;
                i3 += i4;
                i++;
                i2++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 < length2) {
                int i5 = iArr[length2];
                iArr2[length2] = i;
                i += i5;
            } else {
                return;
            }
        }
    }

    public static C0995cWbN6pumKk Wja3o2vx62() {
        return Center;
    }

    public static void cWbN6pumKk(int i, int[] iArr, int[] iArr2, boolean z) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = ((float) (i - i3)) / ((float) 2);
        if (!z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = C8275HISPj7KHQ7.OoooOO0(f);
                f += (float) i6;
                i2++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 < length2) {
                int i7 = iArr[length2];
                iArr2[length2] = C8275HISPj7KHQ7.OoooOO0(f);
                f += (float) i7;
            } else {
                return;
            }
        }
    }

    public static C0992R7N8DF4OVS eyd3OXAZgV() {
        return End;
    }
}
