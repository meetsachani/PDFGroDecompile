package oOOO0O0O.o00O00o0;

import android.util.Pair;
import androidx.media3.exoplayer.HISPj7KHQ7;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.gamingservices.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.OooO0O0;
import oOOO0O0O.o00O00O.OooOo00;
import oOOO0O0O.o00O00o.C1937HISPj7KHQ7;
import oOOO0O0O.o00O0OO0.C2089OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.OoooO0O  reason: case insensitive filesystem */
public final class C1991OoooO0O {
    private static final int MAXIMUM_BUFFER_AHEAD_PERIODS = 100;
    private final C1937HISPj7KHQ7 analyticsCollector;
    private final OooO0O0 analyticsCollectorHandler;
    private int length;
    private C1990OoooO00 loading;
    private final C1979Oooo mediaPeriodHolderFactory;
    private long nextWindowSequenceNumber;
    private Object oldFrontPeriodUid;
    private long oldFrontPeriodWindowSequenceNumber;
    private final C1897OoooO0O period = new C1897OoooO0O();
    private C1990OoooO00 playing;
    private OooOOO preloadConfiguration;
    private List<C1990OoooO00> preloadPriorityList = new ArrayList();
    private C1990OoooO00 reading;
    private int repeatMode;
    private boolean shuffleModeEnabled;
    private final C1894OoooO window = new C1894OoooO();

    public C1991OoooO0O(C1937HISPj7KHQ7 hISPj7KHQ7, OooOo00 oooOo00, Wja3o2vx62 wja3o2vx62, OooOOO oooOOO) {
        this.analyticsCollector = hISPj7KHQ7;
        this.analyticsCollectorHandler = oooOo00;
        this.mediaPeriodHolderFactory = wja3o2vx62;
        this.preloadConfiguration = oooOOO;
    }

    public static C2091OooOoO0 OooOOOO(C1898OoooOO0 ooooOO0, Object obj, long j, long j2, C1894OoooO ooooO, C1897OoooO0O ooooO0O) {
        C1898OoooOO0 ooooOO02 = ooooOO0;
        long j3 = j;
        C1894OoooO ooooO2 = ooooO;
        Object obj2 = obj;
        C1897OoooO0O ooooO0O2 = ooooO0O;
        ooooOO0.SJowARcXwM(obj2, ooooO0O2);
        ooooOO0.OooO0o(ooooO0O2.eyd3OXAZgV, ooooO2);
        int Wja3o2vx62 = ooooOO0.Wja3o2vx62(obj);
        Object obj3 = obj2;
        while (true) {
            int eyd3OXAZgV = ooooO0O.eyd3OXAZgV();
            if (eyd3OXAZgV == 0) {
                break;
            }
            if ((eyd3OXAZgV == 1 && ooooO0O2.OooO0o(0)) || !ooooO0O2.OooO0oO(ooooO0O.OooO0Oo())) {
                break;
            }
            long j4 = 0;
            if (ooooO0O2.BsUTWEAMAI(0) != -1) {
                break;
            }
            if (ooooO0O2.DxDJysLV5r != 0) {
                int i = eyd3OXAZgV - (ooooO0O2.OooO0o(eyd3OXAZgV + -1) ? 2 : 1);
                for (int i2 = 0; i2 <= i; i2++) {
                    j4 += ooooO0O2.OyIbF7L6XB(i2);
                }
                if (ooooO0O2.DxDJysLV5r > j4) {
                    break;
                }
            }
            if (Wja3o2vx62 > ooooO2.OooO0o) {
                break;
            }
            ooooOO0.cWbN6pumKk(Wja3o2vx62, ooooO0O2, true);
            obj3 = ooooO0O2.Wja3o2vx62;
            obj3.getClass();
            Wja3o2vx62++;
        }
        ooooOO0.SJowARcXwM(obj3, ooooO0O2);
        int BsUTWEAMAI = ooooO0O2.BsUTWEAMAI(j3);
        if (BsUTWEAMAI == -1) {
            return new C2091OooOoO0(obj3, j2, ooooO0O2.DxDJysLV5r(j3));
        }
        long j5 = j2;
        return new C2091OooOoO0(obj3, BsUTWEAMAI, ooooO0O2.OooO00o(BsUTWEAMAI), j2, -1);
    }

    public final C1990OoooO00 BsUTWEAMAI(C1989OoooO0 ooooO0) {
        C1990OoooO00 ooooO00;
        C1990OoooO00 ooooO002 = this.loading;
        long j = ooooO0.Wja3o2vx62;
        long SJowARcXwM = ooooO002 == null ? 1000000000000L : (ooooO002.SJowARcXwM() + this.loading.R7N8DF4OVS.BsUTWEAMAI) - j;
        int i = 0;
        while (true) {
            if (i >= this.preloadPriorityList.size()) {
                ooooO00 = null;
                break;
            }
            C1989OoooO0 ooooO02 = this.preloadPriorityList.get(i).R7N8DF4OVS;
            long j2 = ooooO02.BsUTWEAMAI;
            if ((j2 == C.TIME_UNSET || j2 == ooooO0.BsUTWEAMAI) && ooooO02.Wja3o2vx62 == j && ooooO02.HISPj7KHQ7.equals(ooooO0.HISPj7KHQ7)) {
                ooooO00 = this.preloadPriorityList.remove(i);
                break;
            }
            i++;
        }
        if (ooooO00 == null) {
            ooooO00 = HISPj7KHQ7.HISPj7KHQ7((HISPj7KHQ7) ((Wja3o2vx62) this.mediaPeriodHolderFactory).o0000OO, ooooO0, SJowARcXwM);
        } else {
            ooooO00.R7N8DF4OVS = ooooO0;
            ooooO00.OooO(SJowARcXwM);
        }
        C1990OoooO00 ooooO003 = this.loading;
        if (ooooO003 != null) {
            ooooO003.OooO0oo(ooooO00);
        } else {
            this.playing = ooooO00;
            this.reading = ooooO00;
        }
        this.oldFrontPeriodUid = null;
        this.loading = ooooO00;
        this.length++;
        OooOO0O();
        return ooooO00;
    }

    public final void DxDJysLV5r() {
        if (this.length != 0) {
            C1990OoooO00 ooooO00 = this.playing;
            C8253OooO0Oo.OooOOOO(ooooO00);
            this.oldFrontPeriodUid = ooooO00.Wja3o2vx62;
            this.oldFrontPeriodWindowSequenceNumber = ooooO00.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
            while (ooooO00 != null) {
                ooooO00.OooO0o();
                ooooO00 = ooooO00.cWbN6pumKk();
            }
            this.playing = null;
            this.loading = null;
            this.reading = null;
            this.length = 0;
            OooOO0O();
        }
    }

    public final boolean OooO(C1898OoooOO0 ooooOO0, C2091OooOoO0 oooOoO0) {
        if (!(!oooOoO0.Wja3o2vx62() && oooOoO0.BsUTWEAMAI == -1)) {
            return false;
        }
        C1897OoooO0O ooooO0O = this.period;
        Object obj = oooOoO0.HISPj7KHQ7;
        return ooooOO0.OooO0o0(ooooOO0.SJowARcXwM(obj, ooooO0O).eyd3OXAZgV, this.window, 0).OooO0o == ooooOO0.Wja3o2vx62(obj);
    }

    public final C1989OoooO0 OooO00o(C1898OoooOO0 ooooOO0, Object obj, int i, int i2, long j, long j2) {
        int i3 = i;
        int i4 = i2;
        C2091OooOoO0 oooOoO0 = new C2091OooOoO0(obj, i, i2, j2, -1);
        long Wja3o2vx62 = ooooOO0.SJowARcXwM(obj, this.period).Wja3o2vx62(i3, i4);
        long cWbN6pumKk = i4 == this.period.OooO00o(i3) ? this.period.cWbN6pumKk() : 0;
        return new C1989OoooO0(oooOoO0, (Wja3o2vx62 == C.TIME_UNSET || cWbN6pumKk < Wja3o2vx62) ? cWbN6pumKk : Math.max(0, Wja3o2vx62 - 1), j, C.TIME_UNSET, Wja3o2vx62, this.period.OooO0oO(i3), false, false, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0068 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00af  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00O00o0.C1989OoooO0 OooO0O0(oOOO0O0O.o00O000.C1898OoooOO0 r26, java.lang.Object r27, long r28, long r30, long r32) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r28
            oOOO0O0O.o00O000.OoooO0O r5 = r0.period
            r1.SJowARcXwM(r2, r5)
            oOOO0O0O.o00O000.OoooO0O r5 = r0.period
            int r5 = r5.DxDJysLV5r(r3)
            r6 = 0
            r7 = 1
            r8 = -1
            if (r5 == r8) goto L_0x0022
            oOOO0O0O.o00O000.OoooO0O r9 = r0.period
            boolean r9 = r9.OooO0o(r5)
            if (r9 == 0) goto L_0x0022
            r9 = r7
            goto L_0x0023
        L_0x0022:
            r9 = r6
        L_0x0023:
            if (r5 != r8) goto L_0x003b
            oOOO0O0O.o00O000.OoooO0O r10 = r0.period
            int r10 = r10.eyd3OXAZgV()
            if (r10 <= 0) goto L_0x005a
            oOOO0O0O.o00O000.OoooO0O r10 = r0.period
            int r11 = r10.OooO0Oo()
            boolean r10 = r10.OooO0oO(r11)
            if (r10 == 0) goto L_0x005a
            r10 = r7
            goto L_0x005b
        L_0x003b:
            oOOO0O0O.o00O000.OoooO0O r10 = r0.period
            boolean r10 = r10.OooO0oO(r5)
            if (r10 == 0) goto L_0x005a
            oOOO0O0O.o00O000.OoooO0O r10 = r0.period
            long r10 = r10.R7N8DF4OVS(r5)
            oOOO0O0O.o00O000.OoooO0O r12 = r0.period
            long r13 = r12.DxDJysLV5r
            int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r10 != 0) goto L_0x005a
            boolean r10 = r12.OooO0o0(r5)
            if (r10 == 0) goto L_0x005a
            r10 = r7
            r5 = r8
            goto L_0x005b
        L_0x005a:
            r10 = r6
        L_0x005b:
            oOOO0O0O.o00O0OO0.OooOoO0 r12 = new oOOO0O0O.o00O0OO0.OooOoO0
            r13 = r32
            r12.<init>(r2, r13, r5)
            boolean r2 = r12.Wja3o2vx62()
            if (r2 != 0) goto L_0x006c
            if (r5 != r8) goto L_0x006c
            r2 = r7
            goto L_0x006d
        L_0x006c:
            r2 = r6
        L_0x006d:
            boolean r23 = r0.OooO(r1, r12)
            boolean r24 = r0.OooO0oo(r1, r12, r2)
            if (r5 == r8) goto L_0x0084
            oOOO0O0O.o00O000.OoooO0O r1 = r0.period
            boolean r1 = r1.OooO0oO(r5)
            if (r1 == 0) goto L_0x0084
            if (r9 != 0) goto L_0x0084
            r21 = r7
            goto L_0x0086
        L_0x0084:
            r21 = r6
        L_0x0086:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == r8) goto L_0x0098
            if (r9 != 0) goto L_0x0098
            oOOO0O0O.o00O000.OoooO0O r1 = r0.period
            long r8 = r1.R7N8DF4OVS(r5)
        L_0x0095:
            r17 = r8
            goto L_0x00a1
        L_0x0098:
            if (r10 == 0) goto L_0x009f
            oOOO0O0O.o00O000.OoooO0O r1 = r0.period
            long r8 = r1.DxDJysLV5r
            goto L_0x0095
        L_0x009f:
            r17 = r13
        L_0x00a1:
            int r1 = (r17 > r13 ? 1 : (r17 == r13 ? 0 : -1))
            if (r1 == 0) goto L_0x00af
            r8 = -9223372036854775808
            int r1 = (r17 > r8 ? 1 : (r17 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x00ac
            goto L_0x00af
        L_0x00ac:
            r19 = r17
            goto L_0x00b5
        L_0x00af:
            oOOO0O0O.o00O000.OoooO0O r1 = r0.period
            long r8 = r1.DxDJysLV5r
            r19 = r8
        L_0x00b5:
            int r1 = (r19 > r13 ? 1 : (r19 == r13 ? 0 : -1))
            if (r1 == 0) goto L_0x00cb
            int r1 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r1 < 0) goto L_0x00cb
            if (r24 != 0) goto L_0x00c1
            if (r10 != 0) goto L_0x00c2
        L_0x00c1:
            r6 = r7
        L_0x00c2:
            long r3 = (long) r6
            long r3 = r19 - r3
            r5 = 0
            long r3 = java.lang.Math.max(r5, r3)
        L_0x00cb:
            r13 = r3
            oOOO0O0O.o00O00o0.OoooO0 r1 = new oOOO0O0O.o00O00o0.OoooO0
            r11 = r1
            r15 = r30
            r22 = r2
            r11.<init>(r12, r13, r15, r17, r19, r21, r22, r23, r24)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C1991OoooO0O.OooO0O0(oOOO0O0O.o00O000.OoooOO0, java.lang.Object, long, long, long):oOOO0O0O.o00O00o0.OoooO0");
    }

    public final long OooO0OO(C1898OoooOO0 ooooOO0, Object obj, int i) {
        ooooOO0.SJowARcXwM(obj, this.period);
        long R7N8DF4OVS = this.period.R7N8DF4OVS(i);
        return R7N8DF4OVS == Long.MIN_VALUE ? this.period.DxDJysLV5r : this.period.OyIbF7L6XB(i) + R7N8DF4OVS;
    }

    public final C1989OoooO0 OooO0Oo(long j, C2000OooooO0 oooooO0) {
        C1990OoooO00 ooooO00 = this.loading;
        if (ooooO00 != null) {
            return cWbN6pumKk(oooooO0.HISPj7KHQ7, ooooO00, j);
        }
        return OyIbF7L6XB(oooooO0.HISPj7KHQ7, oooooO0.Wja3o2vx62, oooooO0.eyd3OXAZgV, oooooO0.OooOO0);
    }

    public final C1990OoooO00 OooO0o() {
        return this.reading;
    }

    public final C1990OoooO00 OooO0o0() {
        return this.playing;
    }

    public final C1989OoooO0 OooO0oO(C1898OoooOO0 ooooOO0, C1989OoooO0 ooooO0) {
        C1898OoooOO0 ooooOO02 = ooooOO0;
        C1989OoooO0 ooooO02 = ooooO0;
        C2091OooOoO0 oooOoO0 = ooooO02.HISPj7KHQ7;
        boolean Wja3o2vx62 = oooOoO0.Wja3o2vx62();
        int i = oooOoO0.BsUTWEAMAI;
        boolean z = !Wja3o2vx62 && i == -1;
        boolean OooO = OooO(ooooOO02, oooOoO0);
        boolean OooO0oo = OooO0oo(ooooOO02, oooOoO0, z);
        ooooOO02.SJowARcXwM(ooooO02.HISPj7KHQ7.HISPj7KHQ7, this.period);
        long R7N8DF4OVS = (oooOoO0.Wja3o2vx62() || i == -1) ? -9223372036854775807L : this.period.R7N8DF4OVS(i);
        boolean Wja3o2vx622 = oooOoO0.Wja3o2vx62();
        int i2 = oooOoO0.Wja3o2vx62;
        return new C1989OoooO0(oooOoO0, ooooO02.Wja3o2vx62, ooooO02.eyd3OXAZgV, R7N8DF4OVS, Wja3o2vx622 ? this.period.Wja3o2vx62(i2, oooOoO0.eyd3OXAZgV) : (R7N8DF4OVS == C.TIME_UNSET || R7N8DF4OVS == Long.MIN_VALUE) ? this.period.DxDJysLV5r : R7N8DF4OVS, oooOoO0.Wja3o2vx62() ? this.period.OooO0oO(i2) : i != -1 && this.period.OooO0oO(i), z, OooO, OooO0oo);
    }

    public final boolean OooO0oo(C1898OoooOO0 ooooOO0, C2091OooOoO0 oooOoO0, boolean z) {
        int Wja3o2vx62 = ooooOO0.Wja3o2vx62(oooOoO0.HISPj7KHQ7);
        if (ooooOO0.OooO0o0(ooooOO0.cWbN6pumKk(Wja3o2vx62, this.period, false).eyd3OXAZgV, this.window, 0).OyIbF7L6XB) {
            return false;
        }
        return ooooOO0.DxDJysLV5r(Wja3o2vx62, this.period, this.window, this.repeatMode, this.shuffleModeEnabled) == -1 && z;
    }

    public final boolean OooOO0(C2089OooOo0o oooOo0o) {
        C1990OoooO00 ooooO00 = this.loading;
        return ooooO00 != null && ooooO00.HISPj7KHQ7 == oooOo0o;
    }

    public final void OooOO0O() {
        o00O0O builder = ImmutableList.builder();
        for (C1990OoooO00 ooooO00 = this.playing; ooooO00 != null; ooooO00 = ooooO00.cWbN6pumKk()) {
            builder.Ooooo0o(ooooO00.R7N8DF4OVS.HISPj7KHQ7);
        }
        C1990OoooO00 ooooO002 = this.reading;
        ((OooOo00) this.analyticsCollectorHandler).SJowARcXwM(new SJowARcXwM(this, 8, builder, ooooO002 == null ? null : ooooO002.R7N8DF4OVS.HISPj7KHQ7));
    }

    public final void OooOO0o(long j) {
        C1990OoooO00 ooooO00 = this.loading;
        if (ooooO00 != null) {
            ooooO00.OooO0o0(j);
        }
    }

    public final boolean OooOOO(C1990OoooO00 ooooO00) {
        C8253OooO0Oo.OooOOOO(ooooO00);
        boolean z = false;
        if (ooooO00.equals(this.loading)) {
            return false;
        }
        this.loading = ooooO00;
        while (ooooO00.cWbN6pumKk() != null) {
            ooooO00 = ooooO00.cWbN6pumKk();
            ooooO00.getClass();
            if (ooooO00 == this.reading) {
                this.reading = this.playing;
                z = true;
            }
            ooooO00.OooO0o();
            this.length--;
        }
        C1990OoooO00 ooooO002 = this.loading;
        ooooO002.getClass();
        ooooO002.OooO0oo((C1990OoooO00) null);
        OooOO0O();
        return z;
    }

    public final void OooOOO0() {
        if (!this.preloadPriorityList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.preloadPriorityList.size(); i++) {
                this.preloadPriorityList.get(i).OooO0o();
            }
            this.preloadPriorityList = arrayList;
        }
    }

    public final C2091OooOoO0 OooOOOo(C1898OoooOO0 ooooOO0, Object obj, long j) {
        long OooOOo0;
        int Wja3o2vx62;
        C1898OoooOO0 ooooOO02 = ooooOO0;
        Object obj2 = obj;
        int i = ooooOO0.SJowARcXwM(obj, this.period).eyd3OXAZgV;
        Object obj3 = this.oldFrontPeriodUid;
        if (obj3 == null || (Wja3o2vx62 = ooooOO0.Wja3o2vx62(obj3)) == -1 || ooooOO0.cWbN6pumKk(Wja3o2vx62, this.period, false).eyd3OXAZgV != i) {
            C1990OoooO00 ooooO00 = this.playing;
            while (true) {
                if (ooooO00 == null) {
                    C1990OoooO00 ooooO002 = this.playing;
                    while (true) {
                        if (ooooO002 != null) {
                            int Wja3o2vx622 = ooooOO0.Wja3o2vx62(ooooO002.Wja3o2vx62);
                            if (Wja3o2vx622 != -1 && ooooOO0.cWbN6pumKk(Wja3o2vx622, this.period, false).eyd3OXAZgV == i) {
                                OooOOo0 = ooooO002.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
                                break;
                            }
                            ooooO002 = ooooO002.cWbN6pumKk();
                        } else {
                            OooOOo0 = OooOOo0(obj);
                            if (OooOOo0 == -1) {
                                OooOOo0 = this.nextWindowSequenceNumber;
                                this.nextWindowSequenceNumber = 1 + OooOOo0;
                                if (this.playing == null) {
                                    this.oldFrontPeriodUid = obj2;
                                    this.oldFrontPeriodWindowSequenceNumber = OooOOo0;
                                }
                            }
                        }
                    }
                } else if (ooooO00.Wja3o2vx62.equals(obj)) {
                    OooOOo0 = ooooO00.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
                    break;
                } else {
                    ooooO00 = ooooO00.cWbN6pumKk();
                }
            }
        } else {
            OooOOo0 = this.oldFrontPeriodWindowSequenceNumber;
        }
        long j2 = OooOOo0;
        ooooOO0.SJowARcXwM(obj, this.period);
        ooooOO0.OooO0o(this.period.eyd3OXAZgV, this.window);
        boolean z = false;
        for (int Wja3o2vx623 = ooooOO0.Wja3o2vx62(obj); Wja3o2vx623 >= this.window.OooO0o0; Wja3o2vx623--) {
            boolean z2 = true;
            ooooOO0.cWbN6pumKk(Wja3o2vx623, this.period, true);
            if (this.period.eyd3OXAZgV() <= 0) {
                z2 = false;
            }
            z |= z2;
            C1897OoooO0O ooooO0O = this.period;
            if (ooooO0O.BsUTWEAMAI(ooooO0O.DxDJysLV5r) != -1) {
                obj2 = this.period.Wja3o2vx62;
                obj2.getClass();
            }
            if (z && (!z2 || this.period.DxDJysLV5r != 0)) {
                break;
            }
        }
        return OooOOOO(ooooOO0, obj2, j, j2, this.window, this.period);
    }

    public final boolean OooOOo() {
        C1990OoooO00 ooooO00 = this.loading;
        return ooooO00 == null || (!ooooO00.R7N8DF4OVS.OyIbF7L6XB && ooooO00.OooO0Oo() && this.loading.R7N8DF4OVS.BsUTWEAMAI != C.TIME_UNSET && this.length < 100);
    }

    public final long OooOOo0(Object obj) {
        for (int i = 0; i < this.preloadPriorityList.size(); i++) {
            C1990OoooO00 ooooO00 = this.preloadPriorityList.get(i);
            if (ooooO00.Wja3o2vx62.equals(obj)) {
                return ooooO00.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
            }
        }
        return -1;
    }

    public final boolean OooOOoo(C1898OoooOO0 ooooOO0) {
        C1990OoooO00 ooooO00 = this.playing;
        if (ooooO00 == null) {
            return true;
        }
        int Wja3o2vx62 = ooooOO0.Wja3o2vx62(ooooO00.Wja3o2vx62);
        while (true) {
            Wja3o2vx62 = ooooOO0.DxDJysLV5r(Wja3o2vx62, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
            while (true) {
                ooooO00.getClass();
                if (ooooO00.cWbN6pumKk() == null || ooooO00.R7N8DF4OVS.cWbN6pumKk) {
                    C1990OoooO00 cWbN6pumKk = ooooO00.cWbN6pumKk();
                } else {
                    ooooO00 = ooooO00.cWbN6pumKk();
                }
            }
            C1990OoooO00 cWbN6pumKk2 = ooooO00.cWbN6pumKk();
            if (Wja3o2vx62 == -1 || cWbN6pumKk2 == null || ooooOO0.Wja3o2vx62(cWbN6pumKk2.Wja3o2vx62) != Wja3o2vx62) {
                boolean OooOOO = OooOOO(ooooO00);
                ooooO00.R7N8DF4OVS = OooO0oO(ooooOO0, ooooO00.R7N8DF4OVS);
            } else {
                ooooO00 = cWbN6pumKk2;
            }
        }
        boolean OooOOO2 = OooOOO(ooooO00);
        ooooO00.R7N8DF4OVS = OooO0oO(ooooOO0, ooooO00.R7N8DF4OVS);
        return !OooOOO2;
    }

    public final boolean OooOo0(C1898OoooOO0 ooooOO0, long j, long j2) {
        C1989OoooO0 ooooO0;
        C1990OoooO00 ooooO00 = this.playing;
        C1990OoooO00 ooooO002 = null;
        while (ooooO00 != null) {
            C1989OoooO0 ooooO02 = ooooO00.R7N8DF4OVS;
            if (ooooO002 == null) {
                ooooO0 = OooO0oO(ooooOO0, ooooO02);
            } else {
                C1989OoooO0 cWbN6pumKk = cWbN6pumKk(ooooOO0, ooooO002, j);
                if (cWbN6pumKk == null) {
                    return !OooOOO(ooooO002);
                }
                if (ooooO02.Wja3o2vx62 != cWbN6pumKk.Wja3o2vx62 || !ooooO02.HISPj7KHQ7.equals(cWbN6pumKk.HISPj7KHQ7)) {
                    return !OooOOO(ooooO002);
                }
                ooooO0 = cWbN6pumKk;
            }
            ooooO00.R7N8DF4OVS = ooooO0.HISPj7KHQ7(ooooO02.eyd3OXAZgV);
            long j3 = ooooO02.BsUTWEAMAI;
            if (j3 != C.TIME_UNSET) {
                long j4 = ooooO0.BsUTWEAMAI;
                if (j3 != j4) {
                    ooooO00.OooOO0o();
                    return !OooOOO(ooooO00) && !(ooooO00 == this.reading && !ooooO00.R7N8DF4OVS.R7N8DF4OVS && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j4 > C.TIME_UNSET ? 1 : (j4 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : ooooO00.OooOO0O(j4)) ? 1 : (j2 == ((j4 > C.TIME_UNSET ? 1 : (j4 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : ooooO00.OooOO0O(j4)) ? 0 : -1)) >= 0));
                }
            }
            ooooO002 = ooooO00;
            ooooO00 = ooooO00.cWbN6pumKk();
        }
        return true;
    }

    public final void OooOo00(OooOOO oooOOO) {
        this.preloadConfiguration = oooOOO;
        oooOOO.getClass();
        OooOOO0();
    }

    public final boolean OooOo0O(C1898OoooOO0 ooooOO0, int i) {
        this.repeatMode = i;
        return OooOOoo(ooooOO0);
    }

    public final boolean OooOo0o(C1898OoooOO0 ooooOO0, boolean z) {
        this.shuffleModeEnabled = z;
        return OooOOoo(ooooOO0);
    }

    public final C1989OoooO0 OyIbF7L6XB(C1898OoooOO0 ooooOO0, C2091OooOoO0 oooOoO0, long j, long j2) {
        C2091OooOoO0 oooOoO02 = oooOoO0;
        C1898OoooOO0 ooooOO02 = ooooOO0;
        ooooOO0.SJowARcXwM(oooOoO02.HISPj7KHQ7, this.period);
        if (oooOoO0.Wja3o2vx62()) {
            return OooO00o(ooooOO0, oooOoO02.HISPj7KHQ7, oooOoO02.Wja3o2vx62, oooOoO02.eyd3OXAZgV, j, oooOoO02.DxDJysLV5r);
        }
        return OooO0O0(ooooOO0, oooOoO02.HISPj7KHQ7, j2, j, oooOoO02.DxDJysLV5r);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f2, code lost:
        if (r0 != false) goto L_0x00f4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00O00o0.C1989OoooO0 R7N8DF4OVS(oOOO0O0O.o00O000.C1898OoooOO0 r20, oOOO0O0O.o00O00o0.C1990OoooO00 r21, long r22) {
        /*
            r19 = this;
            r7 = r19
            r6 = r20
            r14 = r21
            oOOO0O0O.o00O00o0.OoooO0 r15 = r14.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r15.HISPj7KHQ7
            java.lang.Object r0 = r0.HISPj7KHQ7
            int r1 = r6.Wja3o2vx62(r0)
            oOOO0O0O.o00O000.OoooO0O r2 = r7.period
            oOOO0O0O.o00O000.OoooO r3 = r7.window
            int r4 = r7.repeatMode
            boolean r5 = r7.shuffleModeEnabled
            r0 = r20
            int r0 = r0.DxDJysLV5r(r1, r2, r3, r4, r5)
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L_0x0023
            return r2
        L_0x0023:
            oOOO0O0O.o00O000.OoooO0O r1 = r7.period
            r3 = 1
            oOOO0O0O.o00O000.OoooO0O r1 = r6.cWbN6pumKk(r0, r1, r3)
            int r11 = r1.eyd3OXAZgV
            oOOO0O0O.o00O000.OoooO0O r1 = r7.period
            java.lang.Object r1 = r1.Wja3o2vx62
            r1.getClass()
            oOOO0O0O.o00O0OO0.OooOoO0 r4 = r15.HISPj7KHQ7
            long r8 = r4.DxDJysLV5r
            oOOO0O0O.o00O000.OoooO r5 = r7.window
            r12 = 0
            oOOO0O0O.o00O000.OoooO r5 = r6.OooO0o0(r11, r5, r12)
            int r5 = r5.OooO0o0
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 != r0) goto L_0x009b
            oOOO0O0O.o00O000.OoooO r9 = r7.window
            oOOO0O0O.o00O000.OoooO0O r10 = r7.period
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r18 = r4
            r3 = r22
            long r3 = java.lang.Math.max(r12, r3)
            r8 = r20
            r12 = r0
            r0 = r15
            r14 = r3
            android.util.Pair r1 = r8.OooO0O0(r9, r10, r11, r12, r14)
            if (r1 != 0) goto L_0x0065
            return r2
        L_0x0065:
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r12 = r1.longValue()
            oOOO0O0O.o00O00o0.OoooO00 r1 = r21.cWbN6pumKk()
            if (r1 == 0) goto L_0x0089
            java.lang.Object r3 = r1.Wja3o2vx62
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L_0x0089
            oOOO0O0O.o00O00o0.OoooO0 r1 = r1.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r1.HISPj7KHQ7
            long r3 = r1.DxDJysLV5r
        L_0x0083:
            r9 = r2
            r1 = r12
            r12 = r3
            r3 = r16
            goto L_0x00a2
        L_0x0089:
            long r3 = r7.OooOOo0(r2)
            r8 = -1
            int r1 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x0083
            long r3 = r7.nextWindowSequenceNumber
            r8 = 1
            long r8 = r8 + r3
            r7.nextWindowSequenceNumber = r8
            goto L_0x0083
        L_0x009b:
            r18 = r4
            r0 = r15
            r3 = r12
            r12 = r8
            r9 = r1
            r1 = r3
        L_0x00a2:
            oOOO0O0O.o00O000.OoooO r14 = r7.window
            oOOO0O0O.o00O000.OoooO0O r15 = r7.period
            r8 = r20
            r10 = r1
            oOOO0O0O.o00O0OO0.OooOoO0 r8 = OooOOOO(r8, r9, r10, r12, r14, r15)
            int r9 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r9 == 0) goto L_0x00f0
            long r9 = r0.eyd3OXAZgV
            int r0 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r0 == 0) goto L_0x00f0
            r0 = r18
            java.lang.Object r0 = r0.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r11 = r7.period
            oOOO0O0O.o00O000.OoooO0O r0 = r6.SJowARcXwM(r0, r11)
            int r0 = r0.eyd3OXAZgV()
            oOOO0O0O.o00O000.OoooO0O r11 = r7.period
            int r11 = r11.OooO0Oo()
            if (r0 <= 0) goto L_0x00e6
            oOOO0O0O.o00O000.OoooO0O r12 = r7.period
            boolean r12 = r12.OooO0oO(r11)
            if (r12 == 0) goto L_0x00e6
            r5 = 1
            if (r0 > r5) goto L_0x00e4
            oOOO0O0O.o00O000.OoooO0O r0 = r7.period
            long r11 = r0.R7N8DF4OVS(r11)
            r13 = -9223372036854775808
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x00e6
        L_0x00e4:
            r0 = r5
            goto L_0x00e7
        L_0x00e6:
            r0 = 0
        L_0x00e7:
            boolean r5 = r8.Wja3o2vx62()
            if (r5 == 0) goto L_0x00f2
            if (r0 == 0) goto L_0x00f2
            r3 = r9
        L_0x00f0:
            r9 = r1
            goto L_0x00f4
        L_0x00f2:
            if (r0 == 0) goto L_0x00f0
        L_0x00f4:
            r0 = r19
            r1 = r20
            r2 = r8
            r5 = r9
            oOOO0O0O.o00O00o0.OoooO0 r0 = r0.OyIbF7L6XB(r1, r2, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C1991OoooO0O.R7N8DF4OVS(oOOO0O0O.o00O000.OoooOO0, oOOO0O0O.o00O00o0.OoooO00, long):oOOO0O0O.o00O00o0.OoooO0");
    }

    public final C1990OoooO00 SJowARcXwM() {
        return this.loading;
    }

    public final C1990OoooO00 Wja3o2vx62() {
        C1990OoooO00 ooooO00 = this.playing;
        if (ooooO00 == null) {
            return null;
        }
        if (ooooO00 == this.reading) {
            this.reading = ooooO00.cWbN6pumKk();
        }
        this.playing.OooO0o();
        int i = this.length - 1;
        this.length = i;
        if (i == 0) {
            this.loading = null;
            C1990OoooO00 ooooO002 = this.playing;
            this.oldFrontPeriodUid = ooooO002.Wja3o2vx62;
            this.oldFrontPeriodWindowSequenceNumber = ooooO002.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
        }
        this.playing = this.playing.cWbN6pumKk();
        OooOO0O();
        return this.playing;
    }

    public final C1989OoooO0 cWbN6pumKk(C1898OoooOO0 ooooOO0, C1990OoooO00 ooooO00, long j) {
        C1898OoooOO0 ooooOO02 = ooooOO0;
        C1990OoooO00 ooooO002 = ooooO00;
        C1989OoooO0 ooooO0 = ooooO002.R7N8DF4OVS;
        long SJowARcXwM = (ooooO00.SJowARcXwM() + ooooO0.BsUTWEAMAI) - j;
        if (ooooO0.cWbN6pumKk) {
            return R7N8DF4OVS(ooooOO02, ooooO002, SJowARcXwM);
        }
        C1989OoooO0 ooooO02 = ooooO002.R7N8DF4OVS;
        C2091OooOoO0 oooOoO0 = ooooO02.HISPj7KHQ7;
        ooooOO02.SJowARcXwM(oooOoO0.HISPj7KHQ7, this.period);
        boolean Wja3o2vx62 = oooOoO0.Wja3o2vx62();
        Object obj = oooOoO0.HISPj7KHQ7;
        if (Wja3o2vx62) {
            C1897OoooO0O ooooO0O = this.period;
            int i = oooOoO0.Wja3o2vx62;
            int HISPj7KHQ7 = ooooO0O.HISPj7KHQ7(i);
            if (HISPj7KHQ7 != -1) {
                int OooO0O0 = this.period.OooO0O0(i, oooOoO0.eyd3OXAZgV);
                if (OooO0O0 < HISPj7KHQ7) {
                    return OooO00o(ooooOO0, oooOoO0.HISPj7KHQ7, i, OooO0O0, ooooO02.eyd3OXAZgV, oooOoO0.DxDJysLV5r);
                }
                long j2 = ooooO02.eyd3OXAZgV;
                if (j2 == C.TIME_UNSET) {
                    C1894OoooO ooooO = this.window;
                    C1897OoooO0O ooooO0O2 = this.period;
                    Pair OooO0O02 = ooooOO0.OooO0O0(ooooO, ooooO0O2, ooooO0O2.eyd3OXAZgV, C.TIME_UNSET, Math.max(0, SJowARcXwM));
                    if (OooO0O02 != null) {
                        j2 = ((Long) OooO0O02.second).longValue();
                    }
                }
                return OooO0O0(ooooOO0, oooOoO0.HISPj7KHQ7, Math.max(OooO0OO(ooooOO02, obj, oooOoO0.Wja3o2vx62), j2), ooooO02.eyd3OXAZgV, oooOoO0.DxDJysLV5r);
            }
            return null;
        }
        int i2 = oooOoO0.BsUTWEAMAI;
        if (i2 != -1 && this.period.OooO0o(i2)) {
            return R7N8DF4OVS(ooooOO02, ooooO002, SJowARcXwM);
        }
        int OooO00o = this.period.OooO00o(i2);
        boolean z = this.period.OooO0oO(i2) && this.period.SJowARcXwM(i2, OooO00o) == 3;
        if (OooO00o == this.period.HISPj7KHQ7(i2) || z) {
            return OooO0O0(ooooOO0, oooOoO0.HISPj7KHQ7, OooO0OO(ooooOO02, obj, i2), ooooO02.BsUTWEAMAI, oooOoO0.DxDJysLV5r);
        }
        return OooO00o(ooooOO0, oooOoO0.HISPj7KHQ7, oooOoO0.BsUTWEAMAI, OooO00o, ooooO02.BsUTWEAMAI, oooOoO0.DxDJysLV5r);
    }

    public final C1990OoooO00 eyd3OXAZgV() {
        C1990OoooO00 ooooO00 = this.reading;
        C8253OooO0Oo.OooOOOO(ooooO00);
        this.reading = ooooO00.cWbN6pumKk();
        OooOO0O();
        C1990OoooO00 ooooO002 = this.reading;
        C8253OooO0Oo.OooOOOO(ooooO002);
        return ooooO002;
    }
}
