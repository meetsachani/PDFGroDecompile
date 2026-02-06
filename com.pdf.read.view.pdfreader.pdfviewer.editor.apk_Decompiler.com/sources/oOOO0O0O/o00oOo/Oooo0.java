package oOOO0O0O.o00OOO;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.o00OO0o.C2267OooOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Oooo0 implements C2185OooOOOo {
    private static final long AC3_FORMAT_IDENTIFIER = 1094921523;
    private static final long AC4_FORMAT_IDENTIFIER = 1094921524;
    private static final int BUFFER_SIZE = 9400;
    private static final long E_AC3_FORMAT_IDENTIFIER = 1161904947;
    private static final long HEVC_FORMAT_IDENTIFIER = 1212503619;
    private static final int MAX_PID_PLUS_ONE = 8192;
    private static final int SNIFF_TS_PACKET_COUNT = 5;
    private static final int TS_PAT_PID = 0;
    private int bytesSinceLastSync;
    private final SparseIntArray continuityCounters;
    private final Oooo000 durationReader;
    private final int extractorFlags;
    private boolean hasOutputSeekMap;
    /* access modifiers changed from: private */
    public C2321Oooo0oO id3Reader;
    /* access modifiers changed from: private */
    public final int mode;
    /* access modifiers changed from: private */
    public C2186OooOOo output;
    /* access modifiers changed from: private */
    public final C2320Oooo0o0 payloadReaderFactory;
    /* access modifiers changed from: private */
    public int pcrPid;
    private boolean pendingSeekToStart;
    /* access modifiers changed from: private */
    public int remainingPmts;
    private final C2263OooO0o subtitleParserFactory;
    /* access modifiers changed from: private */
    public final List<C1918OooOo0O> timestampAdjusters;
    private final int timestampSearchBytes;
    /* access modifiers changed from: private */
    public final SparseBooleanArray trackIds;
    /* access modifiers changed from: private */
    public final SparseBooleanArray trackPids;
    /* access modifiers changed from: private */
    public boolean tracksEnded;
    private C2314OooOooo tsBinarySearchSeeker;
    private final C1913OooOOOo tsPacketBuffer;
    /* access modifiers changed from: private */
    public final SparseArray<C2321Oooo0oO> tsPayloadReaders;

    public Oooo0(int i, int i2, C2263OooO0o oooO0o, C1918OooOo0O oooOo0O, SJowARcXwM sJowARcXwM, int i3) {
        this.payloadReaderFactory = sJowARcXwM;
        this.timestampSearchBytes = i3;
        this.mode = i;
        this.extractorFlags = i2;
        this.subtitleParserFactory = oooO0o;
        if (i == 1 || i == 2) {
            this.timestampAdjusters = Collections.singletonList(oooOo0O);
        } else {
            ArrayList arrayList = new ArrayList();
            this.timestampAdjusters = arrayList;
            arrayList.add(oooOo0O);
        }
        this.tsPacketBuffer = new C1913OooOOOo(new byte[BUFFER_SIZE], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.trackIds = sparseBooleanArray;
        this.trackPids = new SparseBooleanArray();
        SparseArray<C2321Oooo0oO> sparseArray = new SparseArray<>();
        this.tsPayloadReaders = sparseArray;
        this.continuityCounters = new SparseIntArray();
        this.durationReader = new Oooo000(i3);
        this.output = C2186OooOOo.OooO0OO;
        this.pcrPid = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.tsPayloadReaders.put(sparseArray2.keyAt(i4), (C2321Oooo0oO) sparseArray2.valueAt(i4));
        }
        this.tsPayloadReaders.put(0, new C2312OooOoo0(new C2315Oooo00O(this)));
        this.id3Reader = null;
    }

    public static /* synthetic */ void OooO0O0(Oooo0 oooo0) {
        oooo0.remainingPmts++;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        byte[] DxDJysLV5r = this.tsPacketBuffer.DxDJysLV5r();
        C2178OooO0oo oooO0oo = (C2178OooO0oo) oooOOo0;
        oooO0oo.peekFully(DxDJysLV5r, 0, 940, false);
        int i = 0;
        while (i < 188) {
            int i2 = 0;
            while (i2 < 5) {
                if (DxDJysLV5r[(i2 * 188) + i] != 71) {
                    i++;
                } else {
                    i2++;
                }
            }
            oooO0oo.skipFully(i);
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v0, resolved type: oOOO0O0O.o00O0OoO.OooO0Oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: oOOO0O0O.o00OOO.OooOooo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(oOOO0O0O.o00O0OoO.C2187OooOOo0 r30, oOOO0O0O.o00O0OoO.C2201Oooo00o r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            long r17 = r30.getLength()
            int r3 = r0.mode
            r14 = 1
            r15 = 0
            r12 = 2
            if (r3 != r12) goto L_0x0013
            r13 = r14
            goto L_0x0014
        L_0x0013:
            r13 = r15
        L_0x0014:
            boolean r3 = r0.tracksEnded
            r19 = -1
            if (r3 == 0) goto L_0x00ca
            int r3 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r3 == 0) goto L_0x0031
            if (r13 != 0) goto L_0x0031
            oOOO0O0O.o00OOO.Oooo000 r3 = r0.durationReader
            boolean r3 = r3.DxDJysLV5r()
            if (r3 != 0) goto L_0x0031
            oOOO0O0O.o00OOO.Oooo000 r3 = r0.durationReader
            int r4 = r0.pcrPid
            int r1 = r3.BsUTWEAMAI(r1, r2, r4)
            return r1
        L_0x0031:
            boolean r3 = r0.hasOutputSeekMap
            if (r3 != 0) goto L_0x009f
            r0.hasOutputSeekMap = r14
            oOOO0O0O.o00OOO.Oooo000 r3 = r0.durationReader
            long r3 = r3.Wja3o2vx62()
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x008c
            oOOO0O0O.o00OOO.OooOooo r10 = new oOOO0O0O.o00OOO.OooOooo
            oOOO0O0O.o00OOO.Oooo000 r3 = r0.durationReader
            oOOO0O0O.o00O00O.OooOo0O r3 = r3.eyd3OXAZgV()
            oOOO0O0O.o00OOO.Oooo000 r4 = r0.durationReader
            long r6 = r4.Wja3o2vx62()
            int r4 = r0.pcrPid
            int r5 = r0.timestampSearchBytes
            oOOO0O0O.o0000o0O.OooOO0o r8 = new oOOO0O0O.o0000o0O.OooOO0o
            r9 = 26
            r8.<init>(r9)
            oOOO0O0O.o00OOO.OooOooO r9 = new oOOO0O0O.o00OOO.OooOooO
            r9.<init>(r4, r3, r5)
            r3 = 1
            long r21 = r6 + r3
            r16 = 940(0x3ac, float:1.317E-42)
            r23 = 0
            r25 = 188(0xbc, double:9.3E-322)
            r3 = r10
            r4 = r8
            r5 = r9
            r8 = r21
            r27 = r10
            r10 = r23
            r28 = r13
            r12 = r17
            r14 = r25
            r3.<init>(r4, r5, r6, r8, r10, r12, r14, r16)
            r3 = r27
            r0.tsBinarySearchSeeker = r3
            oOOO0O0O.o00O0OoO.OooOOo r4 = r0.output
            oOOO0O0O.o00O0OoO.SJowARcXwM r3 = r3.HISPj7KHQ7
            r4.SJowARcXwM(r3)
            goto L_0x00a1
        L_0x008c:
            r28 = r13
            oOOO0O0O.o00O0OoO.OooOOo r3 = r0.output
            oOOO0O0O.o00O0OoO.Oooo0O0 r4 = new oOOO0O0O.o00O0OoO.Oooo0O0
            oOOO0O0O.o00OOO.Oooo000 r5 = r0.durationReader
            long r5 = r5.Wja3o2vx62()
            r4.<init>(r5)
            r3.SJowARcXwM(r4)
            goto L_0x00a1
        L_0x009f:
            r28 = r13
        L_0x00a1:
            boolean r3 = r0.pendingSeekToStart
            if (r3 == 0) goto L_0x00bb
            r3 = 0
            r0.pendingSeekToStart = r3
            r4 = 0
            r0.seek(r4, r4)
            long r6 = r30.getPosition()
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x00b9
            r2.HISPj7KHQ7 = r4
            r4 = 1
            return r4
        L_0x00b9:
            r4 = 1
            goto L_0x00bd
        L_0x00bb:
            r3 = 0
            goto L_0x00b9
        L_0x00bd:
            oOOO0O0O.o00OOO.OooOooo r5 = r0.tsBinarySearchSeeker
            if (r5 == 0) goto L_0x00ce
            oOOO0O0O.o00O0OoO.OyIbF7L6XB r6 = r5.eyd3OXAZgV
            if (r6 == 0) goto L_0x00ce
            int r1 = r5.HISPj7KHQ7(r1, r2)
            return r1
        L_0x00ca:
            r28 = r13
            r4 = r14
            r3 = r15
        L_0x00ce:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.tsPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.tsPacketBuffer
            int r5 = r5.BsUTWEAMAI()
            int r5 = 9400 - r5
            r6 = 188(0xbc, float:2.63E-43)
            if (r5 >= r6) goto L_0x00f6
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.tsPacketBuffer
            int r5 = r5.HISPj7KHQ7()
            if (r5 <= 0) goto L_0x00f1
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.tsPacketBuffer
            int r7 = r7.BsUTWEAMAI()
            java.lang.System.arraycopy(r2, r7, r2, r3, r5)
        L_0x00f1:
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.tsPacketBuffer
            r7.OooOoo0(r2, r5)
        L_0x00f6:
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.tsPacketBuffer
            int r5 = r5.HISPj7KHQ7()
            if (r5 >= r6) goto L_0x0146
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.tsPacketBuffer
            int r5 = r5.R7N8DF4OVS()
            int r7 = 9400 - r5
            int r7 = r1.read(r2, r5, r7)
            r8 = -1
            if (r7 != r8) goto L_0x013d
            r15 = r3
        L_0x010e:
            android.util.SparseArray<oOOO0O0O.o00OOO.Oooo0oO> r1 = r0.tsPayloadReaders
            int r1 = r1.size()
            if (r15 >= r1) goto L_0x013c
            android.util.SparseArray<oOOO0O0O.o00OOO.Oooo0oO> r1 = r0.tsPayloadReaders
            java.lang.Object r1 = r1.valueAt(r15)
            oOOO0O0O.o00OOO.Oooo0oO r1 = (oOOO0O0O.o00OOO.C2321Oooo0oO) r1
            boolean r2 = r1 instanceof oOOO0O0O.o00OOO.C2305OooOo0
            if (r2 == 0) goto L_0x0135
            oOOO0O0O.o00OOO.OooOo0 r1 = (oOOO0O0O.o00OOO.C2305OooOo0) r1
            r14 = r28
            boolean r2 = r1.eyd3OXAZgV(r14)
            if (r2 == 0) goto L_0x0137
            oOOO0O0O.o00O00O.OooOOOo r2 = new oOOO0O0O.o00O00O.OooOOOo
            r2.<init>()
            r1.Wja3o2vx62(r4, r2)
            goto L_0x0137
        L_0x0135:
            r14 = r28
        L_0x0137:
            int r15 = r15 + 1
            r28 = r14
            goto L_0x010e
        L_0x013c:
            return r8
        L_0x013d:
            r14 = r28
            oOOO0O0O.o00O00O.OooOOOo r8 = r0.tsPacketBuffer
            int r5 = r5 + r7
            r8.OooOoo(r5)
            goto L_0x00f6
        L_0x0146:
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.tsPacketBuffer
            int r1 = r1.BsUTWEAMAI()
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.tsPacketBuffer
            int r2 = r2.R7N8DF4OVS()
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.tsPacketBuffer
            byte[] r5 = r5.DxDJysLV5r()
            r6 = r1
        L_0x0159:
            if (r6 >= r2) goto L_0x0164
            byte r7 = r5[r6]
            r8 = 71
            if (r7 == r8) goto L_0x0164
            int r6 = r6 + 1
            goto L_0x0159
        L_0x0164:
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.tsPacketBuffer
            r5.OooOooO(r6)
            int r5 = r6 + 188
            r7 = 0
            if (r5 <= r2) goto L_0x0185
            int r2 = r0.bytesSinceLastSync
            int r6 = r6 - r1
            int r6 = r6 + r2
            r0.bytesSinceLastSync = r6
            int r1 = r0.mode
            r2 = 2
            if (r1 != r2) goto L_0x0188
            r1 = 376(0x178, float:5.27E-43)
            if (r6 > r1) goto L_0x017e
            goto L_0x0188
        L_0x017e:
            java.lang.String r1 = "Cannot find sync byte. Most likely not a Transport Stream."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r7)
            throw r1
        L_0x0185:
            r2 = 2
            r0.bytesSinceLastSync = r3
        L_0x0188:
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.tsPacketBuffer
            int r1 = r1.R7N8DF4OVS()
            if (r5 <= r1) goto L_0x0191
            return r3
        L_0x0191:
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.tsPacketBuffer
            int r6 = r6.OooO0OO()
            r8 = 8388608(0x800000, float:1.17549435E-38)
            r8 = r8 & r6
            if (r8 == 0) goto L_0x01a2
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.tsPacketBuffer
            r1.OooOooO(r5)
            return r3
        L_0x01a2:
            r8 = 4194304(0x400000, float:5.877472E-39)
            r8 = r8 & r6
            if (r8 == 0) goto L_0x01a9
            r14 = r4
            goto L_0x01aa
        L_0x01a9:
            r14 = r3
        L_0x01aa:
            r8 = 2096896(0x1fff00, float:2.938377E-39)
            r8 = r8 & r6
            int r8 = r8 >> 8
            r9 = r6 & 32
            if (r9 == 0) goto L_0x01b6
            r9 = r4
            goto L_0x01b7
        L_0x01b6:
            r9 = r3
        L_0x01b7:
            r10 = r6 & 16
            if (r10 == 0) goto L_0x01c3
            android.util.SparseArray<oOOO0O0O.o00OOO.Oooo0oO> r7 = r0.tsPayloadReaders
            java.lang.Object r7 = r7.get(r8)
            oOOO0O0O.o00OOO.Oooo0oO r7 = (oOOO0O0O.o00OOO.C2321Oooo0oO) r7
        L_0x01c3:
            if (r7 != 0) goto L_0x01cb
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.tsPacketBuffer
            r1.OooOooO(r5)
            return r3
        L_0x01cb:
            int r10 = r0.mode
            if (r10 == r2) goto L_0x01ee
            r6 = r6 & 15
            android.util.SparseIntArray r10 = r0.continuityCounters
            int r11 = r6 + -1
            int r10 = r10.get(r8, r11)
            android.util.SparseIntArray r11 = r0.continuityCounters
            r11.put(r8, r6)
            if (r10 != r6) goto L_0x01e6
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.tsPacketBuffer
            r1.OooOooO(r5)
            return r3
        L_0x01e6:
            int r10 = r10 + r4
            r10 = r10 & 15
            if (r6 == r10) goto L_0x01ee
            r7.seek()
        L_0x01ee:
            if (r9 == 0) goto L_0x020a
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.tsPacketBuffer
            int r6 = r6.OooOOo()
            oOOO0O0O.o00O00O.OooOOOo r9 = r0.tsPacketBuffer
            int r9 = r9.OooOOo()
            r9 = r9 & 64
            if (r9 == 0) goto L_0x0202
            r15 = r2
            goto L_0x0203
        L_0x0202:
            r15 = r3
        L_0x0203:
            r14 = r14 | r15
            oOOO0O0O.o00O00O.OooOOOo r9 = r0.tsPacketBuffer
            int r6 = r6 - r4
            r9.OooOooo(r6)
        L_0x020a:
            boolean r6 = r0.tracksEnded
            int r9 = r0.mode
            if (r9 == r2) goto L_0x021a
            if (r6 != 0) goto L_0x021a
            android.util.SparseBooleanArray r9 = r0.trackPids
            boolean r8 = r9.get(r8, r3)
            if (r8 != 0) goto L_0x0229
        L_0x021a:
            oOOO0O0O.o00O00O.OooOOOo r8 = r0.tsPacketBuffer
            r8.OooOoo(r5)
            oOOO0O0O.o00O00O.OooOOOo r8 = r0.tsPacketBuffer
            r7.Wja3o2vx62(r14, r8)
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.tsPacketBuffer
            r7.OooOoo(r1)
        L_0x0229:
            int r1 = r0.mode
            if (r1 == r2) goto L_0x0239
            if (r6 != 0) goto L_0x0239
            boolean r1 = r0.tracksEnded
            if (r1 == 0) goto L_0x0239
            int r1 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r1 == 0) goto L_0x0239
            r0.pendingSeekToStart = r4
        L_0x0239:
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.tsPacketBuffer
            r1.OooOooO(r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.Oooo0.Wja3o2vx62(oOOO0O0O.o00O0OoO.OooOOo0, oOOO0O0O.o00O0OoO.Oooo00o):int");
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        if ((this.extractorFlags & 1) == 0) {
            oooOOo = new C2267OooOO0(oooOOo, this.subtitleParserFactory);
        }
        this.output = oooOOo;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        C2314OooOooo oooOooo;
        C8253OooO0Oo.OooOOO0(this.mode != 2);
        int size = this.timestampAdjusters.size();
        for (int i = 0; i < size; i++) {
            C1918OooOo0O oooOo0O = this.timestampAdjusters.get(i);
            boolean z = oooOo0O.R7N8DF4OVS() == C.TIME_UNSET;
            if (!z) {
                long DxDJysLV5r = oooOo0O.DxDJysLV5r();
                z = (DxDJysLV5r == C.TIME_UNSET || DxDJysLV5r == 0 || DxDJysLV5r == j2) ? false : true;
            }
            if (z) {
                oooOo0O.SJowARcXwM(j2);
            }
        }
        if (!(j2 == 0 || (oooOooo = this.tsBinarySearchSeeker) == null)) {
            oooOooo.eyd3OXAZgV(j2);
        }
        this.tsPacketBuffer.OooOoOO(0);
        this.continuityCounters.clear();
        for (int i2 = 0; i2 < this.tsPayloadReaders.size(); i2++) {
            this.tsPayloadReaders.valueAt(i2).seek();
        }
        this.bytesSinceLastSync = 0;
    }
}
