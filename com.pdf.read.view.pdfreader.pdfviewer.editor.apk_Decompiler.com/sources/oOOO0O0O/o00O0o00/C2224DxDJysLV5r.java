package oOOO0O0O.o00O0o00;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.o00OO0o.C2267OooOO0;

/* renamed from: oOOO0O0O.o00O0o00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2224DxDJysLV5r implements C2185OooOOOo {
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
    private C2223BsUTWEAMAI aviHeader;
    private final C2232eyd3OXAZgV chunkHeaderHolder;
    /* access modifiers changed from: private */
    public C2231cWbN6pumKk[] chunkReaders;
    private C2231cWbN6pumKk currentChunkReader;
    private long durationUs;
    private C2186OooOOo extractorOutput;
    private int hdrlSize;
    private int idx1BodySize;
    private long moviEnd;
    private long moviStart;
    private final boolean parseSubtitlesDuringExtraction;
    private long pendingReposition;
    private final C1913OooOOOo scratch;
    private boolean seekMapHasBeenOutput;
    private int state;
    private final C2263OooO0o subtitleParserFactory;

    /* JADX WARNING: type inference failed for: r2v3, types: [java.lang.Object, oOOO0O0O.o00O0o00.eyd3OXAZgV] */
    public C2224DxDJysLV5r(int i, C2263OooO0o oooO0o) {
        this.subtitleParserFactory = oooO0o;
        this.parseSubtitlesDuringExtraction = (i & 1) != 0 ? false : true;
        this.scratch = new C1913OooOOOo(12);
        this.chunkHeaderHolder = new Object();
        this.extractorOutput = new C1303OooOO0o(28);
        this.chunkReaders = new C2231cWbN6pumKk[0];
        this.moviStart = -1;
        this.moviEnd = -1;
        this.hdrlSize = -1;
        this.durationUs = C.TIME_UNSET;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        oooOOo0.peekFully(this.scratch.DxDJysLV5r(), 0, 12);
        this.scratch.OooOooO(0);
        if (this.scratch.OooO0o() != 1179011410) {
            return false;
        }
        this.scratch.OooOooo(4);
        return this.scratch.OooO0o() == 541677121;
    }

    /* JADX WARNING: Removed duplicated region for block: B:126:0x031b  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(oOOO0O0O.o00O0OoO.C2187OooOOo0 r19, oOOO0O0O.o00O0OoO.C2201Oooo00o r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            long r3 = r0.pendingReposition
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 0
            if (r3 == 0) goto L_0x002d
            long r7 = r19.getPosition()
            long r9 = r0.pendingReposition
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 < 0) goto L_0x0020
            r11 = 262144(0x40000, double:1.295163E-318)
            long r11 = r11 + r7
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 <= 0) goto L_0x0023
        L_0x0020:
            r3 = r20
            goto L_0x0029
        L_0x0023:
            long r9 = r9 - r7
            int r3 = (int) r9
            r1.skipFully(r3)
            goto L_0x002d
        L_0x0029:
            r3.HISPj7KHQ7 = r9
            r3 = r2
            goto L_0x002e
        L_0x002d:
            r3 = r4
        L_0x002e:
            r0.pendingReposition = r5
            if (r3 == 0) goto L_0x0033
            return r2
        L_0x0033:
            int r3 = r0.state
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
            switch(r3) {
                case 0: goto L_0x03c1;
                case 1: goto L_0x0356;
                case 2: goto L_0x023f;
                case 3: goto L_0x019f;
                case 4: goto L_0x0171;
                case 5: goto L_0x00e5;
                case 6: goto L_0x0052;
                default: goto L_0x004c;
            }
        L_0x004c:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        L_0x0052:
            long r5 = r19.getPosition()
            long r9 = r0.moviEnd
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 < 0) goto L_0x005f
            r4 = -1
            goto L_0x00e4
        L_0x005f:
            oOOO0O0O.o00O0o00.cWbN6pumKk r3 = r0.currentChunkReader
            if (r3 == 0) goto L_0x006d
            boolean r1 = r3.cWbN6pumKk(r1)
            if (r1 == 0) goto L_0x00e4
            r0.currentChunkReader = r7
            goto L_0x00e4
        L_0x006d:
            long r5 = r19.getPosition()
            r9 = 1
            long r5 = r5 & r9
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x007b
            r1.skipFully(r2)
        L_0x007b:
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.scratch
            byte[] r3 = r3.DxDJysLV5r()
            r1.peekFully(r3, r4, r8)
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.scratch
            r3.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.scratch
            int r3 = r3.OooO0o()
            if (r3 != r15) goto L_0x00a6
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            r2.OooOooO(r14)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            int r2 = r2.OooO0o()
            if (r2 != r13) goto L_0x009f
            r14 = r8
        L_0x009f:
            r1.skipFully(r14)
            r19.resetPeekPosition()
            goto L_0x00e4
        L_0x00a6:
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.scratch
            int r5 = r5.OooO0o()
            r6 = 1263424842(0x4b4e554a, float:1.352225E7)
            if (r3 != r6) goto L_0x00bc
            long r1 = r19.getPosition()
            long r5 = (long) r5
            long r1 = r1 + r5
            long r1 = r1 + r16
            r0.pendingReposition = r1
            goto L_0x00e4
        L_0x00bc:
            r1.skipFully(r14)
            r19.resetPeekPosition()
            oOOO0O0O.o00O0o00.cWbN6pumKk[] r6 = r0.chunkReaders
            int r8 = r6.length
            r9 = r4
        L_0x00c6:
            if (r9 >= r8) goto L_0x00d4
            r10 = r6[r9]
            boolean r11 = r10.BsUTWEAMAI(r3)
            if (r11 == 0) goto L_0x00d2
            r7 = r10
            goto L_0x00d4
        L_0x00d2:
            int r9 = r9 + r2
            goto L_0x00c6
        L_0x00d4:
            if (r7 != 0) goto L_0x00df
            long r1 = r19.getPosition()
            long r5 = (long) r5
            long r1 = r1 + r5
            r0.pendingReposition = r1
            goto L_0x00e4
        L_0x00df:
            r7.SJowARcXwM(r5)
            r0.currentChunkReader = r7
        L_0x00e4:
            return r4
        L_0x00e5:
            oOOO0O0O.o00O00O.OooOOOo r3 = new oOOO0O0O.o00O00O.OooOOOo
            int r5 = r0.idx1BodySize
            r3.<init>((int) r5)
            byte[] r5 = r3.DxDJysLV5r()
            int r6 = r0.idx1BodySize
            r1.readFully(r5, r4, r6)
            int r1 = r3.HISPj7KHQ7()
            r5 = 0
            if (r1 >= r12) goto L_0x00fe
            goto L_0x0116
        L_0x00fe:
            int r1 = r3.BsUTWEAMAI()
            r3.OooOooo(r14)
            int r8 = r3.OooO0o()
            long r8 = (long) r8
            long r13 = r0.moviStart
            int r8 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r8 <= 0) goto L_0x0111
            goto L_0x0113
        L_0x0111:
            long r5 = r13 + r16
        L_0x0113:
            r3.OooOooO(r1)
        L_0x0116:
            int r1 = r3.HISPj7KHQ7()
            if (r1 < r12) goto L_0x014f
            int r1 = r3.OooO0o()
            int r8 = r3.OooO0o()
            int r9 = r3.OooO0o()
            long r9 = (long) r9
            long r9 = r9 + r5
            r3.OooO0o()
            oOOO0O0O.o00O0o00.cWbN6pumKk[] r13 = r0.chunkReaders
            int r14 = r13.length
            r15 = r4
        L_0x0131:
            if (r15 >= r14) goto L_0x013f
            r7 = r13[r15]
            boolean r16 = r7.BsUTWEAMAI(r1)
            if (r16 == 0) goto L_0x013c
            goto L_0x0140
        L_0x013c:
            int r15 = r15 + r2
            r7 = 0
            goto L_0x0131
        L_0x013f:
            r7 = 0
        L_0x0140:
            if (r7 != 0) goto L_0x0144
        L_0x0142:
            r7 = 0
            goto L_0x0116
        L_0x0144:
            r1 = r8 & 16
            if (r1 != r12) goto L_0x014b
            r7.HISPj7KHQ7(r9)
        L_0x014b:
            r7.R7N8DF4OVS()
            goto L_0x0142
        L_0x014f:
            oOOO0O0O.o00O0o00.cWbN6pumKk[] r1 = r0.chunkReaders
            int r3 = r1.length
            r5 = r4
        L_0x0153:
            if (r5 >= r3) goto L_0x015c
            r6 = r1[r5]
            r6.Wja3o2vx62()
            int r5 = r5 + r2
            goto L_0x0153
        L_0x015c:
            r0.seekMapHasBeenOutput = r2
            oOOO0O0O.o00O0OoO.OooOOo r1 = r0.extractorOutput
            oOOO0O0O.o00O0o00.Wja3o2vx62 r2 = new oOOO0O0O.o00O0o00.Wja3o2vx62
            long r5 = r0.durationUs
            r2.<init>(r0, r5)
            r1.SJowARcXwM(r2)
            r0.state = r11
            long r1 = r0.moviStart
            r0.pendingReposition = r1
            return r4
        L_0x0171:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.readFully(r2, r4, r14)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            r2.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            int r2 = r2.OooO0o()
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.scratch
            int r3 = r3.OooO0o()
            r5 = 829973609(0x31786469, float:3.6145826E-9)
            if (r2 != r5) goto L_0x0196
            r1 = 5
            r0.state = r1
            r0.idx1BodySize = r3
            goto L_0x019e
        L_0x0196:
            long r1 = r19.getPosition()
            long r5 = (long) r3
            long r1 = r1 + r5
            r0.pendingReposition = r1
        L_0x019e:
            return r4
        L_0x019f:
            long r2 = r0.moviStart
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x01b2
            long r2 = r19.getPosition()
            long r5 = r0.moviStart
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x01b2
            r0.pendingReposition = r5
            return r4
        L_0x01b2:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r1.peekFully(r2, r4, r8)
            r19.resetPeekPosition()
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            r2.OooOooO(r4)
            oOOO0O0O.o00O0o00.eyd3OXAZgV r2 = r0.chunkHeaderHolder
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.scratch
            r2.getClass()
            int r5 = r3.OooO0o()
            r2.HISPj7KHQ7 = r5
            int r3 = r3.OooO0o()
            r2.Wja3o2vx62 = r3
            r2.eyd3OXAZgV = r4
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            int r2 = r2.OooO0o()
            oOOO0O0O.o00O0o00.eyd3OXAZgV r3 = r0.chunkHeaderHolder
            int r3 = r3.HISPj7KHQ7
            r5 = 1179011410(0x46464952, float:12690.33)
            if (r3 != r5) goto L_0x01eb
            r1.skipFully(r8)
            return r4
        L_0x01eb:
            if (r3 != r15) goto L_0x0230
            if (r2 == r13) goto L_0x01f0
            goto L_0x0230
        L_0x01f0:
            long r2 = r19.getPosition()
            r0.moviStart = r2
            oOOO0O0O.o00O0o00.eyd3OXAZgV r5 = r0.chunkHeaderHolder
            int r5 = r5.Wja3o2vx62
            long r5 = (long) r5
            long r2 = r2 + r5
            long r2 = r2 + r16
            r0.moviEnd = r2
            boolean r2 = r0.seekMapHasBeenOutput
            if (r2 != 0) goto L_0x0224
            oOOO0O0O.o00O0o00.BsUTWEAMAI r2 = r0.aviHeader
            r2.getClass()
            int r2 = r2.Wja3o2vx62
            r2 = r2 & r12
            if (r2 != r12) goto L_0x0215
            r0.state = r10
            long r1 = r0.moviEnd
            r0.pendingReposition = r1
            return r4
        L_0x0215:
            oOOO0O0O.o00O0OoO.OooOOo r2 = r0.extractorOutput
            oOOO0O0O.o00O0OoO.Oooo0O0 r3 = new oOOO0O0O.o00O0OoO.Oooo0O0
            long r5 = r0.durationUs
            r3.<init>(r5)
            r2.SJowARcXwM(r3)
            r2 = 1
            r0.seekMapHasBeenOutput = r2
        L_0x0224:
            long r1 = r19.getPosition()
            r5 = 12
            long r1 = r1 + r5
            r0.pendingReposition = r1
            r0.state = r11
            return r4
        L_0x0230:
            long r1 = r19.getPosition()
            oOOO0O0O.o00O0o00.eyd3OXAZgV r3 = r0.chunkHeaderHolder
            int r3 = r3.Wja3o2vx62
            long r5 = (long) r3
            long r1 = r1 + r5
            long r1 = r1 + r16
            r0.pendingReposition = r1
            return r4
        L_0x023f:
            int r2 = r0.hdrlSize
            int r2 = r2 - r10
            oOOO0O0O.o00O00O.OooOOOo r3 = new oOOO0O0O.o00O00O.OooOOOo
            r3.<init>((int) r2)
            byte[] r5 = r3.DxDJysLV5r()
            r1.readFully(r5, r4, r2)
            oOOO0O0O.o00O0o00.SJowARcXwM r1 = oOOO0O0O.o00O0o00.C2229SJowARcXwM.Wja3o2vx62(r9, r3)
            int r2 = r1.getType()
            if (r2 != r9) goto L_0x033e
            java.lang.Class<oOOO0O0O.o00O0o00.BsUTWEAMAI> r2 = oOOO0O0O.o00O0o00.C2223BsUTWEAMAI.class
            oOOO0O0O.o00O0o00.HISPj7KHQ7 r2 = r1.HISPj7KHQ7(r2)
            oOOO0O0O.o00O0o00.BsUTWEAMAI r2 = (oOOO0O0O.o00O0o00.C2223BsUTWEAMAI) r2
            if (r2 == 0) goto L_0x0336
            r0.aviHeader = r2
            int r3 = r2.eyd3OXAZgV
            long r5 = (long) r3
            int r2 = r2.HISPj7KHQ7
            long r2 = (long) r2
            long r5 = r5 * r2
            r0.durationUs = r5
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.google.common.collect.ImmutableList r1 = r1.HISPj7KHQ7
            oOOO0O0O.o0Ooo.oOO00O r1 = r1.iterator()
            r9 = r4
        L_0x0279:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0322
            java.lang.Object r3 = r1.next()
            oOOO0O0O.o00O0o00.HISPj7KHQ7 r3 = (oOOO0O0O.o00O0o00.C2225HISPj7KHQ7) r3
            int r5 = r3.getType()
            r6 = 1819440243(0x6c727473, float:1.17243986E27)
            if (r5 != r6) goto L_0x031f
            oOOO0O0O.o00O0o00.SJowARcXwM r3 = (oOOO0O0O.o00O0o00.C2229SJowARcXwM) r3
            r5 = 1
            int r6 = r9 + 1
            java.lang.Class<oOOO0O0O.o00O0o00.R7N8DF4OVS> r5 = oOOO0O0O.o00O0o00.C2228R7N8DF4OVS.class
            oOOO0O0O.o00O0o00.HISPj7KHQ7 r5 = r3.HISPj7KHQ7(r5)
            oOOO0O0O.o00O0o00.R7N8DF4OVS r5 = (oOOO0O0O.o00O0o00.C2228R7N8DF4OVS) r5
            java.lang.Class<oOOO0O0O.o00O0o00.OyIbF7L6XB> r8 = oOOO0O0O.o00O0o00.C2227OyIbF7L6XB.class
            oOOO0O0O.o00O0o00.HISPj7KHQ7 r8 = r3.HISPj7KHQ7(r8)
            oOOO0O0O.o00O0o00.OyIbF7L6XB r8 = (oOOO0O0O.o00O0o00.C2227OyIbF7L6XB) r8
            java.lang.String r10 = "AviExtractor"
            if (r5 != 0) goto L_0x02ae
            java.lang.String r3 = "Missing Stream Header"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r10, r3)
        L_0x02ac:
            r15 = 0
            goto L_0x0319
        L_0x02ae:
            if (r8 != 0) goto L_0x02b6
            java.lang.String r3 = "Missing Stream Format"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r10, r3)
            goto L_0x02ac
        L_0x02b6:
            int r10 = r5.DxDJysLV5r
            long r11 = (long) r10
            int r10 = r5.Wja3o2vx62
            long r13 = (long) r10
            r15 = 1000000(0xf4240, double:4.940656E-318)
            long r13 = r13 * r15
            int r10 = r5.eyd3OXAZgV
            r19 = r5
            long r4 = (long) r10
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.math.RoundingMode r17 = java.math.RoundingMode.FLOOR
            r15 = r4
            long r4 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r11, r13, r15, r17)
            androidx.media3.common.Wja3o2vx62 r8 = r8.HISPj7KHQ7
            r8.getClass()
            oOOO0O0O.o00O000.OooOO0O r10 = new oOOO0O0O.o00O000.OooOO0O
            r10.<init>(r8)
            r10.OoooO00(r9)
            r11 = r19
            int r12 = r11.BsUTWEAMAI
            if (r12 == 0) goto L_0x02e4
            r10.OoooOOO(r12)
        L_0x02e4:
            java.lang.Class<oOOO0O0O.o00O0o00.OooO00o> r12 = oOOO0O0O.o00O0o00.C2226OooO00o.class
            oOOO0O0O.o00O0o00.HISPj7KHQ7 r3 = r3.HISPj7KHQ7(r12)
            oOOO0O0O.o00O0o00.OooO00o r3 = (oOOO0O0O.o00O0o00.C2226OooO00o) r3
            if (r3 == 0) goto L_0x02f3
            java.lang.String r3 = r3.HISPj7KHQ7
            r10.OoooO(r3)
        L_0x02f3:
            java.lang.String r3 = r8.OooO0o0
            int r3 = oOOO0O0O.o00O000.C1886Oooo00O.BsUTWEAMAI(r3)
            r7 = 1
            if (r3 == r7) goto L_0x02ff
            r8 = 2
            if (r3 != r8) goto L_0x02ac
        L_0x02ff:
            oOOO0O0O.o00O0OoO.OooOOo r8 = r0.extractorOutput
            oOOO0O0O.o00O0OoO.OoooO00 r14 = r8.track(r9, r3)
            androidx.media3.common.Wja3o2vx62 r8 = new androidx.media3.common.Wja3o2vx62
            r8.<init>(r10)
            r14.Wja3o2vx62(r8)
            oOOO0O0O.o00O0o00.cWbN6pumKk r15 = new oOOO0O0O.o00O0o00.cWbN6pumKk
            int r13 = r11.DxDJysLV5r
            r8 = r15
            r10 = r3
            r11 = r4
            r8.<init>(r9, r10, r11, r13, r14)
            r0.durationUs = r4
        L_0x0319:
            if (r15 == 0) goto L_0x031e
            r2.add(r15)
        L_0x031e:
            r9 = r6
        L_0x031f:
            r4 = 0
            goto L_0x0279
        L_0x0322:
            r3 = r4
            oOOO0O0O.o00O0o00.cWbN6pumKk[] r1 = new oOOO0O0O.o00O0o00.C2231cWbN6pumKk[r3]
            java.lang.Object[] r1 = r2.toArray(r1)
            oOOO0O0O.o00O0o00.cWbN6pumKk[] r1 = (oOOO0O0O.o00O0o00.C2231cWbN6pumKk[]) r1
            r0.chunkReaders = r1
            oOOO0O0O.o00O0OoO.OooOOo r1 = r0.extractorOutput
            r1.endTracks()
            r1 = 3
            r0.state = r1
            return r3
        L_0x0336:
            java.lang.String r1 = "AviHeader not found"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x033e:
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unexpected header list type "
            r3.<init>(r4)
            int r1 = r1.getType()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0356:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r3 = 0
            r1.readFully(r2, r3, r8)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.scratch
            r1.OooOooO(r3)
            oOOO0O0O.o00O0o00.eyd3OXAZgV r1 = r0.chunkHeaderHolder
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            r1.getClass()
            int r4 = r2.OooO0o()
            r1.HISPj7KHQ7 = r4
            int r4 = r2.OooO0o()
            r1.Wja3o2vx62 = r4
            r1.eyd3OXAZgV = r3
            int r3 = r1.HISPj7KHQ7
            if (r3 != r15) goto L_0x03ab
            int r2 = r2.OooO0o()
            r1.eyd3OXAZgV = r2
            oOOO0O0O.o00O0o00.eyd3OXAZgV r1 = r0.chunkHeaderHolder
            int r2 = r1.eyd3OXAZgV
            if (r2 != r9) goto L_0x0393
            int r1 = r1.Wja3o2vx62
            r0.hdrlSize = r1
            r1 = 2
            r0.state = r1
        L_0x0391:
            r1 = 0
            return r1
        L_0x0393:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "hdrl expected, found: "
            r1.<init>(r2)
            oOOO0O0O.o00O0o00.eyd3OXAZgV r2 = r0.chunkHeaderHolder
            int r2 = r2.eyd3OXAZgV
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x03ab:
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "LIST expected, found: "
            r3.<init>(r4)
            int r1 = r1.HISPj7KHQ7
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x03c1:
            r2 = r7
            boolean r3 = r18.R7N8DF4OVS(r19)
            if (r3 == 0) goto L_0x03cf
            r1.skipFully(r8)
            r1 = 1
            r0.state = r1
            goto L_0x0391
        L_0x03cf:
            java.lang.String r1 = "AVI Header List not found"
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0o00.C2224DxDJysLV5r.Wja3o2vx62(oOOO0O0O.o00O0OoO.OooOOo0, oOOO0O0O.o00O0OoO.Oooo00o):int");
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.state = 0;
        if (this.parseSubtitlesDuringExtraction) {
            oooOOo = new C2267OooOO0(oooOOo, this.subtitleParserFactory);
        }
        this.extractorOutput = oooOOo;
        this.pendingReposition = -1;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.pendingReposition = -1;
        this.currentChunkReader = null;
        for (C2231cWbN6pumKk OyIbF7L6XB : this.chunkReaders) {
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
