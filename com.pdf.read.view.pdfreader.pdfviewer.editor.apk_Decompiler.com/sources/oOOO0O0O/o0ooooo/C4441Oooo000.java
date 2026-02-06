package oOOO0O0O.o0OOoOo;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;

/* renamed from: oOOO0O0O.o0OOoOo.Oooo000  reason: case insensitive filesystem */
public final class C4441Oooo000 implements C4316OooO0o {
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
    private final C4437OooOoo durationReader;
    private boolean hasOutputSeekMap;
    /* access modifiers changed from: private */
    @Nullable
    public C4444Oooo0O0 id3Reader;
    /* access modifiers changed from: private */
    public final int mode;
    /* access modifiers changed from: private */
    public C4319OooO0oo output;
    /* access modifiers changed from: private */
    public final C4443Oooo00o payloadReaderFactory;
    /* access modifiers changed from: private */
    public int pcrPid;
    private boolean pendingSeekToStart;
    /* access modifiers changed from: private */
    public int remainingPmts;
    /* access modifiers changed from: private */
    public final List<C4649Oooo0OO> timestampAdjusters;
    private final int timestampSearchBytes;
    /* access modifiers changed from: private */
    public final SparseBooleanArray trackIds;
    /* access modifiers changed from: private */
    public final SparseBooleanArray trackPids;
    /* access modifiers changed from: private */
    public boolean tracksEnded;
    private C4438OooOoo0 tsBinarySearchSeeker;
    private final C4643OooOoo0 tsPacketBuffer;
    /* access modifiers changed from: private */
    public final SparseArray<C4444Oooo0O0> tsPayloadReaders;

    public C4441Oooo000(int i, int i2, int i3) {
        C4649Oooo0OO oooo0OO = new C4649Oooo0OO(0);
        this.payloadReaderFactory = new C4450cWbN6pumKk(i2);
        this.timestampSearchBytes = i3;
        this.mode = i;
        if (i == 1 || i == 2) {
            this.timestampAdjusters = Collections.singletonList(oooo0OO);
        } else {
            ArrayList arrayList = new ArrayList();
            this.timestampAdjusters = arrayList;
            arrayList.add(oooo0OO);
        }
        this.tsPacketBuffer = new C4643OooOoo0(new byte[BUFFER_SIZE], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.trackIds = sparseBooleanArray;
        this.trackPids = new SparseBooleanArray();
        SparseArray<C4444Oooo0O0> sparseArray = new SparseArray<>();
        this.tsPayloadReaders = sparseArray;
        this.continuityCounters = new SparseIntArray();
        this.durationReader = new C4437OooOoo(i3);
        this.output = C4319OooO0oo.OooOOO;
        this.pcrPid = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.tsPayloadReaders.put(sparseArray2.keyAt(i4), (C4444Oooo0O0) sparseArray2.valueAt(i4));
        }
        this.tsPayloadReaders.put(0, new C4435OooOoO0(new C4439OooOooO(this)));
        this.id3Reader = null;
    }

    public static /* synthetic */ void OyIbF7L6XB(C4441Oooo000 oooo000) {
        oooo000.remainingPmts++;
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        byte[] DxDJysLV5r = this.tsPacketBuffer.DxDJysLV5r();
        C4312OooO00o oooO00o = (C4312OooO00o) oooO0oO;
        oooO00o.peekFully(DxDJysLV5r, 0, 940, false);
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
            oooO00o.skipFully(i);
            return true;
        }
        return false;
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.output = oooO0oo;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v0, resolved type: oOOO0O0O.o0OOo0oO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: oOOO0O0O.o0OOoOo.OooOoo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r27, oOOO0O0O.o0OOo0oO.C4329OooOOoo r28) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            long r17 = r27.getLength()
            boolean r3 = r0.tracksEnded
            r19 = -1
            r14 = 2
            r15 = 1
            r12 = 0
            if (r3 == 0) goto L_0x00bd
            int r3 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r3 == 0) goto L_0x002c
            int r3 = r0.mode
            if (r3 == r14) goto L_0x002c
            oOOO0O0O.o0OOoOo.OooOoo r3 = r0.durationReader
            boolean r3 = r3.DxDJysLV5r()
            if (r3 != 0) goto L_0x002c
            oOOO0O0O.o0OOoOo.OooOoo r3 = r0.durationReader
            int r4 = r0.pcrPid
            int r1 = r3.BsUTWEAMAI(r1, r2, r4)
            return r1
        L_0x002c:
            boolean r3 = r0.hasOutputSeekMap
            if (r3 != 0) goto L_0x0094
            r0.hasOutputSeekMap = r15
            oOOO0O0O.o0OOoOo.OooOoo r3 = r0.durationReader
            long r3 = r3.Wja3o2vx62()
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0084
            oOOO0O0O.o0OOoOo.OooOoo0 r13 = new oOOO0O0O.o0OOoOo.OooOoo0
            oOOO0O0O.o0OOoOo.OooOoo r3 = r0.durationReader
            oOOO0O0O.o0Oo0Oo.Oooo0OO r3 = r3.eyd3OXAZgV()
            oOOO0O0O.o0OOoOo.OooOoo r4 = r0.durationReader
            long r6 = r4.Wja3o2vx62()
            int r4 = r0.pcrPid
            int r5 = r0.timestampSearchBytes
            oOOO0O0O.o0O00Ooo.cWbN6pumKk r8 = new oOOO0O0O.o0O00Ooo.cWbN6pumKk
            r9 = 27
            r8.<init>(r9)
            oOOO0O0O.o0OOoOo.OooOoOO r9 = new oOOO0O0O.o0OOoOo.OooOoOO
            r9.<init>(r4, r3, r5)
            r3 = 1
            long r10 = r6 + r3
            r16 = 940(0x3ac, float:1.317E-42)
            r21 = 0
            r23 = 188(0xbc, double:9.3E-322)
            r3 = r13
            r4 = r8
            r5 = r9
            r8 = r10
            r10 = r21
            r25 = r13
            r12 = r17
            r14 = r23
            r3.<init>(r4, r5, r6, r8, r10, r12, r14, r16)
            r3 = r25
            r0.tsBinarySearchSeeker = r3
            oOOO0O0O.o0OOo0oO.OooO0oo r4 = r0.output
            oOOO0O0O.o0OOo0oO.HISPj7KHQ7 r3 = r3.HISPj7KHQ7
            r4.BsUTWEAMAI(r3)
            goto L_0x0094
        L_0x0084:
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.output
            oOOO0O0O.o0OOo0oO.OooOo0 r4 = new oOOO0O0O.o0OOo0oO.OooOo0
            oOOO0O0O.o0OOoOo.OooOoo r5 = r0.durationReader
            long r5 = r5.Wja3o2vx62()
            r4.<init>(r5)
            r3.BsUTWEAMAI(r4)
        L_0x0094:
            boolean r3 = r0.pendingSeekToStart
            if (r3 == 0) goto L_0x00ae
            r3 = 0
            r0.pendingSeekToStart = r3
            r4 = 0
            r0.seek(r4, r4)
            long r6 = r27.getPosition()
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x00ac
            r2.HISPj7KHQ7 = r4
            r4 = 1
            return r4
        L_0x00ac:
            r4 = 1
            goto L_0x00b0
        L_0x00ae:
            r3 = 0
            goto L_0x00ac
        L_0x00b0:
            oOOO0O0O.o0OOoOo.OooOoo0 r5 = r0.tsBinarySearchSeeker
            if (r5 == 0) goto L_0x00bf
            oOOO0O0O.o0OOo0oO.Wja3o2vx62 r6 = r5.eyd3OXAZgV
            if (r6 == 0) goto L_0x00bf
            int r1 = r5.HISPj7KHQ7(r1, r2)
            return r1
        L_0x00bd:
            r3 = r12
            r4 = r15
        L_0x00bf:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tsPacketBuffer
            byte[] r2 = r2.DxDJysLV5r()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.tsPacketBuffer
            int r5 = r5.BsUTWEAMAI()
            int r5 = 9400 - r5
            r6 = 188(0xbc, float:2.63E-43)
            if (r5 >= r6) goto L_0x00e7
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.tsPacketBuffer
            int r5 = r5.HISPj7KHQ7()
            if (r5 <= 0) goto L_0x00e2
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.tsPacketBuffer
            int r7 = r7.BsUTWEAMAI()
            java.lang.System.arraycopy(r2, r7, r2, r3, r5)
        L_0x00e2:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.tsPacketBuffer
            r7.OooOoO0(r2, r5)
        L_0x00e7:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.tsPacketBuffer
            int r5 = r5.HISPj7KHQ7()
            if (r5 >= r6) goto L_0x0106
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.tsPacketBuffer
            int r5 = r5.R7N8DF4OVS()
            int r7 = 9400 - r5
            int r7 = r1.read(r2, r5, r7)
            r8 = -1
            if (r7 != r8) goto L_0x00ff
            return r8
        L_0x00ff:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.tsPacketBuffer
            int r5 = r5 + r7
            r8.OooOoO(r5)
            goto L_0x00e7
        L_0x0106:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.tsPacketBuffer
            int r1 = r1.BsUTWEAMAI()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tsPacketBuffer
            int r2 = r2.R7N8DF4OVS()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.tsPacketBuffer
            byte[] r5 = r5.DxDJysLV5r()
            r6 = r1
        L_0x0119:
            if (r6 >= r2) goto L_0x0124
            byte r7 = r5[r6]
            r8 = 71
            if (r7 == r8) goto L_0x0124
            int r6 = r6 + 1
            goto L_0x0119
        L_0x0124:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.tsPacketBuffer
            r5.OooOoOO(r6)
            int r5 = r6 + 188
            r7 = 0
            if (r5 <= r2) goto L_0x0145
            int r2 = r0.bytesSinceLastSync
            int r6 = r6 - r1
            int r6 = r6 + r2
            r0.bytesSinceLastSync = r6
            int r1 = r0.mode
            r2 = 2
            if (r1 != r2) goto L_0x0148
            r1 = 376(0x178, float:5.27E-43)
            if (r6 > r1) goto L_0x013e
            goto L_0x0148
        L_0x013e:
            java.lang.String r1 = "Cannot find sync byte. Most likely not a Transport Stream."
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r7)
            throw r1
        L_0x0145:
            r2 = 2
            r0.bytesSinceLastSync = r3
        L_0x0148:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.tsPacketBuffer
            int r1 = r1.R7N8DF4OVS()
            if (r5 <= r1) goto L_0x0151
            return r3
        L_0x0151:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.tsPacketBuffer
            int r6 = r6.OooO00o()
            r8 = 8388608(0x800000, float:1.17549435E-38)
            r8 = r8 & r6
            if (r8 == 0) goto L_0x0162
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.tsPacketBuffer
            r1.OooOoOO(r5)
            return r3
        L_0x0162:
            r8 = 4194304(0x400000, float:5.877472E-39)
            r8 = r8 & r6
            if (r8 == 0) goto L_0x0169
            r15 = r4
            goto L_0x016a
        L_0x0169:
            r15 = r3
        L_0x016a:
            r8 = 2096896(0x1fff00, float:2.938377E-39)
            r8 = r8 & r6
            int r8 = r8 >> 8
            r9 = r6 & 32
            if (r9 == 0) goto L_0x0176
            r9 = r4
            goto L_0x0177
        L_0x0176:
            r9 = r3
        L_0x0177:
            r10 = r6 & 16
            if (r10 == 0) goto L_0x0183
            android.util.SparseArray<oOOO0O0O.o0OOoOo.Oooo0O0> r7 = r0.tsPayloadReaders
            java.lang.Object r7 = r7.get(r8)
            oOOO0O0O.o0OOoOo.Oooo0O0 r7 = (oOOO0O0O.o0OOoOo.C4444Oooo0O0) r7
        L_0x0183:
            if (r7 != 0) goto L_0x018b
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.tsPacketBuffer
            r1.OooOoOO(r5)
            return r3
        L_0x018b:
            int r10 = r0.mode
            if (r10 == r2) goto L_0x01ae
            r6 = r6 & 15
            android.util.SparseIntArray r10 = r0.continuityCounters
            int r11 = r6 + -1
            int r10 = r10.get(r8, r11)
            android.util.SparseIntArray r11 = r0.continuityCounters
            r11.put(r8, r6)
            if (r10 != r6) goto L_0x01a6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.tsPacketBuffer
            r1.OooOoOO(r5)
            return r3
        L_0x01a6:
            int r10 = r10 + r4
            r10 = r10 & 15
            if (r6 == r10) goto L_0x01ae
            r7.seek()
        L_0x01ae:
            if (r9 == 0) goto L_0x01ca
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.tsPacketBuffer
            int r6 = r6.OooOOOo()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r9 = r0.tsPacketBuffer
            int r9 = r9.OooOOOo()
            r9 = r9 & 64
            if (r9 == 0) goto L_0x01c2
            r14 = r2
            goto L_0x01c3
        L_0x01c2:
            r14 = r3
        L_0x01c3:
            r15 = r15 | r14
            oOOO0O0O.o0Oo0Oo.OooOoo0 r9 = r0.tsPacketBuffer
            int r6 = r6 - r4
            r9.OooOoo0(r6)
        L_0x01ca:
            boolean r6 = r0.tracksEnded
            int r9 = r0.mode
            if (r9 == r2) goto L_0x01da
            if (r6 != 0) goto L_0x01da
            android.util.SparseBooleanArray r9 = r0.trackPids
            boolean r8 = r9.get(r8, r3)
            if (r8 != 0) goto L_0x01e9
        L_0x01da:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.tsPacketBuffer
            r8.OooOoO(r5)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.tsPacketBuffer
            r7.HISPj7KHQ7(r15, r8)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.tsPacketBuffer
            r7.OooOoO(r1)
        L_0x01e9:
            int r1 = r0.mode
            if (r1 == r2) goto L_0x01f9
            if (r6 != 0) goto L_0x01f9
            boolean r1 = r0.tracksEnded
            if (r1 == 0) goto L_0x01f9
            int r1 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r1 == 0) goto L_0x01f9
            r0.pendingSeekToStart = r4
        L_0x01f9:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.tsPacketBuffer
            r1.OooOoOO(r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4441Oooo000.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        C4438OooOoo0 oooOoo0;
        C3607eyd3OXAZgV.OooO0Oo(this.mode != 2);
        int size = this.timestampAdjusters.size();
        for (int i = 0; i < size; i++) {
            C4649Oooo0OO oooo0OO = this.timestampAdjusters.get(i);
            boolean z = oooo0OO.BsUTWEAMAI() == C.TIME_UNSET;
            if (!z) {
                long eyd3OXAZgV = oooo0OO.eyd3OXAZgV();
                z = (eyd3OXAZgV == C.TIME_UNSET || eyd3OXAZgV == 0 || eyd3OXAZgV == j2) ? false : true;
            }
            if (z) {
                oooo0OO.R7N8DF4OVS(j2);
            }
        }
        if (!(j2 == 0 || (oooOoo0 = this.tsBinarySearchSeeker) == null)) {
            oooOoo0.eyd3OXAZgV(j2);
        }
        this.tsPacketBuffer.OooOo(0);
        this.continuityCounters.clear();
        for (int i2 = 0; i2 < this.tsPayloadReaders.size(); i2++) {
            this.tsPayloadReaders.valueAt(i2).seek();
        }
        this.bytesSinceLastSync = 0;
    }
}
