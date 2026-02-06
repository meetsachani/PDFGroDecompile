package oOOO0O0O.o0OOoO0O;

import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoO0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4369Wja3o2vx62 implements C4316OooO0o {
    private static final int FLV_HEADER_SIZE = 9;
    private static final int FLV_TAG = 4607062;
    private static final int FLV_TAG_HEADER_SIZE = 11;
    private static final int STATE_READING_FLV_HEADER = 1;
    private static final int STATE_READING_TAG_DATA = 4;
    private static final int STATE_READING_TAG_HEADER = 3;
    private static final int STATE_SKIPPING_TO_TAG_HEADER = 2;
    private static final int TAG_TYPE_AUDIO = 8;
    private static final int TAG_TYPE_SCRIPT_DATA = 18;
    private static final int TAG_TYPE_VIDEO = 9;
    private C4368HISPj7KHQ7 audioReader;
    private int bytesToNextTagHeader;
    private C4319OooO0oo extractorOutput;
    private final C4643OooOoo0 headerBuffer = new C4643OooOoo0(9);
    private long mediaTagTimestampOffsetUs;
    private final C4370eyd3OXAZgV metadataReader = new C4370eyd3OXAZgV();
    private boolean outputFirstSample;
    private boolean outputSeekMap;
    private final C4643OooOoo0 scratch = new C4643OooOoo0(4);
    private int state = 1;
    private final C4643OooOoo0 tagData = new C4643OooOoo0();
    private int tagDataSize;
    private final C4643OooOoo0 tagHeaderBuffer = new C4643OooOoo0(11);
    private long tagTimestampUs;
    private int tagType;
    private DxDJysLV5r videoReader;

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        C4312OooO00o oooO00o = (C4312OooO00o) oooO0oO;
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 3, false);
        this.scratch.OooOoOO(0);
        if (this.scratch.OooOOoo() != FLV_TAG) {
            return false;
        }
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 2, false);
        this.scratch.OooOoOO(0);
        if ((this.scratch.OooOo0O() & 250) != 0) {
            return false;
        }
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
        this.scratch.OooOoOO(0);
        int OooO00o = this.scratch.OooO00o();
        oooO00o.resetPeekPosition();
        oooO00o.advancePeekPosition(OooO00o, false);
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
        this.scratch.OooOoOO(0);
        return this.scratch.OooO00o() == 0;
    }

    public final C4643OooOoo0 HISPj7KHQ7(C4318OooO0oO oooO0oO) {
        if (this.tagDataSize > this.tagData.Wja3o2vx62()) {
            C4643OooOoo0 oooOoo0 = this.tagData;
            oooOoo0.OooOoO0(new byte[Math.max(oooOoo0.Wja3o2vx62() * 2, this.tagDataSize)], 0);
        } else {
            this.tagData.OooOoOO(0);
        }
        this.tagData.OooOoO(this.tagDataSize);
        oooO0oO.readFully(this.tagData.DxDJysLV5r(), 0, this.tagDataSize);
        return this.tagData;
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
    }

    /* JADX WARNING: type inference failed for: r2v17, types: [oOOO0O0O.o0OOoO0O.HISPj7KHQ7, oOOO0O0O.OooOooO.eyd3OXAZgV] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x00ec A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0009 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r17, oOOO0O0O.o0OOo0oO.C4329OooOOoo r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            oOOO0O0O.o0OOo0oO.OooO0oo r2 = r0.extractorOutput
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r2)
        L_0x0009:
            int r2 = r0.state
            r3 = 4
            r4 = 0
            r5 = 1
            r6 = -1
            r7 = 9
            r8 = 8
            r9 = 2
            if (r2 == r5) goto L_0x0145
            r10 = 3
            if (r2 == r9) goto L_0x013a
            if (r2 == r10) goto L_0x00f3
            if (r2 != r3) goto L_0x00ed
            boolean r2 = r0.outputFirstSample
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto L_0x002c
            long r14 = r0.mediaTagTimestampOffsetUs
            long r12 = r0.tagTimestampUs
            long r14 = r14 + r12
            goto L_0x003b
        L_0x002c:
            oOOO0O0O.o0OOoO0O.eyd3OXAZgV r2 = r0.metadataReader
            long r12 = r2.OooOOoo()
            int r2 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r2 != 0) goto L_0x0039
            r14 = 0
            goto L_0x003b
        L_0x0039:
            long r14 = r0.tagTimestampUs
        L_0x003b:
            int r2 = r0.tagType
            if (r2 != r8) goto L_0x0063
            oOOO0O0O.o0OOoO0O.HISPj7KHQ7 r6 = r0.audioReader
            if (r6 == 0) goto L_0x0063
            boolean r2 = r0.outputSeekMap
            if (r2 != 0) goto L_0x0053
            oOOO0O0O.o0OOo0oO.OooO0oo r2 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOo0 r6 = new oOOO0O0O.o0OOo0oO.OooOo0
            r6.<init>(r10)
            r2.BsUTWEAMAI(r6)
            r0.outputSeekMap = r5
        L_0x0053:
            oOOO0O0O.o0OOoO0O.HISPj7KHQ7 r2 = r0.audioReader
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r16.HISPj7KHQ7(r17)
            r2.OooOOoo(r6)
            boolean r2 = r2.OooOo00(r14, r6)
        L_0x0060:
            r6 = r5
            goto L_0x00cc
        L_0x0063:
            if (r2 != r7) goto L_0x008d
            oOOO0O0O.o0OOoO0O.DxDJysLV5r r6 = r0.videoReader
            if (r6 == 0) goto L_0x008d
            boolean r2 = r0.outputSeekMap
            if (r2 != 0) goto L_0x0079
            oOOO0O0O.o0OOo0oO.OooO0oo r2 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOo0 r6 = new oOOO0O0O.o0OOo0oO.OooOo0
            r6.<init>(r10)
            r2.BsUTWEAMAI(r6)
            r0.outputSeekMap = r5
        L_0x0079:
            oOOO0O0O.o0OOoO0O.DxDJysLV5r r2 = r0.videoReader
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r16.HISPj7KHQ7(r17)
            boolean r7 = r2.OooOOoo(r6)
            if (r7 == 0) goto L_0x00c3
            boolean r2 = r2.OooOo00(r14, r6)
            if (r2 == 0) goto L_0x00c3
            r2 = r5
            goto L_0x0060
        L_0x008d:
            r6 = 18
            if (r2 != r6) goto L_0x00c5
            boolean r2 = r0.outputSeekMap
            if (r2 != 0) goto L_0x00c5
            oOOO0O0O.o0OOoO0O.eyd3OXAZgV r2 = r0.metadataReader
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r16.HISPj7KHQ7(r17)
            r2.getClass()
            r2.OooOo0O(r14, r6)
            oOOO0O0O.o0OOoO0O.eyd3OXAZgV r2 = r0.metadataReader
            long r6 = r2.OooOOoo()
            int r2 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r2 == 0) goto L_0x00c3
            oOOO0O0O.o0OOo0oO.OooO0oo r2 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOOo r8 = new oOOO0O0O.o0OOo0oO.OooOOo
            oOOO0O0O.o0OOoO0O.eyd3OXAZgV r12 = r0.metadataReader
            long[] r12 = r12.OooOo00()
            oOOO0O0O.o0OOoO0O.eyd3OXAZgV r13 = r0.metadataReader
            long[] r13 = r13.OooOo0()
            r8.<init>(r12, r13, r6)
            r2.BsUTWEAMAI(r8)
            r0.outputSeekMap = r5
        L_0x00c3:
            r2 = r4
            goto L_0x0060
        L_0x00c5:
            int r2 = r0.tagDataSize
            r1.skipFully(r2)
            r2 = r4
            r6 = r2
        L_0x00cc:
            boolean r7 = r0.outputFirstSample
            if (r7 != 0) goto L_0x00e6
            if (r2 == 0) goto L_0x00e6
            r0.outputFirstSample = r5
            oOOO0O0O.o0OOoO0O.eyd3OXAZgV r2 = r0.metadataReader
            long r7 = r2.OooOOoo()
            int r2 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r2 != 0) goto L_0x00e2
            long r7 = r0.tagTimestampUs
            long r12 = -r7
            goto L_0x00e4
        L_0x00e2:
            r12 = 0
        L_0x00e4:
            r0.mediaTagTimestampOffsetUs = r12
        L_0x00e6:
            r0.bytesToNextTagHeader = r3
            r0.state = r9
            if (r6 == 0) goto L_0x0009
            return r4
        L_0x00ed:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x00f3:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tagHeaderBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r7 = 11
            boolean r2 = r1.readFully(r2, r4, r7, r5)
            if (r2 != 0) goto L_0x0102
            return r6
        L_0x0102:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tagHeaderBuffer
            r2.OooOoOO(r4)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tagHeaderBuffer
            int r2 = r2.OooOOOo()
            r0.tagType = r2
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tagHeaderBuffer
            int r2 = r2.OooOOoo()
            r0.tagDataSize = r2
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tagHeaderBuffer
            int r2 = r2.OooOOoo()
            long r4 = (long) r2
            r0.tagTimestampUs = r4
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tagHeaderBuffer
            int r2 = r2.OooOOOo()
            int r2 = r2 << 24
            long r4 = (long) r2
            long r6 = r0.tagTimestampUs
            long r4 = r4 | r6
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r6
            r0.tagTimestampUs = r4
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.tagHeaderBuffer
            r2.OooOoo0(r10)
            r0.state = r3
            goto L_0x0009
        L_0x013a:
            int r2 = r0.bytesToNextTagHeader
            r1.skipFully(r2)
            r0.bytesToNextTagHeader = r4
            r0.state = r10
            goto L_0x0009
        L_0x0145:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerBuffer
            byte[] r2 = r2.DxDJysLV5r()
            boolean r2 = r1.readFully(r2, r4, r7, r5)
            if (r2 != 0) goto L_0x0152
            return r6
        L_0x0152:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerBuffer
            r2.OooOoOO(r4)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerBuffer
            r2.OooOoo0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerBuffer
            int r2 = r2.OooOOOo()
            r3 = r2 & 4
            if (r3 == 0) goto L_0x0168
            r3 = r5
            goto L_0x0169
        L_0x0168:
            r3 = r4
        L_0x0169:
            r2 = r2 & 1
            if (r2 == 0) goto L_0x016e
            r4 = r5
        L_0x016e:
            if (r3 == 0) goto L_0x0182
            oOOO0O0O.o0OOoO0O.HISPj7KHQ7 r2 = r0.audioReader
            if (r2 != 0) goto L_0x0182
            oOOO0O0O.o0OOoO0O.HISPj7KHQ7 r2 = new oOOO0O0O.o0OOoO0O.HISPj7KHQ7
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOoO0 r3 = r3.track(r8, r5)
            r5 = 6
            r2.<init>((java.lang.Object) r3, (int) r5)
            r0.audioReader = r2
        L_0x0182:
            if (r4 == 0) goto L_0x0195
            oOOO0O0O.o0OOoO0O.DxDJysLV5r r2 = r0.videoReader
            if (r2 != 0) goto L_0x0195
            oOOO0O0O.o0OOoO0O.DxDJysLV5r r2 = new oOOO0O0O.o0OOoO0O.DxDJysLV5r
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOoO0 r3 = r3.track(r7, r9)
            r2.<init>(r3)
            r0.videoReader = r2
        L_0x0195:
            oOOO0O0O.o0OOo0oO.OooO0oo r2 = r0.extractorOutput
            r2.endTracks()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerBuffer
            int r2 = r2.OooO00o()
            int r2 = r2 + -5
            r0.bytesToNextTagHeader = r2
            r0.state = r9
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoO0O.C4369Wja3o2vx62.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        if (j == 0) {
            this.state = 1;
            this.outputFirstSample = false;
        } else {
            this.state = 3;
        }
        this.bytesToNextTagHeader = 0;
    }
}
