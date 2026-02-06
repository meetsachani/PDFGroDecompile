package oOOO0O0O.o0OOoO00;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoO00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4360DxDJysLV5r implements C4316OooO0o {
    private static final int AVIIF_KEYFRAME = 16;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144;
    private static final int STATE_FINDING_IDX1_HEADER = 4;
    private static final int STATE_FINDING_MOVI_HEADER = 3;
    private static final int STATE_READING_HDRL_BODY = 2;
    private static final int STATE_READING_HDRL_HEADER = 1;
    private static final int STATE_READING_IDX1_BODY = 5;
    private static final int STATE_READING_SAMPLES = 6;
    private static final int STATE_SKIPPING_TO_HDRL = 0;
    private static final String TAG = "AviExtractor";
    private C4359BsUTWEAMAI aviHeader;
    private final C4367eyd3OXAZgV chunkHeaderHolder = new Object();
    /* access modifiers changed from: private */
    public C4366cWbN6pumKk[] chunkReaders = new C4366cWbN6pumKk[0];
    @Nullable
    private C4366cWbN6pumKk currentChunkReader;
    private long durationUs = C.TIME_UNSET;
    private C4319OooO0oo extractorOutput = new C3711cWbN6pumKk(28);
    private int hdrlSize = -1;
    private int idx1BodySize;
    private long moviEnd = -1;
    private long moviStart = -1;
    private long pendingReposition;
    private final C4643OooOoo0 scratch = new C4643OooOoo0(12);
    private boolean seekMapHasBeenOutput;
    private int state;

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, 12);
        this.scratch.OooOoOO(0);
        if (this.scratch.OooO0Oo() != 1179011410) {
            return false;
        }
        this.scratch.OooOoo0(4);
        return this.scratch.OooO0Oo() == 541677121;
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.state = 0;
        this.extractorOutput = oooO0oo;
        this.pendingReposition = -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:126:0x0319  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r25, oOOO0O0O.o0OOo0oO.C4329OooOOoo r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            long r2 = r0.pendingReposition
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r6 = 1
            if (r2 == 0) goto L_0x002d
            long r7 = r25.getPosition()
            long r9 = r0.pendingReposition
            int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r2 < 0) goto L_0x0020
            r11 = 262144(0x40000, double:1.295163E-318)
            long r11 = r11 + r7
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 <= 0) goto L_0x0023
        L_0x0020:
            r2 = r26
            goto L_0x0029
        L_0x0023:
            long r9 = r9 - r7
            int r2 = (int) r9
            r1.skipFully(r2)
            goto L_0x002d
        L_0x0029:
            r2.HISPj7KHQ7 = r9
            r2 = r6
            goto L_0x002e
        L_0x002d:
            r2 = r3
        L_0x002e:
            r0.pendingReposition = r4
            if (r2 == 0) goto L_0x0033
            return r6
        L_0x0033:
            int r2 = r0.state
            r7 = 0
            r9 = 1819436136(0x6c726468, float:1.1721368E27)
            r10 = 4
            r11 = 6
            r12 = 16
            r13 = 1769369453(0x69766f6d, float:1.8620122E25)
            r14 = 8
            r15 = 1414744396(0x5453494c, float:3.62987127E12)
            r16 = 8
            r8 = 12
            switch(r2) {
                case 0: goto L_0x03bb;
                case 1: goto L_0x0352;
                case 2: goto L_0x0242;
                case 3: goto L_0x01a2;
                case 4: goto L_0x0174;
                case 5: goto L_0x00e6;
                case 6: goto L_0x0052;
                default: goto L_0x004c;
            }
        L_0x004c:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        L_0x0052:
            long r4 = r25.getPosition()
            long r9 = r0.moviEnd
            int r2 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r2 < 0) goto L_0x005f
            r3 = -1
            goto L_0x00e5
        L_0x005f:
            oOOO0O0O.o0OOoO00.cWbN6pumKk r2 = r0.currentChunkReader
            if (r2 == 0) goto L_0x006d
            boolean r1 = r2.cWbN6pumKk(r1)
            if (r1 == 0) goto L_0x00e5
            r0.currentChunkReader = r7
            goto L_0x00e5
        L_0x006d:
            long r4 = r25.getPosition()
            r9 = 1
            long r4 = r4 & r9
            int r2 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r2 != 0) goto L_0x007b
            r1.skipFully(r6)
        L_0x007b:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.peekFully(r2, r3, r8)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            r2.OooOoOO(r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            int r2 = r2.OooO0Oo()
            if (r2 != r15) goto L_0x00a6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            r2.OooOoOO(r14)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            int r2 = r2.OooO0Oo()
            if (r2 != r13) goto L_0x009f
            r14 = r8
        L_0x009f:
            r1.skipFully(r14)
            r25.resetPeekPosition()
            goto L_0x00e5
        L_0x00a6:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.scratch
            int r4 = r4.OooO0Oo()
            r5 = 1263424842(0x4b4e554a, float:1.352225E7)
            if (r2 != r5) goto L_0x00bc
            long r1 = r25.getPosition()
            long r4 = (long) r4
            long r1 = r1 + r4
            long r1 = r1 + r16
            r0.pendingReposition = r1
            goto L_0x00e5
        L_0x00bc:
            r1.skipFully(r14)
            r25.resetPeekPosition()
            oOOO0O0O.o0OOoO00.cWbN6pumKk[] r5 = r0.chunkReaders
            int r6 = r5.length
            r8 = r3
        L_0x00c6:
            if (r8 >= r6) goto L_0x00d5
            r9 = r5[r8]
            boolean r10 = r9.BsUTWEAMAI(r2)
            if (r10 == 0) goto L_0x00d2
            r7 = r9
            goto L_0x00d5
        L_0x00d2:
            int r8 = r8 + 1
            goto L_0x00c6
        L_0x00d5:
            if (r7 != 0) goto L_0x00e0
            long r1 = r25.getPosition()
            long r4 = (long) r4
            long r1 = r1 + r4
            r0.pendingReposition = r1
            goto L_0x00e5
        L_0x00e0:
            r7.SJowARcXwM(r4)
            r0.currentChunkReader = r7
        L_0x00e5:
            return r3
        L_0x00e6:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            int r4 = r0.idx1BodySize
            r2.<init>((int) r4)
            byte[] r4 = r2.DxDJysLV5r()
            int r5 = r0.idx1BodySize
            r1.readFully(r4, r3, r5)
            int r1 = r2.HISPj7KHQ7()
            r4 = 0
            if (r1 >= r12) goto L_0x00ff
            goto L_0x0117
        L_0x00ff:
            int r1 = r2.BsUTWEAMAI()
            r2.OooOoo0(r14)
            int r8 = r2.OooO0Oo()
            long r8 = (long) r8
            long r13 = r0.moviStart
            int r8 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r8 <= 0) goto L_0x0112
            goto L_0x0114
        L_0x0112:
            long r4 = r13 + r16
        L_0x0114:
            r2.OooOoOO(r1)
        L_0x0117:
            int r1 = r2.HISPj7KHQ7()
            if (r1 < r12) goto L_0x0151
            int r1 = r2.OooO0Oo()
            int r8 = r2.OooO0Oo()
            int r9 = r2.OooO0Oo()
            long r9 = (long) r9
            long r9 = r9 + r4
            r2.OooO0Oo()
            oOOO0O0O.o0OOoO00.cWbN6pumKk[] r13 = r0.chunkReaders
            int r14 = r13.length
            r15 = r3
        L_0x0132:
            if (r15 >= r14) goto L_0x0141
            r7 = r13[r15]
            boolean r16 = r7.BsUTWEAMAI(r1)
            if (r16 == 0) goto L_0x013d
            goto L_0x0142
        L_0x013d:
            int r15 = r15 + 1
            r7 = 0
            goto L_0x0132
        L_0x0141:
            r7 = 0
        L_0x0142:
            if (r7 != 0) goto L_0x0146
        L_0x0144:
            r7 = 0
            goto L_0x0117
        L_0x0146:
            r1 = r8 & 16
            if (r1 != r12) goto L_0x014d
            r7.HISPj7KHQ7(r9)
        L_0x014d:
            r7.R7N8DF4OVS()
            goto L_0x0144
        L_0x0151:
            oOOO0O0O.o0OOoO00.cWbN6pumKk[] r1 = r0.chunkReaders
            int r2 = r1.length
            r4 = r3
        L_0x0155:
            if (r4 >= r2) goto L_0x015f
            r5 = r1[r4]
            r5.Wja3o2vx62()
            int r4 = r4 + 1
            goto L_0x0155
        L_0x015f:
            r0.seekMapHasBeenOutput = r6
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r0.extractorOutput
            oOOO0O0O.o0OOoO00.Wja3o2vx62 r2 = new oOOO0O0O.o0OOoO00.Wja3o2vx62
            long r4 = r0.durationUs
            r2.<init>(r0, r4)
            r1.BsUTWEAMAI(r2)
            r0.state = r11
            long r1 = r0.moviStart
            r0.pendingReposition = r1
            return r3
        L_0x0174:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.readFully(r2, r3, r14)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            r2.OooOoOO(r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            int r2 = r2.OooO0Oo()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.scratch
            int r4 = r4.OooO0Oo()
            r5 = 829973609(0x31786469, float:3.6145826E-9)
            if (r2 != r5) goto L_0x0199
            r1 = 5
            r0.state = r1
            r0.idx1BodySize = r4
            goto L_0x01a1
        L_0x0199:
            long r1 = r25.getPosition()
            long r4 = (long) r4
            long r1 = r1 + r4
            r0.pendingReposition = r1
        L_0x01a1:
            return r3
        L_0x01a2:
            long r6 = r0.moviStart
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x01b5
            long r4 = r25.getPosition()
            long r6 = r0.moviStart
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x01b5
            r0.pendingReposition = r6
            return r3
        L_0x01b5:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.scratch
            byte[] r4 = r4.DxDJysLV5r()
            r1.peekFully(r4, r3, r8)
            r25.resetPeekPosition()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.scratch
            r4.OooOoOO(r3)
            oOOO0O0O.o0OOoO00.eyd3OXAZgV r4 = r0.chunkHeaderHolder
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.scratch
            r4.getClass()
            int r6 = r5.OooO0Oo()
            r4.HISPj7KHQ7 = r6
            int r5 = r5.OooO0Oo()
            r4.Wja3o2vx62 = r5
            r4.eyd3OXAZgV = r3
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.scratch
            int r4 = r4.OooO0Oo()
            oOOO0O0O.o0OOoO00.eyd3OXAZgV r5 = r0.chunkHeaderHolder
            int r5 = r5.HISPj7KHQ7
            r6 = 1179011410(0x46464952, float:12690.33)
            if (r5 != r6) goto L_0x01ee
            r1.skipFully(r8)
            return r3
        L_0x01ee:
            if (r5 != r15) goto L_0x0233
            if (r4 == r13) goto L_0x01f3
            goto L_0x0233
        L_0x01f3:
            long r4 = r25.getPosition()
            r0.moviStart = r4
            oOOO0O0O.o0OOoO00.eyd3OXAZgV r6 = r0.chunkHeaderHolder
            int r6 = r6.Wja3o2vx62
            long r6 = (long) r6
            long r4 = r4 + r6
            long r4 = r4 + r16
            r0.moviEnd = r4
            boolean r4 = r0.seekMapHasBeenOutput
            if (r4 != 0) goto L_0x0227
            oOOO0O0O.o0OOoO00.BsUTWEAMAI r4 = r0.aviHeader
            r4.getClass()
            int r4 = r4.Wja3o2vx62
            r4 = r4 & r12
            if (r4 != r12) goto L_0x0218
            r0.state = r10
            long r1 = r0.moviEnd
            r0.pendingReposition = r1
            return r3
        L_0x0218:
            oOOO0O0O.o0OOo0oO.OooO0oo r4 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOo0 r5 = new oOOO0O0O.o0OOo0oO.OooOo0
            long r6 = r0.durationUs
            r5.<init>(r6)
            r4.BsUTWEAMAI(r5)
            r2 = 1
            r0.seekMapHasBeenOutput = r2
        L_0x0227:
            long r1 = r25.getPosition()
            r4 = 12
            long r1 = r1 + r4
            r0.pendingReposition = r1
            r0.state = r11
            return r3
        L_0x0233:
            long r1 = r25.getPosition()
            oOOO0O0O.o0OOoO00.eyd3OXAZgV r4 = r0.chunkHeaderHolder
            int r4 = r4.Wja3o2vx62
            long r4 = (long) r4
            long r1 = r1 + r4
            long r1 = r1 + r16
            r0.pendingReposition = r1
            return r3
        L_0x0242:
            int r4 = r0.hdrlSize
            int r4 = r4 - r10
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r5.<init>((int) r4)
            byte[] r6 = r5.DxDJysLV5r()
            r1.readFully(r6, r3, r4)
            oOOO0O0O.o0OOoO00.SJowARcXwM r1 = oOOO0O0O.o0OOoO00.C4364SJowARcXwM.Wja3o2vx62(r9, r5)
            int r4 = r1.getType()
            if (r4 != r9) goto L_0x033a
            java.lang.Class<oOOO0O0O.o0OOoO00.BsUTWEAMAI> r4 = oOOO0O0O.o0OOoO00.C4359BsUTWEAMAI.class
            oOOO0O0O.o0OOoO00.HISPj7KHQ7 r4 = r1.HISPj7KHQ7(r4)
            oOOO0O0O.o0OOoO00.BsUTWEAMAI r4 = (oOOO0O0O.o0OOoO00.C4359BsUTWEAMAI) r4
            if (r4 == 0) goto L_0x0332
            r0.aviHeader = r4
            int r5 = r4.eyd3OXAZgV
            long r5 = (long) r5
            int r4 = r4.HISPj7KHQ7
            long r7 = (long) r4
            long r5 = r5 * r7
            r0.durationUs = r5
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.google.common.collect.ImmutableList r1 = r1.HISPj7KHQ7
            oOOO0O0O.o0Ooo.oOO00O r1 = r1.iterator()
            r6 = r3
        L_0x027c:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x031f
            java.lang.Object r5 = r1.next()
            oOOO0O0O.o0OOoO00.HISPj7KHQ7 r5 = (oOOO0O0O.o0OOoO00.C4361HISPj7KHQ7) r5
            int r7 = r5.getType()
            r8 = 1819440243(0x6c727473, float:1.17243986E27)
            if (r7 != r8) goto L_0x027c
            oOOO0O0O.o0OOoO00.SJowARcXwM r5 = (oOOO0O0O.o0OOoO00.C4364SJowARcXwM) r5
            int r12 = r6 + 1
            java.lang.Class<oOOO0O0O.o0OOoO00.R7N8DF4OVS> r7 = oOOO0O0O.o0OOoO00.C4363R7N8DF4OVS.class
            oOOO0O0O.o0OOoO00.HISPj7KHQ7 r7 = r5.HISPj7KHQ7(r7)
            oOOO0O0O.o0OOoO00.R7N8DF4OVS r7 = (oOOO0O0O.o0OOoO00.C4363R7N8DF4OVS) r7
            java.lang.Class<oOOO0O0O.o0OOoO00.OyIbF7L6XB> r8 = oOOO0O0O.o0OOoO00.C4362OyIbF7L6XB.class
            oOOO0O0O.o0OOoO00.HISPj7KHQ7 r8 = r5.HISPj7KHQ7(r8)
            oOOO0O0O.o0OOoO00.OyIbF7L6XB r8 = (oOOO0O0O.o0OOoO00.C4362OyIbF7L6XB) r8
            java.lang.String r9 = "AviExtractor"
            if (r7 != 0) goto L_0x02b0
            java.lang.String r5 = "Missing Stream Header"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
        L_0x02ae:
            r15 = 0
            goto L_0x0317
        L_0x02b0:
            if (r8 != 0) goto L_0x02b8
            java.lang.String r5 = "Missing Stream Format"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            goto L_0x02ae
        L_0x02b8:
            int r9 = r7.DxDJysLV5r
            long r9 = (long) r9
            int r11 = r7.Wja3o2vx62
            long r13 = (long) r11
            r15 = 1000000(0xf4240, double:4.940656E-318)
            long r20 = r13 * r15
            int r11 = r7.eyd3OXAZgV
            long r13 = (long) r11
            r18 = r9
            r22 = r13
            long r13 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r18, r20, r22)
            oOOO0O0O.o0OOo0O.Oooo000 r8 = r8.HISPj7KHQ7
            r8.getClass()
            oOOO0O0O.o0OOo0O.OooOooo r9 = new oOOO0O0O.o0OOo0O.OooOooo
            r9.<init>(r8)
            r9.Oooo00o(r6)
            int r10 = r7.BsUTWEAMAI
            if (r10 == 0) goto L_0x02e2
            r9.Oooo0o(r10)
        L_0x02e2:
            java.lang.Class<oOOO0O0O.o0OOoO00.OooO00o> r10 = oOOO0O0O.o0OOoO00.OooO00o.class
            oOOO0O0O.o0OOoO00.HISPj7KHQ7 r5 = r5.HISPj7KHQ7(r10)
            oOOO0O0O.o0OOoO00.OooO00o r5 = (oOOO0O0O.o0OOoO00.OooO00o) r5
            if (r5 == 0) goto L_0x02f1
            java.lang.String r5 = r5.HISPj7KHQ7
            r9.Oooo0OO(r5)
        L_0x02f1:
            java.lang.String r5 = r8.o0000oO0
            int r8 = oOOO0O0O.o0Oo0Oo.OooOo00.R7N8DF4OVS(r5)
            r2 = 1
            if (r8 == r2) goto L_0x02fd
            r5 = 2
            if (r8 != r5) goto L_0x02ae
        L_0x02fd:
            oOOO0O0O.o0OOo0oO.OooO0oo r5 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOoO0 r11 = r5.track(r6, r8)
            oOOO0O0O.o0OOo0O.Oooo000 r5 = new oOOO0O0O.o0OOo0O.Oooo000
            r5.<init>(r9)
            r11.Wja3o2vx62(r5)
            oOOO0O0O.o0OOoO00.cWbN6pumKk r15 = new oOOO0O0O.o0OOoO00.cWbN6pumKk
            int r10 = r7.DxDJysLV5r
            r5 = r15
            r7 = r8
            r8 = r13
            r5.<init>(r6, r7, r8, r10, r11)
            r0.durationUs = r13
        L_0x0317:
            if (r15 == 0) goto L_0x031c
            r4.add(r15)
        L_0x031c:
            r6 = r12
            goto L_0x027c
        L_0x031f:
            oOOO0O0O.o0OOoO00.cWbN6pumKk[] r1 = new oOOO0O0O.o0OOoO00.C4366cWbN6pumKk[r3]
            java.lang.Object[] r1 = r4.toArray(r1)
            oOOO0O0O.o0OOoO00.cWbN6pumKk[] r1 = (oOOO0O0O.o0OOoO00.C4366cWbN6pumKk[]) r1
            r0.chunkReaders = r1
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r0.extractorOutput
            r1.endTracks()
            r1 = 3
            r0.state = r1
            return r3
        L_0x0332:
            java.lang.String r1 = "AviHeader not found"
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x033a:
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unexpected header list type "
            r3.<init>(r4)
            int r1 = r1.getType()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0352:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.readFully(r2, r3, r8)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.scratch
            r1.OooOoOO(r3)
            oOOO0O0O.o0OOoO00.eyd3OXAZgV r1 = r0.chunkHeaderHolder
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            r1.getClass()
            int r4 = r2.OooO0Oo()
            r1.HISPj7KHQ7 = r4
            int r4 = r2.OooO0Oo()
            r1.Wja3o2vx62 = r4
            r1.eyd3OXAZgV = r3
            int r4 = r1.HISPj7KHQ7
            if (r4 != r15) goto L_0x03a5
            int r2 = r2.OooO0Oo()
            r1.eyd3OXAZgV = r2
            oOOO0O0O.o0OOoO00.eyd3OXAZgV r1 = r0.chunkHeaderHolder
            int r2 = r1.eyd3OXAZgV
            if (r2 != r9) goto L_0x038d
            int r1 = r1.Wja3o2vx62
            r0.hdrlSize = r1
            r1 = 2
            r0.state = r1
            return r3
        L_0x038d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "hdrl expected, found: "
            r1.<init>(r2)
            oOOO0O0O.o0OOoO00.eyd3OXAZgV r2 = r0.chunkHeaderHolder
            int r2 = r2.eyd3OXAZgV
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r4 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r4)
            throw r1
        L_0x03a5:
            r4 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "LIST expected, found: "
            r2.<init>(r3)
            int r1 = r1.HISPj7KHQ7
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r4)
            throw r1
        L_0x03bb:
            r4 = r7
            boolean r5 = r24.DxDJysLV5r(r25)
            if (r5 == 0) goto L_0x03c9
            r1.skipFully(r8)
            r1 = 1
            r0.state = r1
            return r3
        L_0x03c9:
            java.lang.String r1 = "AVI Header List not found"
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoO00.C4360DxDJysLV5r.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.pendingReposition = -1;
        this.currentChunkReader = null;
        for (C4366cWbN6pumKk OyIbF7L6XB : this.chunkReaders) {
            OyIbF7L6XB.OyIbF7L6XB(j);
        }
        if (j != 0) {
            this.state = 6;
        } else if (this.chunkReaders.length == 0) {
            this.state = 0;
        } else {
            this.state = 3;
        }
    }
}
