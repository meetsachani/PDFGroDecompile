package oOOO0O0O.o00O000;

import android.net.Uri;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OoooO  reason: case insensitive filesystem */
public final class C1894OoooO {
    private static final Object FAKE_WINDOW_UID = new Object();
    private static final String FIELD_DEFAULT_POSITION_US = Integer.toString(9, 36);
    private static final String FIELD_DURATION_US = Integer.toString(10, 36);
    private static final String FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS = Integer.toString(4, 36);
    private static final String FIELD_FIRST_PERIOD_INDEX = Integer.toString(11, 36);
    private static final String FIELD_IS_DYNAMIC = Integer.toString(6, 36);
    private static final String FIELD_IS_PLACEHOLDER = Integer.toString(8, 36);
    private static final String FIELD_IS_SEEKABLE = Integer.toString(5, 36);
    private static final String FIELD_LAST_PERIOD_INDEX = Integer.toString(12, 36);
    private static final String FIELD_LIVE_CONFIGURATION = Integer.toString(7, 36);
    private static final String FIELD_MEDIA_ITEM = Integer.toString(1, 36);
    private static final String FIELD_POSITION_IN_FIRST_PERIOD_US = Integer.toString(13, 36);
    private static final String FIELD_PRESENTATION_START_TIME_MS = Integer.toString(2, 36);
    private static final String FIELD_WINDOW_START_TIME_MS = Integer.toString(3, 36);
    public static final Object OooO0oo = new Object();
    private static final C1881OooOoo PLACEHOLDER_MEDIA_ITEM;
    public long BsUTWEAMAI;
    public Object DxDJysLV5r;
    public Object HISPj7KHQ7 = OooO0oo;
    public C1876OooOo0O OooO00o;
    public boolean OooO0O0;
    public long OooO0OO;
    public long OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public long OooO0oO;
    public boolean OyIbF7L6XB;
    public long R7N8DF4OVS;
    public boolean SJowARcXwM;
    public Object Wja3o2vx62;
    public long cWbN6pumKk;
    public C1881OooOoo eyd3OXAZgV = PLACEHOLDER_MEDIA_ITEM;

    static {
        OooOOOO oooOOOO = new OooOOOO();
        oooOOOO.eyd3OXAZgV("androidx.media3.common.Timeline");
        oooOOOO.R7N8DF4OVS(Uri.EMPTY);
        PLACEHOLDER_MEDIA_ITEM = oooOOOO.HISPj7KHQ7();
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public final boolean HISPj7KHQ7() {
        return this.OooO00o != null;
    }

    public final void Wja3o2vx62(C1881OooOoo oooOoo, Object obj, long j, long j2, long j3, boolean z, boolean z2, C1876OooOo0O oooOo0O, long j4, long j5, long j6) {
        C1877OooOo0o oooOo0o;
        C1881OooOoo oooOoo2 = oooOoo;
        this.HISPj7KHQ7 = OooO0oo;
        this.eyd3OXAZgV = oooOoo2 != null ? oooOoo2 : PLACEHOLDER_MEDIA_ITEM;
        this.Wja3o2vx62 = (oooOoo2 == null || (oooOo0o = oooOoo2.Wja3o2vx62) == null) ? null : oooOo0o.cWbN6pumKk;
        this.DxDJysLV5r = obj;
        this.BsUTWEAMAI = j;
        this.R7N8DF4OVS = j2;
        this.cWbN6pumKk = j3;
        this.SJowARcXwM = z;
        this.OyIbF7L6XB = z2;
        this.OooO00o = oooOo0O;
        this.OooO0OO = j4;
        this.OooO0Oo = j5;
        this.OooO0o0 = 0;
        this.OooO0o = 0;
        this.OooO0oO = j6;
        this.OooO0O0 = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (C1894OoooO.class.equals(obj.getClass())) {
                C1894OoooO ooooO = (C1894OoooO) obj;
                return C1919OooOo0o.HISPj7KHQ7(this.HISPj7KHQ7, ooooO.HISPj7KHQ7) && C1919OooOo0o.HISPj7KHQ7(this.eyd3OXAZgV, ooooO.eyd3OXAZgV) && C1919OooOo0o.HISPj7KHQ7(this.DxDJysLV5r, ooooO.DxDJysLV5r) && C1919OooOo0o.HISPj7KHQ7(this.OooO00o, ooooO.OooO00o) && this.BsUTWEAMAI == ooooO.BsUTWEAMAI && this.R7N8DF4OVS == ooooO.R7N8DF4OVS && this.cWbN6pumKk == ooooO.cWbN6pumKk && this.SJowARcXwM == ooooO.SJowARcXwM && this.OyIbF7L6XB == ooooO.OyIbF7L6XB && this.OooO0O0 == ooooO.OooO0O0 && this.OooO0OO == ooooO.OooO0OO && this.OooO0Oo == ooooO.OooO0Oo && this.OooO0o0 == ooooO.OooO0o0 && this.OooO0o == ooooO.OooO0o && this.OooO0oO == ooooO.OooO0oO;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.eyd3OXAZgV.hashCode() + ((this.HISPj7KHQ7.hashCode() + Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE) * 31)) * 31;
        Object obj = this.DxDJysLV5r;
        int i = 0;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C1876OooOo0O oooOo0O = this.OooO00o;
        if (oooOo0O != null) {
            i = oooOo0O.hashCode();
        }
        long j = this.BsUTWEAMAI;
        long j2 = this.R7N8DF4OVS;
        long j3 = this.cWbN6pumKk;
        long j4 = this.OooO0OO;
        long j5 = this.OooO0Oo;
        long j6 = this.OooO0oO;
        return ((((((((((((((((((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.SJowARcXwM ? 1 : 0)) * 31) + (this.OyIbF7L6XB ? 1 : 0)) * 31) + (this.OooO0O0 ? 1 : 0)) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.OooO0o0) * 31) + this.OooO0o) * 31) + ((int) (j6 ^ (j6 >>> 32)));
    }
}
