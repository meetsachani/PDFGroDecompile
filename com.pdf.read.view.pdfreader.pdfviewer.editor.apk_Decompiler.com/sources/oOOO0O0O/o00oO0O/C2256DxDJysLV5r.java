package oOOO0O0O.o00OO0o;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import java.util.List;
import oOOO0O0O.o00O00.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.C1964OooOO0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OO0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2256DxDJysLV5r implements C2271SJowARcXwM {
    private static final o0Oo0oo CUES_BY_START_TIME_ASCENDING = o0Oo0oo.natural().onResultOf(new C1964OooOO0o(7));
    private static final String TAG = "CuesWithTimingSubtitle";
    private final ImmutableList<ImmutableList<Wja3o2vx62>> eventCues;
    private final long[] eventTimesUs;

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d5 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C2256DxDJysLV5r(com.google.common.collect.ImmutableList r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = 2
            r2 = 0
            r19.<init>()
            int r3 = r20.size()
            r6 = 1
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 != r6) goto L_0x004c
            java.lang.Object r3 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo00(r20)
            oOOO0O0O.o00OO0o.eyd3OXAZgV r3 = (oOOO0O0O.o00OO0o.C2274eyd3OXAZgV) r3
            long r9 = r3.Wja3o2vx62
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 != 0) goto L_0x0022
            r4 = 0
            goto L_0x0023
        L_0x0022:
            r4 = r9
        L_0x0023:
            long r9 = r3.eyd3OXAZgV
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            com.google.common.collect.ImmutableList r3 = r3.HISPj7KHQ7
            if (r7 != 0) goto L_0x0038
            com.google.common.collect.ImmutableList r1 = com.google.common.collect.ImmutableList.of(r3)
            r0.eventCues = r1
            long[] r1 = new long[r6]
            r1[r2] = r4
            r0.eventTimesUs = r1
            goto L_0x004b
        L_0x0038:
            com.google.common.collect.ImmutableList r7 = com.google.common.collect.ImmutableList.of()
            com.google.common.collect.ImmutableList r3 = com.google.common.collect.ImmutableList.of(r3, r7)
            r0.eventCues = r3
            long r9 = r9 + r4
            long[] r1 = new long[r1]
            r1[r2] = r4
            r1[r6] = r9
            r0.eventTimesUs = r1
        L_0x004b:
            return
        L_0x004c:
            int r3 = r20.size()
            int r3 = r3 * r1
            long[] r1 = new long[r3]
            r0.eventTimesUs = r1
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.Arrays.fill(r1, r9)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.common.collect.o0Oo0oo r3 = CUES_BY_START_TIME_ASCENDING
            r9 = r20
            com.google.common.collect.ImmutableList r3 = com.google.common.collect.ImmutableList.sortedCopyOf(r3, r9)
            r9 = r2
        L_0x006b:
            int r10 = r3.size()
            if (r2 >= r10) goto L_0x00d8
            java.lang.Object r10 = r3.get(r2)
            oOOO0O0O.o00OO0o.eyd3OXAZgV r10 = (oOOO0O0O.o00OO0o.C2274eyd3OXAZgV) r10
            long r11 = r10.Wja3o2vx62
            int r13 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r13 != 0) goto L_0x007f
            r11 = 0
        L_0x007f:
            long r13 = r10.eyd3OXAZgV
            long r15 = r11 + r13
            com.google.common.collect.ImmutableList r10 = r10.HISPj7KHQ7
            if (r9 == 0) goto L_0x00b8
            long[] r4 = r0.eventTimesUs
            int r5 = r9 + -1
            r17 = r4[r5]
            int r4 = (r17 > r11 ? 1 : (r17 == r11 ? 0 : -1))
            if (r4 >= 0) goto L_0x0092
            goto L_0x00b8
        L_0x0092:
            if (r4 != 0) goto L_0x00a4
            java.lang.Object r4 = r1.get(r5)
            com.google.common.collect.ImmutableList r4 = (com.google.common.collect.ImmutableList) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x00a4
            r1.set(r5, r10)
            goto L_0x00b2
        L_0x00a4:
            java.lang.String r4 = "CuesWithTimingSubtitle"
            java.lang.String r7 = "Truncating unsupported overlapping cues."
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r4, r7)
            long[] r4 = r0.eventTimesUs
            r4[r5] = r11
            r1.set(r5, r10)
        L_0x00b2:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x00c3
        L_0x00b8:
            long[] r4 = r0.eventTimesUs
            int r5 = r9 + 1
            r4[r9] = r11
            r1.add(r10)
            r9 = r5
            goto L_0x00b2
        L_0x00c3:
            int r7 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r7 == 0) goto L_0x00d5
            long[] r7 = r0.eventTimesUs
            int r8 = r9 + 1
            r7[r9] = r15
            com.google.common.collect.ImmutableList r7 = com.google.common.collect.ImmutableList.of()
            r1.add(r7)
            r9 = r8
        L_0x00d5:
            int r2 = r2 + r6
            r7 = r4
            goto L_0x006b
        L_0x00d8:
            com.google.common.collect.ImmutableList r1 = com.google.common.collect.ImmutableList.copyOf(r1)
            r0.eventCues = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0o.C2256DxDJysLV5r.<init>(com.google.common.collect.ImmutableList):void");
    }

    public final List getCues(long j) {
        int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(this.eventTimesUs, j, false);
        return BsUTWEAMAI == -1 ? ImmutableList.of() : this.eventCues.get(BsUTWEAMAI);
    }

    public final long getEventTime(int i) {
        C8253OooO0Oo.OooO0oo(i < this.eventCues.size());
        return this.eventTimesUs[i];
    }

    public final int getEventTimeCount() {
        return this.eventCues.size();
    }

    public final int getNextEventTimeIndex(long j) {
        int Wja3o2vx62 = C1919OooOo0o.Wja3o2vx62(this.eventTimesUs, j, false);
        if (Wja3o2vx62 < this.eventCues.size()) {
            return Wja3o2vx62;
        }
        return -1;
    }
}
