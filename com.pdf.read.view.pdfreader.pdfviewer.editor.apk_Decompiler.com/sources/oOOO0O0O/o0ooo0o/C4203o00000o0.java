package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0ooO0O0.C4868HISPj7KHQ7;
import oOOO0O0O.o0ooO0O0.C4869Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OOo0O.o00000o0  reason: case insensitive filesystem */
public final class C4203o00000o0 implements C4143OooO0O0 {
    private static final int FIELD_AD_PLAYBACK_STATE = 4;
    private static final int FIELD_DURATION_US = 1;
    private static final int FIELD_PLACEHOLDER = 3;
    private static final int FIELD_POSITION_IN_WINDOW_US = 2;
    private static final int FIELD_WINDOW_INDEX = 0;
    private C4869Wja3o2vx62 adPlaybackState = C4869Wja3o2vx62.o0000Oo;
    public Object o0000OO;
    public Object o0000OO0;
    public int o0000OOO;
    public long o0000OOo;
    public boolean o0000Oo;
    public long o0000Oo0;

    public final int BsUTWEAMAI(long j) {
        C4869Wja3o2vx62 wja3o2vx62 = this.adPlaybackState;
        long j2 = this.o0000OOo;
        int i = wja3o2vx62.o0000OO - 1;
        while (i >= 0 && j != Long.MIN_VALUE) {
            long j3 = wja3o2vx62.HISPj7KHQ7(i).o0000OO0;
            if (j3 != Long.MIN_VALUE) {
                if (j >= j3) {
                    break;
                }
            } else if (j2 != C.TIME_UNSET && j >= j2) {
                break;
            }
            i--;
        }
        if (i >= 0) {
            C4868HISPj7KHQ7 HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7(i);
            int i2 = HISPj7KHQ7.o0000OO;
            if (i2 == -1) {
                return i;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = HISPj7KHQ7.o0000Oo0[i3];
                if (i4 == 0 || i4 == 1) {
                    return i;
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
            oOOO0O0O.o0ooO0O0.Wja3o2vx62 r0 = r9.adPlaybackState
            long r1 = r9.o0000OOo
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
            int r1 = r0.o0000Oo0
        L_0x001e:
            int r2 = r0.o0000OO
            if (r1 >= r2) goto L_0x0048
            oOOO0O0O.o0ooO0O0.HISPj7KHQ7 r5 = r0.HISPj7KHQ7(r1)
            long r7 = r5.o0000OO0
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0036
            oOOO0O0O.o0ooO0O0.HISPj7KHQ7 r5 = r0.HISPj7KHQ7(r1)
            long r7 = r5.o0000OO0
            int r5 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r5 <= 0) goto L_0x0045
        L_0x0036:
            oOOO0O0O.o0ooO0O0.HISPj7KHQ7 r5 = r0.HISPj7KHQ7(r1)
            int r7 = r5.o0000OO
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.C4203o00000o0.DxDJysLV5r(long):int");
    }

    public final int HISPj7KHQ7(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).o0000OO;
    }

    public final int OooO00o(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).HISPj7KHQ7(-1);
    }

    public final int OooO0O0(int i, int i2) {
        return this.adPlaybackState.HISPj7KHQ7(i).HISPj7KHQ7(i2);
    }

    public final long OooO0OO() {
        return this.o0000Oo0;
    }

    public final int OooO0Oo() {
        return this.adPlaybackState.o0000Oo0;
    }

    public final boolean OooO0o(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).o0000o0;
    }

    public final boolean OooO0o0(int i) {
        boolean z;
        C4868HISPj7KHQ7 HISPj7KHQ7 = this.adPlaybackState.HISPj7KHQ7(i);
        int i2 = HISPj7KHQ7.o0000OO;
        if (i2 != -1) {
            z = false;
            int i3 = 0;
            while (true) {
                if (i3 < i2) {
                    int i4 = HISPj7KHQ7.o0000Oo0[i3];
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

    public final void OooO0oO(Object obj, Object obj2, int i, long j, long j2, C4869Wja3o2vx62 wja3o2vx62, boolean z) {
        this.o0000OO0 = obj;
        this.o0000OO = obj2;
        this.o0000OOO = i;
        this.o0000OOo = j;
        this.o0000Oo0 = j2;
        this.adPlaybackState = wja3o2vx62;
        this.o0000Oo = z;
    }

    public final long OyIbF7L6XB(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).o0000OoO;
    }

    public final long R7N8DF4OVS(int i) {
        return this.adPlaybackState.HISPj7KHQ7(i).o0000OO0;
    }

    public final int SJowARcXwM(int i, int i2) {
        C4868HISPj7KHQ7 HISPj7KHQ7 = this.adPlaybackState.HISPj7KHQ7(i);
        if (HISPj7KHQ7.o0000OO != -1) {
            return HISPj7KHQ7.o0000Oo0[i2];
        }
        return 0;
    }

    public final long Wja3o2vx62(int i, int i2) {
        C4868HISPj7KHQ7 HISPj7KHQ7 = this.adPlaybackState.HISPj7KHQ7(i);
        return HISPj7KHQ7.o0000OO != -1 ? HISPj7KHQ7.o0000Oo[i2] : C.TIME_UNSET;
    }

    public final long cWbN6pumKk() {
        return this.adPlaybackState.o0000OOO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (C4203o00000o0.class.equals(obj.getClass())) {
                C4203o00000o0 o00000o0 = (C4203o00000o0) obj;
                return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, o00000o0.o0000OO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, o00000o0.o0000OO) && this.o0000OOO == o00000o0.o0000OOO && this.o0000OOo == o00000o0.o0000OOo && this.o0000Oo0 == o00000o0.o0000Oo0 && this.o0000Oo == o00000o0.o0000Oo && C4650Oooo0o0.HISPj7KHQ7(this.adPlaybackState, o00000o0.adPlaybackState);
            }
        }
        return false;
    }

    public final int eyd3OXAZgV() {
        return this.adPlaybackState.o0000OO;
    }

    public final int hashCode() {
        Object obj = this.o0000OO0;
        int i = 0;
        int hashCode = (Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.o0000OO;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        long j = this.o0000OOo;
        long j2 = this.o0000Oo0;
        return this.adPlaybackState.hashCode() + ((((((((((hashCode + i) * 31) + this.o0000OOO) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.o0000Oo ? 1 : 0)) * 31);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), this.o0000OOO);
        bundle.putLong(Integer.toString(1, 36), this.o0000OOo);
        bundle.putLong(Integer.toString(2, 36), this.o0000Oo0);
        bundle.putBoolean(Integer.toString(3, 36), this.o0000Oo);
        bundle.putBundle(Integer.toString(4, 36), this.adPlaybackState.toBundle());
        return bundle;
    }
}
