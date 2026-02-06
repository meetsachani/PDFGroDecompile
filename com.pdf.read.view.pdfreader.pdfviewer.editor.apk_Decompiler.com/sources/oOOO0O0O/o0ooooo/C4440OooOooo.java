package oOOO0O0O.o0OOoOo;

import android.util.SparseArray;
import android.util.SparseIntArray;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;

/* renamed from: oOOO0O0O.o0OOoOo.OooOooo  reason: case insensitive filesystem */
public final class C4440OooOooo implements C4429OooOo {
    private static final int TS_PMT_DESC_AC3 = 106;
    private static final int TS_PMT_DESC_AIT = 111;
    private static final int TS_PMT_DESC_DTS = 123;
    private static final int TS_PMT_DESC_DVBSUBS = 89;
    private static final int TS_PMT_DESC_DVB_EXT = 127;
    private static final int TS_PMT_DESC_DVB_EXT_AC4 = 21;
    private static final int TS_PMT_DESC_EAC3 = 122;
    private static final int TS_PMT_DESC_ISO639_LANG = 10;
    private static final int TS_PMT_DESC_REGISTRATION = 5;
    public final /* synthetic */ C4441Oooo000 HISPj7KHQ7;
    private final int pid;
    private final C4641OooOoOO pmtScratch = new C4641OooOoOO(new byte[5], 5);
    private final SparseIntArray trackIdToPidScratch = new SparseIntArray();
    private final SparseArray<C4444Oooo0O0> trackIdToReaderScratch = new SparseArray<>();

    public C4440OooOooo(C4441Oooo000 oooo000, int i) {
        this.HISPj7KHQ7 = oooo000;
        this.pid = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0182, code lost:
        if (r28.OooOOOo() == r15) goto L_0x0155;
     */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0265 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x025b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r28) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            int r2 = r28.OooOOOo()
            r3 = 2
            if (r2 == r3) goto L_0x000c
            return
        L_0x000c:
            oOOO0O0O.o0OOoOo.Oooo000 r2 = r0.HISPj7KHQ7
            int r4 = r2.mode
            r5 = 1
            r6 = 0
            if (r4 == r5) goto L_0x003e
            int r4 = r2.mode
            if (r4 == r3) goto L_0x003e
            int r4 = r2.remainingPmts
            if (r4 != r5) goto L_0x0023
            goto L_0x003e
        L_0x0023:
            oOOO0O0O.o0Oo0Oo.Oooo0OO r4 = new oOOO0O0O.o0Oo0Oo.Oooo0OO
            java.util.List r7 = r2.timestampAdjusters
            java.lang.Object r7 = r7.get(r6)
            oOOO0O0O.o0Oo0Oo.Oooo0OO r7 = (oOOO0O0O.o0Oo0Oo.C4649Oooo0OO) r7
            long r7 = r7.eyd3OXAZgV()
            r4.<init>(r7)
            java.util.List r7 = r2.timestampAdjusters
            r7.add(r4)
            goto L_0x0048
        L_0x003e:
            java.util.List r4 = r2.timestampAdjusters
            java.lang.Object r4 = r4.get(r6)
            oOOO0O0O.o0Oo0Oo.Oooo0OO r4 = (oOOO0O0O.o0Oo0Oo.C4649Oooo0OO) r4
        L_0x0048:
            int r7 = r28.OooOOOo()
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 != 0) goto L_0x0051
            return
        L_0x0051:
            r1.OooOoo0(r5)
            int r7 = r28.OooOo0O()
            r8 = 3
            r1.OooOoo0(r8)
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            byte[] r10 = r9.HISPj7KHQ7
            r1.OyIbF7L6XB(r10, r6, r3)
            r9.OooO0OO(r6)
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            r9.OooO0o0(r8)
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            r10 = 13
            int r9 = r9.SJowARcXwM(r10)
            r2.pcrPid = r9
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            byte[] r11 = r9.HISPj7KHQ7
            r1.OyIbF7L6XB(r11, r6, r3)
            r9.OooO0OO(r6)
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            r11 = 4
            r9.OooO0o0(r11)
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            r12 = 12
            int r9 = r9.SJowARcXwM(r12)
            r1.OooOoo0(r9)
            int r9 = r2.mode
            r13 = 8192(0x2000, float:1.14794E-41)
            r14 = 0
            r15 = 21
            if (r9 != r3) goto L_0x00cc
            oOOO0O0O.o0OOoOo.Oooo0O0 r9 = r2.id3Reader
            if (r9 != 0) goto L_0x00cc
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r9 = new com.moloco.sdk.internal.publisher.R7N8DF4OVS
            byte[] r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.R7N8DF4OVS
            r9.<init>((int) r15, (java.lang.String) r14, (java.util.ArrayList) r14, (byte[]) r5)
            oOOO0O0O.o0OOoOo.Oooo00o r5 = r2.payloadReaderFactory
            oOOO0O0O.o0OOoOo.cWbN6pumKk r5 = (oOOO0O0O.o0OOoOo.C4450cWbN6pumKk) r5
            oOOO0O0O.o0OOoOo.Oooo0O0 r5 = r5.HISPj7KHQ7(r15, r9)
            r2.id3Reader = r5
            oOOO0O0O.o0OOoOo.Oooo0O0 r5 = r2.id3Reader
            if (r5 == 0) goto L_0x00cc
            oOOO0O0O.o0OOoOo.Oooo0O0 r5 = r2.id3Reader
            oOOO0O0O.o0OOo0oO.OooO0oo r9 = r2.output
            oOOO0O0O.o0OOoOo.Oooo0 r14 = new oOOO0O0O.o0OOoOo.Oooo0
            r14.<init>(r7, r15, r13)
            r5.Wja3o2vx62(r4, r9, r14)
        L_0x00cc:
            android.util.SparseArray<oOOO0O0O.o0OOoOo.Oooo0O0> r5 = r0.trackIdToReaderScratch
            r5.clear()
            android.util.SparseIntArray r5 = r0.trackIdToPidScratch
            r5.clear()
            int r5 = r28.HISPj7KHQ7()
        L_0x00da:
            if (r5 <= 0) goto L_0x0274
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            byte[] r14 = r9.HISPj7KHQ7
            r13 = 5
            r1.OyIbF7L6XB(r14, r6, r13)
            r9.OooO0OO(r6)
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = r0.pmtScratch
            r14 = 8
            int r9 = r9.SJowARcXwM(r14)
            oOOO0O0O.o0Oo0Oo.OooOoOO r14 = r0.pmtScratch
            r14.OooO0o0(r8)
            oOOO0O0O.o0Oo0Oo.OooOoOO r14 = r0.pmtScratch
            int r14 = r14.SJowARcXwM(r10)
            oOOO0O0O.o0Oo0Oo.OooOoOO r10 = r0.pmtScratch
            r10.OooO0o0(r11)
            oOOO0O0O.o0Oo0Oo.OooOoOO r10 = r0.pmtScratch
            int r10 = r10.SJowARcXwM(r12)
            int r12 = r28.BsUTWEAMAI()
            int r3 = r12 + r10
            r16 = -1
            r17 = r16
            r18 = 0
            r19 = 0
        L_0x0113:
            int r6 = r28.BsUTWEAMAI()
            if (r6 >= r3) goto L_0x01f6
            int r6 = r28.OooOOOo()
            int r20 = r28.OooOOOo()
            int r21 = r28.BsUTWEAMAI()
            int r11 = r21 + r20
            if (r11 <= r3) goto L_0x012e
            r22 = r4
            r8 = 4
            goto L_0x01f9
        L_0x012e:
            r20 = 172(0xac, float:2.41E-43)
            r21 = 135(0x87, float:1.89E-43)
            r22 = 129(0x81, float:1.81E-43)
            if (r6 != r13) goto L_0x0166
            long r23 = r28.OooOOo()
            r25 = 1094921523(0x41432d33, double:5.409631094E-315)
            int r6 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r6 != 0) goto L_0x0144
            r17 = r22
            goto L_0x0161
        L_0x0144:
            r25 = 1161904947(0x45414333, double:5.74057318E-315)
            int r6 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r6 != 0) goto L_0x014e
            r17 = r21
            goto L_0x0161
        L_0x014e:
            r25 = 1094921524(0x41432d34, double:5.4096311E-315)
            int r6 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r6 != 0) goto L_0x0158
        L_0x0155:
            r17 = r20
            goto L_0x0161
        L_0x0158:
            r20 = 1212503619(0x48455643, double:5.990563836E-315)
            int r6 = (r23 > r20 ? 1 : (r23 == r20 ? 0 : -1))
            if (r6 != 0) goto L_0x0161
            r17 = 36
        L_0x0161:
            r22 = r4
        L_0x0163:
            r8 = 4
            goto L_0x01e5
        L_0x0166:
            r13 = 106(0x6a, float:1.49E-43)
            if (r6 != r13) goto L_0x0171
            r17 = r22
            r8 = 4
            r22 = r4
            goto L_0x01e5
        L_0x0171:
            r13 = 122(0x7a, float:1.71E-43)
            if (r6 != r13) goto L_0x017a
            r22 = r4
            r17 = r21
            goto L_0x0163
        L_0x017a:
            r13 = 127(0x7f, float:1.78E-43)
            if (r6 != r13) goto L_0x0185
            int r6 = r28.OooOOOo()
            if (r6 != r15) goto L_0x0161
            goto L_0x0155
        L_0x0185:
            r13 = 123(0x7b, float:1.72E-43)
            if (r6 != r13) goto L_0x0190
            r6 = 138(0x8a, float:1.93E-43)
            r22 = r4
            r17 = r6
            goto L_0x0163
        L_0x0190:
            r13 = 10
            if (r6 != r13) goto L_0x019f
            java.nio.charset.Charset r6 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r6 = r1.OooOOO(r8, r6)
            java.lang.String r18 = r6.trim()
            goto L_0x0161
        L_0x019f:
            r13 = 89
            if (r6 != r13) goto L_0x01da
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x01a8:
            int r13 = r28.BsUTWEAMAI()
            if (r13 >= r11) goto L_0x01d2
            java.nio.charset.Charset r13 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r13 = r1.OooOOO(r8, r13)
            java.lang.String r13 = r13.trim()
            r28.OooOOOo()
            r8 = 4
            byte[] r15 = new byte[r8]
            r22 = r4
            r4 = 0
            r1.OyIbF7L6XB(r15, r4, r8)
            oOOO0O0O.o0OOoOo.Oooo00O r4 = new oOOO0O0O.o0OOoOo.Oooo00O
            r4.<init>(r13, r15)
            r6.add(r4)
            r4 = r22
            r8 = 3
            r15 = 21
            goto L_0x01a8
        L_0x01d2:
            r22 = r4
            r8 = 4
            r19 = r6
            r17 = 89
            goto L_0x01e5
        L_0x01da:
            r22 = r4
            r8 = 4
            r4 = 111(0x6f, float:1.56E-43)
            if (r6 != r4) goto L_0x01e5
            r4 = 257(0x101, float:3.6E-43)
            r17 = r4
        L_0x01e5:
            int r4 = r28.BsUTWEAMAI()
            int r11 = r11 - r4
            r1.OooOoo0(r11)
            r11 = r8
            r4 = r22
            r8 = 3
            r13 = 5
            r15 = 21
            goto L_0x0113
        L_0x01f6:
            r22 = r4
            r8 = r11
        L_0x01f9:
            r1.OooOoOO(r3)
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r4 = new com.moloco.sdk.internal.publisher.R7N8DF4OVS
            byte[] r6 = r28.DxDJysLV5r()
            byte[] r3 = java.util.Arrays.copyOfRange(r6, r12, r3)
            r6 = r17
            r11 = r18
            r12 = r19
            r4.<init>((int) r6, (java.lang.String) r11, (java.util.ArrayList) r12, (byte[]) r3)
            r3 = 6
            if (r9 == r3) goto L_0x0215
            r3 = 5
            if (r9 != r3) goto L_0x0216
        L_0x0215:
            r9 = r6
        L_0x0216:
            int r10 = r10 + 5
            int r5 = r5 - r10
            int r3 = r2.mode
            r6 = 2
            if (r3 != r6) goto L_0x0222
            r3 = r9
            goto L_0x0223
        L_0x0222:
            r3 = r14
        L_0x0223:
            android.util.SparseBooleanArray r10 = r2.trackIds
            boolean r10 = r10.get(r3)
            if (r10 == 0) goto L_0x0230
            r10 = 21
            goto L_0x0265
        L_0x0230:
            int r10 = r2.mode
            if (r10 != r6) goto L_0x023f
            r10 = 21
            if (r9 != r10) goto L_0x0241
            oOOO0O0O.o0OOoOo.Oooo0O0 r4 = r2.id3Reader
            goto L_0x024b
        L_0x023f:
            r10 = 21
        L_0x0241:
            oOOO0O0O.o0OOoOo.Oooo00o r11 = r2.payloadReaderFactory
            oOOO0O0O.o0OOoOo.cWbN6pumKk r11 = (oOOO0O0O.o0OOoOo.C4450cWbN6pumKk) r11
            oOOO0O0O.o0OOoOo.Oooo0O0 r4 = r11.HISPj7KHQ7(r9, r4)
        L_0x024b:
            int r9 = r2.mode
            if (r9 != r6) goto L_0x025b
            android.util.SparseIntArray r6 = r0.trackIdToPidScratch
            r9 = 8192(0x2000, float:1.14794E-41)
            int r6 = r6.get(r3, r9)
            if (r14 >= r6) goto L_0x0265
        L_0x025b:
            android.util.SparseIntArray r6 = r0.trackIdToPidScratch
            r6.put(r3, r14)
            android.util.SparseArray<oOOO0O0O.o0OOoOo.Oooo0O0> r6 = r0.trackIdToReaderScratch
            r6.put(r3, r4)
        L_0x0265:
            r11 = r8
            r15 = r10
            r4 = r22
            r3 = 2
            r6 = 0
            r8 = 3
            r10 = 13
            r12 = 12
            r13 = 8192(0x2000, float:1.14794E-41)
            goto L_0x00da
        L_0x0274:
            r22 = r4
            android.util.SparseIntArray r1 = r0.trackIdToPidScratch
            int r1 = r1.size()
            r4 = 0
        L_0x027d:
            if (r4 >= r1) goto L_0x02d0
            android.util.SparseIntArray r3 = r0.trackIdToPidScratch
            int r3 = r3.keyAt(r4)
            android.util.SparseIntArray r5 = r0.trackIdToPidScratch
            int r5 = r5.valueAt(r4)
            android.util.SparseBooleanArray r6 = r2.trackIds
            r8 = 1
            r6.put(r3, r8)
            android.util.SparseBooleanArray r6 = r2.trackPids
            r6.put(r5, r8)
            android.util.SparseArray<oOOO0O0O.o0OOoOo.Oooo0O0> r6 = r0.trackIdToReaderScratch
            java.lang.Object r6 = r6.valueAt(r4)
            oOOO0O0O.o0OOoOo.Oooo0O0 r6 = (oOOO0O0O.o0OOoOo.C4444Oooo0O0) r6
            if (r6 == 0) goto L_0x02c7
            oOOO0O0O.o0OOoOo.Oooo0O0 r8 = r2.id3Reader
            if (r6 == r8) goto L_0x02bb
            oOOO0O0O.o0OOo0oO.OooO0oo r8 = r2.output
            oOOO0O0O.o0OOoOo.Oooo0 r9 = new oOOO0O0O.o0OOoOo.Oooo0
            r10 = 8192(0x2000, float:1.14794E-41)
            r9.<init>(r7, r3, r10)
            r3 = r22
            r6.Wja3o2vx62(r3, r8, r9)
            goto L_0x02bf
        L_0x02bb:
            r3 = r22
            r10 = 8192(0x2000, float:1.14794E-41)
        L_0x02bf:
            android.util.SparseArray r8 = r2.tsPayloadReaders
            r8.put(r5, r6)
            goto L_0x02cb
        L_0x02c7:
            r3 = r22
            r10 = 8192(0x2000, float:1.14794E-41)
        L_0x02cb:
            int r4 = r4 + 1
            r22 = r3
            goto L_0x027d
        L_0x02d0:
            int r1 = r2.mode
            r3 = 2
            if (r1 != r3) goto L_0x02ec
            boolean r1 = r2.tracksEnded
            if (r1 != 0) goto L_0x0318
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r2.output
            r1.endTracks()
            r1 = 0
            r2.remainingPmts = r1
            r2.tracksEnded = true
            goto L_0x0318
        L_0x02ec:
            r1 = 0
            android.util.SparseArray r3 = r2.tsPayloadReaders
            int r4 = r0.pid
            r3.remove(r4)
            int r3 = r2.mode
            r4 = 1
            if (r3 != r4) goto L_0x02ff
            r6 = r1
            goto L_0x0305
        L_0x02ff:
            int r1 = r2.remainingPmts
            int r6 = r1 + -1
        L_0x0305:
            r2.remainingPmts = r6
            int r1 = r2.remainingPmts
            if (r1 != 0) goto L_0x0318
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r2.output
            r1.endTracks()
            r2.tracksEnded = true
        L_0x0318:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4440OooOooo.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4649Oooo0OO oooo0OO, C4319OooO0oo oooO0oo, Oooo0 oooo0) {
    }
}
