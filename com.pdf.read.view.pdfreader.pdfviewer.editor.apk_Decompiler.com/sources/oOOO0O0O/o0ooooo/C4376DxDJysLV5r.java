package oOOO0O0O.o0OOoOO;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import oOOO0O0O.o0OOo0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0Oo.C4256Oooo0OO;
import oOOO0O0O.o0OOo0Oo.C4258Oooo0o0;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4317OooO0o0;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4326OooOOOo;
import oOOO0O0O.o0OOo0oO.C4328OooOOo0;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOo0oO.C4341OyIbF7L6XB;
import oOOO0O0O.o0OOooo0.C4498HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4376DxDJysLV5r implements C4316OooO0o {
    private static final int MAX_SNIFF_BYTES = 32768;
    private static final int MAX_SYNC_BYTES = 131072;
    private static final int MPEG_AUDIO_HEADER_MASK = -128000;
    private static final C4498HISPj7KHQ7 REQUIRED_ID3_FRAME_PREDICATE = new R7N8DF4OVS(25);
    private static final int SCRATCH_LENGTH = 10;
    private static final int SEEK_HEADER_INFO = 1231971951;
    private static final int SEEK_HEADER_UNSET = 0;
    private static final int SEEK_HEADER_VBRI = 1447187017;
    private static final int SEEK_HEADER_XING = 1483304551;
    private long basisTimeUs;
    private C4336OooOoO0 currentTrackOutput;
    private boolean disableSeeking;
    private C4319OooO0oo extractorOutput;
    private long firstSamplePosition;
    private final int flags;
    private final long forcedFirstSampleTimestampUs;
    private final C4326OooOOOo gaplessInfoHolder;
    private final C4328OooOOo0 id3Peeker;
    private boolean isSeekInProgress;
    @Nullable
    private Metadata metadata;
    private C4336OooOoO0 realTrackOutput;
    private int sampleBytesRemaining;
    private long samplesRead;
    private final C4643OooOoo0 scratch;
    private long seekTimeUs;
    private C4378R7N8DF4OVS seeker;
    private final C4336OooOoO0 skippingTrackOutput;
    private final C4256Oooo0OO synchronizedHeader;
    private int synchronizedHeaderData;

    /* JADX WARNING: type inference failed for: r4v3, types: [java.lang.Object, oOOO0O0O.o0OOo0Oo.Oooo0OO] */
    public C4376DxDJysLV5r(int i) {
        this.flags = (i & 2) != 0 ? i | 1 : i;
        this.forcedFirstSampleTimestampUs = C.TIME_UNSET;
        this.scratch = new C4643OooOoo0(10);
        this.synchronizedHeader = new Object();
        this.gaplessInfoHolder = new C4326OooOOOo();
        this.basisTimeUs = C.TIME_UNSET;
        this.id3Peeker = new C4328OooOOo0();
        C4317OooO0o0 oooO0o0 = new C4317OooO0o0();
        this.skippingTrackOutput = oooO0o0;
        this.currentTrackOutput = oooO0o0;
    }

    public static long R7N8DF4OVS(Metadata metadata2) {
        if (metadata2 == null) {
            return C.TIME_UNSET;
        }
        int cWbN6pumKk = metadata2.cWbN6pumKk();
        for (int i = 0; i < cWbN6pumKk; i++) {
            Metadata.Entry R7N8DF4OVS = metadata2.R7N8DF4OVS(i);
            if (R7N8DF4OVS instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) R7N8DF4OVS;
                if (textInformationFrame.o0000OO0.equals("TLEN")) {
                    return C4650Oooo0o0.OooOo00(Long.parseLong(textInformationFrame.o0000OOO));
                }
            }
        }
        return C.TIME_UNSET;
    }

    public final C4377HISPj7KHQ7 BsUTWEAMAI(C4318OooO0oO oooO0oO, boolean z) {
        oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, 4);
        this.scratch.OooOoOO(0);
        this.synchronizedHeader.HISPj7KHQ7(this.scratch.OooO00o());
        long length = oooO0oO.getLength();
        long position = oooO0oO.getPosition();
        C4256Oooo0OO oooo0OO = this.synchronizedHeader;
        return new C4341OyIbF7L6XB(length, position, oooo0OO.R7N8DF4OVS, oooo0OO.eyd3OXAZgV, z);
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        return SJowARcXwM(oooO0oO, true);
    }

    public final void HISPj7KHQ7() {
        this.disableSeeking = true;
    }

    public final boolean SJowARcXwM(C4318OooO0oO oooO0oO, boolean z) {
        int i;
        int i2;
        int SJowARcXwM;
        C4318OooO0oO oooO0oO2 = oooO0oO;
        int i3 = z ? 32768 : 131072;
        oooO0oO.resetPeekPosition();
        if (oooO0oO.getPosition() == 0) {
            Metadata HISPj7KHQ7 = this.id3Peeker.HISPj7KHQ7(oooO0oO2, (this.flags & 8) == 0 ? null : REQUIRED_ID3_FRAME_PREDICATE);
            this.metadata = HISPj7KHQ7;
            if (HISPj7KHQ7 != null) {
                this.gaplessInfoHolder.Wja3o2vx62(HISPj7KHQ7);
            }
            i = (int) oooO0oO.getPeekPosition();
            if (!z) {
                oooO0oO2.skipFully(i);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!cWbN6pumKk(oooO0oO)) {
                this.scratch.OooOoOO(0);
                int OooO00o = this.scratch.OooO00o();
                if ((i2 == 0 || ((long) (MPEG_AUDIO_HEADER_MASK & OooO00o)) == (((long) i2) & -128000)) && (SJowARcXwM = C4258Oooo0o0.SJowARcXwM(OooO00o)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.synchronizedHeader.HISPj7KHQ7(OooO00o);
                        i2 = OooO00o;
                    }
                    oooO0oO2.advancePeekPosition(SJowARcXwM - 4);
                } else {
                    int i6 = i5 + 1;
                    if (i5 != i3) {
                        if (z) {
                            oooO0oO.resetPeekPosition();
                            oooO0oO2.advancePeekPosition(i + i6);
                        } else {
                            oooO0oO2.skipFully(1);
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
            oooO0oO2.skipFully(i + i5);
        } else {
            oooO0oO.resetPeekPosition();
        }
        this.synchronizedHeaderData = i2;
        return true;
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
        C4336OooOoO0 track = oooO0oo.track(0, 1);
        this.realTrackOutput = track;
        this.currentTrackOutput = track;
        this.extractorOutput.endTracks();
    }

    public final boolean cWbN6pumKk(C4318OooO0oO oooO0oO) {
        C4378R7N8DF4OVS r7n8df4ovs = this.seeker;
        if (r7n8df4ovs != null) {
            long HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            if (HISPj7KHQ7 != -1 && oooO0oO.getPeekPosition() > HISPj7KHQ7 - 4) {
                return true;
            }
        }
        try {
            return !oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v34, resolved type: oOOO0O0O.o0OOoOO.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v21, resolved type: oOOO0O0O.o0OOoOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: oOOO0O0O.o0OOoOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v37, resolved type: oOOO0O0O.o0OOoOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v44, resolved type: oOOO0O0O.o0OOoOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v45, resolved type: oOOO0O0O.o0OOoOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v48, resolved type: oOOO0O0O.o0OOoOO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v37, resolved type: oOOO0O0O.o0OOoOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v57, resolved type: oOOO0O0O.o0OOoOO.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v84, resolved type: oOOO0O0O.o0OOoOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v87, resolved type: oOOO0O0O.o0OOoOO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v5, resolved type: oOOO0O0O.o0OOoOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v88, resolved type: oOOO0O0O.o0OOoOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v89, resolved type: oOOO0O0O.o0OOoOO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v90, resolved type: oOOO0O0O.o0OOoOO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v91, resolved type: oOOO0O0O.o0OOoOO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v92, resolved type: oOOO0O0O.o0OOoOO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v93, resolved type: oOOO0O0O.o0OOoOO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v94, resolved type: oOOO0O0O.o0OOoOO.cWbN6pumKk} */
    /* JADX WARNING: type inference failed for: r0v49, types: [oOOO0O0O.o0OOo0oO.OooOo0] */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x02f4, code lost:
        if (r0 == null) goto L_0x02f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x02f7, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0304, code lost:
        if ((r1.flags & 1) != 0) goto L_0x0306;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        if (r9 != SEEK_HEADER_INFO) goto L_0x006c;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x024f  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02b4  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0351  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0353  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0470  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0237  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r36, oOOO0O0O.o0OOo0oO.C4329OooOOoo r37) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = 4
            r3 = 1
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r0.realTrackOutput
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r4)
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            int r4 = r0.synchronizedHeaderData
            r6 = 1000000(0xf4240, double:4.940656E-318)
            r8 = 0
            if (r4 != 0) goto L_0x001e
            r0.SJowARcXwM(r1, r8)     // Catch:{ EOFException -> 0x0019 }
            goto L_0x001e
        L_0x0019:
            r1 = r0
            r0 = -1
            r6 = -1
            goto L_0x046e
        L_0x001e:
            oOOO0O0O.o0OOoOO.R7N8DF4OVS r4 = r0.seeker
            if (r4 != 0) goto L_0x0367
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            oOOO0O0O.o0OOo0Oo.Oooo0OO r13 = r0.synchronizedHeader
            int r13 = r13.eyd3OXAZgV
            r4.<init>((int) r13)
            byte[] r13 = r4.DxDJysLV5r()
            oOOO0O0O.o0OOo0Oo.Oooo0OO r14 = r0.synchronizedHeader
            int r14 = r14.eyd3OXAZgV
            r1.peekFully(r13, r8, r14)
            oOOO0O0O.o0OOo0Oo.Oooo0OO r13 = r0.synchronizedHeader
            int r14 = r13.HISPj7KHQ7
            r14 = r14 & r3
            r15 = 36
            if (r14 == 0) goto L_0x0048
            int r13 = r13.BsUTWEAMAI
            if (r13 == r3) goto L_0x0045
            r13 = r15
            goto L_0x004f
        L_0x0045:
            r13 = 21
            goto L_0x004f
        L_0x0048:
            int r13 = r13.BsUTWEAMAI
            if (r13 == r3) goto L_0x004d
            goto L_0x0045
        L_0x004d:
            r13 = 13
        L_0x004f:
            int r14 = r4.R7N8DF4OVS()
            int r9 = r13 + 4
            r10 = 1447187017(0x56425249, float:5.3414667E13)
            r11 = 1483304551(0x58696e67, float:1.02664153E15)
            r12 = 1231971951(0x496e666f, float:976486.94)
            if (r14 < r9) goto L_0x006c
            r4.OooOoOO(r13)
            int r9 = r4.OooO00o()
            if (r9 == r11) goto L_0x0080
            if (r9 != r12) goto L_0x006c
            goto L_0x0080
        L_0x006c:
            int r9 = r4.R7N8DF4OVS()
            r14 = 40
            if (r9 < r14) goto L_0x007f
            r4.OooOoOO(r15)
            int r9 = r4.OooO00o()
            if (r9 != r10) goto L_0x007f
            r9 = r10
            goto L_0x0080
        L_0x007f:
            r9 = r8
        L_0x0080:
            r15 = 2
            r16 = -1
            java.lang.String r14 = ", "
            if (r9 == r11) goto L_0x0089
            if (r9 != r12) goto L_0x008f
        L_0x0089:
            r3 = r0
            r5 = r4
            r2 = r14
            r4 = r1
            goto L_0x0167
        L_0x008f:
            if (r9 != r10) goto L_0x015f
            long r9 = r36.getLength()
            long r11 = r36.getPosition()
            oOOO0O0O.o0OOo0Oo.Oooo0OO r13 = r0.synchronizedHeader
            r5 = 10
            r4.OooOoo0(r5)
            int r5 = r4.OooO00o()
            if (r5 > 0) goto L_0x00aa
            r3 = r0
            r0 = 0
            goto L_0x0154
        L_0x00aa:
            int r2 = r13.DxDJysLV5r
            r25 = r9
            long r8 = (long) r5
            r5 = 32000(0x7d00, float:4.4842E-41)
            if (r2 < r5) goto L_0x00b8
            r5 = 1152(0x480, float:1.614E-42)
        L_0x00b5:
            r27 = r4
            goto L_0x00bb
        L_0x00b8:
            r5 = 576(0x240, float:8.07E-43)
            goto L_0x00b5
        L_0x00bb:
            long r3 = (long) r5
            long r20 = r3 * r6
            long r2 = (long) r2
            r18 = r8
            r22 = r2
            long r31 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r18, r20, r22)
            int r2 = r27.OooOo0O()
            int r3 = r27.OooOo0O()
            int r4 = r27.OooOo0O()
            r5 = r27
            r5.OooOoo0(r15)
            int r8 = r13.eyd3OXAZgV
            long r8 = (long) r8
            long r8 = r8 + r11
            long[] r13 = new long[r2]
            long[] r10 = new long[r2]
            r6 = r11
            r11 = 0
        L_0x00e2:
            if (r11 >= r2) goto L_0x0126
            long r0 = (long) r11
            long r0 = r0 * r31
            r22 = r14
            long r14 = (long) r2
            long r0 = r0 / r14
            r13[r11] = r0
            long r0 = java.lang.Math.max(r6, r8)
            r10[r11] = r0
            r0 = 1
            if (r4 == r0) goto L_0x0112
            r0 = 2
            if (r4 == r0) goto L_0x010d
            r0 = 3
            if (r4 == r0) goto L_0x0108
            r0 = 4
            if (r4 == r0) goto L_0x0103
            r0 = 0
        L_0x0100:
            r3 = r35
            goto L_0x0154
        L_0x0103:
            int r0 = r5.OooOo00()
            goto L_0x0116
        L_0x0108:
            int r0 = r5.OooOOoo()
            goto L_0x0116
        L_0x010d:
            int r0 = r5.OooOo0O()
            goto L_0x0116
        L_0x0112:
            int r0 = r5.OooOOOo()
        L_0x0116:
            long r14 = (long) r0
            r0 = r2
            long r1 = (long) r3
            long r14 = r14 * r1
            long r6 = r6 + r14
            r1 = 1
            int r11 = r11 + r1
            r15 = 2
            r1 = r36
            r2 = r0
            r14 = r22
            r0 = r35
            goto L_0x00e2
        L_0x0126:
            r22 = r14
            int r0 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            if (r0 == 0) goto L_0x0146
            int r0 = (r25 > r6 ? 1 : (r25 == r6 ? 0 : -1))
            if (r0 == 0) goto L_0x0146
            java.lang.String r0 = "VBRI data size mismatch: "
            r2 = r22
            r3 = r25
            java.lang.StringBuilder r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r0, r2, r3)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "VbriSeeker"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r0)
        L_0x0146:
            oOOO0O0O.o0OOoOO.cWbN6pumKk r0 = new oOOO0O0O.o0OOoOO.cWbN6pumKk
            r28 = r0
            r29 = r13
            r30 = r10
            r33 = r6
            r28.<init>(r29, r30, r31, r33)
            goto L_0x0100
        L_0x0154:
            oOOO0O0O.o0OOo0Oo.Oooo0OO r2 = r3.synchronizedHeader
            int r2 = r2.eyd3OXAZgV
            r4 = r36
            r4.skipFully(r2)
            goto L_0x0247
        L_0x015f:
            r3 = r0
            r4 = r1
            r36.resetPeekPosition()
            r0 = 0
            goto L_0x0247
        L_0x0167:
            long r6 = r36.getLength()
            long r26 = r36.getPosition()
            oOOO0O0O.o0OOo0Oo.Oooo0OO r0 = r3.synchronizedHeader
            int r8 = r0.cWbN6pumKk
            int r11 = r0.DxDJysLV5r
            int r14 = r5.OooO00o()
            r1 = 1
            r10 = r14 & 1
            if (r10 != r1) goto L_0x0184
            int r1 = r5.OooOo00()
            if (r1 != 0) goto L_0x0188
        L_0x0184:
            r1 = r9
            r15 = r13
            goto L_0x01ef
        L_0x0188:
            r15 = r13
            long r12 = (long) r1
            r1 = r9
            long r8 = (long) r8
            r19 = 1000000(0xf4240, double:4.940656E-318)
            long r30 = r8 * r19
            long r8 = (long) r11
            r28 = r12
            r32 = r8
            long r29 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r28, r30, r32)
            r8 = 6
            r9 = r14 & 6
            if (r9 == r8) goto L_0x01b0
            oOOO0O0O.o0OOoOO.SJowARcXwM r2 = new oOOO0O0O.o0OOoOO.SJowARcXwM
            int r0 = r0.eyd3OXAZgV
            r31 = -1
            r33 = 0
            r25 = r2
            r28 = r0
            r25.<init>(r26, r28, r29, r31, r33)
        L_0x01ae:
            r0 = r2
            goto L_0x01f0
        L_0x01b0:
            long r31 = r5.OooOOo()
            r8 = 100
            long[] r9 = new long[r8]
            r11 = 0
        L_0x01b9:
            if (r11 >= r8) goto L_0x01c5
            int r12 = r5.OooOOOo()
            long r12 = (long) r12
            r9[r11] = r12
            r10 = 1
            int r11 = r11 + r10
            goto L_0x01b9
        L_0x01c5:
            int r5 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r5 == 0) goto L_0x01e1
            long r11 = r26 + r31
            int r5 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r5 == 0) goto L_0x01e1
            java.lang.String r5 = "XING data size mismatch: "
            java.lang.StringBuilder r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r5, r2, r6)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            java.lang.String r5 = "XingSeeker"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r5, r2)
        L_0x01e1:
            oOOO0O0O.o0OOoOO.SJowARcXwM r2 = new oOOO0O0O.o0OOoOO.SJowARcXwM
            int r0 = r0.eyd3OXAZgV
            r25 = r2
            r28 = r0
            r33 = r9
            r25.<init>(r26, r28, r29, r31, r33)
            goto L_0x01ae
        L_0x01ef:
            r0 = 0
        L_0x01f0:
            if (r0 == 0) goto L_0x022e
            oOOO0O0O.o0OOo0oO.OooOOOo r2 = r3.gaplessInfoHolder
            int r5 = r2.HISPj7KHQ7
            r6 = -1
            if (r5 == r6) goto L_0x01fe
            int r2 = r2.Wja3o2vx62
            if (r2 == r6) goto L_0x01fe
            goto L_0x022e
        L_0x01fe:
            r36.resetPeekPosition()
            r13 = r15
            int r13 = r13 + 141
            r4.advancePeekPosition(r13)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r3.scratch
            byte[] r2 = r2.DxDJysLV5r()
            r5 = 0
            r6 = 3
            r4.peekFully(r2, r5, r6)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r3.scratch
            r2.OooOoOO(r5)
            oOOO0O0O.o0OOo0oO.OooOOOo r2 = r3.gaplessInfoHolder
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r3.scratch
            int r5 = r5.OooOOoo()
            r2.getClass()
            int r6 = r5 >> 12
            r5 = r5 & 4095(0xfff, float:5.738E-42)
            if (r6 > 0) goto L_0x022a
            if (r5 <= 0) goto L_0x022e
        L_0x022a:
            r2.HISPj7KHQ7 = r6
            r2.Wja3o2vx62 = r5
        L_0x022e:
            oOOO0O0O.o0OOo0Oo.Oooo0OO r2 = r3.synchronizedHeader
            int r2 = r2.eyd3OXAZgV
            r4.skipFully(r2)
            if (r0 == 0) goto L_0x0247
            boolean r2 = r0.isSeekable()
            if (r2 != 0) goto L_0x0247
            r2 = 1231971951(0x496e666f, float:976486.94)
            if (r1 != r2) goto L_0x0247
            r1 = 0
            oOOO0O0O.o0OOoOO.HISPj7KHQ7 r0 = r3.BsUTWEAMAI(r4, r1)
        L_0x0247:
            com.google.android.exoplayer2.metadata.Metadata r1 = r3.metadata
            long r5 = r36.getPosition()
            if (r1 == 0) goto L_0x02ae
            int r2 = r1.cWbN6pumKk()
            r7 = 0
        L_0x0254:
            if (r7 >= r2) goto L_0x02ae
            com.google.android.exoplayer2.metadata.Metadata$Entry r8 = r1.R7N8DF4OVS(r7)
            boolean r9 = r8 instanceof com.google.android.exoplayer2.metadata.id3.MlltFrame
            if (r9 == 0) goto L_0x02a7
            com.google.android.exoplayer2.metadata.id3.MlltFrame r8 = (com.google.android.exoplayer2.metadata.id3.MlltFrame) r8
            long r1 = R7N8DF4OVS(r1)
            int[] r7 = r8.o0000Oo0
            int r7 = r7.length
            r10 = 1
            int r9 = r7 + 1
            long[] r11 = new long[r9]
            long[] r9 = new long[r9]
            r12 = 0
            r11[r12] = r5
            r13 = 0
            r9[r12] = r13
            r12 = r10
            r13 = 0
        L_0x0278:
            if (r12 > r7) goto L_0x029e
            int r15 = r12 + -1
            int[] r10 = r8.o0000Oo0
            r10 = r10[r15]
            r22 = r7
            int r7 = r8.o0000OOO
            int r7 = r7 + r10
            long r3 = (long) r7
            long r5 = r5 + r3
            int[] r3 = r8.o0000Oo
            r3 = r3[r15]
            int r4 = r8.o0000OOo
            int r4 = r4 + r3
            long r3 = (long) r4
            long r13 = r13 + r3
            r11[r12] = r5
            r9[r12] = r13
            r3 = 1
            int r12 = r12 + r3
            r4 = r36
            r10 = r3
            r7 = r22
            r3 = r35
            goto L_0x0278
        L_0x029e:
            r3 = r10
            oOOO0O0O.o0OOoOO.eyd3OXAZgV r4 = new oOOO0O0O.o0OOoOO.eyd3OXAZgV
            r4.<init>(r11, r9, r1)
        L_0x02a4:
            r1 = r35
            goto L_0x02b0
        L_0x02a7:
            r3 = 1
            int r7 = r7 + r3
            r3 = r35
            r4 = r36
            goto L_0x0254
        L_0x02ae:
            r4 = 0
            goto L_0x02a4
        L_0x02b0:
            boolean r2 = r1.disableSeeking
            if (r2 == 0) goto L_0x02c1
            oOOO0O0O.o0OOoOO.BsUTWEAMAI r0 = new oOOO0O0O.o0OOoOO.BsUTWEAMAI
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r2)
        L_0x02be:
            r2 = r36
            goto L_0x0315
        L_0x02c1:
            int r2 = r1.flags
            r3 = 4
            r2 = r2 & r3
            if (r2 == 0) goto L_0x02f0
            if (r4 == 0) goto L_0x02d2
            long r2 = r4.getDurationUs()
        L_0x02cd:
            r23 = r2
            r27 = r16
            goto L_0x02e4
        L_0x02d2:
            if (r0 == 0) goto L_0x02dd
            long r2 = r0.getDurationUs()
            long r16 = r0.HISPj7KHQ7()
            goto L_0x02cd
        L_0x02dd:
            com.google.android.exoplayer2.metadata.Metadata r0 = r1.metadata
            long r2 = R7N8DF4OVS(r0)
            goto L_0x02cd
        L_0x02e4:
            oOOO0O0O.o0OOoOO.Wja3o2vx62 r0 = new oOOO0O0O.o0OOoOO.Wja3o2vx62
            long r25 = r36.getPosition()
            r22 = r0
            r22.<init>(r23, r25, r27)
            goto L_0x02f8
        L_0x02f0:
            if (r4 == 0) goto L_0x02f4
            r0 = r4
            goto L_0x02f8
        L_0x02f4:
            if (r0 == 0) goto L_0x02f7
            goto L_0x02f8
        L_0x02f7:
            r0 = 0
        L_0x02f8:
            if (r0 == 0) goto L_0x0306
            boolean r2 = r0.isSeekable()
            if (r2 != 0) goto L_0x02be
            int r2 = r1.flags
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L_0x02be
        L_0x0306:
            int r0 = r1.flags
            r2 = 2
            r0 = r0 & r2
            r2 = r36
            if (r0 == 0) goto L_0x0310
            r0 = 1
            goto L_0x0311
        L_0x0310:
            r0 = 0
        L_0x0311:
            oOOO0O0O.o0OOoOO.HISPj7KHQ7 r0 = r1.BsUTWEAMAI(r2, r0)
        L_0x0315:
            r1.seeker = r0
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r1.extractorOutput
            r3.BsUTWEAMAI(r0)
            oOOO0O0O.o0OOo0oO.OooOoO0 r0 = r1.currentTrackOutput
            oOOO0O0O.o0OOo0O.OooOooo r3 = new oOOO0O0O.o0OOo0O.OooOooo
            r3.<init>()
            oOOO0O0O.o0OOo0Oo.Oooo0OO r4 = r1.synchronizedHeader
            java.lang.String r4 = r4.Wja3o2vx62
            r3.OoooOO0(r4)
            r4 = 4096(0x1000, float:5.74E-42)
            r3.Oooo0o(r4)
            oOOO0O0O.o0OOo0Oo.Oooo0OO r4 = r1.synchronizedHeader
            int r4 = r4.BsUTWEAMAI
            r3.OooOo(r4)
            oOOO0O0O.o0OOo0Oo.Oooo0OO r4 = r1.synchronizedHeader
            int r4 = r4.DxDJysLV5r
            r3.o000oOoO(r4)
            oOOO0O0O.o0OOo0oO.OooOOOo r4 = r1.gaplessInfoHolder
            int r4 = r4.HISPj7KHQ7
            r3.OooOooO(r4)
            oOOO0O0O.o0OOo0oO.OooOOOo r4 = r1.gaplessInfoHolder
            int r4 = r4.Wja3o2vx62
            r3.OooOooo(r4)
            int r4 = r1.flags
            r4 = r4 & 8
            if (r4 == 0) goto L_0x0353
            r14 = 0
            goto L_0x0355
        L_0x0353:
            com.google.android.exoplayer2.metadata.Metadata r14 = r1.metadata
        L_0x0355:
            r3.Oooo0oO(r14)
            oOOO0O0O.o0OOo0O.Oooo000 r4 = new oOOO0O0O.o0OOo0O.Oooo000
            r4.<init>(r3)
            r0.Wja3o2vx62(r4)
            long r3 = r36.getPosition()
            r1.firstSamplePosition = r3
            goto L_0x0380
        L_0x0367:
            r2 = r1
            r1 = r0
            long r3 = r1.firstSamplePosition
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x0380
            long r3 = r36.getPosition()
            long r5 = r1.firstSamplePosition
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x0380
            long r5 = r5 - r3
            int r0 = (int) r5
            r2.skipFully(r0)
        L_0x0380:
            int r0 = r1.sampleBytesRemaining
            if (r0 != 0) goto L_0x0427
            r36.resetPeekPosition()
            boolean r0 = r35.cWbN6pumKk(r36)
            if (r0 == 0) goto L_0x0390
        L_0x038d:
            r8 = -1
            goto L_0x046c
        L_0x0390:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r1.scratch
            r3 = 0
            r0.OooOoOO(r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r1.scratch
            int r0 = r0.OooO00o()
            int r3 = r1.synchronizedHeaderData
            long r3 = (long) r3
            r5 = -128000(0xfffffffffffe0c00, float:NaN)
            r5 = r5 & r0
            long r5 = (long) r5
            r7 = -128000(0xfffffffffffe0c00, double:NaN)
            long r3 = r3 & r7
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x03b3
            int r3 = oOOO0O0O.o0OOo0Oo.C4258Oooo0o0.SJowARcXwM(r0)
            r4 = -1
            if (r3 != r4) goto L_0x03b6
        L_0x03b3:
            r0 = 0
            r3 = 1
            goto L_0x0429
        L_0x03b6:
            oOOO0O0O.o0OOo0Oo.Oooo0OO r3 = r1.synchronizedHeader
            r3.HISPj7KHQ7(r0)
            long r3 = r1.basisTimeUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x03e8
            oOOO0O0O.o0OOoOO.R7N8DF4OVS r0 = r1.seeker
            long r3 = r36.getPosition()
            long r3 = r0.getTimeUs(r3)
            r1.basisTimeUs = r3
            long r3 = r1.forcedFirstSampleTimestampUs
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x03e8
            oOOO0O0O.o0OOoOO.R7N8DF4OVS r0 = r1.seeker
            r3 = 0
            long r3 = r0.getTimeUs(r3)
            long r5 = r1.basisTimeUs
            long r7 = r1.forcedFirstSampleTimestampUs
            long r7 = r7 - r3
            long r7 = r7 + r5
            r1.basisTimeUs = r7
        L_0x03e8:
            oOOO0O0O.o0OOo0Oo.Oooo0OO r0 = r1.synchronizedHeader
            int r3 = r0.eyd3OXAZgV
            r1.sampleBytesRemaining = r3
            oOOO0O0O.o0OOoOO.R7N8DF4OVS r3 = r1.seeker
            boolean r4 = r3 instanceof oOOO0O0O.o0OOoOO.C4380Wja3o2vx62
            if (r4 == 0) goto L_0x0427
            oOOO0O0O.o0OOoOO.Wja3o2vx62 r3 = (oOOO0O0O.o0OOoOO.C4380Wja3o2vx62) r3
            long r4 = r1.samplesRead
            int r6 = r0.cWbN6pumKk
            long r6 = (long) r6
            long r4 = r4 + r6
            long r6 = r1.basisTimeUs
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 * r8
            int r0 = r0.DxDJysLV5r
            long r8 = (long) r0
            long r4 = r4 / r8
            long r4 = r4 + r6
            long r6 = r36.getPosition()
            oOOO0O0O.o0OOo0Oo.Oooo0OO r0 = r1.synchronizedHeader
            int r0 = r0.eyd3OXAZgV
            long r8 = (long) r0
            long r6 = r6 + r8
            r3.eyd3OXAZgV(r4, r6)
            boolean r0 = r1.isSeekInProgress
            if (r0 == 0) goto L_0x0427
            long r4 = r1.seekTimeUs
            boolean r0 = r3.Wja3o2vx62(r4)
            if (r0 == 0) goto L_0x0427
            r0 = 0
            r1.isSeekInProgress = r0
            oOOO0O0O.o0OOo0oO.OooOoO0 r3 = r1.realTrackOutput
            r1.currentTrackOutput = r3
        L_0x0427:
            r3 = 1
            goto L_0x0430
        L_0x0429:
            r2.skipFully(r3)
            r1.synchronizedHeaderData = r0
        L_0x042e:
            r8 = 0
            goto L_0x046c
        L_0x0430:
            oOOO0O0O.o0OOo0oO.OooOoO0 r0 = r1.currentTrackOutput
            int r4 = r1.sampleBytesRemaining
            int r0 = r0.eyd3OXAZgV(r2, r4, r3)
            r2 = -1
            if (r0 != r2) goto L_0x043d
            goto L_0x038d
        L_0x043d:
            int r2 = r1.sampleBytesRemaining
            int r2 = r2 - r0
            r1.sampleBytesRemaining = r2
            if (r2 <= 0) goto L_0x0445
            goto L_0x042e
        L_0x0445:
            oOOO0O0O.o0OOo0oO.OooOoO0 r3 = r1.currentTrackOutput
            long r4 = r1.samplesRead
            long r6 = r1.basisTimeUs
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 * r8
            oOOO0O0O.o0OOo0Oo.Oooo0OO r0 = r1.synchronizedHeader
            int r2 = r0.DxDJysLV5r
            long r8 = (long) r2
            long r4 = r4 / r8
            long r4 = r4 + r6
            int r7 = r0.eyd3OXAZgV
            r8 = 0
            r9 = 0
            r6 = 1
            r3.HISPj7KHQ7(r4, r6, r7, r8, r9)
            long r2 = r1.samplesRead
            oOOO0O0O.o0OOo0Oo.Oooo0OO r0 = r1.synchronizedHeader
            int r0 = r0.cWbN6pumKk
            long r4 = (long) r0
            long r2 = r2 + r4
            r1.samplesRead = r2
            r0 = 0
            r1.sampleBytesRemaining = r0
            r8 = r0
        L_0x046c:
            r6 = r8
            r0 = -1
        L_0x046e:
            if (r6 != r0) goto L_0x049b
            oOOO0O0O.o0OOoOO.R7N8DF4OVS r0 = r1.seeker
            boolean r2 = r0 instanceof oOOO0O0O.o0OOoOO.C4380Wja3o2vx62
            if (r2 == 0) goto L_0x049b
            long r2 = r1.samplesRead
            long r4 = r1.basisTimeUs
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 * r7
            oOOO0O0O.o0OOo0Oo.Oooo0OO r7 = r1.synchronizedHeader
            int r7 = r7.DxDJysLV5r
            long r7 = (long) r7
            long r2 = r2 / r7
            long r2 = r2 + r4
            long r4 = r0.getDurationUs()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x049b
            oOOO0O0O.o0OOoOO.R7N8DF4OVS r0 = r1.seeker
            oOOO0O0O.o0OOoOO.Wja3o2vx62 r0 = (oOOO0O0O.o0OOoOO.C4380Wja3o2vx62) r0
            r0.DxDJysLV5r(r2)
            oOOO0O0O.o0OOo0oO.OooO0oo r0 = r1.extractorOutput
            oOOO0O0O.o0OOoOO.R7N8DF4OVS r2 = r1.seeker
            r0.BsUTWEAMAI(r2)
        L_0x049b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOO.C4376DxDJysLV5r.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.synchronizedHeaderData = 0;
        this.basisTimeUs = C.TIME_UNSET;
        this.samplesRead = 0;
        this.sampleBytesRemaining = 0;
        this.seekTimeUs = j2;
        C4378R7N8DF4OVS r7n8df4ovs = this.seeker;
        if ((r7n8df4ovs instanceof C4380Wja3o2vx62) && !((C4380Wja3o2vx62) r7n8df4ovs).Wja3o2vx62(j2)) {
            this.isSeekInProgress = true;
            this.currentTrackOutput = this.skippingTrackOutput;
        }
    }
}
