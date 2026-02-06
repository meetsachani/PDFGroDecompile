package oOOO0O0O.o00OO0O0;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import oOOO0O0O.o00O.HISPj7KHQ7;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.o00O0OoO.C2181OooOO0o;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2194OooOoOO;
import oOOO0O0O.o00O0OoO.C2195OooOoo;
import oOOO0O0O.o00O0OoO.C2198OooOooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0OoO.Oooo000;

public final class DxDJysLV5r implements C2185OooOOOo {
    private static final int MAX_SNIFF_BYTES = 32768;
    private static final int MAX_SYNC_BYTES = 131072;
    private static final int MPEG_AUDIO_HEADER_MASK = -128000;
    private static final HISPj7KHQ7 REQUIRED_ID3_FRAME_PREDICATE = new C1956SJowARcXwM(27);
    private static final int SCRATCH_LENGTH = 10;
    private static final int SEEK_HEADER_INFO = 1231971951;
    private static final int SEEK_HEADER_UNSET = 0;
    private static final int SEEK_HEADER_VBRI = 1447187017;
    private static final int SEEK_HEADER_XING = 1483304551;
    private static final String TAG = "Mp3Extractor";
    private long basisTimeUs;
    private C2210OoooO00 currentTrackOutput;
    private boolean disableSeeking;
    private C2186OooOOo extractorOutput;
    private long firstSamplePosition;
    private final int flags;
    private final long forcedFirstSampleTimestampUs;
    private final C2194OooOoOO gaplessInfoHolder;
    private final C2195OooOoo id3Peeker;
    private boolean isSeekInProgress;
    private Metadata metadata;
    private C2210OoooO00 realTrackOutput;
    private int sampleBytesRemaining;
    private long samplesRead;
    private final C1913OooOOOo scratch;
    private long seekTimeUs;
    private R7N8DF4OVS seeker;
    private final C2210OoooO00 skippingTrackOutput;
    private final C2198OooOooo synchronizedHeader;
    private int synchronizedHeaderData;

    /* JADX WARNING: type inference failed for: r4v3, types: [java.lang.Object, oOOO0O0O.o00O0OoO.OooOooo] */
    public DxDJysLV5r(int i) {
        this.flags = (i & 2) != 0 ? i | 1 : i;
        this.forcedFirstSampleTimestampUs = C.TIME_UNSET;
        this.scratch = new C1913OooOOOo(10);
        this.synchronizedHeader = new Object();
        this.gaplessInfoHolder = new C2194OooOoOO();
        this.basisTimeUs = C.TIME_UNSET;
        this.id3Peeker = new C2195OooOoo();
        C2181OooOO0o oooOO0o = new C2181OooOO0o();
        this.skippingTrackOutput = oooOO0o;
        this.currentTrackOutput = oooOO0o;
    }

    public static long cWbN6pumKk(Metadata metadata2) {
        if (metadata2 == null) {
            return C.TIME_UNSET;
        }
        int cWbN6pumKk = metadata2.cWbN6pumKk();
        for (int i = 0; i < cWbN6pumKk; i++) {
            Metadata.Entry R7N8DF4OVS = metadata2.R7N8DF4OVS(i);
            if (R7N8DF4OVS instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) R7N8DF4OVS;
                if (textInformationFrame.o0000OO0.equals("TLEN")) {
                    return C1919OooOo0o.OooOo0O(Long.parseLong((String) textInformationFrame.o0000OOO.get(0)));
                }
            }
        }
        return C.TIME_UNSET;
    }

    public final void HISPj7KHQ7() {
        this.disableSeeking = true;
    }

    public final boolean OyIbF7L6XB(C2187OooOOo0 oooOOo0, boolean z) {
        int i;
        int i2;
        int SJowARcXwM;
        C2187OooOOo0 oooOOo02 = oooOOo0;
        int i3 = z ? 32768 : 131072;
        oooOOo0.resetPeekPosition();
        if (oooOOo0.getPosition() == 0) {
            Metadata HISPj7KHQ7 = this.id3Peeker.HISPj7KHQ7(oooOOo02, (this.flags & 8) == 0 ? null : REQUIRED_ID3_FRAME_PREDICATE);
            this.metadata = HISPj7KHQ7;
            if (HISPj7KHQ7 != null) {
                this.gaplessInfoHolder.Wja3o2vx62(HISPj7KHQ7);
            }
            i = (int) oooOOo0.getPeekPosition();
            if (!z) {
                oooOOo02.skipFully(i);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!SJowARcXwM(oooOOo0)) {
                this.scratch.OooOooO(0);
                int OooO0OO = this.scratch.OooO0OO();
                if ((i2 == 0 || ((long) (MPEG_AUDIO_HEADER_MASK & OooO0OO)) == (((long) i2) & -128000)) && (SJowARcXwM = Oooo000.SJowARcXwM(OooO0OO)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.synchronizedHeader.HISPj7KHQ7(OooO0OO);
                        i2 = OooO0OO;
                    }
                    oooOOo02.advancePeekPosition(SJowARcXwM - 4);
                } else {
                    int i6 = i5 + 1;
                    if (i5 != i3) {
                        if (z) {
                            oooOOo0.resetPeekPosition();
                            oooOOo02.advancePeekPosition(i + i6);
                        } else {
                            oooOOo02.skipFully(1);
                        }
                        i4 = 0;
                        i5 = i6;
                        i2 = 0;
                    } else if (z) {
                        return false;
                    } else {
                        throw ParserException.createForMalformedContainer("Searched too many bytes.", (Throwable) null);
                    }
                }
            } else if (i4 <= 0) {
                throw new EOFException();
            }
        }
        if (z) {
            oooOOo02.skipFully(i + i5);
        } else {
            oooOOo0.resetPeekPosition();
        }
        this.synchronizedHeaderData = i2;
        return true;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        return OyIbF7L6XB(oooOOo0, true);
    }

    public final boolean SJowARcXwM(C2187OooOOo0 oooOOo0) {
        R7N8DF4OVS r7n8df4ovs = this.seeker;
        if (r7n8df4ovs != null) {
            long HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            if (HISPj7KHQ7 != -1 && oooOOo0.getPeekPosition() > HISPj7KHQ7 - 4) {
                return true;
            }
        }
        try {
            return !oooOOo0.peekFully(this.scratch.DxDJysLV5r(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v41, resolved type: oOOO0O0O.o00OO0O0.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v64, resolved type: oOOO0O0O.o00OO0O0.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v78, resolved type: oOOO0O0O.o00OO0O0.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v90, resolved type: oOOO0O0O.o00OO0O0.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v90, resolved type: oOOO0O0O.o00OO0O0.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: oOOO0O0O.o00OO0O0.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v92, resolved type: oOOO0O0O.o00OO0O0.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v1, resolved type: oOOO0O0O.o00OO0O0.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v3, resolved type: oOOO0O0O.o00OO0O0.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v93, resolved type: oOOO0O0O.o00OO0O0.cWbN6pumKk} */
    /* JADX WARNING: type inference failed for: r1v56 */
    /* JADX WARNING: type inference failed for: r1v63, types: [oOOO0O0O.o00O0OoO.Oooo0O0] */
    /* JADX WARNING: type inference failed for: r1v84 */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x03b0, code lost:
        if (r1 == null) goto L_0x03b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x03b3, code lost:
        if (r5 == null) goto L_0x03b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x03b6, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        if (r11 != SEEK_HEADER_INFO) goto L_0x006c;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0372  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0380  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x03c6  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x03ca  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x043e  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0440  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0450  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x0572  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01ae  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01bd  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(oOOO0O0O.o00O0OoO.C2187OooOOo0 r50, oOOO0O0O.o00O0OoO.C2201Oooo00o r51) {
        /*
            r49 = this;
            r0 = r49
            r1 = r50
            r3 = 4
            r4 = 1
            oOOO0O0O.o00O0OoO.OoooO00 r5 = r0.realTrackOutput
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r5)
            int r5 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            int r5 = r0.synchronizedHeaderData
            r7 = 1000000(0xf4240, double:4.940656E-318)
            r9 = 0
            if (r5 != 0) goto L_0x001d
            r0.OyIbF7L6XB(r1, r9)     // Catch:{ EOFException -> 0x0019 }
            goto L_0x001d
        L_0x0019:
            r1 = -1
            r14 = -1
            goto L_0x0570
        L_0x001d:
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r5 = r0.seeker
            if (r5 != 0) goto L_0x046a
            oOOO0O0O.o00O00O.OooOOOo r5 = new oOOO0O0O.o00O00O.OooOOOo
            oOOO0O0O.o00O0OoO.OooOooo r14 = r0.synchronizedHeader
            int r14 = r14.eyd3OXAZgV
            r5.<init>((int) r14)
            byte[] r14 = r5.DxDJysLV5r()
            oOOO0O0O.o00O0OoO.OooOooo r15 = r0.synchronizedHeader
            int r15 = r15.eyd3OXAZgV
            r1.peekFully(r14, r9, r15)
            oOOO0O0O.o00O0OoO.OooOooo r14 = r0.synchronizedHeader
            int r15 = r14.HISPj7KHQ7
            r15 = r15 & r4
            r9 = 36
            r10 = 21
            if (r15 == 0) goto L_0x0048
            int r11 = r14.BsUTWEAMAI
            if (r11 == r4) goto L_0x0046
            r11 = r9
            goto L_0x004f
        L_0x0046:
            r11 = r10
            goto L_0x004f
        L_0x0048:
            int r11 = r14.BsUTWEAMAI
            if (r11 == r4) goto L_0x004d
            goto L_0x0046
        L_0x004d:
            r11 = 13
        L_0x004f:
            int r14 = r5.R7N8DF4OVS()
            int r15 = r11 + 4
            r12 = 1447187017(0x56425249, float:5.3414667E13)
            r13 = 1231971951(0x496e666f, float:976486.94)
            r6 = 1483304551(0x58696e67, float:1.02664153E15)
            if (r14 < r15) goto L_0x006c
            r5.OooOooO(r11)
            int r11 = r5.OooO0OO()
            if (r11 == r6) goto L_0x0080
            if (r11 != r13) goto L_0x006c
            goto L_0x0080
        L_0x006c:
            int r11 = r5.R7N8DF4OVS()
            r14 = 40
            if (r11 < r14) goto L_0x007f
            r5.OooOooO(r9)
            int r9 = r5.OooO0OO()
            if (r9 != r12) goto L_0x007f
            r11 = r12
            goto L_0x0080
        L_0x007f:
            r11 = 0
        L_0x0080:
            if (r11 == r13) goto L_0x008f
            if (r11 == r12) goto L_0x0093
            if (r11 == r6) goto L_0x008f
            r50.resetPeekPosition()
            r3 = r1
        L_0x008a:
            r1 = -1
        L_0x008c:
            r5 = 0
            goto L_0x0306
        L_0x008f:
            r3 = r1
            r13 = r5
            goto L_0x0169
        L_0x0093:
            long r10 = r50.getLength()
            long r12 = r50.getPosition()
            oOOO0O0O.o00O0OoO.OooOooo r6 = r0.synchronizedHeader
            r9 = 10
            r5.OooOooo(r9)
            int r9 = r5.OooO0OO()
            if (r9 > 0) goto L_0x00ab
            r2 = 0
            goto L_0x015b
        L_0x00ab:
            int r14 = r6.DxDJysLV5r
            long r3 = (long) r9
            r9 = 32000(0x7d00, float:4.4842E-41)
            if (r14 < r9) goto L_0x00b7
            r9 = 1152(0x480, float:1.614E-42)
        L_0x00b4:
            r20 = r3
            goto L_0x00ba
        L_0x00b7:
            r9 = 576(0x240, float:8.07E-43)
            goto L_0x00b4
        L_0x00ba:
            long r2 = (long) r9
            long r22 = r2 * r7
            long r2 = (long) r14
            java.math.RoundingMode r26 = java.math.RoundingMode.FLOOR
            r24 = r2
            long r30 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r20, r22, r24, r26)
            int r2 = r5.OooOo()
            int r3 = r5.OooOo()
            int r4 = r5.OooOo()
            r9 = 2
            r5.OooOooo(r9)
            int r9 = r6.eyd3OXAZgV
            long r7 = (long) r9
            long r7 = r7 + r12
            long[] r9 = new long[r2]
            long[] r14 = new long[r2]
            r0 = r12
            r12 = 0
        L_0x00e0:
            if (r12 >= r2) goto L_0x0123
            r22 = r10
            long r10 = (long) r12
            long r10 = r10 * r30
            r13 = r5
            r24 = r6
            long r5 = (long) r2
            long r10 = r10 / r5
            r9[r12] = r10
            long r5 = java.lang.Math.max(r0, r7)
            r14[r12] = r5
            r5 = 1
            if (r4 == r5) goto L_0x0113
            r5 = 2
            if (r4 == r5) goto L_0x010e
            r5 = 3
            if (r4 == r5) goto L_0x0109
            r5 = 4
            if (r4 == r5) goto L_0x0104
            r2 = 0
        L_0x0101:
            r0 = r49
            goto L_0x015b
        L_0x0104:
            int r5 = r13.OooOo0O()
            goto L_0x0117
        L_0x0109:
            int r5 = r13.OooOo0()
            goto L_0x0117
        L_0x010e:
            int r5 = r13.OooOo()
            goto L_0x0117
        L_0x0113:
            int r5 = r13.OooOOo()
        L_0x0117:
            long r5 = (long) r5
            long r10 = (long) r3
            long r5 = r5 * r10
            long r0 = r0 + r5
            r5 = 1
            int r12 = r12 + r5
            r5 = r13
            r10 = r22
            r6 = r24
            goto L_0x00e0
        L_0x0123:
            r24 = r6
            r22 = r10
            r5 = -1
            int r2 = (r22 > r5 ? 1 : (r22 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x0147
            int r2 = (r22 > r0 ? 1 : (r22 == r0 ? 0 : -1))
            if (r2 == 0) goto L_0x0147
            java.lang.String r2 = "VBRI data size mismatch: "
            java.lang.String r3 = ", "
            r4 = r22
            java.lang.StringBuilder r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r2, r3, r4)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "VbriSeeker"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r3, r2)
        L_0x0147:
            oOOO0O0O.o00OO0O0.cWbN6pumKk r2 = new oOOO0O0O.o00OO0O0.cWbN6pumKk
            r3 = r24
            int r3 = r3.R7N8DF4OVS
            r28 = r2
            r29 = r3
            r32 = r0
            r34 = r9
            r35 = r14
            r28.<init>(r29, r30, r32, r34, r35)
            goto L_0x0101
        L_0x015b:
            oOOO0O0O.o00O0OoO.OooOooo r1 = r0.synchronizedHeader
            int r1 = r1.eyd3OXAZgV
            r3 = r50
            r3.skipFully(r1)
        L_0x0164:
            r5 = r2
            r1 = -1
            goto L_0x0306
        L_0x0169:
            oOOO0O0O.o00O0OoO.OooOooo r1 = r0.synchronizedHeader
            int r2 = r13.OooO0OO()
            r4 = 1
            r5 = r2 & 1
            if (r5 == 0) goto L_0x017a
            int r4 = r13.OooOo0O()
        L_0x0178:
            r5 = 2
            goto L_0x017c
        L_0x017a:
            r4 = -1
            goto L_0x0178
        L_0x017c:
            r7 = r2 & 2
            if (r7 == 0) goto L_0x0188
            long r7 = r13.OooOo00()
            r35 = r7
            r5 = 4
            goto L_0x018b
        L_0x0188:
            r5 = 4
            r35 = -1
        L_0x018b:
            r7 = r2 & 4
            if (r7 != r5) goto L_0x01a8
            r5 = 100
            long[] r7 = new long[r5]
            r8 = 0
        L_0x0194:
            if (r8 >= r5) goto L_0x01a5
            int r9 = r13.OooOOo()
            long r5 = (long) r9
            r7[r8] = r5
            r5 = 1
            int r8 = r8 + r5
            r5 = 100
            r6 = 1483304551(0x58696e67, float:1.02664153E15)
            goto L_0x0194
        L_0x01a5:
            r37 = r7
            goto L_0x01aa
        L_0x01a8:
            r37 = 0
        L_0x01aa:
            r2 = r2 & 8
            if (r2 == 0) goto L_0x01b4
            r2 = r13
            r5 = 4
            r2.OooOooo(r5)
            goto L_0x01b5
        L_0x01b4:
            r2 = r13
        L_0x01b5:
            int r5 = r2.HISPj7KHQ7()
            r6 = 24
            if (r5 < r6) goto L_0x01cd
            r2.OooOooo(r10)
            int r2 = r2.OooOo0()
            r5 = 16773120(0xfff000, float:2.3504147E-38)
            r5 = r5 & r2
            int r5 = r5 >> 12
            r2 = r2 & 4095(0xfff, float:5.738E-42)
            goto L_0x01cf
        L_0x01cd:
            r2 = -1
            r5 = -1
        L_0x01cf:
            long r6 = (long) r4
            int r4 = r1.HISPj7KHQ7
            int r4 = r1.eyd3OXAZgV
            int r8 = r1.DxDJysLV5r
            int r9 = r1.R7N8DF4OVS
            int r1 = r1.cWbN6pumKk
            oOOO0O0O.o00O0OoO.OooOoOO r10 = r0.gaplessInfoHolder
            int r13 = r10.HISPj7KHQ7
            r14 = -1
            if (r13 == r14) goto L_0x01e6
            int r13 = r10.Wja3o2vx62
            if (r13 == r14) goto L_0x01e6
            goto L_0x01ee
        L_0x01e6:
            if (r5 == r14) goto L_0x01ee
            if (r2 == r14) goto L_0x01ee
            r10.HISPj7KHQ7 = r5
            r10.Wja3o2vx62 = r2
        L_0x01ee:
            long r39 = r50.getPosition()
            long r13 = r50.getLength()
            r18 = -1
            int r2 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x0230
            int r2 = (r35 > r18 ? 1 : (r35 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x0230
            long r13 = r50.getLength()
            r2 = r9
            long r9 = r39 + r35
            int r5 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x0231
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r13 = "Data size mismatch between stream ("
            r5.<init>(r13)
            long r13 = r50.getLength()
            r5.append(r13)
            java.lang.String r13 = ") and Xing frame ("
            r5.append(r13)
            r5.append(r9)
            java.lang.String r9 = "), using Xing value."
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            java.lang.String r9 = "Mp3Extractor"
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r9, r5)
            goto L_0x0231
        L_0x0230:
            r2 = r9
        L_0x0231:
            oOOO0O0O.o00O0OoO.OooOooo r5 = r0.synchronizedHeader
            int r5 = r5.eyd3OXAZgV
            r3.skipFully(r5)
            r9 = 1
            r5 = 1483304551(0x58696e67, float:1.02664153E15)
            if (r11 != r5) goto L_0x0297
            r11 = -1
            int r5 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r5 == 0) goto L_0x025b
            r11 = 0
            int r5 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r5 != 0) goto L_0x024c
            goto L_0x025b
        L_0x024c:
            long r11 = (long) r1
            long r6 = r6 * r11
            long r6 = r6 - r9
            long r5 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoO(r8, r6)
            r42 = r5
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x0265
        L_0x025b:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r42 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0265:
            int r1 = (r42 > r5 ? 1 : (r42 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x026c
            r2 = 0
            goto L_0x0164
        L_0x026c:
            r5 = -1
            int r1 = (r35 > r5 ? 1 : (r35 == r5 ? 0 : -1))
            if (r1 == 0) goto L_0x0287
            if (r37 != 0) goto L_0x0275
            goto L_0x0287
        L_0x0275:
            oOOO0O0O.o00OO0O0.SJowARcXwM r1 = new oOOO0O0O.o00OO0O0.SJowARcXwM
            r28 = r1
            r29 = r39
            r31 = r4
            r32 = r42
            r34 = r2
            r28.<init>(r29, r31, r32, r34, r35, r37)
        L_0x0284:
            r2 = r1
            goto L_0x0164
        L_0x0287:
            oOOO0O0O.o00OO0O0.SJowARcXwM r1 = new oOOO0O0O.o00OO0O0.SJowARcXwM
            r45 = -1
            r47 = 0
            r38 = r1
            r41 = r4
            r44 = r2
            r38.<init>(r39, r41, r42, r44, r45, r47)
            goto L_0x0284
        L_0x0297:
            long r11 = r50.getLength()
            r13 = -1
            int r2 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r2 == 0) goto L_0x02b7
            r13 = 0
            int r2 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r2 != 0) goto L_0x02a8
            goto L_0x02b7
        L_0x02a8:
            long r1 = (long) r1
            long r1 = r1 * r6
            long r1 = r1 - r9
            long r1 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoO(r8, r1)
            r32 = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x02c1
        L_0x02b7:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r32 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x02c1:
            int r5 = (r32 > r1 ? 1 : (r32 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x02c7
            goto L_0x008a
        L_0x02c7:
            r1 = -1
            int r5 = (r35 > r1 ? 1 : (r35 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x02d7
            long r11 = r39 + r35
            long r8 = (long) r4
            long r35 = r35 - r8
        L_0x02d2:
            r42 = r11
            r8 = r35
            goto L_0x02e1
        L_0x02d7:
            int r5 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x008c
            long r8 = r11 - r39
            long r13 = (long) r4
            long r35 = r8 - r13
            goto L_0x02d2
        L_0x02e1:
            java.math.RoundingMode r5 = java.math.RoundingMode.HALF_UP
            r30 = 8000000(0x7a1200, double:3.952525E-317)
            r28 = r8
            r34 = r5
            long r10 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r28, r30, r32, r34)
            int r46 = com.google.common.primitives.HISPj7KHQ7.Wja3o2vx62(r10)
            long r5 = oOOO0O0O.o0OoooO.C5467OooO0O0.eyd3OXAZgV(r8, r6, r5)
            int r47 = com.google.common.primitives.HISPj7KHQ7.Wja3o2vx62(r5)
            oOOO0O0O.o00OO0O0.HISPj7KHQ7 r5 = new oOOO0O0O.o00OO0O0.HISPj7KHQ7
            long r6 = (long) r4
            long r44 = r39 + r6
            r48 = 0
            r41 = r5
            r41.<init>(r42, r44, r46, r47, r48)
        L_0x0306:
            androidx.media3.common.Metadata r4 = r0.metadata
            long r6 = r50.getPosition()
            if (r4 == 0) goto L_0x036d
            int r8 = r4.cWbN6pumKk()
            r9 = 0
        L_0x0313:
            if (r9 >= r8) goto L_0x036d
            androidx.media3.common.Metadata$Entry r10 = r4.R7N8DF4OVS(r9)
            boolean r11 = r10 instanceof androidx.media3.extractor.metadata.id3.MlltFrame
            if (r11 == 0) goto L_0x0366
            androidx.media3.extractor.metadata.id3.MlltFrame r10 = (androidx.media3.extractor.metadata.id3.MlltFrame) r10
            long r8 = cWbN6pumKk(r4)
            int[] r4 = r10.o0000Oo0
            int r4 = r4.length
            r27 = 1
            int r11 = r4 + 1
            long[] r12 = new long[r11]
            long[] r11 = new long[r11]
            r13 = 0
            r12[r13] = r6
            r16 = 0
            r11[r13] = r16
            r1 = r27
            r13 = 0
        L_0x0339:
            if (r1 > r4) goto L_0x035e
            int r2 = r1 + -1
            int[] r15 = r10.o0000Oo0
            r15 = r15[r2]
            r23 = r4
            int r4 = r10.o0000OOO
            int r4 = r4 + r15
            long r3 = (long) r4
            long r6 = r6 + r3
            int[] r3 = r10.o0000Oo
            r2 = r3[r2]
            int r3 = r10.o0000OOo
            int r3 = r3 + r2
            long r2 = (long) r3
            long r13 = r13 + r2
            r12[r1] = r6
            r11[r1] = r13
            r2 = 1
            int r1 = r1 + r2
            r3 = r50
            r27 = r2
            r4 = r23
            goto L_0x0339
        L_0x035e:
            r2 = r27
            oOOO0O0O.o00OO0O0.eyd3OXAZgV r1 = new oOOO0O0O.o00OO0O0.eyd3OXAZgV
            r1.<init>(r12, r11, r8)
            goto L_0x036e
        L_0x0366:
            r2 = 1
            int r9 = r9 + r2
            r3 = r50
            r1 = -1
            goto L_0x0313
        L_0x036d:
            r1 = 0
        L_0x036e:
            boolean r2 = r0.disableSeeking
            if (r2 == 0) goto L_0x0380
            oOOO0O0O.o00OO0O0.BsUTWEAMAI r1 = new oOOO0O0O.o00OO0O0.BsUTWEAMAI
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.<init>(r2)
            r10 = r50
            goto L_0x0404
        L_0x0380:
            int r2 = r0.flags
            r3 = 4
            r2 = r2 & r3
            if (r2 == 0) goto L_0x03b0
            if (r1 == 0) goto L_0x0390
            long r1 = r1.getDurationUs()
        L_0x038c:
            r4 = r1
            r8 = -1
            goto L_0x03a4
        L_0x0390:
            if (r5 == 0) goto L_0x039d
            long r1 = r5.getDurationUs()
            long r3 = r5.HISPj7KHQ7()
            r8 = r3
            r4 = r1
            goto L_0x03a4
        L_0x039d:
            androidx.media3.common.Metadata r1 = r0.metadata
            long r1 = cWbN6pumKk(r1)
            goto L_0x038c
        L_0x03a4:
            oOOO0O0O.o00OO0O0.Wja3o2vx62 r1 = new oOOO0O0O.o00OO0O0.Wja3o2vx62
            long r6 = r50.getPosition()
            r3 = r1
            r3.<init>(r4, r6, r8)
        L_0x03ae:
            r5 = r1
            goto L_0x03b7
        L_0x03b0:
            if (r1 == 0) goto L_0x03b3
            goto L_0x03ae
        L_0x03b3:
            if (r5 == 0) goto L_0x03b6
            goto L_0x03b7
        L_0x03b6:
            r5 = 0
        L_0x03b7:
            if (r5 == 0) goto L_0x03ca
            boolean r1 = r5.isSeekable()
            if (r1 != 0) goto L_0x03c6
            int r1 = r0.flags
            r2 = 1
            r1 = r1 & r2
            if (r1 == 0) goto L_0x03c6
            goto L_0x03ca
        L_0x03c6:
            r10 = r50
            r1 = r5
            goto L_0x0404
        L_0x03ca:
            int r1 = r0.flags
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L_0x03d2
            r9 = 1
            goto L_0x03d3
        L_0x03d2:
            r9 = 0
        L_0x03d3:
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.scratch
            byte[] r1 = r1.DxDJysLV5r()
            r10 = r50
            r2 = 0
            r3 = 4
            r10.peekFully(r1, r2, r3)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.scratch
            r1.OooOooO(r2)
            oOOO0O0O.o00O0OoO.OooOooo r1 = r0.synchronizedHeader
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            int r2 = r2.OooO0OO()
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o00OO0O0.HISPj7KHQ7 r1 = new oOOO0O0O.o00OO0O0.HISPj7KHQ7
            long r3 = r50.getLength()
            long r5 = r50.getPosition()
            oOOO0O0O.o00O0OoO.OooOooo r2 = r0.synchronizedHeader
            int r7 = r2.R7N8DF4OVS
            int r8 = r2.eyd3OXAZgV
            r2 = r1
            r2.<init>(r3, r5, r7, r8, r9)
        L_0x0404:
            r0.seeker = r1
            oOOO0O0O.o00O0OoO.OooOOo r2 = r0.extractorOutput
            r2.SJowARcXwM(r1)
            oOOO0O0O.o00O000.OooOO0O r1 = new oOOO0O0O.o00O000.OooOO0O
            r1.<init>()
            oOOO0O0O.o00O0OoO.OooOooo r2 = r0.synchronizedHeader
            java.lang.String r2 = r2.Wja3o2vx62
            r1.OooooOo(r2)
            r2 = 4096(0x1000, float:5.74E-42)
            r1.OoooOOO(r2)
            oOOO0O0O.o00O0OoO.OooOooo r2 = r0.synchronizedHeader
            int r2 = r2.BsUTWEAMAI
            r1.OooOooo(r2)
            oOOO0O0O.o00O0OoO.OooOooo r2 = r0.synchronizedHeader
            int r2 = r2.DxDJysLV5r
            r1.Oooooo0(r2)
            oOOO0O0O.o00O0OoO.OooOoOO r2 = r0.gaplessInfoHolder
            int r2 = r2.HISPj7KHQ7
            r1.Oooo0o(r2)
            oOOO0O0O.o00O0OoO.OooOoOO r2 = r0.gaplessInfoHolder
            int r2 = r2.Wja3o2vx62
            r1.Oooo0oO(r2)
            int r2 = r0.flags
            r2 = r2 & 8
            if (r2 == 0) goto L_0x0440
            r9 = 0
            goto L_0x0442
        L_0x0440:
            androidx.media3.common.Metadata r9 = r0.metadata
        L_0x0442:
            r1.OoooOo0(r9)
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r2 = r0.seeker
            int r2 = r2.cWbN6pumKk()
            r3 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r2 == r3) goto L_0x0459
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r2 = r0.seeker
            int r2 = r2.cWbN6pumKk()
            r1.OooOooO(r2)
        L_0x0459:
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.currentTrackOutput
            androidx.media3.common.Wja3o2vx62 r3 = new androidx.media3.common.Wja3o2vx62
            r3.<init>(r1)
            r2.Wja3o2vx62(r3)
            long r1 = r50.getPosition()
            r0.firstSamplePosition = r1
            goto L_0x0482
        L_0x046a:
            r10 = r1
            long r1 = r0.firstSamplePosition
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x0482
            long r1 = r50.getPosition()
            long r3 = r0.firstSamplePosition
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x0482
            long r3 = r3 - r1
            int r1 = (int) r3
            r10.skipFully(r1)
        L_0x0482:
            int r1 = r0.sampleBytesRemaining
            if (r1 != 0) goto L_0x0529
            r50.resetPeekPosition()
            boolean r1 = r49.SJowARcXwM(r50)
            if (r1 == 0) goto L_0x0492
        L_0x048f:
            r9 = -1
            goto L_0x056e
        L_0x0492:
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.scratch
            r2 = 0
            r1.OooOooO(r2)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.scratch
            int r1 = r1.OooO0OO()
            int r2 = r0.synchronizedHeaderData
            long r2 = (long) r2
            r4 = -128000(0xfffffffffffe0c00, float:NaN)
            r4 = r4 & r1
            long r4 = (long) r4
            r6 = -128000(0xfffffffffffe0c00, double:NaN)
            long r2 = r2 & r6
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x04b5
            int r2 = oOOO0O0O.o00O0OoO.Oooo000.SJowARcXwM(r1)
            r3 = -1
            if (r2 != r3) goto L_0x04b8
        L_0x04b5:
            r1 = 0
            r2 = 1
            goto L_0x052b
        L_0x04b8:
            oOOO0O0O.o00O0OoO.OooOooo r2 = r0.synchronizedHeader
            r2.HISPj7KHQ7(r1)
            long r1 = r0.basisTimeUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x04ea
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r1 = r0.seeker
            long r5 = r50.getPosition()
            long r1 = r1.getTimeUs(r5)
            r0.basisTimeUs = r1
            long r1 = r0.forcedFirstSampleTimestampUs
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x04ea
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r1 = r0.seeker
            r2 = 0
            long r1 = r1.getTimeUs(r2)
            long r3 = r0.basisTimeUs
            long r5 = r0.forcedFirstSampleTimestampUs
            long r5 = r5 - r1
            long r5 = r5 + r3
            r0.basisTimeUs = r5
        L_0x04ea:
            oOOO0O0O.o00O0OoO.OooOooo r1 = r0.synchronizedHeader
            int r2 = r1.eyd3OXAZgV
            r0.sampleBytesRemaining = r2
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r2 = r0.seeker
            boolean r3 = r2 instanceof oOOO0O0O.o00OO0O0.Wja3o2vx62
            if (r3 == 0) goto L_0x0529
            oOOO0O0O.o00OO0O0.Wja3o2vx62 r2 = (oOOO0O0O.o00OO0O0.Wja3o2vx62) r2
            long r3 = r0.samplesRead
            int r5 = r1.cWbN6pumKk
            long r5 = (long) r5
            long r3 = r3 + r5
            long r5 = r0.basisTimeUs
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r7
            int r1 = r1.DxDJysLV5r
            long r7 = (long) r1
            long r3 = r3 / r7
            long r3 = r3 + r5
            long r5 = r50.getPosition()
            oOOO0O0O.o00O0OoO.OooOooo r1 = r0.synchronizedHeader
            int r1 = r1.eyd3OXAZgV
            long r7 = (long) r1
            long r5 = r5 + r7
            r2.eyd3OXAZgV(r3, r5)
            boolean r1 = r0.isSeekInProgress
            if (r1 == 0) goto L_0x0529
            long r3 = r0.seekTimeUs
            boolean r1 = r2.Wja3o2vx62(r3)
            if (r1 == 0) goto L_0x0529
            r1 = 0
            r0.isSeekInProgress = r1
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.realTrackOutput
            r0.currentTrackOutput = r2
        L_0x0529:
            r2 = 1
            goto L_0x0532
        L_0x052b:
            r10.skipFully(r2)
            r0.synchronizedHeaderData = r1
        L_0x0530:
            r9 = 0
            goto L_0x056e
        L_0x0532:
            oOOO0O0O.o00O0OoO.OoooO00 r1 = r0.currentTrackOutput
            int r3 = r0.sampleBytesRemaining
            int r1 = r1.DxDJysLV5r(r10, r3, r2)
            r2 = -1
            if (r1 != r2) goto L_0x053f
            goto L_0x048f
        L_0x053f:
            int r2 = r0.sampleBytesRemaining
            int r2 = r2 - r1
            r0.sampleBytesRemaining = r2
            if (r2 <= 0) goto L_0x0547
            goto L_0x0530
        L_0x0547:
            oOOO0O0O.o00O0OoO.OoooO00 r3 = r0.currentTrackOutput
            long r1 = r0.samplesRead
            long r4 = r0.basisTimeUs
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 * r6
            oOOO0O0O.o00O0OoO.OooOooo r6 = r0.synchronizedHeader
            int r7 = r6.DxDJysLV5r
            long r7 = (long) r7
            long r1 = r1 / r7
            long r4 = r4 + r1
            int r7 = r6.eyd3OXAZgV
            r8 = 0
            r9 = 0
            r6 = 1
            r3.HISPj7KHQ7(r4, r6, r7, r8, r9)
            long r1 = r0.samplesRead
            oOOO0O0O.o00O0OoO.OooOooo r3 = r0.synchronizedHeader
            int r3 = r3.cWbN6pumKk
            long r3 = (long) r3
            long r1 = r1 + r3
            r0.samplesRead = r1
            r1 = 0
            r0.sampleBytesRemaining = r1
            r9 = r1
        L_0x056e:
            r14 = r9
            r1 = -1
        L_0x0570:
            if (r14 != r1) goto L_0x059d
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r1 = r0.seeker
            boolean r2 = r1 instanceof oOOO0O0O.o00OO0O0.Wja3o2vx62
            if (r2 == 0) goto L_0x059d
            long r2 = r0.samplesRead
            long r4 = r0.basisTimeUs
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 * r6
            oOOO0O0O.o00O0OoO.OooOooo r6 = r0.synchronizedHeader
            int r6 = r6.DxDJysLV5r
            long r6 = (long) r6
            long r2 = r2 / r6
            long r2 = r2 + r4
            long r4 = r1.getDurationUs()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x059d
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r1 = r0.seeker
            oOOO0O0O.o00OO0O0.Wja3o2vx62 r1 = (oOOO0O0O.o00OO0O0.Wja3o2vx62) r1
            r1.DxDJysLV5r(r2)
            oOOO0O0O.o00O0OoO.OooOOo r1 = r0.extractorOutput
            oOOO0O0O.o00OO0O0.R7N8DF4OVS r2 = r0.seeker
            r1.SJowARcXwM(r2)
        L_0x059d:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0O0.DxDJysLV5r.Wja3o2vx62(oOOO0O0O.o00O0OoO.OooOOo0, oOOO0O0O.o00O0OoO.Oooo00o):int");
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.extractorOutput = oooOOo;
        C2210OoooO00 track = oooOOo.track(0, 1);
        this.realTrackOutput = track;
        this.currentTrackOutput = track;
        this.extractorOutput.endTracks();
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.synchronizedHeaderData = 0;
        this.basisTimeUs = C.TIME_UNSET;
        this.samplesRead = 0;
        this.sampleBytesRemaining = 0;
        this.seekTimeUs = j2;
        R7N8DF4OVS r7n8df4ovs = this.seeker;
        if ((r7n8df4ovs instanceof Wja3o2vx62) && !((Wja3o2vx62) r7n8df4ovs).Wja3o2vx62(j2)) {
            this.isSeekInProgress = true;
            this.currentTrackOutput = this.skippingTrackOutput;
        }
    }
}
