package oOOO0O0O.o00OOO;

import android.util.SparseArray;
import android.util.SparseIntArray;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;

/* renamed from: oOOO0O0O.o00OOO.Oooo00o  reason: case insensitive filesystem */
public final class C2316Oooo00o implements C2310OooOoOO {
    private static final int TS_PMT_DESC_AC3 = 106;
    private static final int TS_PMT_DESC_AIT = 111;
    private static final int TS_PMT_DESC_DTS = 123;
    private static final int TS_PMT_DESC_DVBSUBS = 89;
    private static final int TS_PMT_DESC_DVB_EXT = 127;
    private static final int TS_PMT_DESC_DVB_EXT_AC4 = 21;
    private static final int TS_PMT_DESC_DVB_EXT_DTS_HD = 14;
    private static final int TS_PMT_DESC_DVB_EXT_DTS_UHD = 33;
    private static final int TS_PMT_DESC_EAC3 = 122;
    private static final int TS_PMT_DESC_ISO639_LANG = 10;
    private static final int TS_PMT_DESC_REGISTRATION = 5;
    public final /* synthetic */ Oooo0 HISPj7KHQ7;
    private final int pid;
    private final OooOOOO pmtScratch = new OooOOOO(new byte[5], 5);
    private final SparseIntArray trackIdToPidScratch = new SparseIntArray();
    private final SparseArray<C2321Oooo0oO> trackIdToReaderScratch = new SparseArray<>();

    public C2316Oooo00o(Oooo0 oooo0, int i) {
        this.HISPj7KHQ7 = oooo0;
        this.pid = i;
    }

    public final void HISPj7KHQ7(C1918OooOo0O oooOo0O, C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0282 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r34) {
        /*
            r33 = this;
            r0 = r33
            r1 = r34
            int r2 = r34.OooOOo()
            r3 = 2
            if (r2 == r3) goto L_0x000c
            return
        L_0x000c:
            oOOO0O0O.o00OOO.Oooo0 r2 = r0.HISPj7KHQ7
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
            oOOO0O0O.o00O00O.OooOo0O r4 = new oOOO0O0O.o00O00O.OooOo0O
            java.util.List r7 = r2.timestampAdjusters
            java.lang.Object r7 = r7.get(r6)
            oOOO0O0O.o00O00O.OooOo0O r7 = (oOOO0O0O.o00O00O.C1918OooOo0O) r7
            long r7 = r7.DxDJysLV5r()
            r4.<init>(r7)
            java.util.List r7 = r2.timestampAdjusters
            r7.add(r4)
            goto L_0x0048
        L_0x003e:
            java.util.List r4 = r2.timestampAdjusters
            java.lang.Object r4 = r4.get(r6)
            oOOO0O0O.o00O00O.OooOo0O r4 = (oOOO0O0O.o00O00O.C1918OooOo0O) r4
        L_0x0048:
            int r7 = r34.OooOOo()
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 != 0) goto L_0x0051
            return
        L_0x0051:
            r1.OooOooo(r5)
            int r7 = r34.OooOo()
            r8 = 3
            r1.OooOooo(r8)
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            byte[] r10 = r9.HISPj7KHQ7
            r1.OooO00o(r10, r6, r3)
            r9.OooO0o0(r6)
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            r9.OooO0oO(r8)
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            r10 = 13
            int r9 = r9.SJowARcXwM(r10)
            r2.pcrPid = r9
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            byte[] r11 = r9.HISPj7KHQ7
            r1.OooO00o(r11, r6, r3)
            r9.OooO0o0(r6)
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            r11 = 4
            r9.OooO0oO(r11)
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            r12 = 12
            int r9 = r9.SJowARcXwM(r12)
            r1.OooOooo(r9)
            int r9 = r2.mode
            r13 = 8192(0x2000, float:1.14794E-41)
            r14 = 21
            if (r9 != r3) goto L_0x00d4
            oOOO0O0O.o00OOO.Oooo0oO r9 = r2.id3Reader
            if (r9 != 0) goto L_0x00d4
            oOOO0O0O.o00OOO.Oooo0OO r9 = new oOOO0O0O.o00OOO.Oooo0OO
            byte[] r20 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS
            r17 = 0
            r18 = 0
            r16 = 21
            r19 = 0
            r15 = r9
            r15.<init>(r16, r17, r18, r19, r20)
            oOOO0O0O.o00OOO.Oooo0o0 r15 = r2.payloadReaderFactory
            oOOO0O0O.o00OOO.SJowARcXwM r15 = (oOOO0O0O.o00OOO.SJowARcXwM) r15
            oOOO0O0O.o00OOO.Oooo0oO r9 = r15.HISPj7KHQ7(r14, r9)
            r2.id3Reader = r9
            oOOO0O0O.o00OOO.Oooo0oO r9 = r2.id3Reader
            if (r9 == 0) goto L_0x00d4
            oOOO0O0O.o00OOO.Oooo0oO r9 = r2.id3Reader
            oOOO0O0O.o00O0OoO.OooOOo r15 = r2.output
            oOOO0O0O.o00OOO.Oooo0o r5 = new oOOO0O0O.o00OOO.Oooo0o
            r5.<init>(r7, r14, r13)
            r9.HISPj7KHQ7(r4, r15, r5)
        L_0x00d4:
            android.util.SparseArray<oOOO0O0O.o00OOO.Oooo0oO> r5 = r0.trackIdToReaderScratch
            r5.clear()
            android.util.SparseIntArray r5 = r0.trackIdToPidScratch
            r5.clear()
            int r5 = r34.HISPj7KHQ7()
        L_0x00e2:
            if (r5 <= 0) goto L_0x0291
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            byte[] r15 = r9.HISPj7KHQ7
            r13 = 5
            r1.OooO00o(r15, r6, r13)
            r9.OooO0o0(r6)
            oOOO0O0O.o00O00O.OooOOOO r9 = r0.pmtScratch
            r15 = 8
            int r9 = r9.SJowARcXwM(r15)
            oOOO0O0O.o00O00O.OooOOOO r15 = r0.pmtScratch
            r15.OooO0oO(r8)
            oOOO0O0O.o00O00O.OooOOOO r15 = r0.pmtScratch
            int r15 = r15.SJowARcXwM(r10)
            oOOO0O0O.o00O00O.OooOOOO r10 = r0.pmtScratch
            r10.OooO0oO(r11)
            oOOO0O0O.o00O00O.OooOOOO r10 = r0.pmtScratch
            int r10 = r10.SJowARcXwM(r12)
            int r12 = r34.BsUTWEAMAI()
            int r3 = r12 + r10
            r21 = -1
            r22 = 0
            r26 = r6
            r25 = r22
            r27 = r25
        L_0x011d:
            int r6 = r34.BsUTWEAMAI()
            if (r6 >= r3) goto L_0x0214
            int r6 = r34.OooOOo()
            int r23 = r34.OooOOo()
            int r24 = r34.BsUTWEAMAI()
            int r11 = r24 + r23
            if (r11 <= r3) goto L_0x0138
            r31 = r4
            r8 = 4
            goto L_0x0217
        L_0x0138:
            r23 = 172(0xac, float:2.41E-43)
            r24 = 135(0x87, float:1.89E-43)
            r28 = 129(0x81, float:1.81E-43)
            if (r6 != r13) goto L_0x0170
            long r29 = r34.OooOo00()
            r31 = 1094921523(0x41432d33, double:5.409631094E-315)
            int r6 = (r29 > r31 ? 1 : (r29 == r31 ? 0 : -1))
            if (r6 != 0) goto L_0x014e
            r21 = r28
            goto L_0x016b
        L_0x014e:
            r31 = 1161904947(0x45414333, double:5.74057318E-315)
            int r6 = (r29 > r31 ? 1 : (r29 == r31 ? 0 : -1))
            if (r6 != 0) goto L_0x0158
            r21 = r24
            goto L_0x016b
        L_0x0158:
            r31 = 1094921524(0x41432d34, double:5.4096311E-315)
            int r6 = (r29 > r31 ? 1 : (r29 == r31 ? 0 : -1))
            if (r6 != 0) goto L_0x0162
        L_0x015f:
            r21 = r23
            goto L_0x016b
        L_0x0162:
            r23 = 1212503619(0x48455643, double:5.990563836E-315)
            int r6 = (r29 > r23 ? 1 : (r29 == r23 ? 0 : -1))
            if (r6 != 0) goto L_0x016b
            r21 = 36
        L_0x016b:
            r31 = r4
        L_0x016d:
            r8 = 4
            goto L_0x0203
        L_0x0170:
            r13 = 106(0x6a, float:1.49E-43)
            if (r6 != r13) goto L_0x0179
            r31 = r4
            r21 = r28
            goto L_0x016d
        L_0x0179:
            r13 = 122(0x7a, float:1.71E-43)
            if (r6 != r13) goto L_0x0182
            r31 = r4
            r21 = r24
            goto L_0x016d
        L_0x0182:
            r13 = 127(0x7f, float:1.78E-43)
            if (r6 != r13) goto L_0x019b
            int r6 = r34.OooOOo()
            if (r6 != r14) goto L_0x018d
            goto L_0x015f
        L_0x018d:
            r13 = 14
            if (r6 != r13) goto L_0x0194
            r21 = 136(0x88, float:1.9E-43)
            goto L_0x016b
        L_0x0194:
            r13 = 33
            if (r6 != r13) goto L_0x016b
            r21 = 139(0x8b, float:1.95E-43)
            goto L_0x016b
        L_0x019b:
            r13 = 123(0x7b, float:1.72E-43)
            if (r6 != r13) goto L_0x01a6
            r6 = 138(0x8a, float:1.93E-43)
            r31 = r4
            r21 = r6
            goto L_0x016d
        L_0x01a6:
            r13 = 10
            if (r6 != r13) goto L_0x01bd
            java.nio.charset.Charset r6 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r6 = r1.OooOOOo(r8, r6)
            java.lang.String r6 = r6.trim()
            int r26 = r34.OooOOo()
            r31 = r4
            r25 = r6
            goto L_0x016d
        L_0x01bd:
            r13 = 89
            if (r6 != r13) goto L_0x01f8
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x01c6:
            int r13 = r34.BsUTWEAMAI()
            if (r13 >= r11) goto L_0x01f0
            java.nio.charset.Charset r13 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r13 = r1.OooOOOo(r8, r13)
            java.lang.String r13 = r13.trim()
            r34.OooOOo()
            r8 = 4
            byte[] r14 = new byte[r8]
            r31 = r4
            r4 = 0
            r1.OooO00o(r14, r4, r8)
            oOOO0O0O.o00OOO.Oooo0O0 r4 = new oOOO0O0O.o00OOO.Oooo0O0
            r4.<init>(r13, r14)
            r6.add(r4)
            r4 = r31
            r8 = 3
            r14 = 21
            goto L_0x01c6
        L_0x01f0:
            r31 = r4
            r8 = 4
            r27 = r6
            r21 = 89
            goto L_0x0203
        L_0x01f8:
            r31 = r4
            r8 = 4
            r4 = 111(0x6f, float:1.56E-43)
            if (r6 != r4) goto L_0x0203
            r4 = 257(0x101, float:3.6E-43)
            r21 = r4
        L_0x0203:
            int r4 = r34.BsUTWEAMAI()
            int r11 = r11 - r4
            r1.OooOooo(r11)
            r11 = r8
            r4 = r31
            r8 = 3
            r13 = 5
            r14 = 21
            goto L_0x011d
        L_0x0214:
            r31 = r4
            r8 = r11
        L_0x0217:
            r1.OooOooO(r3)
            oOOO0O0O.o00OOO.Oooo0OO r4 = new oOOO0O0O.o00OOO.Oooo0OO
            byte[] r6 = r34.DxDJysLV5r()
            byte[] r28 = java.util.Arrays.copyOfRange(r6, r12, r3)
            r23 = r4
            r24 = r21
            r23.<init>(r24, r25, r26, r27, r28)
            r3 = 6
            if (r9 == r3) goto L_0x0231
            r3 = 5
            if (r9 != r3) goto L_0x0233
        L_0x0231:
            r9 = r21
        L_0x0233:
            int r10 = r10 + 5
            int r5 = r5 - r10
            int r3 = r2.mode
            r6 = 2
            if (r3 != r6) goto L_0x023f
            r3 = r9
            goto L_0x0240
        L_0x023f:
            r3 = r15
        L_0x0240:
            android.util.SparseBooleanArray r10 = r2.trackIds
            boolean r10 = r10.get(r3)
            if (r10 == 0) goto L_0x024d
            r10 = 21
            goto L_0x0282
        L_0x024d:
            int r10 = r2.mode
            if (r10 != r6) goto L_0x025c
            r10 = 21
            if (r9 != r10) goto L_0x025e
            oOOO0O0O.o00OOO.Oooo0oO r4 = r2.id3Reader
            goto L_0x0268
        L_0x025c:
            r10 = 21
        L_0x025e:
            oOOO0O0O.o00OOO.Oooo0o0 r11 = r2.payloadReaderFactory
            oOOO0O0O.o00OOO.SJowARcXwM r11 = (oOOO0O0O.o00OOO.SJowARcXwM) r11
            oOOO0O0O.o00OOO.Oooo0oO r4 = r11.HISPj7KHQ7(r9, r4)
        L_0x0268:
            int r9 = r2.mode
            if (r9 != r6) goto L_0x0278
            android.util.SparseIntArray r6 = r0.trackIdToPidScratch
            r9 = 8192(0x2000, float:1.14794E-41)
            int r6 = r6.get(r3, r9)
            if (r15 >= r6) goto L_0x0282
        L_0x0278:
            android.util.SparseIntArray r6 = r0.trackIdToPidScratch
            r6.put(r3, r15)
            android.util.SparseArray<oOOO0O0O.o00OOO.Oooo0oO> r6 = r0.trackIdToReaderScratch
            r6.put(r3, r4)
        L_0x0282:
            r11 = r8
            r14 = r10
            r4 = r31
            r3 = 2
            r6 = 0
            r8 = 3
            r10 = 13
            r12 = 12
            r13 = 8192(0x2000, float:1.14794E-41)
            goto L_0x00e2
        L_0x0291:
            r31 = r4
            android.util.SparseIntArray r1 = r0.trackIdToPidScratch
            int r1 = r1.size()
            r4 = 0
        L_0x029a:
            if (r4 >= r1) goto L_0x02ed
            android.util.SparseIntArray r3 = r0.trackIdToPidScratch
            int r3 = r3.keyAt(r4)
            android.util.SparseIntArray r5 = r0.trackIdToPidScratch
            int r5 = r5.valueAt(r4)
            android.util.SparseBooleanArray r6 = r2.trackIds
            r8 = 1
            r6.put(r3, r8)
            android.util.SparseBooleanArray r6 = r2.trackPids
            r6.put(r5, r8)
            android.util.SparseArray<oOOO0O0O.o00OOO.Oooo0oO> r6 = r0.trackIdToReaderScratch
            java.lang.Object r6 = r6.valueAt(r4)
            oOOO0O0O.o00OOO.Oooo0oO r6 = (oOOO0O0O.o00OOO.C2321Oooo0oO) r6
            if (r6 == 0) goto L_0x02e4
            oOOO0O0O.o00OOO.Oooo0oO r8 = r2.id3Reader
            if (r6 == r8) goto L_0x02d8
            oOOO0O0O.o00O0OoO.OooOOo r8 = r2.output
            oOOO0O0O.o00OOO.Oooo0o r9 = new oOOO0O0O.o00OOO.Oooo0o
            r10 = 8192(0x2000, float:1.14794E-41)
            r9.<init>(r7, r3, r10)
            r3 = r31
            r6.HISPj7KHQ7(r3, r8, r9)
            goto L_0x02dc
        L_0x02d8:
            r3 = r31
            r10 = 8192(0x2000, float:1.14794E-41)
        L_0x02dc:
            android.util.SparseArray r8 = r2.tsPayloadReaders
            r8.put(r5, r6)
            goto L_0x02e8
        L_0x02e4:
            r3 = r31
            r10 = 8192(0x2000, float:1.14794E-41)
        L_0x02e8:
            int r4 = r4 + 1
            r31 = r3
            goto L_0x029a
        L_0x02ed:
            int r1 = r2.mode
            r3 = 2
            if (r1 != r3) goto L_0x0309
            boolean r1 = r2.tracksEnded
            if (r1 != 0) goto L_0x0335
            oOOO0O0O.o00O0OoO.OooOOo r1 = r2.output
            r1.endTracks()
            r1 = 0
            r2.remainingPmts = r1
            r2.tracksEnded = true
            goto L_0x0335
        L_0x0309:
            r1 = 0
            android.util.SparseArray r3 = r2.tsPayloadReaders
            int r4 = r0.pid
            r3.remove(r4)
            int r3 = r2.mode
            r4 = 1
            if (r3 != r4) goto L_0x031c
            r6 = r1
            goto L_0x0322
        L_0x031c:
            int r1 = r2.remainingPmts
            int r6 = r1 + -1
        L_0x0322:
            r2.remainingPmts = r6
            int r1 = r2.remainingPmts
            if (r1 != 0) goto L_0x0335
            oOOO0O0O.o00O0OoO.OooOOo r1 = r2.output
            r1.endTracks()
            r2.tracksEnded = true
        L_0x0335:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.C2316Oooo00o.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }
}
