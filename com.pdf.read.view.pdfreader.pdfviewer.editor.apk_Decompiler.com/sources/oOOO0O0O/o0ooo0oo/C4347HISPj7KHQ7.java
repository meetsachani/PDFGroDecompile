package oOOO0O0O.o0OOo0oo;

import com.google.android.exoplayer2.ParserException;
import java.nio.charset.Charset;
import java.util.Arrays;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOo0oO.C4341OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0OOo0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4347HISPj7KHQ7 implements C4316OooO0o {
    private static final int MAX_FRAME_SIZE_BYTES;
    private static final int NUM_SAME_SIZE_CONSTANT_BIT_RATE_THRESHOLD = 20;
    private static final int SAMPLE_RATE_NB = 8000;
    private static final int SAMPLE_RATE_WB = 16000;
    private static final int SAMPLE_TIME_PER_FRAME_US = 20000;
    private static final byte[] amrSignatureNb;
    private static final byte[] amrSignatureWb;
    private static final int[] frameSizeBytesByTypeNb = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] frameSizeBytesByTypeWb;
    private int currentSampleBytesRemaining;
    private int currentSampleSize;
    private long currentSampleTimeUs;
    private C4319OooO0oo extractorOutput;
    private long firstSamplePosition;
    private int firstSampleSize;
    private final int flags;
    private boolean hasOutputFormat;
    private boolean hasOutputSeekMap;
    private boolean isWideBand;
    private int numSamplesWithSameSize;
    private final byte[] scratch;
    private C4333OooOo0O seekMap;
    private long timeOffsetUs;
    private C4336OooOoO0 trackOutput;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        frameSizeBytesByTypeWb = iArr;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        Charset charset = C5391OyIbF7L6XB.eyd3OXAZgV;
        amrSignatureNb = "#!AMR\n".getBytes(charset);
        amrSignatureWb = "#!AMR-WB\n".getBytes(charset);
        MAX_FRAME_SIZE_BYTES = iArr[8];
    }

    public C4347HISPj7KHQ7(int i) {
        this.flags = (i & 2) != 0 ? i | 1 : i;
        this.scratch = new byte[1];
        this.firstSampleSize = -1;
    }

    public final boolean BsUTWEAMAI(C4318OooO0oO oooO0oO) {
        byte[] bArr = amrSignatureNb;
        oooO0oO.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        oooO0oO.peekFully(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.isWideBand = false;
            oooO0oO.skipFully(bArr.length);
            return true;
        }
        byte[] bArr3 = amrSignatureWb;
        oooO0oO.resetPeekPosition();
        byte[] bArr4 = new byte[bArr3.length];
        oooO0oO.peekFully(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.isWideBand = true;
        oooO0oO.skipFully(bArr3.length);
        return true;
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        return BsUTWEAMAI(oooO0oO);
    }

    public final int HISPj7KHQ7(C4318OooO0oO oooO0oO) {
        boolean z;
        oooO0oO.resetPeekPosition();
        oooO0oO.peekFully(this.scratch, 0, 1);
        byte b2 = this.scratch[0];
        if ((b2 & 131) <= 0) {
            int i = (b2 >> 3) & 15;
            if (i >= 0 && i <= 15 && (((z = this.isWideBand) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
                return z ? frameSizeBytesByTypeWb[i] : frameSizeBytesByTypeNb[i];
            }
            StringBuilder sb = new StringBuilder("Illegal AMR ");
            sb.append(this.isWideBand ? "WB" : "NB");
            sb.append(" frame type ");
            sb.append(i);
            throw ParserException.createForMalformedContainer(sb.toString(), (Throwable) null);
        }
        throw ParserException.createForMalformedContainer("Invalid padding bits for frame header " + b2, (Throwable) null);
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
        this.trackOutput = oooO0oo.track(0, 1);
        oooO0oo.endTracks();
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r14, oOOO0O0O.o0OOo0oO.C4329OooOOoo r15) {
        /*
            r13 = this;
            r15 = 1
            oOOO0O0O.o0OOo0oO.OooOoO0 r0 = r13.trackOutput
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r0)
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            long r0 = r14.getPosition()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0021
            boolean r0 = r13.BsUTWEAMAI(r14)
            if (r0 == 0) goto L_0x0019
            goto L_0x0021
        L_0x0019:
            java.lang.String r14 = "Could not find AMR header."
            r15 = 0
            com.google.android.exoplayer2.ParserException r14 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r14, r15)
            throw r14
        L_0x0021:
            boolean r0 = r13.hasOutputFormat
            if (r0 != 0) goto L_0x0054
            r13.hasOutputFormat = r15
            boolean r0 = r13.isWideBand
            if (r0 == 0) goto L_0x002e
            java.lang.String r1 = "audio/amr-wb"
            goto L_0x0030
        L_0x002e:
            java.lang.String r1 = "audio/3gpp"
        L_0x0030:
            if (r0 == 0) goto L_0x0035
            r0 = 16000(0x3e80, float:2.2421E-41)
            goto L_0x0037
        L_0x0035:
            r0 = 8000(0x1f40, float:1.121E-41)
        L_0x0037:
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r13.trackOutput
            oOOO0O0O.o0OOo0O.OooOooo r3 = new oOOO0O0O.o0OOo0O.OooOooo
            r3.<init>()
            r3.OoooOO0(r1)
            int r1 = MAX_FRAME_SIZE_BYTES
            r3.Oooo0o(r1)
            r3.OooOo(r15)
            r3.o000oOoO(r0)
            oOOO0O0O.o0OOo0O.Oooo000 r0 = new oOOO0O0O.o0OOo0O.Oooo000
            r0.<init>(r3)
            r2.Wja3o2vx62(r0)
        L_0x0054:
            int r0 = r13.currentSampleBytesRemaining
            r1 = 20000(0x4e20, double:9.8813E-320)
            r3 = 0
            r4 = -1
            if (r0 != 0) goto L_0x0080
            int r0 = r13.HISPj7KHQ7(r14)     // Catch:{ EOFException -> 0x007e }
            r13.currentSampleSize = r0     // Catch:{ EOFException -> 0x007e }
            r13.currentSampleBytesRemaining = r0
            int r0 = r13.firstSampleSize
            if (r0 != r4) goto L_0x0072
            long r5 = r14.getPosition()
            r13.firstSamplePosition = r5
            int r0 = r13.currentSampleSize
            r13.firstSampleSize = r0
        L_0x0072:
            int r0 = r13.firstSampleSize
            int r5 = r13.currentSampleSize
            if (r0 != r5) goto L_0x0080
            int r0 = r13.numSamplesWithSameSize
            int r0 = r0 + r15
            r13.numSamplesWithSameSize = r0
            goto L_0x0080
        L_0x007e:
            r0 = r4
            goto L_0x00a9
        L_0x0080:
            oOOO0O0O.o0OOo0oO.OooOoO0 r0 = r13.trackOutput
            int r5 = r13.currentSampleBytesRemaining
            int r0 = r0.eyd3OXAZgV(r14, r5, r15)
            if (r0 != r4) goto L_0x008b
            goto L_0x007e
        L_0x008b:
            int r5 = r13.currentSampleBytesRemaining
            int r5 = r5 - r0
            r13.currentSampleBytesRemaining = r5
            if (r5 <= 0) goto L_0x0094
        L_0x0092:
            r0 = r3
            goto L_0x00a9
        L_0x0094:
            oOOO0O0O.o0OOo0oO.OooOoO0 r6 = r13.trackOutput
            long r7 = r13.timeOffsetUs
            long r9 = r13.currentSampleTimeUs
            long r7 = r7 + r9
            int r10 = r13.currentSampleSize
            r9 = 1
            r11 = 0
            r12 = 0
            r6.HISPj7KHQ7(r7, r9, r10, r11, r12)
            long r5 = r13.currentSampleTimeUs
            long r5 = r5 + r1
            r13.currentSampleTimeUs = r5
            goto L_0x0092
        L_0x00a9:
            long r6 = r14.getLength()
            boolean r14 = r13.hasOutputSeekMap
            if (r14 == 0) goto L_0x00b2
            goto L_0x0102
        L_0x00b2:
            int r14 = r13.flags
            r5 = r14 & 1
            if (r5 == 0) goto L_0x00ef
            r8 = -1
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 == 0) goto L_0x00ef
            int r11 = r13.firstSampleSize
            if (r11 == r4) goto L_0x00c7
            int r5 = r13.currentSampleSize
            if (r11 == r5) goto L_0x00c7
            goto L_0x00ef
        L_0x00c7:
            int r5 = r13.numSamplesWithSameSize
            r8 = 20
            if (r5 >= r8) goto L_0x00cf
            if (r0 != r4) goto L_0x0102
        L_0x00cf:
            r14 = r14 & 2
            if (r14 == 0) goto L_0x00d5
            r12 = r15
            goto L_0x00d6
        L_0x00d5:
            r12 = r3
        L_0x00d6:
            long r3 = (long) r11
            r8 = 8000000(0x7a1200, double:3.952525E-317)
            long r3 = r3 * r8
            long r3 = r3 / r1
            int r10 = (int) r3
            oOOO0O0O.o0OOo0oO.OyIbF7L6XB r14 = new oOOO0O0O.o0OOo0oO.OyIbF7L6XB
            long r8 = r13.firstSamplePosition
            r5 = r14
            r5.<init>(r6, r8, r10, r11, r12)
            r13.seekMap = r14
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r13.extractorOutput
            r1.BsUTWEAMAI(r14)
            r13.hasOutputSeekMap = r15
            goto L_0x0102
        L_0x00ef:
            oOOO0O0O.o0OOo0oO.OooOo0 r14 = new oOOO0O0O.o0OOo0oO.OooOo0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14.<init>(r1)
            r13.seekMap = r14
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r13.extractorOutput
            r1.BsUTWEAMAI(r14)
            r13.hasOutputSeekMap = r15
        L_0x0102:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0oo.C4347HISPj7KHQ7.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.currentSampleTimeUs = 0;
        this.currentSampleSize = 0;
        this.currentSampleBytesRemaining = 0;
        if (j != 0) {
            C4333OooOo0O oooOo0O = this.seekMap;
            if (oooOo0O instanceof C4341OyIbF7L6XB) {
                this.timeOffsetUs = ((C4341OyIbF7L6XB) oooOo0O).Wja3o2vx62(j);
                return;
            }
        }
        this.timeOffsetUs = 0;
    }
}
