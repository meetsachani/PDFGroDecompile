package oOOO0O0O.o0OOo0O;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0OO.C4219HISPj7KHQ7;
import oOOO0O0O.o0Oo0.C4512OooOOo;
import oOOO0O0O.o0Oo0.C4513OooOOo0;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo0.C4659OooO0oo;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0oOoo00.C4854OooOOo;
import oOOO0O0O.o0oOoo00.C4855OooOOo0;

/* renamed from: oOOO0O0O.o0OOo0O.OooooOO  reason: case insensitive filesystem */
public final class C4189OooooOO {
    private static final int MAXIMUM_BUFFER_AHEAD_PERIODS = 100;
    private final C4219HISPj7KHQ7 analyticsCollector;
    private final Handler analyticsCollectorHandler;
    private int length;
    @Nullable
    private C4187Ooooo0o loading;
    private long nextWindowSequenceNumber;
    @Nullable
    private Object oldFrontPeriodUid;
    private long oldFrontPeriodWindowSequenceNumber;
    private final C4203o00000o0 period = new C4203o00000o0();
    @Nullable
    private C4187Ooooo0o playing;
    @Nullable
    private C4187Ooooo0o reading;
    private int repeatMode;
    private boolean shuffleModeEnabled;
    private final o0000Ooo window = new o0000Ooo();

    public C4189OooooOO(Handler handler, C4219HISPj7KHQ7 hISPj7KHQ7) {
        this.analyticsCollector = hISPj7KHQ7;
        this.analyticsCollectorHandler = handler;
    }

    public static OooOo00 OooOOO0(C4204o00000oO o00000oo, Object obj, long j, long j2, o0000Ooo o0000ooo, C4203o00000o0 o00000o0) {
        o00000oo.SJowARcXwM(obj, o00000o0);
        o00000oo.OooO0o(o00000o0.o0000OOO, o0000ooo);
        int Wja3o2vx62 = o00000oo.Wja3o2vx62(obj);
        Object obj2 = obj;
        while (o00000o0.o0000OOo == 0 && o00000o0.eyd3OXAZgV() > 0 && o00000o0.OooO0o(o00000o0.OooO0Oo()) && o00000o0.BsUTWEAMAI(0) == -1) {
            int i = Wja3o2vx62 + 1;
            if (Wja3o2vx62 >= o0000ooo.o0000ooO) {
                break;
            }
            o00000oo.cWbN6pumKk(i, o00000o0, true);
            obj2 = o00000o0.o0000OO;
            obj2.getClass();
            Wja3o2vx62 = i;
        }
        o00000oo.SJowARcXwM(obj2, o00000o0);
        int BsUTWEAMAI = o00000o0.BsUTWEAMAI(j);
        return BsUTWEAMAI == -1 ? new OooOo00(obj2, j2, o00000o0.DxDJysLV5r(j)) : new C4512OooOOo(obj2, BsUTWEAMAI, o00000o0.OooO00o(BsUTWEAMAI), j2, -1);
    }

    public final C4187Ooooo0o BsUTWEAMAI(o000OOo[] o000oooArr, C4855OooOOo0 oooOOo0, C4659OooO0oo oooO0oo, C4211ooOO oooo, C4188OooooO0 oooooO0, C4854OooOOo oooOOo) {
        long SJowARcXwM;
        C4187Ooooo0o ooooo0o = this.loading;
        if (ooooo0o == null) {
            SJowARcXwM = 1000000000000L;
            C4188OooooO0 oooooO02 = oooooO0;
        } else {
            SJowARcXwM = (ooooo0o.SJowARcXwM() + this.loading.R7N8DF4OVS.BsUTWEAMAI) - oooooO0.Wja3o2vx62;
        }
        C4187Ooooo0o ooooo0o2 = new C4187Ooooo0o(o000oooArr, SJowARcXwM, oooOOo0, oooO0oo, oooo, oooooO0, oooOOo);
        C4187Ooooo0o ooooo0o3 = this.loading;
        if (ooooo0o3 != null) {
            ooooo0o3.OooO0oO(ooooo0o2);
        } else {
            this.playing = ooooo0o2;
            this.reading = ooooo0o2;
        }
        this.oldFrontPeriodUid = null;
        this.loading = ooooo0o2;
        this.length++;
        OooOO0();
        return ooooo0o2;
    }

    public final void DxDJysLV5r() {
        if (this.length != 0) {
            C4187Ooooo0o ooooo0o = this.playing;
            C3607eyd3OXAZgV.OooO0o0(ooooo0o);
            this.oldFrontPeriodUid = ooooo0o.Wja3o2vx62;
            this.oldFrontPeriodWindowSequenceNumber = ooooo0o.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
            while (ooooo0o != null) {
                ooooo0o.OooO0o0();
                ooooo0o = ooooo0o.cWbN6pumKk();
            }
            this.playing = null;
            this.loading = null;
            this.reading = null;
            this.length = 0;
            OooOO0();
        }
    }

    public final boolean OooO(C4513OooOOo0 oooOOo0) {
        C4187Ooooo0o ooooo0o = this.loading;
        return ooooo0o != null && ooooo0o.HISPj7KHQ7 == oooOOo0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x005b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0O.C4188OooooO0 OooO00o(oOOO0O0O.o0OOo0O.C4204o00000oO r25, java.lang.Object r26, long r27, long r29, long r31) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            oOOO0O0O.o0OOo0O.o00000o0 r5 = r0.period
            r1.SJowARcXwM(r2, r5)
            oOOO0O0O.o0OOo0O.o00000o0 r5 = r0.period
            int r5 = r5.DxDJysLV5r(r3)
            r6 = 1
            r7 = 0
            r8 = -1
            if (r5 != r8) goto L_0x002e
            oOOO0O0O.o0OOo0O.o00000o0 r9 = r0.period
            int r9 = r9.eyd3OXAZgV()
            if (r9 <= 0) goto L_0x004d
            oOOO0O0O.o0OOo0O.o00000o0 r9 = r0.period
            int r10 = r9.OooO0Oo()
            boolean r9 = r9.OooO0o(r10)
            if (r9 == 0) goto L_0x004d
            r9 = r6
            goto L_0x004e
        L_0x002e:
            oOOO0O0O.o0OOo0O.o00000o0 r9 = r0.period
            boolean r9 = r9.OooO0o(r5)
            if (r9 == 0) goto L_0x004d
            oOOO0O0O.o0OOo0O.o00000o0 r9 = r0.period
            long r9 = r9.R7N8DF4OVS(r5)
            oOOO0O0O.o0OOo0O.o00000o0 r11 = r0.period
            long r12 = r11.o0000OOo
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L_0x004d
            boolean r9 = r11.OooO0o0(r5)
            if (r9 == 0) goto L_0x004d
            r9 = r6
            r5 = r8
            goto L_0x004e
        L_0x004d:
            r9 = r7
        L_0x004e:
            oOOO0O0O.o0Oo0.OooOo00 r11 = new oOOO0O0O.o0Oo0.OooOo00
            r12 = r31
            r11.<init>(r2, r12, r5)
            boolean r2 = r11.HISPj7KHQ7()
            if (r2 != 0) goto L_0x005f
            if (r5 != r8) goto L_0x005f
            r2 = r6
            goto L_0x0060
        L_0x005f:
            r2 = r7
        L_0x0060:
            boolean r22 = r0.OooO0oo(r1, r11)
            boolean r23 = r0.OooO0oO(r1, r11, r2)
            if (r5 == r8) goto L_0x0075
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            boolean r1 = r1.OooO0o(r5)
            if (r1 == 0) goto L_0x0075
            r20 = r6
            goto L_0x0077
        L_0x0075:
            r20 = r7
        L_0x0077:
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == r8) goto L_0x0087
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            long r14 = r1.R7N8DF4OVS(r5)
        L_0x0084:
            r16 = r14
            goto L_0x0090
        L_0x0087:
            if (r9 == 0) goto L_0x008e
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            long r14 = r1.o0000OOo
            goto L_0x0084
        L_0x008e:
            r16 = r12
        L_0x0090:
            int r1 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x009e
            r14 = -9223372036854775808
            int r1 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r1 != 0) goto L_0x009b
            goto L_0x009e
        L_0x009b:
            r18 = r16
            goto L_0x00a4
        L_0x009e:
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            long r14 = r1.o0000OOo
            r18 = r14
        L_0x00a4:
            int r1 = (r18 > r12 ? 1 : (r18 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x00bb
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 < 0) goto L_0x00bb
            if (r23 != 0) goto L_0x00b2
            if (r9 != 0) goto L_0x00b1
            goto L_0x00b2
        L_0x00b1:
            r6 = r7
        L_0x00b2:
            long r3 = (long) r6
            long r3 = r18 - r3
            r5 = 0
            long r3 = java.lang.Math.max(r5, r3)
        L_0x00bb:
            r12 = r3
            oOOO0O0O.o0OOo0O.OooooO0 r1 = new oOOO0O0O.o0OOo0O.OooooO0
            r10 = r1
            r14 = r29
            r21 = r2
            r10.<init>(r11, r12, r14, r16, r18, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.C4189OooooOO.OooO00o(oOOO0O0O.o0OOo0O.o00000oO, java.lang.Object, long, long, long):oOOO0O0O.o0OOo0O.OooooO0");
    }

    public final long OooO0O0(C4204o00000oO o00000oo, Object obj, int i) {
        o00000oo.SJowARcXwM(obj, this.period);
        long R7N8DF4OVS = this.period.R7N8DF4OVS(i);
        return R7N8DF4OVS == Long.MIN_VALUE ? this.period.o0000OOo : this.period.OyIbF7L6XB(i) + R7N8DF4OVS;
    }

    public final C4188OooooO0 OooO0OO(long j, o00Oo0 o00oo0) {
        C4187Ooooo0o ooooo0o = this.loading;
        if (ooooo0o != null) {
            return R7N8DF4OVS(o00oo0.HISPj7KHQ7, ooooo0o, j);
        }
        return SJowARcXwM(o00oo0.HISPj7KHQ7, o00oo0.Wja3o2vx62, o00oo0.eyd3OXAZgV, o00oo0.OooO);
    }

    public final C4187Ooooo0o OooO0Oo() {
        return this.playing;
    }

    public final C4188OooooO0 OooO0o(C4204o00000oO o00000oo, C4188OooooO0 oooooO0) {
        C4204o00000oO o00000oo2 = o00000oo;
        C4188OooooO0 oooooO02 = oooooO0;
        OooOo00 oooOo00 = oooooO02.HISPj7KHQ7;
        boolean HISPj7KHQ7 = oooOo00.HISPj7KHQ7();
        int i = oooOo00.BsUTWEAMAI;
        boolean z = !HISPj7KHQ7 && i == -1;
        boolean OooO0oo = OooO0oo(o00000oo2, oooOo00);
        boolean OooO0oO = OooO0oO(o00000oo2, oooOo00, z);
        o00000oo2.SJowARcXwM(oooooO02.HISPj7KHQ7.HISPj7KHQ7, this.period);
        long R7N8DF4OVS = (oooOo00.HISPj7KHQ7() || i == -1) ? -9223372036854775807L : this.period.R7N8DF4OVS(i);
        boolean HISPj7KHQ72 = oooOo00.HISPj7KHQ7();
        int i2 = oooOo00.Wja3o2vx62;
        return new C4188OooooO0(oooOo00, oooooO02.Wja3o2vx62, oooooO02.eyd3OXAZgV, R7N8DF4OVS, HISPj7KHQ72 ? this.period.Wja3o2vx62(i2, oooOo00.eyd3OXAZgV) : (R7N8DF4OVS == C.TIME_UNSET || R7N8DF4OVS == Long.MIN_VALUE) ? this.period.o0000OOo : R7N8DF4OVS, oooOo00.HISPj7KHQ7() ? this.period.OooO0o(i2) : i != -1 && this.period.OooO0o(i), z, OooO0oo, OooO0oO);
    }

    public final C4187Ooooo0o OooO0o0() {
        return this.reading;
    }

    public final boolean OooO0oO(C4204o00000oO o00000oo, OooOo00 oooOo00, boolean z) {
        int Wja3o2vx62 = o00000oo.Wja3o2vx62(oooOo00.HISPj7KHQ7);
        if (o00000oo.OooO0o0(o00000oo.cWbN6pumKk(Wja3o2vx62, this.period, false).o0000OOO, this.window, 0).o0000o0O) {
            return false;
        }
        return o00000oo.DxDJysLV5r(Wja3o2vx62, this.period, this.window, this.repeatMode, this.shuffleModeEnabled) == -1 && z;
    }

    public final boolean OooO0oo(C4204o00000oO o00000oo, OooOo00 oooOo00) {
        if (!(!oooOo00.HISPj7KHQ7() && oooOo00.BsUTWEAMAI == -1)) {
            return false;
        }
        C4203o00000o0 o00000o0 = this.period;
        Object obj = oooOo00.HISPj7KHQ7;
        return o00000oo.OooO0o0(o00000oo.SJowARcXwM(obj, o00000o0).o0000OOO, this.window, 0).o0000ooO == o00000oo.Wja3o2vx62(obj);
    }

    public final void OooOO0() {
        o00O0O builder = ImmutableList.builder();
        for (C4187Ooooo0o ooooo0o = this.playing; ooooo0o != null; ooooo0o = ooooo0o.cWbN6pumKk()) {
            builder.Ooooo0o(ooooo0o.R7N8DF4OVS.HISPj7KHQ7);
        }
        C4187Ooooo0o ooooo0o2 = this.reading;
        this.analyticsCollectorHandler.post(new C3429HISPj7KHQ7(this, 10, builder, ooooo0o2 == null ? null : ooooo0o2.R7N8DF4OVS.HISPj7KHQ7));
    }

    public final void OooOO0O(long j) {
        C4187Ooooo0o ooooo0o = this.loading;
        if (ooooo0o != null) {
            ooooo0o.OooO0Oo(j);
        }
    }

    public final boolean OooOO0o(C4187Ooooo0o ooooo0o) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO0Oo(ooooo0o != null);
        if (ooooo0o.equals(this.loading)) {
            return false;
        }
        this.loading = ooooo0o;
        while (ooooo0o.cWbN6pumKk() != null) {
            ooooo0o = ooooo0o.cWbN6pumKk();
            if (ooooo0o == this.reading) {
                this.reading = this.playing;
                z = true;
            }
            ooooo0o.OooO0o0();
            this.length--;
        }
        this.loading.OooO0oO((C4187Ooooo0o) null);
        OooOO0();
        return z;
    }

    public final OooOo00 OooOOO(C4204o00000oO o00000oo, Object obj, long j) {
        long j2;
        int Wja3o2vx62;
        C4204o00000oO o00000oo2 = o00000oo;
        Object obj2 = obj;
        int i = o00000oo.SJowARcXwM(obj, this.period).o0000OOO;
        Object obj3 = this.oldFrontPeriodUid;
        if (obj3 == null || (Wja3o2vx62 = o00000oo.Wja3o2vx62(obj3)) == -1 || o00000oo.cWbN6pumKk(Wja3o2vx62, this.period, false).o0000OOO != i) {
            C4187Ooooo0o ooooo0o = this.playing;
            while (true) {
                if (ooooo0o == null) {
                    C4187Ooooo0o ooooo0o2 = this.playing;
                    while (true) {
                        if (ooooo0o2 != null) {
                            int Wja3o2vx622 = o00000oo.Wja3o2vx62(ooooo0o2.Wja3o2vx62);
                            if (Wja3o2vx622 != -1 && o00000oo.cWbN6pumKk(Wja3o2vx622, this.period, false).o0000OOO == i) {
                                j2 = ooooo0o2.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
                                break;
                            }
                            ooooo0o2 = ooooo0o2.cWbN6pumKk();
                        } else {
                            j2 = this.nextWindowSequenceNumber;
                            this.nextWindowSequenceNumber = 1 + j2;
                            if (this.playing == null) {
                                this.oldFrontPeriodUid = obj2;
                                this.oldFrontPeriodWindowSequenceNumber = j2;
                            }
                        }
                    }
                } else if (ooooo0o.Wja3o2vx62.equals(obj)) {
                    j2 = ooooo0o.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
                    break;
                } else {
                    ooooo0o = ooooo0o.cWbN6pumKk();
                }
            }
        } else {
            j2 = this.oldFrontPeriodWindowSequenceNumber;
        }
        long j3 = j2;
        o00000oo.SJowARcXwM(obj, this.period);
        o00000oo.OooO0o(this.period.o0000OOO, this.window);
        boolean z = false;
        for (int Wja3o2vx623 = o00000oo.Wja3o2vx62(obj); Wja3o2vx623 >= this.window.o0000oo0; Wja3o2vx623--) {
            boolean z2 = true;
            o00000oo.cWbN6pumKk(Wja3o2vx623, this.period, true);
            if (this.period.eyd3OXAZgV() <= 0) {
                z2 = false;
            }
            z |= z2;
            C4203o00000o0 o00000o0 = this.period;
            if (o00000o0.BsUTWEAMAI(o00000o0.o0000OOo) != -1) {
                obj2 = this.period.o0000OO;
                obj2.getClass();
            }
            if (z && (!z2 || this.period.o0000OOo != 0)) {
                break;
            }
        }
        return OooOOO0(o00000oo, obj2, j, j3, this.window, this.period);
    }

    public final boolean OooOOOO() {
        C4187Ooooo0o ooooo0o = this.loading;
        return ooooo0o == null || (!ooooo0o.R7N8DF4OVS.OyIbF7L6XB && ooooo0o.DxDJysLV5r && ((!ooooo0o.BsUTWEAMAI || ooooo0o.HISPj7KHQ7.getBufferedPositionUs() == Long.MIN_VALUE) && this.loading.R7N8DF4OVS.BsUTWEAMAI != C.TIME_UNSET && this.length < 100));
    }

    public final boolean OooOOOo(C4204o00000oO o00000oo) {
        C4187Ooooo0o ooooo0o = this.playing;
        if (ooooo0o == null) {
            return true;
        }
        int Wja3o2vx62 = o00000oo.Wja3o2vx62(ooooo0o.Wja3o2vx62);
        while (true) {
            Wja3o2vx62 = o00000oo.DxDJysLV5r(Wja3o2vx62, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
            while (ooooo0o.cWbN6pumKk() != null && !ooooo0o.R7N8DF4OVS.cWbN6pumKk) {
                ooooo0o = ooooo0o.cWbN6pumKk();
            }
            C4187Ooooo0o cWbN6pumKk = ooooo0o.cWbN6pumKk();
            if (Wja3o2vx62 == -1 || cWbN6pumKk == null || o00000oo.Wja3o2vx62(cWbN6pumKk.Wja3o2vx62) != Wja3o2vx62) {
                boolean OooOO0o = OooOO0o(ooooo0o);
                ooooo0o.R7N8DF4OVS = OooO0o(o00000oo, ooooo0o.R7N8DF4OVS);
            } else {
                ooooo0o = cWbN6pumKk;
            }
        }
        boolean OooOO0o2 = OooOO0o(ooooo0o);
        ooooo0o.R7N8DF4OVS = OooO0o(o00000oo, ooooo0o.R7N8DF4OVS);
        return !OooOO0o2;
    }

    public final boolean OooOOo(C4204o00000oO o00000oo, int i) {
        this.repeatMode = i;
        return OooOOOo(o00000oo);
    }

    public final boolean OooOOo0(C4204o00000oO o00000oo, long j, long j2) {
        C4188OooooO0 oooooO0;
        C4187Ooooo0o ooooo0o = this.playing;
        C4187Ooooo0o ooooo0o2 = null;
        while (ooooo0o != null) {
            C4188OooooO0 oooooO02 = ooooo0o.R7N8DF4OVS;
            if (ooooo0o2 == null) {
                oooooO0 = OooO0o(o00000oo, oooooO02);
            } else {
                C4188OooooO0 R7N8DF4OVS = R7N8DF4OVS(o00000oo, ooooo0o2, j);
                if (R7N8DF4OVS == null) {
                    return !OooOO0o(ooooo0o2);
                }
                if (oooooO02.Wja3o2vx62 != R7N8DF4OVS.Wja3o2vx62 || !oooooO02.HISPj7KHQ7.equals(R7N8DF4OVS.HISPj7KHQ7)) {
                    return !OooOO0o(ooooo0o2);
                }
                oooooO0 = R7N8DF4OVS;
            }
            ooooo0o.R7N8DF4OVS = oooooO0.HISPj7KHQ7(oooooO02.eyd3OXAZgV);
            long j3 = oooooO02.BsUTWEAMAI;
            if (j3 != C.TIME_UNSET) {
                long j4 = oooooO0.BsUTWEAMAI;
                if (j3 != j4) {
                    ooooo0o.OooOO0O();
                    return !OooOO0o(ooooo0o) && !(ooooo0o == this.reading && !ooooo0o.R7N8DF4OVS.R7N8DF4OVS && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j4 > C.TIME_UNSET ? 1 : (j4 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : ooooo0o.OooOO0(j4)) ? 1 : (j2 == ((j4 > C.TIME_UNSET ? 1 : (j4 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : ooooo0o.OooOO0(j4)) ? 0 : -1)) >= 0));
                }
            }
            ooooo0o2 = ooooo0o;
            ooooo0o = ooooo0o.cWbN6pumKk();
        }
        return true;
    }

    public final boolean OooOOoo(C4204o00000oO o00000oo, boolean z) {
        this.shuffleModeEnabled = z;
        return OooOOOo(o00000oo);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: oOOO0O0O.o0Oo0.OooOOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: oOOO0O0O.o0Oo0.OooOo00} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0O.C4188OooooO0 OyIbF7L6XB(oOOO0O0O.o0OOo0O.C4204o00000oO r19, java.lang.Object r20, int r21, int r22, long r23, long r25) {
        /*
            r18 = this;
            r0 = r18
            r8 = r21
            r9 = r22
            oOOO0O0O.o0Oo0.OooOo00 r10 = new oOOO0O0O.o0Oo0.OooOo00
            r7 = -1
            r1 = r10
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r25
            r1.<init>(r2, r3, r4, r5, r7)
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            r2 = r19
            r3 = r20
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r2.SJowARcXwM(r3, r1)
            long r11 = r1.Wja3o2vx62(r8, r9)
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            int r1 = r1.OooO00o(r8)
            r2 = 0
            if (r9 != r1) goto L_0x0034
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            long r4 = r1.cWbN6pumKk()
            goto L_0x0035
        L_0x0034:
            r4 = r2
        L_0x0035:
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r0.period
            boolean r13 = r1.OooO0o(r8)
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x0052
            int r1 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r1 < 0) goto L_0x0052
            r4 = 1
            long r4 = r11 - r4
            long r1 = java.lang.Math.max(r2, r4)
            r3 = r1
            goto L_0x0053
        L_0x0052:
            r3 = r4
        L_0x0053:
            oOOO0O0O.o0OOo0O.OooooO0 r15 = new oOOO0O0O.o0OOo0O.OooooO0
            r14 = 0
            r16 = 0
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r17 = 0
            r1 = r15
            r2 = r10
            r5 = r23
            r9 = r11
            r11 = r13
            r12 = r17
            r13 = r14
            r14 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.C4189OooooOO.OyIbF7L6XB(oOOO0O0O.o0OOo0O.o00000oO, java.lang.Object, int, int, long, long):oOOO0O0O.o0OOo0O.OooooO0");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00d2, code lost:
        if (r0.OooO0o(r0.OooO0Oo()) != false) goto L_0x00d6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0O.C4188OooooO0 R7N8DF4OVS(oOOO0O0O.o0OOo0O.C4204o00000oO r22, oOOO0O0O.o0OOo0O.C4187Ooooo0o r23, long r24) {
        /*
            r21 = this;
            r9 = r21
            r8 = r22
            r10 = r23
            oOOO0O0O.o0OOo0O.OooooO0 r11 = r10.R7N8DF4OVS
            long r0 = r23.SJowARcXwM()
            long r2 = r11.BsUTWEAMAI
            long r0 = r0 + r2
            long r6 = r0 - r24
            boolean r0 = r11.cWbN6pumKk
            r13 = -1
            r14 = 1
            r17 = 0
            long r2 = r11.eyd3OXAZgV
            oOOO0O0O.o0Oo0.OooOo00 r1 = r11.HISPj7KHQ7
            if (r0 == 0) goto L_0x00f5
            java.lang.Object r0 = r1.HISPj7KHQ7
            int r11 = r8.Wja3o2vx62(r0)
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r9.period
            oOOO0O0O.o0OOo0O.o0000Ooo r4 = r9.window
            int r5 = r9.repeatMode
            boolean r12 = r9.shuffleModeEnabled
            r18 = r0
            r0 = r22
            r15 = r1
            r1 = r11
            r19 = r2
            r2 = r18
            r3 = r4
            r4 = r5
            r5 = r12
            int r0 = r0.DxDJysLV5r(r1, r2, r3, r4, r5)
            if (r0 != r13) goto L_0x003f
            return r17
        L_0x003f:
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r9.period
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r8.cWbN6pumKk(r0, r1, r14)
            int r3 = r1.o0000OOO
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r9.period
            java.lang.Object r1 = r1.o0000OO
            r1.getClass()
            long r4 = r15.DxDJysLV5r
            oOOO0O0O.o0OOo0O.o0000Ooo r2 = r9.window
            r11 = 0
            oOOO0O0O.o0OOo0O.o0000Ooo r2 = r8.OooO0o0(r3, r2, r11)
            int r2 = r2.o0000oo0
            if (r2 != r0) goto L_0x00a0
            oOOO0O0O.o0OOo0O.o0000Ooo r1 = r9.window
            oOOO0O0O.o0OOo0O.o00000o0 r2 = r9.period
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r6 = java.lang.Math.max(r11, r6)
            r0 = r22
            android.util.Pair r0 = r0.OooO0O0(r1, r2, r3, r4, r6)
            if (r0 != 0) goto L_0x0072
            return r17
        L_0x0072:
            java.lang.Object r1 = r0.first
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r4 = r0.longValue()
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r23.cWbN6pumKk()
            if (r0 == 0) goto L_0x0098
            java.lang.Object r2 = r0.Wja3o2vx62
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0098
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.HISPj7KHQ7
            long r2 = r0.DxDJysLV5r
        L_0x0090:
            r11 = r4
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = r2
            goto L_0x00a2
        L_0x0098:
            long r2 = r9.nextWindowSequenceNumber
            r6 = 1
            long r6 = r6 + r2
            r9.nextWindowSequenceNumber = r6
            goto L_0x0090
        L_0x00a0:
            r16 = r11
        L_0x00a2:
            oOOO0O0O.o0OOo0O.o0000Ooo r6 = r9.window
            oOOO0O0O.o0OOo0O.o00000o0 r7 = r9.period
            r0 = r22
            r2 = r11
            oOOO0O0O.o0Oo0.OooOo00 r2 = OooOOO0(r0, r1, r2, r4, r6, r7)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r3 == 0) goto L_0x00e9
            int r0 = (r19 > r0 ? 1 : (r19 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x00e9
            java.lang.Object r0 = r15.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r9.period
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r8.SJowARcXwM(r0, r1)
            int r0 = r0.eyd3OXAZgV()
            if (r0 <= 0) goto L_0x00d5
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r9.period
            int r1 = r0.OooO0Oo()
            boolean r0 = r0.OooO0o(r1)
            if (r0 == 0) goto L_0x00d5
            goto L_0x00d6
        L_0x00d5:
            r14 = 0
        L_0x00d6:
            boolean r0 = r2.HISPj7KHQ7()
            if (r0 == 0) goto L_0x00e2
            if (r14 == 0) goto L_0x00e2
            r5 = r11
            r3 = r19
            goto L_0x00ec
        L_0x00e2:
            if (r14 == 0) goto L_0x00e9
            r3 = r16
            r5 = r19
            goto L_0x00ec
        L_0x00e9:
            r5 = r11
            r3 = r16
        L_0x00ec:
            r0 = r21
            r1 = r22
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.SJowARcXwM(r1, r2, r3, r5)
            return r0
        L_0x00f5:
            r15 = r1
            r19 = r2
            r0 = 0
            java.lang.Object r2 = r15.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r9.period
            r8.SJowARcXwM(r2, r3)
            boolean r2 = r15.HISPj7KHQ7()
            java.lang.Object r10 = r15.HISPj7KHQ7
            if (r2 == 0) goto L_0x0178
            oOOO0O0O.o0OOo0O.o00000o0 r2 = r9.period
            int r3 = r15.Wja3o2vx62
            int r2 = r2.HISPj7KHQ7(r3)
            if (r2 != r13) goto L_0x0114
            return r17
        L_0x0114:
            oOOO0O0O.o0OOo0O.o00000o0 r4 = r9.period
            int r5 = r15.eyd3OXAZgV
            int r4 = r4.OooO0O0(r3, r5)
            if (r4 >= r2) goto L_0x012e
            long r5 = r11.eyd3OXAZgV
            long r10 = r15.DxDJysLV5r
            java.lang.Object r2 = r15.HISPj7KHQ7
            r0 = r21
            r1 = r22
            r7 = r10
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.OyIbF7L6XB(r1, r2, r3, r4, r5, r7)
            return r0
        L_0x012e:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r19 > r2 ? 1 : (r19 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x015c
            oOOO0O0O.o0OOo0O.o0000Ooo r2 = r9.window
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r9.period
            int r4 = r3.o0000OOO
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r6 = java.lang.Math.max(r0, r6)
            r0 = r22
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r12
            android.util.Pair r0 = r0.OooO0O0(r1, r2, r3, r4, r6)
            if (r0 != 0) goto L_0x0153
            return r17
        L_0x0153:
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            goto L_0x015e
        L_0x015c:
            r2 = r19
        L_0x015e:
            int r0 = r15.Wja3o2vx62
            long r0 = r9.OooO0O0(r8, r10, r0)
            long r3 = java.lang.Math.max(r0, r2)
            long r5 = r11.eyd3OXAZgV
            long r10 = r15.DxDJysLV5r
            java.lang.Object r2 = r15.HISPj7KHQ7
            r0 = r21
            r1 = r22
            r7 = r10
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.OooO00o(r1, r2, r3, r5, r7)
            return r0
        L_0x0178:
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r9.period
            int r1 = r15.BsUTWEAMAI
            int r4 = r0.OooO00o(r1)
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r9.period
            boolean r0 = r0.OooO0o(r1)
            if (r0 == 0) goto L_0x0193
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r9.period
            int r0 = r0.SJowARcXwM(r1, r4)
            r2 = 3
            if (r0 != r2) goto L_0x0193
            r12 = r14
            goto L_0x0194
        L_0x0193:
            r12 = 0
        L_0x0194:
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r9.period
            int r0 = r0.HISPj7KHQ7(r1)
            if (r4 == r0) goto L_0x01b1
            if (r12 == 0) goto L_0x019f
            goto L_0x01b1
        L_0x019f:
            long r5 = r11.BsUTWEAMAI
            long r10 = r15.DxDJysLV5r
            java.lang.Object r2 = r15.HISPj7KHQ7
            int r3 = r15.BsUTWEAMAI
            r0 = r21
            r1 = r22
            r7 = r10
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.OyIbF7L6XB(r1, r2, r3, r4, r5, r7)
            return r0
        L_0x01b1:
            long r3 = r9.OooO0O0(r8, r10, r1)
            long r5 = r11.BsUTWEAMAI
            long r10 = r15.DxDJysLV5r
            java.lang.Object r2 = r15.HISPj7KHQ7
            r0 = r21
            r1 = r22
            r7 = r10
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.OooO00o(r1, r2, r3, r5, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.C4189OooooOO.R7N8DF4OVS(oOOO0O0O.o0OOo0O.o00000oO, oOOO0O0O.o0OOo0O.Ooooo0o, long):oOOO0O0O.o0OOo0O.OooooO0");
    }

    public final C4188OooooO0 SJowARcXwM(C4204o00000oO o00000oo, OooOo00 oooOo00, long j, long j2) {
        OooOo00 oooOo002 = oooOo00;
        C4204o00000oO o00000oo2 = o00000oo;
        o00000oo.SJowARcXwM(oooOo002.HISPj7KHQ7, this.period);
        if (oooOo00.HISPj7KHQ7()) {
            return OyIbF7L6XB(o00000oo, oooOo002.HISPj7KHQ7, oooOo002.Wja3o2vx62, oooOo002.eyd3OXAZgV, j, oooOo002.DxDJysLV5r);
        }
        return OooO00o(o00000oo, oooOo002.HISPj7KHQ7, j2, j, oooOo002.DxDJysLV5r);
    }

    public final C4187Ooooo0o Wja3o2vx62() {
        C4187Ooooo0o ooooo0o = this.playing;
        if (ooooo0o == null) {
            return null;
        }
        if (ooooo0o == this.reading) {
            this.reading = ooooo0o.cWbN6pumKk();
        }
        this.playing.OooO0o0();
        int i = this.length - 1;
        this.length = i;
        if (i == 0) {
            this.loading = null;
            C4187Ooooo0o ooooo0o2 = this.playing;
            this.oldFrontPeriodUid = ooooo0o2.Wja3o2vx62;
            this.oldFrontPeriodWindowSequenceNumber = ooooo0o2.R7N8DF4OVS.HISPj7KHQ7.DxDJysLV5r;
        }
        this.playing = this.playing.cWbN6pumKk();
        OooOO0();
        return this.playing;
    }

    public final C4187Ooooo0o cWbN6pumKk() {
        return this.loading;
    }

    public final C4187Ooooo0o eyd3OXAZgV() {
        C4187Ooooo0o ooooo0o = this.reading;
        C3607eyd3OXAZgV.OooO0Oo((ooooo0o == null || ooooo0o.cWbN6pumKk() == null) ? false : true);
        this.reading = this.reading.cWbN6pumKk();
        OooOO0();
        return this.reading;
    }
}
