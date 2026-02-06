package oOOO0O0O.o0OOoOOO;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0OOo0oO.C4335OooOoO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0OOoOOO.OooO0oO  reason: case insensitive filesystem */
public final class C4393OooO0oO implements C4316OooO0o, C4333OooOo0O {
    private static final int FILE_TYPE_HEIC = 2;
    private static final int FILE_TYPE_MP4 = 0;
    private static final int FILE_TYPE_QUICKTIME = 1;
    private static final long MAXIMUM_READ_AHEAD_BYTES_STREAM = 10485760;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private static final int STATE_READING_SEF = 3;
    private long[][] accumulatedSampleSizes;
    @Nullable
    private C4643OooOoo0 atomData;
    private final C4643OooOoo0 atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final ArrayDeque<C4385HISPj7KHQ7> containerAtoms;
    private long durationUs;
    private C4319OooO0oo extractorOutput;
    private int fileType;
    private int firstVideoTrackIndex;
    private final int flags;
    @Nullable
    private MotionPhotoMetadata motionPhotoMetadata;
    private final C4643OooOoo0 nalLength;
    private final C4643OooOoo0 nalStartCode;
    private int parserState;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleTrackIndex;
    private final C4643OooOoo0 scratch;
    private final C4396OooOO0O sefReader;
    private final List<Metadata.Entry> slowMotionMetadataEntries;
    private C4391OooO0o[] tracks;

    public C4393OooO0oO(int i) {
        this.flags = i;
        this.parserState = (i & 4) != 0 ? 3 : 0;
        this.sefReader = new C4396OooOO0O();
        this.slowMotionMetadataEntries = new ArrayList();
        this.atomHeader = new C4643OooOoo0(16);
        this.containerAtoms = new ArrayDeque<>();
        this.nalStartCode = new C4643OooOoo0(OooOo.HISPj7KHQ7);
        this.nalLength = new C4643OooOoo0(4);
        this.scratch = new C4643OooOoo0();
        this.sampleTrackIndex = -1;
        this.extractorOutput = C4319OooO0oo.OooOOO;
        this.tracks = new C4391OooO0o[0];
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v40, resolved type: com.google.android.exoplayer2.metadata.Metadata} */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x034e, code lost:
        r20 = null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x02e9  */
    /* JADX WARNING: Removed duplicated region for block: B:358:0x02ec A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(long r28) {
        /*
            r27 = this;
            r1 = r27
            r0 = 4
            r5 = 1
        L_0x0004:
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r6 = r1.containerAtoms
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x06e0
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r6 = r1.containerAtoms
            java.lang.Object r6 = r6.peek()
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r6 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r6
            long r8 = r6.eyd3OXAZgV
            int r6 = (r8 > r28 ? 1 : (r8 == r28 ? 0 : -1))
            if (r6 != 0) goto L_0x06e0
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r6 = r1.containerAtoms
            java.lang.Object r6 = r6.pop()
            r8 = r6
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r8 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r8
            int r6 = r8.Wja3o2vx62
            r9 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r6 != r9) goto L_0x06c4
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r9 = r1.fileType
            if (r9 != r5) goto L_0x0035
            r14 = r5
            goto L_0x0036
        L_0x0035:
            r14 = 0
        L_0x0036:
            oOOO0O0O.o0OOo0oO.OooOOOo r15 = new oOOO0O0O.o0OOo0oO.OooOOOo
            r15.<init>()
            r9 = 1969517665(0x75647461, float:2.8960062E32)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r9 = r8.R7N8DF4OVS(r9)
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            r7 = 1835365473(0x6d657461, float:4.4382975E27)
            r3 = 8
            if (r9 == 0) goto L_0x03ba
            int r18 = oOOO0O0O.o0OOoOOO.C4401OyIbF7L6XB.HISPj7KHQ7
            oOOO0O0O.o0Oo0Oo.OooOoo0 r9 = r9.eyd3OXAZgV
            r9.OooOoOO(r3)
            r19 = 0
            r20 = 0
        L_0x005a:
            int r11 = r9.HISPj7KHQ7()
            if (r11 < r3) goto L_0x039d
            int r11 = r9.BsUTWEAMAI()
            int r21 = r9.OooO00o()
            int r4 = r9.OooO00o()
            if (r4 != r7) goto L_0x0323
            r9.OooOoOO(r11)
            int r4 = r11 + r21
            r9.OooOoo0(r3)
            int r19 = r9.BsUTWEAMAI()
            r9.OooOoo0(r0)
            int r7 = r9.OooO00o()
            if (r7 == r10) goto L_0x0085
            int r19 = r19 + 4
        L_0x0085:
            r7 = r19
            r9.OooOoOO(r7)
        L_0x008a:
            int r7 = r9.BsUTWEAMAI()
            if (r7 >= r4) goto L_0x031f
            int r7 = r9.BsUTWEAMAI()
            int r19 = r9.OooO00o()
            int r10 = r9.OooO00o()
            if (r10 != r12) goto L_0x030d
            r9.OooOoOO(r7)
            int r7 = r7 + r19
            r9.OooOoo0(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x00ab:
            int r10 = r9.BsUTWEAMAI()
            if (r10 >= r7) goto L_0x02fb
            java.lang.String r10 = "Skipped unknown metadata entry: "
            int r19 = r9.BsUTWEAMAI()
            int r25 = r9.OooO00o()
            int r3 = r25 + r19
            int r12 = r9.OooO00o()
            int r0 = r12 >> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2 = 169(0xa9, float:2.37E-43)
            java.lang.String r13 = "MetadataUtil"
            java.lang.String r5 = "TCON"
            if (r0 == r2) goto L_0x00d1
            r2 = 253(0xfd, float:3.55E-43)
            if (r0 != r2) goto L_0x00d6
        L_0x00d1:
            r26 = r7
            r0 = -1
            goto L_0x0246
        L_0x00d6:
            r0 = 1735291493(0x676e7265, float:1.1260334E24)
            if (r12 != r0) goto L_0x0106
            int r0 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.R7N8DF4OVS(r9)     // Catch:{ all -> 0x0116 }
            if (r0 <= 0) goto L_0x00ec
            r2 = 192(0xc0, float:2.69E-43)
            if (r0 > r2) goto L_0x00ec
            java.lang.String[] r2 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.HISPj7KHQ7     // Catch:{ all -> 0x0116 }
            r10 = 1
            int r0 = r0 - r10
            r0 = r2[r0]     // Catch:{ all -> 0x0116 }
            goto L_0x00ed
        L_0x00ec:
            r0 = 0
        L_0x00ed:
            if (r0 == 0) goto L_0x00f6
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r2 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame     // Catch:{ all -> 0x0116 }
            r10 = 0
            r2.<init>(r5, r10, r0)     // Catch:{ all -> 0x0116 }
            goto L_0x00fd
        L_0x00f6:
            r10 = 0
            java.lang.String r0 = "Failed to parse standard genre code"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r13, r0)     // Catch:{ all -> 0x0116 }
            r2 = r10
        L_0x00fd:
            r9.OooOoOO(r3)
            r10 = r2
        L_0x0101:
            r26 = r7
            r0 = -1
            goto L_0x02e7
        L_0x0106:
            r0 = 0
            r2 = 1684632427(0x6469736b, float:1.7225632E22)
            if (r12 != r2) goto L_0x0119
            java.lang.String r2 = "TPOS"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.eyd3OXAZgV(r12, r2, r9)     // Catch:{ all -> 0x0116 }
        L_0x0112:
            r9.OooOoOO(r3)
            goto L_0x0101
        L_0x0116:
            r0 = move-exception
            goto L_0x02f7
        L_0x0119:
            r2 = 1953655662(0x74726b6e, float:7.6825853E31)
            if (r12 != r2) goto L_0x0125
            java.lang.String r2 = "TRCK"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.eyd3OXAZgV(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x0125:
            r2 = 1953329263(0x746d706f, float:7.5247484E31)
            if (r12 != r2) goto L_0x0133
            java.lang.String r2 = "TBPM"
            r5 = 1
            r10 = 0
            com.google.android.exoplayer2.metadata.id3.Id3Frame r2 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.BsUTWEAMAI(r12, r2, r9, r5, r10)     // Catch:{ all -> 0x0116 }
            goto L_0x00fd
        L_0x0133:
            r2 = 1668311404(0x6370696c, float:4.434815E21)
            if (r12 != r2) goto L_0x0140
            java.lang.String r2 = "TCMP"
            r5 = 1
            com.google.android.exoplayer2.metadata.id3.Id3Frame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.BsUTWEAMAI(r12, r2, r9, r5, r5)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x0140:
            r2 = 1668249202(0x636f7672, float:4.4173067E21)
            if (r12 != r2) goto L_0x014a
            com.google.android.exoplayer2.metadata.id3.ApicFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.Wja3o2vx62(r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x014a:
            r2 = 1631670868(0x61415254, float:2.2288462E20)
            if (r12 != r2) goto L_0x0156
            java.lang.String r2 = "TPE2"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x0156:
            r2 = 1936682605(0x736f6e6d, float:1.8969706E31)
            if (r12 != r2) goto L_0x0162
            java.lang.String r2 = "TSOT"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x0162:
            r2 = 1936679276(0x736f616c, float:1.8965681E31)
            if (r12 != r2) goto L_0x016e
            java.lang.String r2 = "TSO2"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x016e:
            r2 = 1936679282(0x736f6172, float:1.8965689E31)
            if (r12 != r2) goto L_0x017a
            java.lang.String r2 = "TSOA"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x017a:
            r2 = 1936679265(0x736f6161, float:1.8965668E31)
            if (r12 != r2) goto L_0x0186
            java.lang.String r2 = "TSOP"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x0186:
            r2 = 1936679791(0x736f636f, float:1.8966304E31)
            if (r12 != r2) goto L_0x0192
            java.lang.String r2 = "TSOC"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x0192:
            r2 = 1920233063(0x72746e67, float:4.84146E30)
            if (r12 != r2) goto L_0x01a0
            java.lang.String r2 = "ITUNESADVISORY"
            r5 = 0
            com.google.android.exoplayer2.metadata.id3.Id3Frame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.BsUTWEAMAI(r12, r2, r9, r5, r5)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x01a0:
            r2 = 1885823344(0x70676170, float:2.8643533E29)
            if (r12 != r2) goto L_0x01af
            java.lang.String r2 = "ITUNESGAPLESS"
            r5 = 1
            r10 = 0
            com.google.android.exoplayer2.metadata.id3.Id3Frame r2 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.BsUTWEAMAI(r12, r2, r9, r10, r5)     // Catch:{ all -> 0x0116 }
            goto L_0x00fd
        L_0x01af:
            r2 = 1936683886(0x736f736e, float:1.8971255E31)
            if (r12 != r2) goto L_0x01bc
            java.lang.String r2 = "TVSHOWSORT"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x01bc:
            r2 = 1953919848(0x74767368, float:7.810338E31)
            if (r12 != r2) goto L_0x01c9
            java.lang.String r2 = "TVSHOW"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x0112
        L_0x01c9:
            r2 = 757935405(0x2d2d2d2d, float:9.8439425E-12)
            if (r12 != r2) goto L_0x0241
            r2 = r0
            r10 = r2
            r5 = -1
            r12 = -1
        L_0x01d2:
            int r13 = r9.BsUTWEAMAI()     // Catch:{ all -> 0x0116 }
            if (r13 >= r3) goto L_0x021c
            int r13 = r9.BsUTWEAMAI()     // Catch:{ all -> 0x0116 }
            int r19 = r9.OooO00o()     // Catch:{ all -> 0x0116 }
            int r0 = r9.OooO00o()     // Catch:{ all -> 0x0116 }
            r26 = r7
            r7 = 4
            r9.OooOoo0(r7)     // Catch:{ all -> 0x0116 }
            r7 = 1835360622(0x6d65616e, float:4.4368658E27)
            if (r0 != r7) goto L_0x01f9
            r7 = 12
            int r0 = r19 + -12
            java.lang.String r0 = r9.OooOO0o(r0)     // Catch:{ all -> 0x0116 }
            r10 = r0
            goto L_0x0218
        L_0x01f9:
            r22 = r13
            r7 = 12
            r13 = 1851878757(0x6e616d65, float:1.7441594E28)
            if (r0 != r13) goto L_0x020a
            int r0 = r19 + -12
            java.lang.String r0 = r9.OooOO0o(r0)     // Catch:{ all -> 0x0116 }
            r2 = r0
            goto L_0x0218
        L_0x020a:
            r13 = 1684108385(0x64617461, float:1.6635614E22)
            if (r0 != r13) goto L_0x0213
            r12 = r19
            r5 = r22
        L_0x0213:
            int r0 = r19 + -12
            r9.OooOoo0(r0)     // Catch:{ all -> 0x0116 }
        L_0x0218:
            r7 = r26
            r0 = 0
            goto L_0x01d2
        L_0x021c:
            r26 = r7
            if (r10 == 0) goto L_0x023a
            if (r2 == 0) goto L_0x023a
            r0 = -1
            if (r5 != r0) goto L_0x0226
            goto L_0x023b
        L_0x0226:
            r9.OooOoOO(r5)     // Catch:{ all -> 0x0116 }
            r5 = 16
            r9.OooOoo0(r5)     // Catch:{ all -> 0x0116 }
            int r12 = r12 - r5
            java.lang.String r5 = r9.OooOO0o(r12)     // Catch:{ all -> 0x0116 }
            com.google.android.exoplayer2.metadata.id3.InternalFrame r7 = new com.google.android.exoplayer2.metadata.id3.InternalFrame     // Catch:{ all -> 0x0116 }
            r7.<init>(r10, r2, r5)     // Catch:{ all -> 0x0116 }
            r10 = r7
            goto L_0x023c
        L_0x023a:
            r0 = -1
        L_0x023b:
            r10 = 0
        L_0x023c:
            r9.OooOoOO(r3)
            goto L_0x02e7
        L_0x0241:
            r26 = r7
            r0 = -1
            goto L_0x02bf
        L_0x0246:
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r2 = r2 & r12
            r7 = 6516084(0x636d74, float:9.130979E-39)
            if (r2 != r7) goto L_0x0254
            com.google.android.exoplayer2.metadata.id3.CommentFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.HISPj7KHQ7(r12, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x0254:
            r7 = 7233901(0x6e616d, float:1.0136854E-38)
            if (r2 == r7) goto L_0x02df
            r7 = 7631467(0x74726b, float:1.0693963E-38)
            if (r2 != r7) goto L_0x0260
            goto L_0x02df
        L_0x0260:
            r7 = 6516589(0x636f6d, float:9.131686E-39)
            if (r2 == r7) goto L_0x02d7
            r7 = 7828084(0x777274, float:1.0969482E-38)
            if (r2 != r7) goto L_0x026c
            goto L_0x02d7
        L_0x026c:
            r7 = 6578553(0x646179, float:9.218516E-39)
            if (r2 != r7) goto L_0x0278
            java.lang.String r2 = "TDRC"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x0278:
            r7 = 4280916(0x415254, float:5.998841E-39)
            if (r2 != r7) goto L_0x0284
            java.lang.String r2 = "TPE1"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x0284:
            r7 = 7630703(0x746f6f, float:1.0692892E-38)
            if (r2 != r7) goto L_0x0290
            java.lang.String r2 = "TSSE"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x0290:
            r7 = 6384738(0x616c62, float:8.946924E-39)
            if (r2 != r7) goto L_0x029c
            java.lang.String r2 = "TALB"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x029c:
            r7 = 7108978(0x6c7972, float:9.9618E-39)
            if (r2 != r7) goto L_0x02a8
            java.lang.String r2 = "USLT"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x02a8:
            r7 = 6776174(0x67656e, float:9.495442E-39)
            if (r2 != r7) goto L_0x02b2
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r5, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x02b2:
            r5 = 6779504(0x677270, float:9.500109E-39)
            if (r2 != r5) goto L_0x02bf
            java.lang.String r2 = "TIT1"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x02bf:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0116 }
            r2.<init>(r10)     // Catch:{ all -> 0x0116 }
            java.lang.String r5 = oOOO0O0O.o00OO0O.eyd3OXAZgV.Wja3o2vx62(r12)     // Catch:{ all -> 0x0116 }
            r2.append(r5)     // Catch:{ all -> 0x0116 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0116 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.Wja3o2vx62(r13, r2)     // Catch:{ all -> 0x0116 }
            r9.OooOoOO(r3)
            r10 = 0
            goto L_0x02e7
        L_0x02d7:
            java.lang.String r2 = "TCOM"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x02df:
            java.lang.String r2 = "TIT2"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r10 = oOOO0O0O.o0OOoOOO.C4392OooO0o0.DxDJysLV5r(r12, r2, r9)     // Catch:{ all -> 0x0116 }
            goto L_0x023c
        L_0x02e7:
            if (r10 == 0) goto L_0x02ec
            r4.add(r10)
        L_0x02ec:
            r7 = r26
            r0 = 4
            r3 = 8
            r5 = 1
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            goto L_0x00ab
        L_0x02f7:
            r9.OooOoOO(r3)
            throw r0
        L_0x02fb:
            r0 = -1
            boolean r2 = r4.isEmpty()
            if (r2 == 0) goto L_0x0304
            r10 = 0
            goto L_0x0309
        L_0x0304:
            com.google.android.exoplayer2.metadata.Metadata r10 = new com.google.android.exoplayer2.metadata.Metadata
            r10.<init>((java.util.List) r4)
        L_0x0309:
            r19 = r10
            goto L_0x0389
        L_0x030d:
            r0 = -1
            int r7 = r7 + r19
            r9.OooOoOO(r7)
            r0 = 4
            r3 = 8
            r5 = 1
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            goto L_0x008a
        L_0x031f:
            r0 = -1
            r19 = 0
            goto L_0x0389
        L_0x0323:
            r0 = -1
            r2 = 1936553057(0x736d7461, float:1.8813092E31)
            if (r4 != r2) goto L_0x0389
            r9.OooOoOO(r11)
            int r2 = r11 + r21
            r3 = 12
            r9.OooOoo0(r3)
        L_0x0333:
            int r3 = r9.BsUTWEAMAI()
            if (r3 >= r2) goto L_0x034e
            int r3 = r9.BsUTWEAMAI()
            int r4 = r9.OooO00o()
            int r5 = r9.OooO00o()
            r7 = 1935766900(0x73617574, float:1.7862687E31)
            if (r5 != r7) goto L_0x0384
            r2 = 14
            if (r4 >= r2) goto L_0x0351
        L_0x034e:
            r20 = 0
            goto L_0x0389
        L_0x0351:
            r2 = 5
            r9.OooOoo0(r2)
            int r2 = r9.OooOOOo()
            r3 = 12
            if (r2 == r3) goto L_0x0362
            r4 = 13
            if (r2 == r4) goto L_0x0362
            goto L_0x034e
        L_0x0362:
            if (r2 != r3) goto L_0x0368
            r2 = 1131413504(0x43700000, float:240.0)
        L_0x0366:
            r3 = 1
            goto L_0x036b
        L_0x0368:
            r2 = 1123024896(0x42f00000, float:120.0)
            goto L_0x0366
        L_0x036b:
            r9.OooOoo0(r3)
            int r4 = r9.OooOOOo()
            com.google.android.exoplayer2.metadata.Metadata r5 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry r7 = new com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry
            r7.<init>(r2, r4)
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r3]
            r3 = 0
            r2[r3] = r7
            r5.<init>((com.google.android.exoplayer2.metadata.Metadata.Entry[]) r2)
            r20 = r5
            goto L_0x0389
        L_0x0384:
            int r3 = r3 + r4
            r9.OooOoOO(r3)
            goto L_0x0333
        L_0x0389:
            int r11 = r11 + r21
            r9.OooOoOO(r11)
            r0 = 4
            r3 = 8
            r5 = 1
            r7 = 1835365473(0x6d657461, float:4.4382975E27)
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            goto L_0x005a
        L_0x039d:
            r13 = r19
            r2 = r20
            r0 = -1
            android.util.Pair r2 = android.util.Pair.create(r13, r2)
            java.lang.Object r3 = r2.first
            r10 = r3
            com.google.android.exoplayer2.metadata.Metadata r10 = (com.google.android.exoplayer2.metadata.Metadata) r10
            java.lang.Object r2 = r2.second
            com.google.android.exoplayer2.metadata.Metadata r2 = (com.google.android.exoplayer2.metadata.Metadata) r2
            if (r10 == 0) goto L_0x03b4
            r15.Wja3o2vx62(r10)
        L_0x03b4:
            r3 = r2
            r2 = r10
            r4 = 1835365473(0x6d657461, float:4.4382975E27)
            goto L_0x03be
        L_0x03ba:
            r0 = -1
            r4 = r7
            r2 = 0
            r3 = 0
        L_0x03be:
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r4 = r8.BsUTWEAMAI(r4)
            if (r4 == 0) goto L_0x04c6
            int r5 = oOOO0O0O.o0OOoOOO.C4401OyIbF7L6XB.HISPj7KHQ7
            r5 = 1751411826(0x68646c72, float:4.3148E24)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r5 = r4.R7N8DF4OVS(r5)
            r7 = 1801812339(0x6b657973, float:2.7741754E26)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r7 = r4.R7N8DF4OVS(r7)
            r9 = 1768715124(0x696c7374, float:1.7865732E25)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r4 = r4.R7N8DF4OVS(r9)
            if (r5 == 0) goto L_0x03f1
            if (r7 == 0) goto L_0x03f1
            if (r4 == 0) goto L_0x03f1
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r5.eyd3OXAZgV
            r9 = 16
            r5.OooOoOO(r9)
            int r5 = r5.OooO00o()
            r9 = 1835299937(0x6d647461, float:4.4189547E27)
            if (r5 == r9) goto L_0x03f5
        L_0x03f1:
            r24 = r6
            goto L_0x04c3
        L_0x03f5:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r7.eyd3OXAZgV
            r7 = 12
            r5.OooOoOO(r7)
            int r9 = r5.OooO00o()
            java.lang.String[] r10 = new java.lang.String[r9]
            r11 = 0
        L_0x0403:
            if (r11 >= r9) goto L_0x041e
            int r12 = r5.OooO00o()
            r13 = 4
            r5.OooOoo0(r13)
            r0 = 8
            int r12 = r12 - r0
            java.nio.charset.Charset r7 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r7 = r5.OooOOO(r12, r7)
            r10[r11] = r7
            r7 = 1
            int r11 = r11 + r7
            r0 = -1
            r7 = 12
            goto L_0x0403
        L_0x041e:
            r0 = 8
            r13 = 4
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r4.eyd3OXAZgV
            r4.OooOoOO(r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x042b:
            int r7 = r4.HISPj7KHQ7()
            if (r7 <= r0) goto L_0x04b4
            int r7 = r4.BsUTWEAMAI()
            int r11 = r4.OooO00o()
            int r12 = r4.OooO00o()
            r19 = 1
            int r12 = r12 + -1
            if (r12 < 0) goto L_0x0498
            if (r12 >= r9) goto L_0x0498
            r12 = r10[r12]
            int r0 = r7 + r11
        L_0x0449:
            int r13 = r4.BsUTWEAMAI()
            if (r13 >= r0) goto L_0x048b
            int r19 = r4.OooO00o()
            r20 = r0
            int r0 = r4.OooO00o()
            r21 = r9
            r9 = 1684108385(0x64617461, float:1.6635614E22)
            if (r0 != r9) goto L_0x047d
            int r0 = r4.OooO00o()
            int r13 = r4.OooO00o()
            r16 = 16
            int r9 = r19 + -16
            r23 = r10
            byte[] r10 = new byte[r9]
            r24 = r6
            r6 = 0
            r4.OyIbF7L6XB(r10, r6, r9)
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r6 = new com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            r6.<init>(r12, r10, r13, r0)
            r10 = r6
            goto L_0x0492
        L_0x047d:
            r24 = r6
            r23 = r10
            int r13 = r13 + r19
            r4.OooOoOO(r13)
            r0 = r20
            r9 = r21
            goto L_0x0449
        L_0x048b:
            r24 = r6
            r21 = r9
            r23 = r10
            r10 = 0
        L_0x0492:
            if (r10 == 0) goto L_0x04a5
            r5.add(r10)
            goto L_0x04a5
        L_0x0498:
            r24 = r6
            r21 = r9
            r23 = r10
            java.lang.String r0 = "Skipped metadata with unknown key index: "
            java.lang.String r6 = "AtomParsers"
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r12, r0, r6)
        L_0x04a5:
            int r7 = r7 + r11
            r4.OooOoOO(r7)
            r9 = r21
            r10 = r23
            r6 = r24
            r0 = 8
            r13 = 4
            goto L_0x042b
        L_0x04b4:
            r24 = r6
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x04bd
            goto L_0x04c3
        L_0x04bd:
            com.google.android.exoplayer2.metadata.Metadata r10 = new com.google.android.exoplayer2.metadata.Metadata
            r10.<init>((java.util.List) r5)
            goto L_0x04c4
        L_0x04c3:
            r10 = 0
        L_0x04c4:
            r0 = r10
            goto L_0x04c9
        L_0x04c6:
            r24 = r6
            r0 = 0
        L_0x04c9:
            int r4 = r1.flags
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L_0x04d1
            r13 = 1
            goto L_0x04d2
        L_0x04d1:
            r13 = 0
        L_0x04d2:
            oOOO0O0O.o00O00o0.OooOO0o r4 = new oOOO0O0O.o00O00o0.OooOO0o
            r5 = 9
            r4.<init>(r5)
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12 = 0
            r9 = r15
            r5 = -1
            r6 = 0
            r7 = 4
            r6 = r15
            r15 = r4
            java.util.ArrayList r4 = oOOO0O0O.o0OOoOOO.C4401OyIbF7L6XB.BsUTWEAMAI(r8, r9, r10, r12, r13, r14, r15)
            int r8 = r4.size()
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r13 = r5
            r14 = r9
            r11 = 0
        L_0x04f5:
            r17 = 0
            if (r11 >= r8) goto L_0x0632
            java.lang.Object r12 = r4.get(r11)
            oOOO0O0O.o0OOoOOO.OooOOOO r12 = (oOOO0O0O.o0OOoOOO.C4400OooOOOO) r12
            int r7 = r12.Wja3o2vx62
            if (r7 != 0) goto L_0x0514
            r20 = r0
            r26 = r2
            r21 = r4
            r0 = r5
            r5 = r6
            r23 = r8
            r2 = r24
            r4 = 1
            r16 = 16
            goto L_0x061d
        L_0x0514:
            oOOO0O0O.o0OOoOOO.OooOOO0 r7 = r12.HISPj7KHQ7
            r20 = r6
            long r5 = r7.BsUTWEAMAI
            int r21 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r21 == 0) goto L_0x051f
            goto L_0x0521
        L_0x051f:
            long r5 = r12.SJowARcXwM
        L_0x0521:
            long r14 = java.lang.Math.max(r14, r5)
            oOOO0O0O.o0OOoOOO.OooO0o r9 = new oOOO0O0O.o0OOoOOO.OooO0o
            oOOO0O0O.o0OOo0oO.OooO0oo r10 = r1.extractorOutput
            r21 = r4
            int r4 = r7.Wja3o2vx62
            oOOO0O0O.o0OOo0oO.OooOoO0 r10 = r10.track(r11, r4)
            r9.<init>(r7, r12, r10)
            oOOO0O0O.o0OOo0O.Oooo000 r7 = r7.R7N8DF4OVS
            java.lang.String r10 = r7.o0000oO0
            r23 = r8
            java.lang.String r8 = "audio/true-hd"
            boolean r8 = r8.equals(r10)
            int r10 = r12.BsUTWEAMAI
            if (r8 == 0) goto L_0x0549
            r16 = 16
            int r10 = r10 * 16
            goto L_0x054d
        L_0x0549:
            r16 = 16
            int r10 = r10 + 30
        L_0x054d:
            oOOO0O0O.o0OOo0O.OooOooo r8 = new oOOO0O0O.o0OOo0O.OooOooo
            r8.<init>(r7)
            r8.Oooo0o(r10)
            r7 = 2
            if (r4 != r7) goto L_0x056c
            int r7 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r7 <= 0) goto L_0x056c
            int r7 = r12.Wja3o2vx62
            r10 = 1
            if (r7 <= r10) goto L_0x056d
            float r7 = (float) r7
            float r5 = (float) r5
            r6 = 1232348160(0x49742400, float:1000000.0)
            float r5 = r5 / r6
            float r7 = r7 / r5
            r8.Oooo000(r7)
            goto L_0x056d
        L_0x056c:
            r10 = 1
        L_0x056d:
            r5 = r20
            if (r4 != r10) goto L_0x0582
            int r6 = r5.HISPj7KHQ7
            r7 = -1
            if (r6 == r7) goto L_0x0582
            int r10 = r5.Wja3o2vx62
            if (r10 == r7) goto L_0x0582
            r8.OooOooO(r6)
            int r6 = r5.Wja3o2vx62
            r8.OooOooo(r6)
        L_0x0582:
            java.util.List<com.google.android.exoplayer2.metadata.Metadata$Entry> r6 = r1.slowMotionMetadataEntries
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x058c
            r6 = 0
            goto L_0x0593
        L_0x058c:
            com.google.android.exoplayer2.metadata.Metadata r6 = new com.google.android.exoplayer2.metadata.Metadata
            java.util.List<com.google.android.exoplayer2.metadata.Metadata$Entry> r7 = r1.slowMotionMetadataEntries
            r6.<init>((java.util.List) r7)
        L_0x0593:
            com.google.android.exoplayer2.metadata.Metadata[] r6 = new com.google.android.exoplayer2.metadata.Metadata[]{r3, r6}
            com.google.android.exoplayer2.metadata.Metadata r7 = new com.google.android.exoplayer2.metadata.Metadata
            r10 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r12 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r10]
            r7.<init>((com.google.android.exoplayer2.metadata.Metadata.Entry[]) r12)
            r10 = 1
            if (r4 != r10) goto L_0x05b0
            if (r2 == 0) goto L_0x05ab
            r20 = r0
            r7 = r2
            r26 = r7
        L_0x05a9:
            r0 = 1
            goto L_0x05eb
        L_0x05ab:
            r20 = r0
            r26 = r2
            goto L_0x05a9
        L_0x05b0:
            r10 = 2
            if (r4 != r10) goto L_0x05ab
            if (r0 == 0) goto L_0x05ab
            r10 = 0
        L_0x05b6:
            int r12 = r0.cWbN6pumKk()
            if (r10 >= r12) goto L_0x05ab
            com.google.android.exoplayer2.metadata.Metadata$Entry r12 = r0.R7N8DF4OVS(r10)
            r20 = r0
            boolean r0 = r12 instanceof com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            if (r0 == 0) goto L_0x05e2
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r12 = (com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry) r12
            java.lang.String r0 = r12.o0000OO0
            r26 = r2
            java.lang.String r2 = "com.android.capture.fps"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x05e0
            com.google.android.exoplayer2.metadata.Metadata r7 = new com.google.android.exoplayer2.metadata.Metadata
            r0 = 1
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r0]
            r10 = 0
            r2[r10] = r12
            r7.<init>((com.google.android.exoplayer2.metadata.Metadata.Entry[]) r2)
            goto L_0x05eb
        L_0x05e0:
            r0 = 1
            goto L_0x05e5
        L_0x05e2:
            r26 = r2
            goto L_0x05e0
        L_0x05e5:
            int r10 = r10 + r0
            r0 = r20
            r2 = r26
            goto L_0x05b6
        L_0x05eb:
            r2 = 0
        L_0x05ec:
            r10 = 2
            if (r2 >= r10) goto L_0x05f7
            r10 = r6[r2]
            com.google.android.exoplayer2.metadata.Metadata r7 = r7.eyd3OXAZgV(r10)
            int r2 = r2 + r0
            goto L_0x05ec
        L_0x05f7:
            int r0 = r7.cWbN6pumKk()
            if (r0 <= 0) goto L_0x0600
            r8.Oooo0oO(r7)
        L_0x0600:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = new oOOO0O0O.o0OOo0O.Oooo000
            r0.<init>(r8)
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r9.eyd3OXAZgV
            r2.Wja3o2vx62(r0)
            r0 = 2
            if (r4 != r0) goto L_0x0617
            r0 = -1
            if (r13 != r0) goto L_0x0614
            int r13 = r24.size()
        L_0x0614:
            r2 = r24
            goto L_0x0619
        L_0x0617:
            r0 = -1
            goto L_0x0614
        L_0x0619:
            r2.add(r9)
            r4 = 1
        L_0x061d:
            int r11 = r11 + r4
            r24 = r2
            r6 = r5
            r4 = r21
            r8 = r23
            r2 = r26
            r7 = 4
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r0
            r0 = r20
            goto L_0x04f5
        L_0x0632:
            r0 = r5
            r2 = r24
            r16 = 16
            r1.firstVideoTrackIndex = r13
            r1.durationUs = r14
            r3 = 0
            oOOO0O0O.o0OOoOOO.OooO0o[] r4 = new oOOO0O0O.o0OOoOOO.C4391OooO0o[r3]
            java.lang.Object[] r2 = r2.toArray(r4)
            oOOO0O0O.o0OOoOOO.OooO0o[] r2 = (oOOO0O0O.o0OOoOOO.C4391OooO0o[]) r2
            r1.tracks = r2
            int r3 = r2.length
            long[][] r3 = new long[r3][]
            int r4 = r2.length
            int[] r4 = new int[r4]
            int r5 = r2.length
            long[] r5 = new long[r5]
            int r6 = r2.length
            boolean[] r6 = new boolean[r6]
            r10 = 0
        L_0x0653:
            int r7 = r2.length
            if (r10 >= r7) goto L_0x066e
            r7 = r2[r10]
            oOOO0O0O.o0OOoOOO.OooOOOO r7 = r7.Wja3o2vx62
            int r7 = r7.Wja3o2vx62
            long[] r7 = new long[r7]
            r3[r10] = r7
            r7 = r2[r10]
            oOOO0O0O.o0OOoOOO.OooOOOO r7 = r7.Wja3o2vx62
            long[] r7 = r7.R7N8DF4OVS
            r8 = 0
            r11 = r7[r8]
            r5[r10] = r11
            r7 = 1
            int r10 = r10 + r7
            goto L_0x0653
        L_0x066e:
            r10 = 0
        L_0x066f:
            int r7 = r2.length
            if (r10 >= r7) goto L_0x06ae
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r13 = r0
            r9 = 0
        L_0x0679:
            int r11 = r2.length
            if (r9 >= r11) goto L_0x068b
            boolean r11 = r6[r9]
            if (r11 != 0) goto L_0x0688
            r11 = r5[r9]
            int r14 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r14 > 0) goto L_0x0688
            r13 = r9
            r7 = r11
        L_0x0688:
            r11 = 1
            int r9 = r9 + r11
            goto L_0x0679
        L_0x068b:
            r11 = 1
            r7 = r4[r13]
            r8 = r3[r13]
            r8[r7] = r17
            r9 = r2[r13]
            oOOO0O0O.o0OOoOOO.OooOOOO r9 = r9.Wja3o2vx62
            int[] r12 = r9.DxDJysLV5r
            r12 = r12[r7]
            long r14 = (long) r12
            long r17 = r17 + r14
            int r7 = r7 + r11
            r4[r13] = r7
            int r8 = r8.length
            if (r7 >= r8) goto L_0x06aa
            long[] r8 = r9.R7N8DF4OVS
            r7 = r8[r7]
            r5[r13] = r7
            goto L_0x066f
        L_0x06aa:
            r6[r13] = r11
            int r10 = r10 + r11
            goto L_0x066f
        L_0x06ae:
            r11 = 1
            r1.accumulatedSampleSizes = r3
            oOOO0O0O.o0OOo0oO.OooO0oo r0 = r1.extractorOutput
            r0.endTracks()
            oOOO0O0O.o0OOo0oO.OooO0oo r0 = r1.extractorOutput
            r0.BsUTWEAMAI(r1)
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r0 = r1.containerAtoms
            r0.clear()
            r0 = 2
            r1.parserState = r0
            goto L_0x06dc
        L_0x06c4:
            r11 = r5
            r16 = 16
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r0 = r1.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x06dc
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r0 = r1.containerAtoms
            java.lang.Object r0 = r0.peek()
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r0 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r0
            java.util.ArrayList r0 = r0.BsUTWEAMAI
            r0.add(r8)
        L_0x06dc:
            r5 = r11
            r0 = 4
            goto L_0x0004
        L_0x06e0:
            int r0 = r1.parserState
            r2 = 2
            if (r0 == r2) goto L_0x06ea
            r0 = 0
            r1.parserState = r0
            r1.atomHeaderBytesRead = r0
        L_0x06ea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOOO.C4393OooO0oO.BsUTWEAMAI(long):void");
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        return C4397OooOO0o.HISPj7KHQ7(oooO0oO, false, (this.flags & 2) != 0);
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:125:0x0280  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x027e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r33, oOOO0O0O.o0OOo0oO.C4329OooOOoo r34) {
        /*
            r32 = this;
            r0 = r32
            r1 = r33
            r2 = r34
            r4 = 0
            r6 = 1
        L_0x0008:
            int r7 = r0.parserState
            r8 = 2
            r9 = 8
            r10 = 1718909296(0x66747970, float:2.8862439E23)
            r12 = -1
            r13 = 0
            if (r7 == 0) goto L_0x0285
            r15 = 262144(0x40000, double:1.295163E-318)
            if (r7 == r6) goto L_0x01f0
            if (r7 == r8) goto L_0x0037
            r3 = 3
            if (r7 != r3) goto L_0x0031
            oOOO0O0O.o0OOoOOO.OooOO0O r3 = r0.sefReader
            java.util.List<com.google.android.exoplayer2.metadata.Metadata$Entry> r5 = r0.slowMotionMetadataEntries
            r3.HISPj7KHQ7(r1, r2, r5)
            long r1 = r2.HISPj7KHQ7
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 != 0) goto L_0x0030
            r0.parserState = r4
            r0.atomHeaderBytesRead = r4
        L_0x0030:
            return r6
        L_0x0031:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0037:
            long r9 = r33.getPosition()
            int r7 = r0.sampleTrackIndex
            if (r7 != r12) goto L_0x00b6
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r7 = r4
            r3 = r6
            r21 = r3
            r24 = r12
            r25 = r24
            r19 = r17
            r22 = r19
            r26 = r22
        L_0x0052:
            oOOO0O0O.o0OOoOOO.OooO0o[] r11 = r0.tracks
            int r5 = r11.length
            if (r7 >= r5) goto L_0x009a
            r5 = r11[r7]
            int r11 = r5.BsUTWEAMAI
            oOOO0O0O.o0OOoOOO.OooOOOO r5 = r5.Wja3o2vx62
            int r8 = r5.Wja3o2vx62
            if (r11 != r8) goto L_0x0062
            goto L_0x0097
        L_0x0062:
            long[] r5 = r5.eyd3OXAZgV
            r28 = r5[r11]
            long[][] r5 = r0.accumulatedSampleSizes
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r5 = r5[r7]
            r30 = r5[r11]
            long r28 = r28 - r9
            int r5 = (r28 > r13 ? 1 : (r28 == r13 ? 0 : -1))
            if (r5 < 0) goto L_0x007b
            int r5 = (r28 > r15 ? 1 : (r28 == r15 ? 0 : -1))
            if (r5 < 0) goto L_0x0079
            goto L_0x007b
        L_0x0079:
            r5 = r4
            goto L_0x007c
        L_0x007b:
            r5 = r6
        L_0x007c:
            if (r5 != 0) goto L_0x0080
            if (r3 != 0) goto L_0x0086
        L_0x0080:
            if (r5 != r3) goto L_0x008d
            int r8 = (r28 > r26 ? 1 : (r28 == r26 ? 0 : -1))
            if (r8 >= 0) goto L_0x008d
        L_0x0086:
            r3 = r5
            r25 = r7
            r26 = r28
            r22 = r30
        L_0x008d:
            int r8 = (r30 > r19 ? 1 : (r30 == r19 ? 0 : -1))
            if (r8 >= 0) goto L_0x0097
            r21 = r5
            r24 = r7
            r19 = r30
        L_0x0097:
            int r7 = r7 + r6
            r8 = 2
            goto L_0x0052
        L_0x009a:
            int r3 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r3 == 0) goto L_0x00ad
            if (r21 == 0) goto L_0x00ad
            r7 = 10485760(0xa00000, double:5.180654E-317)
            long r19 = r19 + r7
            int r3 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            if (r3 >= 0) goto L_0x00aa
            goto L_0x00ad
        L_0x00aa:
            r3 = r24
            goto L_0x00af
        L_0x00ad:
            r3 = r25
        L_0x00af:
            r0.sampleTrackIndex = r3
            if (r3 != r12) goto L_0x00b6
            r4 = r12
            goto L_0x01ef
        L_0x00b6:
            oOOO0O0O.o0OOoOOO.OooO0o[] r3 = r0.tracks
            int r5 = r0.sampleTrackIndex
            r3 = r3[r5]
            oOOO0O0O.o0OOo0oO.OooOoO0 r5 = r3.eyd3OXAZgV
            int r7 = r3.BsUTWEAMAI
            oOOO0O0O.o0OOoOOO.OooOOOO r8 = r3.Wja3o2vx62
            long[] r11 = r8.eyd3OXAZgV
            r26 = r5
            r4 = r11[r7]
            int[] r11 = r8.DxDJysLV5r
            r11 = r11[r7]
            long r9 = r4 - r9
            int r12 = r0.sampleBytesRead
            r29 = r7
            long r6 = (long) r12
            long r9 = r9 + r6
            int r6 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x01ec
            int r6 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r6 < 0) goto L_0x00de
            goto L_0x01ec
        L_0x00de:
            oOOO0O0O.o0OOoOOO.OooOOO0 r2 = r3.HISPj7KHQ7
            int r4 = r2.cWbN6pumKk
            r5 = 1
            if (r4 != r5) goto L_0x00ea
            r4 = 8
            long r9 = r9 + r4
            int r11 = r11 + -8
        L_0x00ea:
            int r4 = (int) r9
            r1.skipFully(r4)
            int r4 = r2.OooO00o
            oOOO0O0O.o0OOo0oO.OooOoO r5 = r3.DxDJysLV5r
            if (r4 == 0) goto L_0x015e
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.nalLength
            byte[] r2 = r2.DxDJysLV5r()
            r6 = 0
            r2[r6] = r6
            r7 = 1
            r2[r7] = r6
            r7 = 2
            r2[r7] = r6
            r6 = 4
            int r7 = 4 - r4
        L_0x0106:
            int r6 = r0.sampleBytesWritten
            if (r6 >= r11) goto L_0x015b
            int r6 = r0.sampleCurrentNalBytesRemaining
            if (r6 != 0) goto L_0x0144
            r1.readFully(r2, r7, r4)
            int r6 = r0.sampleBytesRead
            int r6 = r6 + r4
            r0.sampleBytesRead = r6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.nalLength
            r9 = 0
            r6.OooOoOO(r9)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.nalLength
            int r6 = r6.OooO00o()
            if (r6 < 0) goto L_0x013c
            r0.sampleCurrentNalBytesRemaining = r6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.nalStartCode
            r6.OooOoOO(r9)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.nalStartCode
            r9 = r26
            r10 = 4
            r9.DxDJysLV5r(r10, r6)
            int r6 = r0.sampleBytesWritten
            int r6 = r6 + r10
            r0.sampleBytesWritten = r6
            int r11 = r11 + r7
        L_0x0139:
            r26 = r9
            goto L_0x0106
        L_0x013c:
            java.lang.String r1 = "Invalid NAL length"
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0144:
            r9 = r26
            r10 = 0
            int r6 = r9.eyd3OXAZgV(r1, r6, r10)
            int r10 = r0.sampleBytesRead
            int r10 = r10 + r6
            r0.sampleBytesRead = r10
            int r10 = r0.sampleBytesWritten
            int r10 = r10 + r6
            r0.sampleBytesWritten = r10
            int r10 = r0.sampleCurrentNalBytesRemaining
            int r10 = r10 - r6
            r0.sampleCurrentNalBytesRemaining = r10
            goto L_0x0139
        L_0x015b:
            r9 = r26
            goto L_0x01a4
        L_0x015e:
            r9 = r26
            oOOO0O0O.o0OOo0O.Oooo000 r2 = r2.R7N8DF4OVS
            java.lang.String r2 = r2.o0000oO0
            java.lang.String r4 = "audio/ac4"
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x0184
            int r2 = r0.sampleBytesWritten
            if (r2 != 0) goto L_0x0181
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            oOOO0O0O.o0OOo0Oo.C4227DxDJysLV5r.HISPj7KHQ7(r11, r2)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.scratch
            r4 = 7
            r9.DxDJysLV5r(r4, r2)
            int r2 = r0.sampleBytesWritten
            int r2 = r2 + r4
            r0.sampleBytesWritten = r2
            goto L_0x0182
        L_0x0181:
            r4 = 7
        L_0x0182:
            int r11 = r11 + r4
            goto L_0x0189
        L_0x0184:
            if (r5 == 0) goto L_0x0189
            r5.DxDJysLV5r(r1)
        L_0x0189:
            int r2 = r0.sampleBytesWritten
            if (r2 >= r11) goto L_0x01a4
            int r2 = r11 - r2
            r4 = 0
            int r2 = r9.eyd3OXAZgV(r1, r2, r4)
            int r4 = r0.sampleBytesRead
            int r4 = r4 + r2
            r0.sampleBytesRead = r4
            int r4 = r0.sampleBytesWritten
            int r4 = r4 + r2
            r0.sampleBytesWritten = r4
            int r4 = r0.sampleCurrentNalBytesRemaining
            int r4 = r4 - r2
            r0.sampleCurrentNalBytesRemaining = r4
            goto L_0x0189
        L_0x01a4:
            long[] r1 = r8.R7N8DF4OVS
            r1 = r1[r29]
            int[] r4 = r8.cWbN6pumKk
            r4 = r4[r29]
            if (r5 == 0) goto L_0x01cb
            r23 = 0
            r24 = 0
            r17 = r5
            r18 = r9
            r19 = r1
            r21 = r4
            r22 = r11
            r17.eyd3OXAZgV(r18, r19, r21, r22, r23, r24)
            r1 = 1
            int r7 = r29 + 1
            int r1 = r8.Wja3o2vx62
            if (r7 != r1) goto L_0x01da
            r1 = 0
            r5.HISPj7KHQ7(r9, r1)
            goto L_0x01da
        L_0x01cb:
            r22 = 0
            r23 = 0
            r17 = r9
            r18 = r1
            r20 = r4
            r21 = r11
            r17.HISPj7KHQ7(r18, r20, r21, r22, r23)
        L_0x01da:
            int r1 = r3.BsUTWEAMAI
            r2 = 1
            int r1 = r1 + r2
            r3.BsUTWEAMAI = r1
            r1 = -1
            r0.sampleTrackIndex = r1
            r1 = 0
            r0.sampleBytesRead = r1
            r0.sampleBytesWritten = r1
            r0.sampleCurrentNalBytesRemaining = r1
            r4 = 0
            goto L_0x01ef
        L_0x01ec:
            r2.HISPj7KHQ7 = r4
            r4 = 1
        L_0x01ef:
            return r4
        L_0x01f0:
            r4 = 7
            long r5 = r0.atomSize
            int r3 = r0.atomHeaderBytesRead
            long r7 = (long) r3
            long r5 = r5 - r7
            long r7 = r33.getPosition()
            long r7 = r7 + r5
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.atomData
            if (r3 == 0) goto L_0x0262
            byte[] r11 = r3.DxDJysLV5r()
            int r12 = r0.atomHeaderBytesRead
            int r5 = (int) r5
            r1.readFully(r11, r12, r5)
            int r5 = r0.atomType
            if (r5 != r10) goto L_0x0245
            r3.OooOoOO(r9)
            int r5 = r3.OooO00o()
            r6 = 1903435808(0x71742020, float:1.2088509E30)
            r9 = 1751476579(0x68656963, float:4.333464E24)
            if (r5 == r9) goto L_0x0223
            if (r5 == r6) goto L_0x0221
            r5 = 0
            goto L_0x0224
        L_0x0221:
            r5 = 1
            goto L_0x0224
        L_0x0223:
            r5 = 2
        L_0x0224:
            if (r5 == 0) goto L_0x0227
            goto L_0x0242
        L_0x0227:
            r5 = 4
            r3.OooOoo0(r5)
        L_0x022b:
            int r5 = r3.HISPj7KHQ7()
            if (r5 <= 0) goto L_0x0241
            int r5 = r3.OooO00o()
            if (r5 == r9) goto L_0x023d
            if (r5 == r6) goto L_0x023b
            r5 = 0
            goto L_0x023e
        L_0x023b:
            r5 = 1
            goto L_0x023e
        L_0x023d:
            r5 = 2
        L_0x023e:
            if (r5 == 0) goto L_0x022b
            goto L_0x0242
        L_0x0241:
            r5 = 0
        L_0x0242:
            r0.fileType = r5
            goto L_0x026a
        L_0x0245:
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r5 = r0.containerAtoms
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x026a
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r5 = r0.containerAtoms
            java.lang.Object r5 = r5.peek()
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r5 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r5
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r6 = new oOOO0O0O.o0OOoOOO.Wja3o2vx62
            int r9 = r0.atomType
            r6.<init>(r9, r3)
            java.util.ArrayList r3 = r5.DxDJysLV5r
            r3.add(r6)
            goto L_0x026a
        L_0x0262:
            int r3 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r3 >= 0) goto L_0x026c
            int r3 = (int) r5
            r1.skipFully(r3)
        L_0x026a:
            r3 = 0
            goto L_0x0274
        L_0x026c:
            long r9 = r33.getPosition()
            long r9 = r9 + r5
            r2.HISPj7KHQ7 = r9
            r3 = 1
        L_0x0274:
            r0.BsUTWEAMAI(r7)
            if (r3 == 0) goto L_0x0280
            int r3 = r0.parserState
            r5 = 2
            if (r3 == r5) goto L_0x0280
            r3 = 1
            return r3
        L_0x0280:
            r3 = 1
            r6 = r3
            r4 = 0
            goto L_0x0008
        L_0x0285:
            r3 = r6
            r4 = 7
            int r5 = r0.atomHeaderBytesRead
            if (r5 != 0) goto L_0x02f7
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.atomHeader
            byte[] r5 = r5.DxDJysLV5r()
            r6 = 0
            boolean r5 = r1.readFully(r5, r6, r9, r3)
            if (r5 != 0) goto L_0x02df
            int r1 = r0.fileType
            r2 = 2
            if (r1 != r2) goto L_0x02dd
            int r1 = r0.flags
            r1 = r1 & r2
            if (r1 == 0) goto L_0x02dd
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r0.extractorOutput
            r2 = 4
            oOOO0O0O.o0OOo0oO.OooOoO0 r1 = r1.track(r6, r2)
            com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata r2 = r0.motionPhotoMetadata
            if (r2 != 0) goto L_0x02af
            r11 = 0
            goto L_0x02b9
        L_0x02af:
            com.google.android.exoplayer2.metadata.Metadata r11 = new com.google.android.exoplayer2.metadata.Metadata
            r3 = 1
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r3 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r3]
            r3[r6] = r2
            r11.<init>((com.google.android.exoplayer2.metadata.Metadata.Entry[]) r3)
        L_0x02b9:
            oOOO0O0O.o0OOo0O.OooOooo r2 = new oOOO0O0O.o0OOo0O.OooOooo
            r2.<init>()
            r2.Oooo0oO(r11)
            oOOO0O0O.o0OOo0O.Oooo000 r3 = new oOOO0O0O.o0OOo0O.Oooo000
            r3.<init>(r2)
            r1.Wja3o2vx62(r3)
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r0.extractorOutput
            r1.endTracks()
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOo0 r2 = new oOOO0O0O.o0OOo0oO.OooOo0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r3)
            r1.BsUTWEAMAI(r2)
        L_0x02dd:
            r1 = -1
            return r1
        L_0x02df:
            r0.atomHeaderBytesRead = r9
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.atomHeader
            r5 = 0
            r3.OooOoOO(r5)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.atomHeader
            long r5 = r3.OooOOo()
            r0.atomSize = r5
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.atomHeader
            int r3 = r3.OooO00o()
            r0.atomType = r3
        L_0x02f7:
            long r5 = r0.atomSize
            r7 = 1
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x0316
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.atomHeader
            byte[] r3 = r3.DxDJysLV5r()
            r1.readFully(r3, r9, r9)
            int r3 = r0.atomHeaderBytesRead
            int r3 = r3 + r9
            r0.atomHeaderBytesRead = r3
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.atomHeader
            long r5 = r3.OooOo0()
            r0.atomSize = r5
            goto L_0x033f
        L_0x0316:
            int r3 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r3 != 0) goto L_0x033f
            long r5 = r33.getLength()
            r7 = -1
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x0330
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r3 = r0.containerAtoms
            java.lang.Object r3 = r3.peek()
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r3 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r3
            if (r3 == 0) goto L_0x0330
            long r5 = r3.eyd3OXAZgV
        L_0x0330:
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x033f
            long r7 = r33.getPosition()
            long r5 = r5 - r7
            int r3 = r0.atomHeaderBytesRead
            long r7 = (long) r3
            long r5 = r5 + r7
            r0.atomSize = r5
        L_0x033f:
            long r5 = r0.atomSize
            int r3 = r0.atomHeaderBytesRead
            long r7 = (long) r3
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x0493
            int r5 = r0.atomType
            r6 = 1751411826(0x68646c72, float:4.3148E24)
            r7 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r8 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r5 == r7) goto L_0x0370
            r7 = 1953653099(0x7472616b, float:7.681346E31)
            if (r5 == r7) goto L_0x0370
            r7 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r5 == r7) goto L_0x0370
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r5 == r7) goto L_0x0370
            r7 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r5 == r7) goto L_0x0370
            r7 = 1701082227(0x65647473, float:6.742798E22)
            if (r5 == r7) goto L_0x0370
            if (r5 != r8) goto L_0x0373
        L_0x0370:
            r3 = 1
            goto L_0x042a
        L_0x0373:
            r7 = 1835296868(0x6d646864, float:4.418049E27)
            if (r5 == r7) goto L_0x03f7
            r7 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r5 == r7) goto L_0x03f7
            if (r5 == r6) goto L_0x03f7
            r6 = 1937011556(0x73747364, float:1.9367383E31)
            if (r5 == r6) goto L_0x03f7
            r6 = 1937011827(0x73747473, float:1.9367711E31)
            if (r5 == r6) goto L_0x03f7
            r6 = 1937011571(0x73747373, float:1.9367401E31)
            if (r5 == r6) goto L_0x03f7
            r6 = 1668576371(0x63747473, float:4.5093966E21)
            if (r5 == r6) goto L_0x03f7
            r6 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r5 == r6) goto L_0x03f7
            r6 = 1937011555(0x73747363, float:1.9367382E31)
            if (r5 == r6) goto L_0x03f7
            r6 = 1937011578(0x7374737a, float:1.936741E31)
            if (r5 == r6) goto L_0x03f7
            r6 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r5 == r6) goto L_0x03f7
            r6 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r5 == r6) goto L_0x03f7
            r6 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r5 == r6) goto L_0x03f7
            r6 = 1953196132(0x746b6864, float:7.46037E31)
            if (r5 == r6) goto L_0x03f7
            if (r5 == r10) goto L_0x03f7
            r6 = 1969517665(0x75647461, float:2.8960062E32)
            if (r5 == r6) goto L_0x03f7
            r6 = 1801812339(0x6b657973, float:2.7741754E26)
            if (r5 == r6) goto L_0x03f7
            r6 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r5 != r6) goto L_0x03c8
            goto L_0x03f7
        L_0x03c8:
            long r5 = r33.getPosition()
            int r3 = r0.atomHeaderBytesRead
            long r7 = (long) r3
            long r12 = r5 - r7
            int r3 = r0.atomType
            r5 = 1836086884(0x6d707664, float:4.6512205E27)
            if (r3 != r5) goto L_0x03ed
            com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata r3 = new com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata
            long r16 = r12 + r7
            long r5 = r0.atomSize
            long r18 = r5 - r7
            r10 = 0
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = r3
            r9.<init>(r10, r12, r14, r16, r18)
            r0.motionPhotoMetadata = r3
        L_0x03ed:
            r3 = 0
            r0.atomData = r3
            r3 = 1
            r0.parserState = r3
        L_0x03f3:
            r5 = 0
            r8 = 4
            goto L_0x048f
        L_0x03f7:
            if (r3 != r9) goto L_0x03fb
            r3 = 1
            goto L_0x03fc
        L_0x03fb:
            r3 = 0
        L_0x03fc:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r3)
            long r5 = r0.atomSize
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 > 0) goto L_0x040a
            r3 = 1
            goto L_0x040b
        L_0x040a:
            r3 = 0
        L_0x040b:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            long r5 = r0.atomSize
            int r5 = (int) r5
            r3.<init>((int) r5)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.atomHeader
            byte[] r5 = r5.DxDJysLV5r()
            byte[] r6 = r3.DxDJysLV5r()
            r7 = 0
            java.lang.System.arraycopy(r5, r7, r6, r7, r9)
            r0.atomData = r3
            r3 = 1
            r0.parserState = r3
            goto L_0x03f3
        L_0x042a:
            long r10 = r33.getPosition()
            long r12 = r0.atomSize
            long r10 = r10 + r12
            int r5 = r0.atomHeaderBytesRead
            long r14 = (long) r5
            long r10 = r10 - r14
            int r5 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r5 == 0) goto L_0x046f
            int r5 = r0.atomType
            if (r5 != r8) goto L_0x046f
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.scratch
            r5.OooOo(r9)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.scratch
            byte[] r5 = r5.DxDJysLV5r()
            r7 = 0
            r1.peekFully(r5, r7, r9)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.scratch
            int r7 = oOOO0O0O.o0OOoOOO.C4401OyIbF7L6XB.HISPj7KHQ7
            int r7 = r5.BsUTWEAMAI()
            r8 = 4
            r5.OooOoo0(r8)
            int r9 = r5.OooO00o()
            if (r9 == r6) goto L_0x045f
            int r7 = r7 + r8
        L_0x045f:
            r5.OooOoOO(r7)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.scratch
            int r5 = r5.BsUTWEAMAI()
            r1.skipFully(r5)
            r33.resetPeekPosition()
            goto L_0x0470
        L_0x046f:
            r8 = 4
        L_0x0470:
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r5 = r0.containerAtoms
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r6 = new oOOO0O0O.o0OOoOOO.HISPj7KHQ7
            int r7 = r0.atomType
            r6.<init>(r7, r10)
            r5.push(r6)
            long r5 = r0.atomSize
            int r7 = r0.atomHeaderBytesRead
            long r12 = (long) r7
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 != 0) goto L_0x048a
            r0.BsUTWEAMAI(r10)
            r5 = 0
            goto L_0x048f
        L_0x048a:
            r5 = 0
            r0.parserState = r5
            r0.atomHeaderBytesRead = r5
        L_0x048f:
            r6 = r3
            r4 = r5
            goto L_0x0008
        L_0x0493:
            java.lang.String r1 = "Atom size less than header length (unsupported)."
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOOO.C4393OooO0oO.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int[] iArr;
        long j6;
        int HISPj7KHQ7;
        C4393OooO0oO oooO0oO = this;
        long j7 = j;
        C4391OooO0o[] oooO0oArr = oooO0oO.tracks;
        int length = oooO0oArr.length;
        C4334OooOo0o oooOo0o = C4334OooOo0o.eyd3OXAZgV;
        if (length == 0) {
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        int i = oooO0oO.firstVideoTrackIndex;
        boolean z2 = false;
        if (i != -1) {
            C4400OooOOOO oooOOOO = oooO0oArr[i].Wja3o2vx62;
            int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(oooOOOO.R7N8DF4OVS, j7, false);
            while (true) {
                if (R7N8DF4OVS < 0) {
                    R7N8DF4OVS = -1;
                    break;
                } else if ((oooOOOO.cWbN6pumKk[R7N8DF4OVS] & 1) != 0) {
                    break;
                } else {
                    R7N8DF4OVS--;
                }
            }
            if (R7N8DF4OVS == -1) {
                R7N8DF4OVS = oooOOOO.HISPj7KHQ7(j7);
            }
            if (R7N8DF4OVS == -1) {
                return new C4332OooOo00(oooOo0o, oooOo0o);
            }
            long[] jArr = oooOOOO.R7N8DF4OVS;
            long j8 = jArr[R7N8DF4OVS];
            long[] jArr2 = oooOOOO.eyd3OXAZgV;
            j2 = jArr2[R7N8DF4OVS];
            if (j8 >= j7 || R7N8DF4OVS >= oooOOOO.Wja3o2vx62 - 1 || (HISPj7KHQ7 = oooOOOO.HISPj7KHQ7(j7)) == -1 || HISPj7KHQ7 == R7N8DF4OVS) {
                j6 = C.TIME_UNSET;
                j3 = -1;
            } else {
                j6 = jArr[HISPj7KHQ7];
                j3 = jArr2[HISPj7KHQ7];
            }
            j4 = j6;
            j7 = j8;
        } else {
            j2 = Long.MAX_VALUE;
            j4 = C.TIME_UNSET;
            j3 = -1;
        }
        int i2 = 0;
        long j9 = j2;
        while (true) {
            C4391OooO0o[] oooO0oArr2 = oooO0oO.tracks;
            if (i2 >= oooO0oArr2.length) {
                break;
            }
            if (i2 != oooO0oO.firstVideoTrackIndex) {
                C4400OooOOOO oooOOOO2 = oooO0oArr2[i2].Wja3o2vx62;
                int R7N8DF4OVS2 = C4650Oooo0o0.R7N8DF4OVS(oooOOOO2.R7N8DF4OVS, j7, z2);
                while (true) {
                    iArr = oooOOOO2.cWbN6pumKk;
                    if (R7N8DF4OVS2 < 0) {
                        R7N8DF4OVS2 = -1;
                        break;
                    } else if ((iArr[R7N8DF4OVS2] & 1) != 0) {
                        break;
                    } else {
                        R7N8DF4OVS2--;
                    }
                }
                if (R7N8DF4OVS2 == -1) {
                    R7N8DF4OVS2 = oooOOOO2.HISPj7KHQ7(j7);
                }
                long[] jArr3 = oooOOOO2.eyd3OXAZgV;
                if (R7N8DF4OVS2 == -1) {
                    j5 = j7;
                } else {
                    j5 = j7;
                    j9 = Math.min(jArr3[R7N8DF4OVS2], j9);
                }
                if (j4 != C.TIME_UNSET) {
                    z = false;
                    int R7N8DF4OVS3 = C4650Oooo0o0.R7N8DF4OVS(oooOOOO2.R7N8DF4OVS, j4, false);
                    while (true) {
                        if (R7N8DF4OVS3 < 0) {
                            R7N8DF4OVS3 = -1;
                            break;
                        } else if ((iArr[R7N8DF4OVS3] & 1) != 0) {
                            break;
                        } else {
                            R7N8DF4OVS3--;
                        }
                    }
                    if (R7N8DF4OVS3 == -1) {
                        R7N8DF4OVS3 = oooOOOO2.HISPj7KHQ7(j4);
                    }
                    if (R7N8DF4OVS3 != -1) {
                        j3 = Math.min(jArr3[R7N8DF4OVS3], j3);
                    }
                } else {
                    z = false;
                }
            } else {
                j5 = j7;
                z = z2;
            }
            i2++;
            oooO0oO = this;
            z2 = z;
            j7 = j5;
        }
        long j10 = j7;
        C4334OooOo0o oooOo0o2 = new C4334OooOo0o(j7, j9);
        return j4 == C.TIME_UNSET ? new C4332OooOo00(oooOo0o2, oooOo0o2) : new C4332OooOo00(oooOo0o2, new C4334OooOo0o(j4, j3));
    }

    public final boolean isSeekable() {
        return true;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.containerAtoms.clear();
        this.atomHeaderBytesRead = 0;
        this.sampleTrackIndex = -1;
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        if (j != 0) {
            for (C4391OooO0o oooO0o : this.tracks) {
                C4400OooOOOO oooOOOO = oooO0o.Wja3o2vx62;
                int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(oooOOOO.R7N8DF4OVS, j2, false);
                while (true) {
                    if (R7N8DF4OVS < 0) {
                        R7N8DF4OVS = -1;
                        break;
                    } else if ((oooOOOO.cWbN6pumKk[R7N8DF4OVS] & 1) != 0) {
                        break;
                    } else {
                        R7N8DF4OVS--;
                    }
                }
                if (R7N8DF4OVS == -1) {
                    R7N8DF4OVS = oooOOOO.HISPj7KHQ7(j2);
                }
                oooO0o.BsUTWEAMAI = R7N8DF4OVS;
                C4335OooOoO oooOoO = oooO0o.DxDJysLV5r;
                if (oooOoO != null) {
                    oooOoO.Wja3o2vx62();
                }
            }
        } else if (this.parserState != 3) {
            this.parserState = 0;
            this.atomHeaderBytesRead = 0;
        } else {
            this.sefReader.Wja3o2vx62();
            this.slowMotionMetadataEntries.clear();
        }
    }
}
