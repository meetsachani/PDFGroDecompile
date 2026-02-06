package oOOO0O0O.o00O000;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OoooO0O  reason: case insensitive filesystem */
public final class C1897OoooO0O {
    private static final String FIELD_AD_PLAYBACK_STATE = Integer.toString(4, 36);
    private static final String FIELD_DURATION_US = Integer.toString(1, 36);
    private static final String FIELD_PLACEHOLDER = Integer.toString(3, 36);
    private static final String FIELD_POSITION_IN_WINDOW_US = Integer.toString(2, 36);
    private static final String FIELD_WINDOW_INDEX = Integer.toString(0, 36);
    public long BsUTWEAMAI;
    public long DxDJysLV5r;
    public Object HISPj7KHQ7;
    public boolean R7N8DF4OVS;
    public Object Wja3o2vx62;
    private Wja3o2vx62 adPlaybackState = Wja3o2vx62.R7N8DF4OVS;
    public int eyd3OXAZgV;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public final int BsUTWEAMAI(long j) {
        Wja3o2vx62 wja3o2vx62 = this.adPlaybackState;
        long j2 = this.DxDJysLV5r;
        int i = wja3o2vx62.Wja3o2vx62 - 1;
        int i2 = i - (wja3o2vx62.Wja3o2vx62(i) ? 1 : 0);
        while (i2 >= 0 && j != Long.MIN_VALUE) {
            HISPj7KHQ7 HISPj7KHQ72 = wja3o2vx62.HISPj7KHQ7(i2);
            long j3 = HISPj7KHQ72.HISPj7KHQ7;
            if (j3 != Long.MIN_VALUE) {
                if (j >= j3) {
                    break;
                }
            } else if (j2 != C.TIME_UNSET && ((!HISPj7KHQ72.OyIbF7L6XB || HISPj7KHQ72.Wja3o2vx62 != -1) && j >= j2)) {
                break;
            }
            i2--;
        }
        if (i2 >= 0) {
            HISPj7KHQ7 HISPj7KHQ73 = wja3o2vx62.HISPj7KHQ7(i2);
            int i3 = HISPj7KHQ73.Wja3o2vx62;
            if (i3 == -1) {
                return i2;
            }
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = HISPj7KHQ73.R7N8DF4OVS[i4];
                if (i5 == 0 || i5 == 1) {
                    return i2;
                }
            }
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
        r5 = r0.HISPj7KHQ7(r1);
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int DxDJysLV5r(long r10) {
        /*
            r9 = this;
            oOOO0O0O.o00O000.Wja3o2vx62 r0 = r9.adPlaybackState
            long r1 = r9.DxDJysLV5r
            r0.getClass()
            r3 = -9223372036854775808
            int r5 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            r6 = -1
            if (r5 == 0) goto L_0x004b
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x001c
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x001c
            goto L_0x004b
        L_0x001c:
            int r1 = r0.BsUTWEAMAI
        L_0x001e:
            int r2 = r0.Wja3o2vx62
            if (r1 >= r2) goto L_0x0048
            oOOO0O0O.o00O000.HISPj7KHQ7 r5 = r0.HISPj7KHQ7(r1)
            long r7 = r5.HISPj7KHQ7
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0036
            oOOO0O0O.o00O000.HISPj7KHQ7 r5 = r0.HISPj7KHQ7(r1)
            long r7 = r5.HISPj7KHQ7
            int r5 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r5 <= 0) goto L_0x0045
        L_0x0036:
            oOOO0O0O.o00O000.HISPj7KHQ7 r5 = r0.HISPj7KHQ7(r1)
            int r7 = r5.Wja3o2vx62
            if (r7 == r6) goto L_0x0048
            int r5 = r5.HISPj7KHQ7(r6)
            if (r5 >= r7) goto L_0x0045
            goto L_0x0048
        L_0x0045:
            int r1 = r1 + 1
            goto L_0x001e
        L_0x0048:
            if (r1 >= r2) goto L_0x004b
            r6 = r1
        L_0x004b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O000.C1897OoooO0O.DxDJysLV5r(long):int");
    }

    public final int HISPj7KHQ7(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).Wja3o2vx62;
    }

    public final int OooO00o(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).HISPj7KHQ7(-1);
    }

    public final int OooO0O0(int i, int i2) {
        return this.adPlaybackState.HISPj7KHQ7(i).HISPj7KHQ7(i2);
    }

    public final long OooO0OO() {
        return this.BsUTWEAMAI;
    }

    public final int OooO0Oo() {
        return this.adPlaybackState.BsUTWEAMAI;
    }

    public final boolean OooO0o(int i) {
        Wja3o2vx62 wja3o2vx62 = this.adPlaybackState;
        return i == wja3o2vx62.Wja3o2vx62 - 1 && wja3o2vx62.Wja3o2vx62(i);
    }

    public final boolean OooO0o0(int i) {
        boolean z;
        HISPj7KHQ7 HISPj7KHQ72 = this.adPlaybackState.HISPj7KHQ7(i);
        int i2 = HISPj7KHQ72.Wja3o2vx62;
        if (i2 != -1) {
            z = false;
            int i3 = 0;
            while (true) {
                if (i3 < i2) {
                    int i4 = HISPj7KHQ72.R7N8DF4OVS[i3];
                    if (i4 == 0 || i4 == 1) {
                        break;
                    }
                    i3++;
                } else {
                    break;
                }
            }
        }
        z = true;
        return !z;
    }

    public final boolean OooO0oO(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).OyIbF7L6XB;
    }

    public final void OooO0oo(Object obj, Object obj2, int i, long j, long j2, Wja3o2vx62 wja3o2vx62, boolean z) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
        this.eyd3OXAZgV = i;
        this.DxDJysLV5r = j;
        this.BsUTWEAMAI = j2;
        this.adPlaybackState = wja3o2vx62;
        this.R7N8DF4OVS = z;
    }

    public final long OyIbF7L6XB(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).SJowARcXwM;
    }

    public final long R7N8DF4OVS(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).HISPj7KHQ7;
    }

    public final int SJowARcXwM(int i, int i2) {
        HISPj7KHQ7 HISPj7KHQ72 = this.adPlaybackState.HISPj7KHQ7(i);
        if (HISPj7KHQ72.Wja3o2vx62 != -1) {
            return HISPj7KHQ72.R7N8DF4OVS[i2];
        }
        return 0;
    }

    public final long Wja3o2vx62(int i, int i2) {
        HISPj7KHQ7 HISPj7KHQ72 = this.adPlaybackState.HISPj7KHQ7(i);
        return HISPj7KHQ72.Wja3o2vx62 != -1 ? HISPj7KHQ72.cWbN6pumKk[i2] : C.TIME_UNSET;
    }

    public final long cWbN6pumKk() {
        return this.adPlaybackState.eyd3OXAZgV;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (C1897OoooO0O.class.equals(obj.getClass())) {
                C1897OoooO0O ooooO0O = (C1897OoooO0O) obj;
                return C1919OooOo0o.HISPj7KHQ7(this.HISPj7KHQ7, ooooO0O.HISPj7KHQ7) && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62, ooooO0O.Wja3o2vx62) && this.eyd3OXAZgV == ooooO0O.eyd3OXAZgV && this.DxDJysLV5r == ooooO0O.DxDJysLV5r && this.BsUTWEAMAI == ooooO0O.BsUTWEAMAI && this.R7N8DF4OVS == ooooO0O.R7N8DF4OVS && C1919OooOo0o.HISPj7KHQ7(this.adPlaybackState, ooooO0O.adPlaybackState);
            }
        }
        return false;
    }

    public final int eyd3OXAZgV() {
        return this.adPlaybackState.Wja3o2vx62;
    }

    public final int hashCode() {
        Object obj = this.HISPj7KHQ7;
        int i = 0;
        int hashCode = (Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.Wja3o2vx62;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        long j = this.DxDJysLV5r;
        long j2 = this.BsUTWEAMAI;
        return this.adPlaybackState.hashCode() + ((((((((((hashCode + i) * 31) + this.eyd3OXAZgV) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.R7N8DF4OVS ? 1 : 0)) * 31);
    }
}
