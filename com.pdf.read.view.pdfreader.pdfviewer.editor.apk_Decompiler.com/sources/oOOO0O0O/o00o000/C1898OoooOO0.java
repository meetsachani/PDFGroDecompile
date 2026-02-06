package oOOO0O0O.o00O000;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O000.OoooOO0  reason: case insensitive filesystem */
public abstract class C1898OoooOO0 {
    private static final String FIELD_PERIODS = Integer.toString(1, 36);
    private static final String FIELD_SHUFFLED_WINDOW_INDICES = Integer.toString(2, 36);
    private static final String FIELD_WINDOWS = Integer.toString(0, 36);
    public static final C1895OoooO0 HISPj7KHQ7 = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00O000.OoooO0, java.lang.Object] */
    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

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

    public final int DxDJysLV5r(int i, C1897OoooO0O ooooO0O, C1894OoooO ooooO, int i2, boolean z) {
        int i3 = cWbN6pumKk(i, ooooO0O, false).eyd3OXAZgV;
        if (OooO0o0(i3, ooooO, 0).OooO0o != i) {
            return i + 1;
        }
        int BsUTWEAMAI = BsUTWEAMAI(i3, i2, z);
        if (BsUTWEAMAI == -1) {
            return -1;
        }
        return OooO0o0(BsUTWEAMAI, ooooO, 0).OooO0o0;
    }

    public int HISPj7KHQ7(boolean z) {
        return OooO0oo() ? -1 : 0;
    }

    public final Pair OooO00o(C1894OoooO ooooO, C1897OoooO0O ooooO0O, int i, long j) {
        Pair OooO0O0 = OooO0O0(ooooO, ooooO0O, i, j, 0);
        OooO0O0.getClass();
        return OooO0O0;
    }

    public final Pair OooO0O0(C1894OoooO ooooO, C1897OoooO0O ooooO0O, int i, long j, long j2) {
        C8253OooO0Oo.OooOO0(i, OooO0oO());
        OooO0o0(i, ooooO, j2);
        if (j == C.TIME_UNSET) {
            j = ooooO.OooO0OO;
            if (j == C.TIME_UNSET) {
                return null;
            }
        }
        int i2 = ooooO.OooO0o0;
        cWbN6pumKk(i2, ooooO0O, false);
        while (i2 < ooooO.OooO0o && ooooO0O.BsUTWEAMAI != j) {
            int i3 = i2 + 1;
            if (cWbN6pumKk(i3, ooooO0O, false).BsUTWEAMAI > j) {
                break;
            }
            i2 = i3;
        }
        cWbN6pumKk(i2, ooooO0O, true);
        long j3 = j - ooooO0O.BsUTWEAMAI;
        long j4 = ooooO0O.DxDJysLV5r;
        if (j4 != C.TIME_UNSET) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0, j3);
        Object obj = ooooO0O.Wja3o2vx62;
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

    public final void OooO0o(int i, C1894OoooO ooooO) {
        OooO0o0(i, ooooO, 0);
    }

    public abstract C1894OoooO OooO0o0(int i, C1894OoooO ooooO, long j);

    public abstract int OooO0oO();

    public final boolean OooO0oo() {
        return OooO0oO() == 0;
    }

    public abstract int OyIbF7L6XB();

    public final C1897OoooO0O R7N8DF4OVS(int i, C1897OoooO0O ooooO0O) {
        return cWbN6pumKk(i, ooooO0O, false);
    }

    public C1897OoooO0O SJowARcXwM(Object obj, C1897OoooO0O ooooO0O) {
        return cWbN6pumKk(Wja3o2vx62(obj), ooooO0O, true);
    }

    public abstract int Wja3o2vx62(Object obj);

    public abstract C1897OoooO0O cWbN6pumKk(int i, C1897OoooO0O ooooO0O, boolean z);

    public final boolean equals(Object obj) {
        int eyd3OXAZgV;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1898OoooOO0)) {
            return false;
        }
        C1898OoooOO0 ooooOO0 = (C1898OoooOO0) obj;
        if (ooooOO0.OooO0oO() != OooO0oO() || ooooOO0.OyIbF7L6XB() != OyIbF7L6XB()) {
            return false;
        }
        C1894OoooO ooooO = new C1894OoooO();
        C1897OoooO0O ooooO0O = new C1897OoooO0O();
        C1894OoooO ooooO2 = new C1894OoooO();
        C1897OoooO0O ooooO0O2 = new C1897OoooO0O();
        for (int i = 0; i < OooO0oO(); i++) {
            if (!OooO0o0(i, ooooO, 0).equals(ooooOO0.OooO0o0(i, ooooO2, 0))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < OyIbF7L6XB(); i2++) {
            if (!cWbN6pumKk(i2, ooooO0O, true).equals(ooooOO0.cWbN6pumKk(i2, ooooO0O2, true))) {
                return false;
            }
        }
        int HISPj7KHQ72 = HISPj7KHQ7(true);
        if (HISPj7KHQ72 != ooooOO0.HISPj7KHQ7(true) || (eyd3OXAZgV = eyd3OXAZgV(true)) != ooooOO0.eyd3OXAZgV(true)) {
            return false;
        }
        while (HISPj7KHQ72 != eyd3OXAZgV) {
            int BsUTWEAMAI = BsUTWEAMAI(HISPj7KHQ72, 0, true);
            if (BsUTWEAMAI != ooooOO0.BsUTWEAMAI(HISPj7KHQ72, 0, true)) {
                return false;
            }
            HISPj7KHQ72 = BsUTWEAMAI;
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
        C1894OoooO ooooO = new C1894OoooO();
        C1897OoooO0O ooooO0O = new C1897OoooO0O();
        int OooO0oO = OooO0oO() + Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE;
        for (int i = 0; i < OooO0oO(); i++) {
            OooO0oO = (OooO0oO * 31) + OooO0o0(i, ooooO, 0).hashCode();
        }
        int OyIbF7L6XB = OyIbF7L6XB() + (OooO0oO * 31);
        for (int i2 = 0; i2 < OyIbF7L6XB(); i2++) {
            OyIbF7L6XB = (OyIbF7L6XB * 31) + cWbN6pumKk(i2, ooooO0O, true).hashCode();
        }
        int HISPj7KHQ72 = HISPj7KHQ7(true);
        while (HISPj7KHQ72 != -1) {
            OyIbF7L6XB = (OyIbF7L6XB * 31) + HISPj7KHQ72;
            HISPj7KHQ72 = BsUTWEAMAI(HISPj7KHQ72, 0, true);
        }
        return OyIbF7L6XB;
    }
}
