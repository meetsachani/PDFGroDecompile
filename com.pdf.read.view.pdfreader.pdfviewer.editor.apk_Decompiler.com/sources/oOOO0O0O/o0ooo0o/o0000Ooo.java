package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class o0000Ooo implements C4143OooO0O0 {
    private static final C4184OoooOoO EMPTY_MEDIA_ITEM;
    private static final Object FAKE_WINDOW_UID = new Object();
    private static final int FIELD_DEFAULT_POSITION_US = 9;
    private static final int FIELD_DURATION_US = 10;
    private static final int FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS = 4;
    private static final int FIELD_FIRST_PERIOD_INDEX = 11;
    private static final int FIELD_IS_DYNAMIC = 6;
    private static final int FIELD_IS_PLACEHOLDER = 8;
    private static final int FIELD_IS_SEEKABLE = 5;
    private static final int FIELD_LAST_PERIOD_INDEX = 12;
    private static final int FIELD_LIVE_CONFIGURATION = 7;
    private static final int FIELD_MEDIA_ITEM = 1;
    private static final int FIELD_POSITION_IN_FIRST_PERIOD_US = 13;
    private static final int FIELD_PRESENTATION_START_TIME_MS = 2;
    private static final int FIELD_WINDOW_START_TIME_MS = 3;
    public static final Object o000O000 = new Object();
    public long o000;
    public Object o0000OO;
    public Object o0000OO0 = o000O000;
    public C4184OoooOoO o0000OOO = EMPTY_MEDIA_ITEM;
    public Object o0000OOo;
    public long o0000Oo;
    public long o0000Oo0;
    public long o0000OoO;
    public C4179OoooO0O o0000o;
    public boolean o0000o0;
    public boolean o0000o0O;
    public boolean o0000o0o;
    public boolean o0000oO0;
    public long o0000oOO;
    public long o0000oOo;
    public int o0000oo0;
    public int o0000ooO;

    static {
        C4173Oooo0o0 oooo0o0 = new C4173Oooo0o0();
        oooo0o0.DxDJysLV5r("com.google.android.exoplayer2.Timeline");
        oooo0o0.cWbN6pumKk(Uri.EMPTY);
        EMPTY_MEDIA_ITEM = oooo0o0.HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r1v19, types: [oOOO0O0O.o0OOo0O.OooO0O0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0OOo0O.o0000Ooo HISPj7KHQ7(android.os.Bundle r26) {
        /*
            r0 = r26
            r1 = 1
            r2 = 36
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            android.os.Bundle r1 = r0.getBundle(r1)
            r3 = 0
            if (r1 == 0) goto L_0x001a
            oOOO0O0O.o0OO00oo.HISPj7KHQ7 r4 = oOOO0O0O.o0OOo0O.C4184OoooOoO.o0000OoO
            oOOO0O0O.o0OOo0O.OooO0O0 r1 = r4.eyd3OXAZgV(r1)
            oOOO0O0O.o0OOo0O.OoooOoO r1 = (oOOO0O0O.o0OOo0O.C4184OoooOoO) r1
            r6 = r1
            goto L_0x001b
        L_0x001a:
            r6 = r3
        L_0x001b:
            r1 = 2
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r8 = r0.getLong(r1, r4)
            r1 = 3
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            long r10 = r0.getLong(r1, r4)
            r1 = 4
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            long r12 = r0.getLong(r1, r4)
            r1 = 5
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            r7 = 0
            boolean r14 = r0.getBoolean(r1, r7)
            r1 = 6
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            boolean r15 = r0.getBoolean(r1, r7)
            r1 = 7
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            android.os.Bundle r1 = r0.getBundle(r1)
            if (r1 == 0) goto L_0x0062
            oOOO0O0O.o0OO00oo.HISPj7KHQ7 r3 = oOOO0O0O.o0OOo0O.C4179OoooO0O.o0000OoO
            oOOO0O0O.o0OOo0O.OooO0O0 r1 = r3.eyd3OXAZgV(r1)
            r3 = r1
            oOOO0O0O.o0OOo0O.OoooO0O r3 = (oOOO0O0O.o0OOo0O.C4179OoooO0O) r3
        L_0x0062:
            r16 = r3
            r1 = 8
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            boolean r1 = r0.getBoolean(r1, r7)
            r3 = 9
            java.lang.String r3 = java.lang.Integer.toString(r3, r2)
            r17 = r8
            r7 = 0
            long r19 = r0.getLong(r3, r7)
            r3 = 10
            java.lang.String r3 = java.lang.Integer.toString(r3, r2)
            long r21 = r0.getLong(r3, r4)
            r3 = 11
            java.lang.String r3 = java.lang.Integer.toString(r3, r2)
            r4 = 0
            int r3 = r0.getInt(r3, r4)
            r5 = 12
            java.lang.String r5 = java.lang.Integer.toString(r5, r2)
            int r25 = r0.getInt(r5, r4)
            r4 = 13
            java.lang.String r2 = java.lang.Integer.toString(r4, r2)
            long r23 = r0.getLong(r2, r7)
            oOOO0O0O.o0OOo0O.o0000Ooo r0 = new oOOO0O0O.o0OOo0O.o0000Ooo
            r4 = r0
            r0.<init>()
            java.lang.Object r5 = FAKE_WINDOW_UID
            r7 = 0
            r8 = r17
            r17 = r19
            r19 = r21
            r21 = r3
            r22 = r25
            r4.eyd3OXAZgV(r5, r6, r7, r8, r10, r12, r14, r15, r16, r17, r19, r21, r22, r23)
            r0.o0000oO0 = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.o0000Ooo.HISPj7KHQ7(android.os.Bundle):oOOO0O0O.o0OOo0O.o0000Ooo");
    }

    public final Bundle DxDJysLV5r() {
        Bundle bundle = new Bundle();
        bundle.putBundle(Integer.toString(1, 36), this.o0000OOO.toBundle());
        bundle.putLong(Integer.toString(2, 36), this.o0000Oo0);
        bundle.putLong(Integer.toString(3, 36), this.o0000Oo);
        bundle.putLong(Integer.toString(4, 36), this.o0000OoO);
        bundle.putBoolean(Integer.toString(5, 36), this.o0000o0);
        bundle.putBoolean(Integer.toString(6, 36), this.o0000o0O);
        C4179OoooO0O ooooO0O = this.o0000o;
        if (ooooO0O != null) {
            bundle.putBundle(Integer.toString(7, 36), ooooO0O.toBundle());
        }
        bundle.putBoolean(Integer.toString(8, 36), this.o0000oO0);
        bundle.putLong(Integer.toString(9, 36), this.o0000oOO);
        bundle.putLong(Integer.toString(10, 36), this.o0000oOo);
        bundle.putInt(Integer.toString(11, 36), this.o0000oo0);
        bundle.putInt(Integer.toString(12, 36), this.o0000ooO);
        bundle.putLong(Integer.toString(13, 36), this.o000);
        return bundle;
    }

    public final boolean Wja3o2vx62() {
        C3607eyd3OXAZgV.OooO0Oo(this.o0000o0o == (this.o0000o != null));
        return this.o0000o != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (o0000Ooo.class.equals(obj.getClass())) {
                o0000Ooo o0000ooo = (o0000Ooo) obj;
                return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, o0000ooo.o0000OO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, o0000ooo.o0000OOO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOo, o0000ooo.o0000OOo) && C4650Oooo0o0.HISPj7KHQ7(this.o0000o, o0000ooo.o0000o) && this.o0000Oo0 == o0000ooo.o0000Oo0 && this.o0000Oo == o0000ooo.o0000Oo && this.o0000OoO == o0000ooo.o0000OoO && this.o0000o0 == o0000ooo.o0000o0 && this.o0000o0O == o0000ooo.o0000o0O && this.o0000oO0 == o0000ooo.o0000oO0 && this.o0000oOO == o0000ooo.o0000oOO && this.o0000oOo == o0000ooo.o0000oOo && this.o0000oo0 == o0000ooo.o0000oo0 && this.o0000ooO == o0000ooo.o0000ooO && this.o000 == o0000ooo.o000;
            }
        }
        return false;
    }

    public final void eyd3OXAZgV(Object obj, C4184OoooOoO ooooOoO, Object obj2, long j, long j2, long j3, boolean z, boolean z2, C4179OoooO0O ooooO0O, long j4, long j5, int i, int i2, long j6) {
        C4180OoooOO0 ooooOO0;
        C4184OoooOoO ooooOoO2 = ooooOoO;
        C4179OoooO0O ooooO0O2 = ooooO0O;
        this.o0000OO0 = obj;
        this.o0000OOO = ooooOoO2 != null ? ooooOoO2 : EMPTY_MEDIA_ITEM;
        this.o0000OO = (ooooOoO2 == null || (ooooOO0 = ooooOoO2.o0000OO) == null) ? null : ooooOO0.cWbN6pumKk;
        this.o0000OOo = obj2;
        this.o0000Oo0 = j;
        this.o0000Oo = j2;
        this.o0000OoO = j3;
        this.o0000o0 = z;
        this.o0000o0O = z2;
        this.o0000o0o = ooooO0O2 != null;
        this.o0000o = ooooO0O2;
        this.o0000oOO = j4;
        this.o0000oOo = j5;
        this.o0000oo0 = i;
        this.o0000ooO = i2;
        this.o000 = j6;
        this.o0000oO0 = false;
    }

    public final int hashCode() {
        int hashCode = (this.o0000OOO.hashCode() + ((this.o0000OO0.hashCode() + Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE) * 31)) * 31;
        Object obj = this.o0000OOo;
        int i = 0;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C4179OoooO0O ooooO0O = this.o0000o;
        if (ooooO0O != null) {
            i = ooooO0O.hashCode();
        }
        long j = this.o0000Oo0;
        long j2 = this.o0000Oo;
        long j3 = this.o0000OoO;
        long j4 = this.o0000oOO;
        long j5 = this.o0000oOo;
        long j6 = this.o000;
        return ((((((((((((((((((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.o0000o0 ? 1 : 0)) * 31) + (this.o0000o0O ? 1 : 0)) * 31) + (this.o0000oO0 ? 1 : 0)) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.o0000oo0) * 31) + this.o0000ooO) * 31) + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final Bundle toBundle() {
        return DxDJysLV5r();
    }
}
