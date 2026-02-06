package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4626HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo0O.o00000oO  reason: case insensitive filesystem */
public abstract class C4204o00000oO implements C4143OooO0O0 {
    private static final int FIELD_PERIODS = 1;
    private static final int FIELD_SHUFFLED_WINDOW_INDICES = 2;
    private static final int FIELD_WINDOWS = 0;
    public static final C4202o00000Oo o0000OO0 = new Object();

    public int BsUTWEAMAI(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 == 2) {
                return i == eyd3OXAZgV(z) ? HISPj7KHQ7(z) : i + 1;
            }
            throw new IllegalStateException();
        } else if (i == eyd3OXAZgV(z)) {
            return -1;
        } else {
            return i + 1;
        }
    }

    public final int DxDJysLV5r(int i, C4203o00000o0 o00000o0, o0000Ooo o0000ooo, int i2, boolean z) {
        int i3 = cWbN6pumKk(i, o00000o0, false).o0000OOO;
        if (OooO0o0(i3, o0000ooo, 0).o0000ooO != i) {
            return i + 1;
        }
        int BsUTWEAMAI = BsUTWEAMAI(i3, i2, z);
        if (BsUTWEAMAI == -1) {
            return -1;
        }
        return OooO0o0(BsUTWEAMAI, o0000ooo, 0).o0000oo0;
    }

    public int HISPj7KHQ7(boolean z) {
        return OooO0oo() ? -1 : 0;
    }

    public final Pair OooO00o(o0000Ooo o0000ooo, C4203o00000o0 o00000o0, int i, long j) {
        Pair OooO0O0 = OooO0O0(o0000ooo, o00000o0, i, j, 0);
        OooO0O0.getClass();
        return OooO0O0;
    }

    public final Pair OooO0O0(o0000Ooo o0000ooo, C4203o00000o0 o00000o0, int i, long j, long j2) {
        C3607eyd3OXAZgV.OooO0OO(i, OooO0oO());
        OooO0o0(i, o0000ooo, j2);
        if (j == C.TIME_UNSET) {
            j = o0000ooo.o0000oOO;
            if (j == C.TIME_UNSET) {
                return null;
            }
        }
        int i2 = o0000ooo.o0000oo0;
        cWbN6pumKk(i2, o00000o0, false);
        while (i2 < o0000ooo.o0000ooO && o00000o0.o0000Oo0 != j) {
            int i3 = i2 + 1;
            if (cWbN6pumKk(i3, o00000o0, false).o0000Oo0 > j) {
                break;
            }
            i2 = i3;
        }
        cWbN6pumKk(i2, o00000o0, true);
        long j3 = j - o00000o0.o0000Oo0;
        long j4 = o00000o0.o0000OOo;
        if (j4 != C.TIME_UNSET) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0, j3);
        Object obj = o00000o0.o0000OO;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int OooO0OO(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 == 2) {
                return i == HISPj7KHQ7(z) ? eyd3OXAZgV(z) : i - 1;
            }
            throw new IllegalStateException();
        } else if (i == HISPj7KHQ7(z)) {
            return -1;
        } else {
            return i - 1;
        }
    }

    public abstract Object OooO0Oo(int i);

    public final void OooO0o(int i, o0000Ooo o0000ooo) {
        OooO0o0(i, o0000ooo, 0);
    }

    public abstract o0000Ooo OooO0o0(int i, o0000Ooo o0000ooo, long j);

    public abstract int OooO0oO();

    public final boolean OooO0oo() {
        return OooO0oO() == 0;
    }

    public abstract int OyIbF7L6XB();

    public final C4203o00000o0 R7N8DF4OVS(int i, C4203o00000o0 o00000o0) {
        return cWbN6pumKk(i, o00000o0, false);
    }

    public C4203o00000o0 SJowARcXwM(Object obj, C4203o00000o0 o00000o0) {
        return cWbN6pumKk(Wja3o2vx62(obj), o00000o0, true);
    }

    public abstract int Wja3o2vx62(Object obj);

    public abstract C4203o00000o0 cWbN6pumKk(int i, C4203o00000o0 o00000o0, boolean z);

    public final boolean equals(Object obj) {
        int eyd3OXAZgV;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4204o00000oO)) {
            return false;
        }
        C4204o00000oO o00000oo = (C4204o00000oO) obj;
        if (o00000oo.OooO0oO() != OooO0oO() || o00000oo.OyIbF7L6XB() != OyIbF7L6XB()) {
            return false;
        }
        o0000Ooo o0000ooo = new o0000Ooo();
        C4203o00000o0 o00000o0 = new C4203o00000o0();
        o0000Ooo o0000ooo2 = new o0000Ooo();
        C4203o00000o0 o00000o02 = new C4203o00000o0();
        for (int i = 0; i < OooO0oO(); i++) {
            if (!OooO0o0(i, o0000ooo, 0).equals(o00000oo.OooO0o0(i, o0000ooo2, 0))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < OyIbF7L6XB(); i2++) {
            if (!cWbN6pumKk(i2, o00000o0, true).equals(o00000oo.cWbN6pumKk(i2, o00000o02, true))) {
                return false;
            }
        }
        int HISPj7KHQ7 = HISPj7KHQ7(true);
        if (HISPj7KHQ7 != o00000oo.HISPj7KHQ7(true) || (eyd3OXAZgV = eyd3OXAZgV(true)) != o00000oo.eyd3OXAZgV(true)) {
            return false;
        }
        while (HISPj7KHQ7 != eyd3OXAZgV) {
            int BsUTWEAMAI = BsUTWEAMAI(HISPj7KHQ7, 0, true);
            if (BsUTWEAMAI != o00000oo.BsUTWEAMAI(HISPj7KHQ7, 0, true)) {
                return false;
            }
            HISPj7KHQ7 = BsUTWEAMAI;
        }
        return true;
    }

    public int eyd3OXAZgV(boolean z) {
        if (OooO0oo()) {
            return -1;
        }
        return OooO0oO() - 1;
    }

    public final int hashCode() {
        o0000Ooo o0000ooo = new o0000Ooo();
        C4203o00000o0 o00000o0 = new C4203o00000o0();
        int OooO0oO = OooO0oO() + Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE;
        for (int i = 0; i < OooO0oO(); i++) {
            OooO0oO = (OooO0oO * 31) + OooO0o0(i, o0000ooo, 0).hashCode();
        }
        int OyIbF7L6XB = OyIbF7L6XB() + (OooO0oO * 31);
        for (int i2 = 0; i2 < OyIbF7L6XB(); i2++) {
            OyIbF7L6XB = (OyIbF7L6XB * 31) + cWbN6pumKk(i2, o00000o0, true).hashCode();
        }
        int HISPj7KHQ7 = HISPj7KHQ7(true);
        while (HISPj7KHQ7 != -1) {
            OyIbF7L6XB = (OyIbF7L6XB * 31) + HISPj7KHQ7;
            HISPj7KHQ7 = BsUTWEAMAI(HISPj7KHQ7, 0, true);
        }
        return OyIbF7L6XB;
    }

    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int OooO0oO = OooO0oO();
        o0000Ooo o0000ooo = new o0000Ooo();
        for (int i = 0; i < OooO0oO; i++) {
            arrayList.add(OooO0o0(i, o0000ooo, 0).DxDJysLV5r());
        }
        ArrayList arrayList2 = new ArrayList();
        int OyIbF7L6XB = OyIbF7L6XB();
        C4203o00000o0 o00000o0 = new C4203o00000o0();
        for (int i2 = 0; i2 < OyIbF7L6XB; i2++) {
            arrayList2.add(cWbN6pumKk(i2, o00000o0, false).toBundle());
        }
        int[] iArr = new int[OooO0oO];
        if (OooO0oO > 0) {
            iArr[0] = HISPj7KHQ7(true);
        }
        for (int i3 = 1; i3 < OooO0oO; i3++) {
            iArr[i3] = BsUTWEAMAI(iArr[i3 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        C4626HISPj7KHQ7.HISPj7KHQ7(bundle, Integer.toString(0, 36), new C4195OyIbF7L6XB(arrayList));
        C4626HISPj7KHQ7.HISPj7KHQ7(bundle, Integer.toString(1, 36), new C4195OyIbF7L6XB(arrayList2));
        bundle.putIntArray(Integer.toString(2, 36), iArr);
        return bundle;
    }
}
