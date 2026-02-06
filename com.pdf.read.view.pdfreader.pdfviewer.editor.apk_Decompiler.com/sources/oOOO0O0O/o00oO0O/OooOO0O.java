package oOOO0O0O.o00OO0O;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.C2207Oooo0oo;
import oOOO0O0O.o00O0OoO.C2209OoooO0;
import oOOO0O0O.o00O0OoO.Oooo0;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.o00OO0o.C2267OooOO0;
import oOOO0O0O.oOO00O.DxDJysLV5r;

public final class OooOO0O implements C2185OooOOOo, C2203Oooo0OO {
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
    private C1913OooOOOo atomData;
    private final C1913OooOOOo atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final ArrayDeque<HISPj7KHQ7> containerAtoms;
    private long durationUs;
    private C2186OooOOo extractorOutput;
    private int fileType;
    private int firstVideoTrackIndex;
    private final int flags;
    private ImmutableList<C2207Oooo0oo> lastSniffFailures = ImmutableList.of();
    private MotionPhotoMetadata motionPhotoMetadata;
    private final C1913OooOOOo nalLength;
    private final C1913OooOOOo nalStartCode;
    private int parserState;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleTrackIndex;
    private final C1913OooOOOo scratch;
    private boolean seenFtypAtom;
    private final OooOOO sefReader;
    private final List<Metadata.Entry> slowMotionMetadataEntries;
    private final C2263OooO0o subtitleParserFactory;
    private OooOO0[] tracks;

    public OooOO0O(int i, C2263OooO0o oooO0o) {
        this.subtitleParserFactory = oooO0o;
        this.flags = i;
        this.parserState = (i & 4) != 0 ? 3 : 0;
        this.sefReader = new OooOOO();
        this.slowMotionMetadataEntries = new ArrayList();
        this.atomHeader = new C1913OooOOOo(16);
        this.containerAtoms = new ArrayDeque<>();
        this.nalStartCode = new C1913OooOOOo(DxDJysLV5r.HISPj7KHQ7);
        this.nalLength = new C1913OooOOOo(4);
        this.scratch = new C1913OooOOOo();
        this.sampleTrackIndex = -1;
        this.extractorOutput = C2186OooOOo.OooO0OO;
        this.tracks = new OooOO0[0];
    }

    public final ImmutableList BsUTWEAMAI() {
        return this.lastSniffFailures;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        C2207Oooo0oo Wja3o2vx62 = OooOOOO.Wja3o2vx62(oooOOo0, false, (this.flags & 2) != 0);
        this.lastSniffFailures = Wja3o2vx62 != null ? ImmutableList.of(Wja3o2vx62) : ImmutableList.of();
        return Wja3o2vx62 == null;
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: boolean} */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x035b, code lost:
        r2 = null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x02e9  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x0559  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x055b  */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x0583  */
    /* JADX WARNING: Removed duplicated region for block: B:340:0x06f7 A[LOOP:13: B:338:0x06f4->B:340:0x06f7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x0713  */
    /* JADX WARNING: Removed duplicated region for block: B:377:0x02ec A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:395:0x06d5 A[EDGE_INSN: B:395:0x06d5->B:337:0x06d5 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(long r28) {
        /*
            r27 = this;
            r1 = r27
            r0 = 4
            r4 = 0
            r5 = 1
        L_0x0005:
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r6 = r1.containerAtoms
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x0781
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r6 = r1.containerAtoms
            java.lang.Object r6 = r6.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r6 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r6
            long r8 = r6.eyd3OXAZgV
            int r6 = (r8 > r28 ? 1 : (r8 == r28 ? 0 : -1))
            if (r6 != 0) goto L_0x0781
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r6 = r1.containerAtoms
            java.lang.Object r6 = r6.pop()
            r8 = r6
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r8 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r8
            int r6 = r8.Wja3o2vx62
            r9 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r6 != r9) goto L_0x0766
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r9 = r1.fileType
            if (r9 != r5) goto L_0x0036
            r14 = r5
            goto L_0x0037
        L_0x0036:
            r14 = r4
        L_0x0037:
            oOOO0O0O.o00O0OoO.OooOoOO r15 = new oOOO0O0O.o00O0OoO.OooOoOO
            r15.<init>()
            r9 = 1969517665(0x75647461, float:2.8960062E32)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r9 = r8.R7N8DF4OVS(r9)
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            r7 = 1835365473(0x6d657461, float:4.4382975E27)
            r2 = 8
            if (r9 == 0) goto L_0x044c
            int r17 = oOOO0O0O.o00OO0O.OooO0O0.HISPj7KHQ7
            oOOO0O0O.o00O00O.OooOOOo r9 = r9.eyd3OXAZgV
            r9.OooOooO(r2)
            androidx.media3.common.Metadata r11 = new androidx.media3.common.Metadata
            androidx.media3.common.Metadata$Entry[] r3 = new androidx.media3.common.Metadata.Entry[r4]
            r11.<init>((androidx.media3.common.Metadata.Entry[]) r3)
        L_0x005e:
            int r3 = r9.HISPj7KHQ7()
            if (r3 < r2) goto L_0x0441
            int r3 = r9.BsUTWEAMAI()
            int r18 = r9.OooO0OO()
            int r4 = r9.OooO0OO()
            if (r4 != r7) goto L_0x032e
            r9.OooOooO(r3)
            int r4 = r3 + r18
            r9.OooOooo(r2)
            int r19 = r9.BsUTWEAMAI()
            r9.OooOooo(r0)
            int r7 = r9.OooO0OO()
            if (r7 == r10) goto L_0x0089
            int r19 = r19 + 4
        L_0x0089:
            r7 = r19
            r9.OooOooO(r7)
        L_0x008e:
            int r7 = r9.BsUTWEAMAI()
            if (r7 >= r4) goto L_0x0323
            int r7 = r9.BsUTWEAMAI()
            int r19 = r9.OooO0OO()
            int r10 = r9.OooO0OO()
            if (r10 != r12) goto L_0x030d
            r9.OooOooO(r7)
            int r7 = r7 + r19
            r9.OooOooo(r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x00af:
            int r10 = r9.BsUTWEAMAI()
            if (r10 >= r7) goto L_0x02fd
            java.lang.String r10 = "Skipped unknown metadata entry: "
            int r19 = r9.BsUTWEAMAI()
            int r21 = r9.OooO0OO()
            int r12 = r21 + r19
            int r2 = r9.OooO0OO()
            int r0 = r2 >> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            r13 = 169(0xa9, float:2.37E-43)
            java.lang.String r5 = "MetadataUtil"
            r19 = r7
            java.lang.String r7 = "TCON"
            if (r0 == r13) goto L_0x00d7
            r13 = 253(0xfd, float:3.55E-43)
            if (r0 != r13) goto L_0x00dc
        L_0x00d7:
            r26 = r6
            r6 = -1
            goto L_0x0246
        L_0x00dc:
            r0 = 1735291493(0x676e7265, float:1.1260334E24)
            if (r2 != r0) goto L_0x0107
            int r0 = oOOO0O0O.o00OO0O.OooO.DxDJysLV5r(r9)     // Catch:{ all -> 0x0114 }
            r2 = 1
            int r0 = r0 - r2
            java.lang.String r0 = oOOO0O0O.o00O.DxDJysLV5r.HISPj7KHQ7(r0)     // Catch:{ all -> 0x0114 }
            if (r0 == 0) goto L_0x00f8
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = new androidx.media3.extractor.metadata.id3.TextInformationFrame     // Catch:{ all -> 0x0114 }
            com.google.common.collect.ImmutableList r0 = com.google.common.collect.ImmutableList.of(r0)     // Catch:{ all -> 0x0114 }
            r13 = 0
            r2.<init>(r7, r13, r0)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x00f8:
            r13 = 0
            java.lang.String r0 = "Failed to parse standard genre code"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r5, r0)     // Catch:{ all -> 0x0114 }
            r2 = r13
        L_0x00ff:
            r9.OooOooO(r12)
            r26 = r6
            r6 = -1
            goto L_0x02e7
        L_0x0107:
            r13 = 0
            r0 = 1684632427(0x6469736b, float:1.7225632E22)
            if (r2 != r0) goto L_0x0117
            java.lang.String r0 = "TPOS"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.eyd3OXAZgV(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0114:
            r0 = move-exception
            goto L_0x02f9
        L_0x0117:
            r0 = 1953655662(0x74726b6e, float:7.6825853E31)
            if (r2 != r0) goto L_0x0123
            java.lang.String r0 = "TRCK"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.eyd3OXAZgV(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0123:
            r0 = 1953329263(0x746d706f, float:7.5247484E31)
            if (r2 != r0) goto L_0x0131
            java.lang.String r0 = "TBPM"
            r5 = 1
            r7 = 0
            androidx.media3.extractor.metadata.id3.Id3Frame r2 = oOOO0O0O.o00OO0O.OooO.BsUTWEAMAI(r2, r0, r9, r5, r7)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0131:
            r0 = 1668311404(0x6370696c, float:4.434815E21)
            if (r2 != r0) goto L_0x013e
            java.lang.String r0 = "TCMP"
            r5 = 1
            androidx.media3.extractor.metadata.id3.Id3Frame r2 = oOOO0O0O.o00OO0O.OooO.BsUTWEAMAI(r2, r0, r9, r5, r5)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x013e:
            r0 = 1668249202(0x636f7672, float:4.4173067E21)
            if (r2 != r0) goto L_0x0148
            androidx.media3.extractor.metadata.id3.ApicFrame r2 = oOOO0O0O.o00OO0O.OooO.Wja3o2vx62(r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0148:
            r0 = 1631670868(0x61415254, float:2.2288462E20)
            if (r2 != r0) goto L_0x0154
            java.lang.String r0 = "TPE2"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0154:
            r0 = 1936682605(0x736f6e6d, float:1.8969706E31)
            if (r2 != r0) goto L_0x0160
            java.lang.String r0 = "TSOT"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0160:
            r0 = 1936679276(0x736f616c, float:1.8965681E31)
            if (r2 != r0) goto L_0x016c
            java.lang.String r0 = "TSOA"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x016c:
            r0 = 1936679282(0x736f6172, float:1.8965689E31)
            if (r2 != r0) goto L_0x0178
            java.lang.String r0 = "TSOP"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0178:
            r0 = 1936679265(0x736f6161, float:1.8965668E31)
            if (r2 != r0) goto L_0x0185
            java.lang.String r0 = "TSO2"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0185:
            r0 = 1936679791(0x736f636f, float:1.8966304E31)
            if (r2 != r0) goto L_0x0192
            java.lang.String r0 = "TSOC"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x0192:
            r0 = 1920233063(0x72746e67, float:4.84146E30)
            if (r2 != r0) goto L_0x01a0
            java.lang.String r0 = "ITUNESADVISORY"
            r5 = 0
            androidx.media3.extractor.metadata.id3.Id3Frame r2 = oOOO0O0O.o00OO0O.OooO.BsUTWEAMAI(r2, r0, r9, r5, r5)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x01a0:
            r0 = 1885823344(0x70676170, float:2.8643533E29)
            if (r2 != r0) goto L_0x01af
            java.lang.String r0 = "ITUNESGAPLESS"
            r5 = 1
            r7 = 0
            androidx.media3.extractor.metadata.id3.Id3Frame r2 = oOOO0O0O.o00OO0O.OooO.BsUTWEAMAI(r2, r0, r9, r7, r5)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x01af:
            r0 = 1936683886(0x736f736e, float:1.8971255E31)
            if (r2 != r0) goto L_0x01bc
            java.lang.String r0 = "TVSHOWSORT"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x01bc:
            r0 = 1953919848(0x74767368, float:7.810338E31)
            if (r2 != r0) goto L_0x01c9
            java.lang.String r0 = "TVSHOW"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x00ff
        L_0x01c9:
            r0 = 757935405(0x2d2d2d2d, float:9.8439425E-12)
            if (r2 != r0) goto L_0x0241
            r0 = r13
            r2 = r0
            r5 = -1
            r7 = -1
        L_0x01d2:
            int r10 = r9.BsUTWEAMAI()     // Catch:{ all -> 0x0114 }
            if (r10 >= r12) goto L_0x021c
            int r10 = r9.BsUTWEAMAI()     // Catch:{ all -> 0x0114 }
            int r23 = r9.OooO0OO()     // Catch:{ all -> 0x0114 }
            int r13 = r9.OooO0OO()     // Catch:{ all -> 0x0114 }
            r25 = r10
            r10 = 4
            r9.OooOooo(r10)     // Catch:{ all -> 0x0114 }
            r10 = 1835360622(0x6d65616e, float:4.4368658E27)
            if (r13 != r10) goto L_0x01fa
            r10 = 12
            int r0 = r23 + -12
            java.lang.String r0 = r9.OooOOO(r0)     // Catch:{ all -> 0x0114 }
            r26 = r6
            goto L_0x0218
        L_0x01fa:
            r26 = r6
            r10 = 12
            r6 = 1851878757(0x6e616d65, float:1.7441594E28)
            if (r13 != r6) goto L_0x020a
            int r2 = r23 + -12
            java.lang.String r2 = r9.OooOOO(r2)     // Catch:{ all -> 0x0114 }
            goto L_0x0218
        L_0x020a:
            r6 = 1684108385(0x64617461, float:1.6635614E22)
            if (r13 != r6) goto L_0x0213
            r7 = r23
            r5 = r25
        L_0x0213:
            int r6 = r23 + -12
            r9.OooOooo(r6)     // Catch:{ all -> 0x0114 }
        L_0x0218:
            r6 = r26
            r13 = 0
            goto L_0x01d2
        L_0x021c:
            r26 = r6
            if (r0 == 0) goto L_0x023a
            if (r2 == 0) goto L_0x023a
            r6 = -1
            if (r5 != r6) goto L_0x0226
            goto L_0x023b
        L_0x0226:
            r9.OooOooO(r5)     // Catch:{ all -> 0x0114 }
            r5 = 16
            r9.OooOooo(r5)     // Catch:{ all -> 0x0114 }
            int r7 = r7 - r5
            java.lang.String r5 = r9.OooOOO(r7)     // Catch:{ all -> 0x0114 }
            androidx.media3.extractor.metadata.id3.InternalFrame r7 = new androidx.media3.extractor.metadata.id3.InternalFrame     // Catch:{ all -> 0x0114 }
            r7.<init>(r0, r2, r5)     // Catch:{ all -> 0x0114 }
            r2 = r7
            goto L_0x023c
        L_0x023a:
            r6 = -1
        L_0x023b:
            r2 = 0
        L_0x023c:
            r9.OooOooO(r12)
            goto L_0x02e7
        L_0x0241:
            r26 = r6
            r6 = -1
            goto L_0x02bf
        L_0x0246:
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r0 & r2
            r13 = 6516084(0x636d74, float:9.130979E-39)
            if (r0 != r13) goto L_0x0254
            androidx.media3.extractor.metadata.id3.CommentFrame r2 = oOOO0O0O.o00OO0O.OooO.HISPj7KHQ7(r2, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x0254:
            r13 = 7233901(0x6e616d, float:1.0136854E-38)
            if (r0 == r13) goto L_0x02df
            r13 = 7631467(0x74726b, float:1.0693963E-38)
            if (r0 != r13) goto L_0x0260
            goto L_0x02df
        L_0x0260:
            r13 = 6516589(0x636f6d, float:9.131686E-39)
            if (r0 == r13) goto L_0x02d7
            r13 = 7828084(0x777274, float:1.0969482E-38)
            if (r0 != r13) goto L_0x026c
            goto L_0x02d7
        L_0x026c:
            r13 = 6578553(0x646179, float:9.218516E-39)
            if (r0 != r13) goto L_0x0278
            java.lang.String r0 = "TDRC"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x0278:
            r13 = 4280916(0x415254, float:5.998841E-39)
            if (r0 != r13) goto L_0x0284
            java.lang.String r0 = "TPE1"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x0284:
            r13 = 7630703(0x746f6f, float:1.0692892E-38)
            if (r0 != r13) goto L_0x0290
            java.lang.String r0 = "TSSE"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x0290:
            r13 = 6384738(0x616c62, float:8.946924E-39)
            if (r0 != r13) goto L_0x029c
            java.lang.String r0 = "TALB"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x029c:
            r13 = 7108978(0x6c7972, float:9.9618E-39)
            if (r0 != r13) goto L_0x02a8
            java.lang.String r0 = "USLT"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x02a8:
            r13 = 6776174(0x67656e, float:9.495442E-39)
            if (r0 != r13) goto L_0x02b2
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r7, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x02b2:
            r7 = 6779504(0x677270, float:9.500109E-39)
            if (r0 != r7) goto L_0x02bf
            java.lang.String r0 = "TIT1"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x02bf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0114 }
            r0.<init>(r10)     // Catch:{ all -> 0x0114 }
            java.lang.String r2 = oOOO0O0O.o00OO0O.eyd3OXAZgV.HISPj7KHQ7(r2)     // Catch:{ all -> 0x0114 }
            r0.append(r2)     // Catch:{ all -> 0x0114 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0114 }
            oOOO0O0O.o00O00O.OooO.Wja3o2vx62(r5, r0)     // Catch:{ all -> 0x0114 }
            r9.OooOooO(r12)
            r2 = 0
            goto L_0x02e7
        L_0x02d7:
            java.lang.String r0 = "TCOM"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x02df:
            java.lang.String r0 = "TIT2"
            androidx.media3.extractor.metadata.id3.TextInformationFrame r2 = oOOO0O0O.o00OO0O.OooO.R7N8DF4OVS(r2, r0, r9)     // Catch:{ all -> 0x0114 }
            goto L_0x023c
        L_0x02e7:
            if (r2 == 0) goto L_0x02ec
            r4.add(r2)
        L_0x02ec:
            r7 = r19
            r6 = r26
            r0 = 4
            r2 = 8
            r5 = 1
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            goto L_0x00af
        L_0x02f9:
            r9.OooOooO(r12)
            throw r0
        L_0x02fd:
            r26 = r6
            r6 = -1
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x0307
            goto L_0x0326
        L_0x0307:
            androidx.media3.common.Metadata r0 = new androidx.media3.common.Metadata
            r0.<init>((java.util.List) r4)
            goto L_0x0327
        L_0x030d:
            r26 = r6
            r6 = -1
            int r7 = r7 + r19
            r9.OooOooO(r7)
            r6 = r26
            r0 = 4
            r2 = 8
            r5 = 1
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            goto L_0x008e
        L_0x0323:
            r26 = r6
            r6 = -1
        L_0x0326:
            r0 = 0
        L_0x0327:
            androidx.media3.common.Metadata r0 = r11.eyd3OXAZgV(r0)
        L_0x032b:
            r11 = r0
            goto L_0x042a
        L_0x032e:
            r26 = r6
            r6 = -1
            r0 = 1936553057(0x736d7461, float:1.8813092E31)
            if (r4 != r0) goto L_0x03d9
            r9.OooOooO(r3)
            int r0 = r3 + r18
            r2 = 12
            r9.OooOooo(r2)
        L_0x0340:
            int r2 = r9.BsUTWEAMAI()
            if (r2 >= r0) goto L_0x035b
            int r2 = r9.BsUTWEAMAI()
            int r4 = r9.OooO0OO()
            int r5 = r9.OooO0OO()
            r7 = 1935766900(0x73617574, float:1.7862687E31)
            if (r5 != r7) goto L_0x03cd
            r5 = 16
            if (r4 >= r5) goto L_0x035e
        L_0x035b:
            r2 = 0
            goto L_0x03d3
        L_0x035e:
            r2 = 4
            r9.OooOooo(r2)
            r7 = r6
            r2 = 0
            r4 = 0
        L_0x0365:
            r5 = 2
            if (r2 >= r5) goto L_0x037b
            int r5 = r9.OooOOo()
            int r10 = r9.OooOOo()
            if (r5 != 0) goto L_0x0375
            r7 = r10
            r12 = 1
            goto L_0x0379
        L_0x0375:
            r12 = 1
            if (r5 != r12) goto L_0x0379
            r4 = r10
        L_0x0379:
            int r2 = r2 + r12
            goto L_0x0365
        L_0x037b:
            r2 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r5 = 12
            if (r7 != r5) goto L_0x0385
            r0 = 240(0xf0, float:3.36E-43)
            goto L_0x03b8
        L_0x0385:
            r5 = 13
            if (r7 != r5) goto L_0x038c
            r0 = 120(0x78, float:1.68E-43)
            goto L_0x03b8
        L_0x038c:
            r5 = 21
            if (r7 == r5) goto L_0x0392
        L_0x0390:
            r0 = r2
            goto L_0x03b8
        L_0x0392:
            int r5 = r9.HISPj7KHQ7()
            r7 = 8
            if (r5 < r7) goto L_0x0390
            int r5 = r9.BsUTWEAMAI()
            int r5 = r5 + r7
            if (r5 <= r0) goto L_0x03a2
            goto L_0x0390
        L_0x03a2:
            int r0 = r9.OooO0OO()
            int r5 = r9.OooO0OO()
            r7 = 12
            if (r0 < r7) goto L_0x0390
            r0 = 1936877170(0x73726672, float:1.9204921E31)
            if (r5 == r0) goto L_0x03b4
            goto L_0x0390
        L_0x03b4:
            int r0 = r9.OooOOoo()
        L_0x03b8:
            if (r0 != r2) goto L_0x03bb
            goto L_0x035b
        L_0x03bb:
            androidx.media3.common.Metadata r2 = new androidx.media3.common.Metadata
            androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry r5 = new androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry
            float r0 = (float) r0
            r5.<init>(r0, r4)
            r0 = 1
            androidx.media3.common.Metadata$Entry[] r4 = new androidx.media3.common.Metadata.Entry[r0]
            r0 = 0
            r4[r0] = r5
            r2.<init>((androidx.media3.common.Metadata.Entry[]) r4)
            goto L_0x03d3
        L_0x03cd:
            int r2 = r2 + r4
            r9.OooOooO(r2)
            goto L_0x0340
        L_0x03d3:
            androidx.media3.common.Metadata r0 = r11.eyd3OXAZgV(r2)
            goto L_0x032b
        L_0x03d9:
            r0 = -1451722374(0xffffffffa978797a, float:-5.5172426E-14)
            if (r4 != r0) goto L_0x042a
            short r0 = r9.OooOOOO()
            r2 = 2
            r9.OooOooo(r2)
            java.nio.charset.Charset r2 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r0 = r9.OooOOOo(r0, r2)
            r2 = 43
            int r2 = r0.lastIndexOf(r2)
            r4 = 45
            int r4 = r0.lastIndexOf(r4)
            int r2 = java.lang.Math.max(r2, r4)
            r4 = 0
            java.lang.String r5 = r0.substring(r4, r2)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            float r4 = java.lang.Float.parseFloat(r5)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            int r5 = r0.length()     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            r7 = 1
            int r5 = r5 - r7
            java.lang.String r0 = r0.substring(r2, r5)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            androidx.media3.common.Metadata r2 = new androidx.media3.common.Metadata     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            androidx.media3.container.Mp4LocationData r5 = new androidx.media3.container.Mp4LocationData     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            r5.<init>(r4, r0)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            androidx.media3.common.Metadata$Entry[] r0 = new androidx.media3.common.Metadata.Entry[r7]     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            r4 = 0
            r0[r4] = r5     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            r2.<init>((androidx.media3.common.Metadata.Entry[]) r0)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x0423 }
            goto L_0x0424
        L_0x0423:
            r2 = 0
        L_0x0424:
            androidx.media3.common.Metadata r0 = r11.eyd3OXAZgV(r2)
            goto L_0x032b
        L_0x042a:
            int r3 = r3 + r18
            r9.OooOooO(r3)
            r6 = r26
            r0 = 4
            r2 = 8
            r4 = 0
            r5 = 1
            r7 = 1835365473(0x6d657461, float:4.4382975E27)
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            goto L_0x005e
        L_0x0441:
            r26 = r6
            r6 = -1
            r15.Wja3o2vx62(r11)
            r0 = r11
            r2 = 1835365473(0x6d657461, float:4.4382975E27)
            goto L_0x0451
        L_0x044c:
            r26 = r6
            r6 = -1
            r2 = r7
            r0 = 0
        L_0x0451:
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r2 = r8.BsUTWEAMAI(r2)
            if (r2 == 0) goto L_0x0538
            int r3 = oOOO0O0O.o00OO0O.OooO0O0.HISPj7KHQ7
            r3 = 1751411826(0x68646c72, float:4.3148E24)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r3 = r2.R7N8DF4OVS(r3)
            r4 = 1801812339(0x6b657973, float:2.7741754E26)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r4 = r2.R7N8DF4OVS(r4)
            r5 = 1768715124(0x696c7374, float:1.7865732E25)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r2 = r2.R7N8DF4OVS(r5)
            if (r3 == 0) goto L_0x0538
            if (r4 == 0) goto L_0x0538
            if (r2 == 0) goto L_0x0538
            oOOO0O0O.o00O00O.OooOOOo r3 = r3.eyd3OXAZgV
            r5 = 16
            r3.OooOooO(r5)
            int r3 = r3.OooO0OO()
            r5 = 1835299937(0x6d647461, float:4.4189547E27)
            if (r3 == r5) goto L_0x0486
            goto L_0x0538
        L_0x0486:
            oOOO0O0O.o00O00O.OooOOOo r3 = r4.eyd3OXAZgV
            r4 = 12
            r3.OooOooO(r4)
            int r5 = r3.OooO0OO()
            java.lang.String[] r7 = new java.lang.String[r5]
            r9 = 0
        L_0x0494:
            if (r9 >= r5) goto L_0x04ac
            int r10 = r3.OooO0OO()
            r13 = 4
            r3.OooOooo(r13)
            r11 = 8
            int r10 = r10 - r11
            java.nio.charset.Charset r12 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r10 = r3.OooOOOo(r10, r12)
            r7[r9] = r10
            r10 = 1
            int r9 = r9 + r10
            goto L_0x0494
        L_0x04ac:
            r11 = 8
            r13 = 4
            oOOO0O0O.o00O00O.OooOOOo r2 = r2.eyd3OXAZgV
            r2.OooOooO(r11)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x04b9:
            int r9 = r2.HISPj7KHQ7()
            if (r9 <= r11) goto L_0x052b
            int r9 = r2.BsUTWEAMAI()
            int r10 = r2.OooO0OO()
            int r11 = r2.OooO0OO()
            r12 = 1
            int r11 = r11 - r12
            if (r11 < 0) goto L_0x0515
            if (r11 >= r5) goto L_0x0515
            r11 = r7[r11]
            int r12 = r9 + r10
        L_0x04d5:
            int r4 = r2.BsUTWEAMAI()
            if (r4 >= r12) goto L_0x050c
            int r16 = r2.OooO0OO()
            int r6 = r2.OooO0OO()
            r13 = 1684108385(0x64617461, float:1.6635614E22)
            if (r6 != r13) goto L_0x0502
            int r4 = r2.OooO0OO()
            int r6 = r2.OooO0OO()
            r12 = 16
            int r13 = r16 + -16
            byte[] r12 = new byte[r13]
            r19 = r5
            r5 = 0
            r2.OooO00o(r12, r5, r13)
            androidx.media3.container.MdtaMetadataEntry r5 = new androidx.media3.container.MdtaMetadataEntry
            r5.<init>(r11, r12, r6, r4)
            goto L_0x050f
        L_0x0502:
            r19 = r5
            int r4 = r4 + r16
            r2.OooOooO(r4)
            r6 = -1
            r13 = 4
            goto L_0x04d5
        L_0x050c:
            r19 = r5
            r5 = 0
        L_0x050f:
            if (r5 == 0) goto L_0x051e
            r3.add(r5)
            goto L_0x051e
        L_0x0515:
            r19 = r5
            java.lang.String r4 = "Skipped metadata with unknown key index: "
            java.lang.String r5 = "AtomParsers"
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r11, r4, r5)
        L_0x051e:
            int r9 = r9 + r10
            r2.OooOooO(r9)
            r5 = r19
            r4 = 12
            r6 = -1
            r11 = 8
            r13 = 4
            goto L_0x04b9
        L_0x052b:
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto L_0x0532
            goto L_0x0538
        L_0x0532:
            androidx.media3.common.Metadata r2 = new androidx.media3.common.Metadata
            r2.<init>((java.util.List) r3)
            goto L_0x0539
        L_0x0538:
            r2 = 0
        L_0x0539:
            androidx.media3.common.Metadata r3 = new androidx.media3.common.Metadata
            r4 = 1836476516(0x6d766864, float:4.7662196E27)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r4 = r8.R7N8DF4OVS(r4)
            r4.getClass()
            oOOO0O0O.o00O00O.OooOOOo r4 = r4.eyd3OXAZgV
            androidx.media3.container.Mp4TimestampData r4 = oOOO0O0O.o00OO0O.OooO0O0.eyd3OXAZgV(r4)
            r5 = 1
            androidx.media3.common.Metadata$Entry[] r6 = new androidx.media3.common.Metadata.Entry[r5]
            r7 = 0
            r6[r7] = r4
            r3.<init>((androidx.media3.common.Metadata.Entry[]) r6)
            int r4 = r1.flags
            r4 = r4 & r5
            if (r4 == 0) goto L_0x055b
            r13 = 1
            goto L_0x055c
        L_0x055b:
            r13 = 0
        L_0x055c:
            oOOO0O0O.o00O00o0.OooOO0o r4 = new oOOO0O0O.o00O00o0.OooOO0o
            r5 = 6
            r4.<init>(r5)
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12 = 0
            r9 = r15
            r5 = -1
            r6 = 0
            r7 = 4
            r6 = r15
            r15 = r4
            java.util.ArrayList r4 = oOOO0O0O.o00OO0O.OooO0O0.R7N8DF4OVS(r8, r9, r10, r12, r13, r14, r15)
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r13 = r5
            r14 = r8
            r10 = 0
            r11 = 0
        L_0x057b:
            int r12 = r4.size()
            r16 = 0
            if (r10 >= r12) goto L_0x06d5
            java.lang.Object r12 = r4.get(r10)
            oOOO0O0O.o00OO0O.OooOOoo r12 = (oOOO0O0O.o00OO0O.C2253OooOOoo) r12
            int r7 = r12.Wja3o2vx62
            if (r7 != 0) goto L_0x059c
            r19 = r0
            r25 = r2
            r22 = r4
            r0 = r5
            r5 = r6
            r2 = r26
            r4 = 1
            r21 = 8
            goto L_0x06c2
        L_0x059c:
            oOOO0O0O.o00OO0O.OooOOOo r7 = r12.HISPj7KHQ7
            r19 = r6
            long r5 = r7.BsUTWEAMAI
            int r20 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r20 == 0) goto L_0x05a7
            goto L_0x05a9
        L_0x05a7:
            long r5 = r12.SJowARcXwM
        L_0x05a9:
            long r14 = java.lang.Math.max(r14, r5)
            oOOO0O0O.o00OO0O.OooOO0 r8 = new oOOO0O0O.o00OO0O.OooOO0
            oOOO0O0O.o00O0OoO.OooOOo r9 = r1.extractorOutput
            r22 = 1
            int r24 = r11 + 1
            r22 = r4
            int r4 = r7.Wja3o2vx62
            oOOO0O0O.o00O0OoO.OoooO00 r9 = r9.track(r11, r4)
            r8.<init>(r7, r12, r9)
            androidx.media3.common.Wja3o2vx62 r7 = r7.R7N8DF4OVS
            java.lang.String r9 = r7.OooO0o0
            java.lang.String r11 = "audio/true-hd"
            boolean r9 = r11.equals(r9)
            int r11 = r12.BsUTWEAMAI
            if (r9 == 0) goto L_0x05d2
            r9 = 16
            int r11 = r11 * r9
            goto L_0x05d6
        L_0x05d2:
            r9 = 16
            int r11 = r11 + 30
        L_0x05d6:
            oOOO0O0O.o00O000.OooOO0O r9 = new oOOO0O0O.o00O000.OooOO0O
            r9.<init>(r7)
            r9.OoooOOO(r11)
            r11 = 2
            if (r4 != r11) goto L_0x0609
            int r11 = r1.flags
            r21 = 8
            r11 = r11 & 8
            if (r11 == 0) goto L_0x05f5
            r11 = -1
            if (r13 != r11) goto L_0x05ee
            r11 = 1
            goto L_0x05ef
        L_0x05ee:
            r11 = 2
        L_0x05ef:
            int r7 = r7.R7N8DF4OVS
            r7 = r7 | r11
            r9.OooooO0(r7)
        L_0x05f5:
            int r7 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r7 <= 0) goto L_0x0607
            int r7 = r12.Wja3o2vx62
            if (r7 <= 0) goto L_0x0607
            float r7 = (float) r7
            float r5 = (float) r5
            r6 = 1232348160(0x49742400, float:1000000.0)
            float r5 = r5 / r6
            float r7 = r7 / r5
            r9.Oooo0oo(r7)
        L_0x0607:
            r5 = 1
            goto L_0x060c
        L_0x0609:
            r21 = 8
            goto L_0x0607
        L_0x060c:
            if (r4 != r5) goto L_0x0622
            r5 = r19
            int r6 = r5.HISPj7KHQ7
            r7 = -1
            if (r6 == r7) goto L_0x0624
            int r11 = r5.Wja3o2vx62
            if (r11 == r7) goto L_0x0624
            r9.Oooo0o(r6)
            int r6 = r5.Wja3o2vx62
            r9.Oooo0oO(r6)
            goto L_0x0624
        L_0x0622:
            r5 = r19
        L_0x0624:
            java.util.List<androidx.media3.common.Metadata$Entry> r6 = r1.slowMotionMetadataEntries
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x062e
            r6 = 0
            goto L_0x0635
        L_0x062e:
            androidx.media3.common.Metadata r6 = new androidx.media3.common.Metadata
            java.util.List<androidx.media3.common.Metadata$Entry> r7 = r1.slowMotionMetadataEntries
            r6.<init>((java.util.List) r7)
        L_0x0635:
            androidx.media3.common.Metadata[] r6 = new androidx.media3.common.Metadata[]{r6, r0, r3}
            androidx.media3.common.Metadata r7 = new androidx.media3.common.Metadata
            r11 = 0
            androidx.media3.common.Metadata$Entry[] r12 = new androidx.media3.common.Metadata.Entry[r11]
            r7.<init>((androidx.media3.common.Metadata.Entry[]) r12)
            if (r2 == 0) goto L_0x0689
            r11 = 0
        L_0x0644:
            int r12 = r2.cWbN6pumKk()
            if (r11 >= r12) goto L_0x0689
            androidx.media3.common.Metadata$Entry r12 = r2.R7N8DF4OVS(r11)
            r19 = r0
            boolean r0 = r12 instanceof androidx.media3.container.MdtaMetadataEntry
            if (r0 == 0) goto L_0x0680
            androidx.media3.container.MdtaMetadataEntry r12 = (androidx.media3.container.MdtaMetadataEntry) r12
            java.lang.String r0 = r12.o0000OO0
            r25 = r2
            java.lang.String r2 = "com.android.capture.fps"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0674
            r0 = 2
            if (r4 != r0) goto L_0x0672
            r0 = 1
            androidx.media3.common.Metadata$Entry[] r2 = new androidx.media3.common.Metadata.Entry[r0]
            r16 = 0
            r2[r16] = r12
            androidx.media3.common.Metadata r2 = r7.HISPj7KHQ7(r2)
        L_0x0670:
            r7 = r2
            goto L_0x0683
        L_0x0672:
            r0 = 1
            goto L_0x0683
        L_0x0674:
            r0 = 1
            r16 = 0
            androidx.media3.common.Metadata$Entry[] r2 = new androidx.media3.common.Metadata.Entry[r0]
            r2[r16] = r12
            androidx.media3.common.Metadata r2 = r7.HISPj7KHQ7(r2)
            goto L_0x0670
        L_0x0680:
            r25 = r2
            goto L_0x0672
        L_0x0683:
            int r11 = r11 + r0
            r0 = r19
            r2 = r25
            goto L_0x0644
        L_0x0689:
            r19 = r0
            r25 = r2
            r0 = 1
            r2 = 0
        L_0x068f:
            r11 = 3
            if (r2 >= r11) goto L_0x069a
            r11 = r6[r2]
            androidx.media3.common.Metadata r7 = r7.eyd3OXAZgV(r11)
            int r2 = r2 + r0
            goto L_0x068f
        L_0x069a:
            int r0 = r7.cWbN6pumKk()
            if (r0 <= 0) goto L_0x06a3
            r9.OoooOo0(r7)
        L_0x06a3:
            androidx.media3.common.Wja3o2vx62 r0 = new androidx.media3.common.Wja3o2vx62
            r0.<init>(r9)
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r8.eyd3OXAZgV
            r2.Wja3o2vx62(r0)
            r0 = 2
            if (r4 != r0) goto L_0x06ba
            r0 = -1
            if (r13 != r0) goto L_0x06b7
            int r13 = r26.size()
        L_0x06b7:
            r2 = r26
            goto L_0x06bc
        L_0x06ba:
            r0 = -1
            goto L_0x06b7
        L_0x06bc:
            r2.add(r8)
            r11 = r24
            r4 = 1
        L_0x06c2:
            int r10 = r10 + r4
            r26 = r2
            r6 = r5
            r4 = r22
            r2 = r25
            r7 = 4
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r0
            r0 = r19
            goto L_0x057b
        L_0x06d5:
            r0 = r5
            r2 = r26
            r1.firstVideoTrackIndex = r13
            r1.durationUs = r14
            r3 = 0
            oOOO0O0O.o00OO0O.OooOO0[] r4 = new oOOO0O0O.o00OO0O.OooOO0[r3]
            java.lang.Object[] r2 = r2.toArray(r4)
            oOOO0O0O.o00OO0O.OooOO0[] r2 = (oOOO0O0O.o00OO0O.OooOO0[]) r2
            r1.tracks = r2
            int r3 = r2.length
            long[][] r3 = new long[r3][]
            int r4 = r2.length
            int[] r4 = new int[r4]
            int r5 = r2.length
            long[] r5 = new long[r5]
            int r6 = r2.length
            boolean[] r6 = new boolean[r6]
            r7 = 0
        L_0x06f4:
            int r8 = r2.length
            if (r7 >= r8) goto L_0x070f
            r8 = r2[r7]
            oOOO0O0O.o00OO0O.OooOOoo r8 = r8.Wja3o2vx62
            int r8 = r8.Wja3o2vx62
            long[] r8 = new long[r8]
            r3[r7] = r8
            r8 = r2[r7]
            oOOO0O0O.o00OO0O.OooOOoo r8 = r8.Wja3o2vx62
            long[] r8 = r8.R7N8DF4OVS
            r9 = 0
            r10 = r8[r9]
            r5[r7] = r10
            r8 = 1
            int r7 = r7 + r8
            goto L_0x06f4
        L_0x070f:
            r7 = 0
        L_0x0710:
            int r8 = r2.length
            if (r7 >= r8) goto L_0x0750
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r13 = r0
            r9 = r8
            r8 = 0
        L_0x071b:
            int r11 = r2.length
            if (r8 >= r11) goto L_0x072d
            boolean r11 = r6[r8]
            if (r11 != 0) goto L_0x072a
            r11 = r5[r8]
            int r14 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r14 > 0) goto L_0x072a
            r13 = r8
            r9 = r11
        L_0x072a:
            r11 = 1
            int r8 = r8 + r11
            goto L_0x071b
        L_0x072d:
            r11 = 1
            r8 = r4[r13]
            r9 = r3[r13]
            r9[r8] = r16
            r10 = r2[r13]
            oOOO0O0O.o00OO0O.OooOOoo r10 = r10.Wja3o2vx62
            int[] r12 = r10.DxDJysLV5r
            r12 = r12[r8]
            long r14 = (long) r12
            long r16 = r16 + r14
            int r8 = r8 + r11
            r4[r13] = r8
            int r9 = r9.length
            if (r8 >= r9) goto L_0x074c
            long[] r9 = r10.R7N8DF4OVS
            r8 = r9[r8]
            r5[r13] = r8
            goto L_0x0710
        L_0x074c:
            r6[r13] = r11
            int r7 = r7 + r11
            goto L_0x0710
        L_0x0750:
            r11 = 1
            r1.accumulatedSampleSizes = r3
            oOOO0O0O.o00O0OoO.OooOOo r0 = r1.extractorOutput
            r0.endTracks()
            oOOO0O0O.o00O0OoO.OooOOo r0 = r1.extractorOutput
            r0.SJowARcXwM(r1)
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r0 = r1.containerAtoms
            r0.clear()
            r0 = 2
            r1.parserState = r0
            goto L_0x077c
        L_0x0766:
            r11 = r5
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r0 = r1.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x077c
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r0 = r1.containerAtoms
            java.lang.Object r0 = r0.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r0 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r0
            java.util.ArrayList r0 = r0.BsUTWEAMAI
            r0.add(r8)
        L_0x077c:
            r5 = r11
            r0 = 4
            r4 = 0
            goto L_0x0005
        L_0x0781:
            int r0 = r1.parserState
            r2 = 2
            if (r0 == r2) goto L_0x078b
            r0 = 0
            r1.parserState = r0
            r1.atomHeaderBytesRead = r0
        L_0x078b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0O.OooOO0O.SJowARcXwM(long):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:130:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x0290 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(oOOO0O0O.o00O0OoO.C2187OooOOo0 r33, oOOO0O0O.o00O0OoO.C2201Oooo00o r34) {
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
            if (r7 == 0) goto L_0x0297
            r15 = 262144(0x40000, double:1.295163E-318)
            if (r7 == r6) goto L_0x01f1
            if (r7 == r8) goto L_0x0037
            r3 = 3
            if (r7 != r3) goto L_0x0031
            oOOO0O0O.o00OO0O.OooOOO r3 = r0.sefReader
            java.util.List<androidx.media3.common.Metadata$Entry> r5 = r0.slowMotionMetadataEntries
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
            oOOO0O0O.o00OO0O.OooOO0[] r11 = r0.tracks
            int r5 = r11.length
            if (r7 >= r5) goto L_0x009a
            r5 = r11[r7]
            int r11 = r5.BsUTWEAMAI
            oOOO0O0O.o00OO0O.OooOOoo r5 = r5.Wja3o2vx62
            int r8 = r5.Wja3o2vx62
            if (r11 != r8) goto L_0x0062
            goto L_0x0097
        L_0x0062:
            long[] r5 = r5.eyd3OXAZgV
            r28 = r5[r11]
            long[][] r5 = r0.accumulatedSampleSizes
            int r8 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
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
            goto L_0x01f0
        L_0x00b6:
            oOOO0O0O.o00OO0O.OooOO0[] r3 = r0.tracks
            int r5 = r0.sampleTrackIndex
            r3 = r3[r5]
            oOOO0O0O.o00O0OoO.OoooO00 r5 = r3.eyd3OXAZgV
            int r7 = r3.BsUTWEAMAI
            oOOO0O0O.o00OO0O.OooOOoo r8 = r3.Wja3o2vx62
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
            if (r6 < 0) goto L_0x01ed
            int r6 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r6 < 0) goto L_0x00de
            goto L_0x01ed
        L_0x00de:
            oOOO0O0O.o00OO0O.OooOOOo r2 = r3.HISPj7KHQ7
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
            oOOO0O0O.o00O0OoO.OoooO0 r5 = r3.DxDJysLV5r
            if (r4 == 0) goto L_0x015e
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.nalLength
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
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.nalLength
            r9 = 0
            r6.OooOooO(r9)
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.nalLength
            int r6 = r6.OooO0OO()
            if (r6 < 0) goto L_0x013c
            r0.sampleCurrentNalBytesRemaining = r6
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.nalStartCode
            r6.OooOooO(r9)
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.nalStartCode
            r10 = r26
            r12 = 4
            r10.eyd3OXAZgV(r6, r12, r9)
            int r6 = r0.sampleBytesWritten
            int r6 = r6 + r12
            r0.sampleBytesWritten = r6
            int r11 = r11 + r7
        L_0x0139:
            r26 = r10
            goto L_0x0106
        L_0x013c:
            java.lang.String r1 = "Invalid NAL length"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0144:
            r10 = r26
            r9 = 0
            int r6 = r10.DxDJysLV5r(r1, r6, r9)
            int r9 = r0.sampleBytesRead
            int r9 = r9 + r6
            r0.sampleBytesRead = r9
            int r9 = r0.sampleBytesWritten
            int r9 = r9 + r6
            r0.sampleBytesWritten = r9
            int r9 = r0.sampleCurrentNalBytesRemaining
            int r9 = r9 - r6
            r0.sampleCurrentNalBytesRemaining = r9
            goto L_0x0139
        L_0x015b:
            r10 = r26
            goto L_0x01a5
        L_0x015e:
            r10 = r26
            androidx.media3.common.Wja3o2vx62 r2 = r2.R7N8DF4OVS
            java.lang.String r2 = r2.OooO0o0
            java.lang.String r4 = "audio/ac4"
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x0185
            int r2 = r0.sampleBytesWritten
            if (r2 != 0) goto L_0x0182
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            oOOO0O0O.o00O0OoO.C2215R7N8DF4OVS.HISPj7KHQ7(r11, r2)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.scratch
            r4 = 0
            r6 = 7
            r10.eyd3OXAZgV(r2, r6, r4)
            int r2 = r0.sampleBytesWritten
            int r2 = r2 + r6
            r0.sampleBytesWritten = r2
            goto L_0x0183
        L_0x0182:
            r6 = 7
        L_0x0183:
            int r11 = r11 + r6
            goto L_0x018a
        L_0x0185:
            if (r5 == 0) goto L_0x018a
            r5.DxDJysLV5r(r1)
        L_0x018a:
            int r2 = r0.sampleBytesWritten
            if (r2 >= r11) goto L_0x01a5
            int r2 = r11 - r2
            r4 = 0
            int r2 = r10.DxDJysLV5r(r1, r2, r4)
            int r4 = r0.sampleBytesRead
            int r4 = r4 + r2
            r0.sampleBytesRead = r4
            int r4 = r0.sampleBytesWritten
            int r4 = r4 + r2
            r0.sampleBytesWritten = r4
            int r4 = r0.sampleCurrentNalBytesRemaining
            int r4 = r4 - r2
            r0.sampleCurrentNalBytesRemaining = r4
            goto L_0x018a
        L_0x01a5:
            long[] r1 = r8.R7N8DF4OVS
            r1 = r1[r29]
            int[] r4 = r8.cWbN6pumKk
            r4 = r4[r29]
            if (r5 == 0) goto L_0x01cc
            r23 = 0
            r24 = 0
            r17 = r5
            r18 = r10
            r19 = r1
            r21 = r4
            r22 = r11
            r17.eyd3OXAZgV(r18, r19, r21, r22, r23, r24)
            r1 = 1
            int r7 = r29 + 1
            int r1 = r8.Wja3o2vx62
            if (r7 != r1) goto L_0x01db
            r1 = 0
            r5.HISPj7KHQ7(r10, r1)
            goto L_0x01db
        L_0x01cc:
            r22 = 0
            r23 = 0
            r17 = r10
            r18 = r1
            r20 = r4
            r21 = r11
            r17.HISPj7KHQ7(r18, r20, r21, r22, r23)
        L_0x01db:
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
            goto L_0x01f0
        L_0x01ed:
            r2.HISPj7KHQ7 = r4
            r4 = 1
        L_0x01f0:
            return r4
        L_0x01f1:
            r6 = 7
            long r3 = r0.atomSize
            int r5 = r0.atomHeaderBytesRead
            long r7 = (long) r5
            long r3 = r3 - r7
            long r7 = r33.getPosition()
            long r7 = r7 + r3
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.atomData
            if (r5 == 0) goto L_0x0266
            byte[] r11 = r5.DxDJysLV5r()
            int r12 = r0.atomHeaderBytesRead
            int r3 = (int) r3
            r1.readFully(r11, r12, r3)
            int r3 = r0.atomType
            if (r3 != r10) goto L_0x0249
            r3 = 1
            r0.seenFtypAtom = r3
            r5.OooOooO(r9)
            int r3 = r5.OooO0OO()
            r4 = 1903435808(0x71742020, float:1.2088509E30)
            r9 = 1751476579(0x68656963, float:4.333464E24)
            if (r3 == r9) goto L_0x0227
            if (r3 == r4) goto L_0x0225
            r3 = 0
            goto L_0x0228
        L_0x0225:
            r3 = 1
            goto L_0x0228
        L_0x0227:
            r3 = 2
        L_0x0228:
            if (r3 == 0) goto L_0x022b
            goto L_0x0246
        L_0x022b:
            r3 = 4
            r5.OooOooo(r3)
        L_0x022f:
            int r3 = r5.HISPj7KHQ7()
            if (r3 <= 0) goto L_0x0245
            int r3 = r5.OooO0OO()
            if (r3 == r9) goto L_0x0241
            if (r3 == r4) goto L_0x023f
            r3 = 0
            goto L_0x0242
        L_0x023f:
            r3 = 1
            goto L_0x0242
        L_0x0241:
            r3 = 2
        L_0x0242:
            if (r3 == 0) goto L_0x022f
            goto L_0x0246
        L_0x0245:
            r3 = 0
        L_0x0246:
            r0.fileType = r3
            goto L_0x027c
        L_0x0249:
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r3 = r0.containerAtoms
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x027c
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r3 = r0.containerAtoms
            java.lang.Object r3 = r3.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r3 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r3
            oOOO0O0O.o00OO0O.Wja3o2vx62 r4 = new oOOO0O0O.o00OO0O.Wja3o2vx62
            int r9 = r0.atomType
            r4.<init>(r9, r5)
            java.util.ArrayList r3 = r3.DxDJysLV5r
            r3.add(r4)
            goto L_0x027c
        L_0x0266:
            boolean r5 = r0.seenFtypAtom
            if (r5 != 0) goto L_0x0274
            int r5 = r0.atomType
            r9 = 1835295092(0x6d646174, float:4.4175247E27)
            if (r5 != r9) goto L_0x0274
            r5 = 1
            r0.fileType = r5
        L_0x0274:
            int r5 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r5 >= 0) goto L_0x027e
            int r3 = (int) r3
            r1.skipFully(r3)
        L_0x027c:
            r3 = 0
            goto L_0x0286
        L_0x027e:
            long r9 = r33.getPosition()
            long r9 = r9 + r3
            r2.HISPj7KHQ7 = r9
            r3 = 1
        L_0x0286:
            r0.SJowARcXwM(r7)
            if (r3 == 0) goto L_0x0292
            int r3 = r0.parserState
            r4 = 2
            if (r3 == r4) goto L_0x0292
            r3 = 1
            return r3
        L_0x0292:
            r3 = 1
            r6 = r3
            r4 = 0
            goto L_0x0008
        L_0x0297:
            r3 = r6
            r6 = 7
            int r4 = r0.atomHeaderBytesRead
            if (r4 != 0) goto L_0x0309
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.atomHeader
            byte[] r4 = r4.DxDJysLV5r()
            r5 = 0
            boolean r4 = r1.readFully(r4, r5, r9, r3)
            if (r4 != 0) goto L_0x02f1
            int r1 = r0.fileType
            r2 = 2
            if (r1 != r2) goto L_0x02ef
            int r1 = r0.flags
            r1 = r1 & r2
            if (r1 == 0) goto L_0x02ef
            oOOO0O0O.o00O0OoO.OooOOo r1 = r0.extractorOutput
            r2 = 4
            oOOO0O0O.o00O0OoO.OoooO00 r1 = r1.track(r5, r2)
            androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata r2 = r0.motionPhotoMetadata
            if (r2 != 0) goto L_0x02c1
            r11 = 0
            goto L_0x02cb
        L_0x02c1:
            androidx.media3.common.Metadata r11 = new androidx.media3.common.Metadata
            r3 = 1
            androidx.media3.common.Metadata$Entry[] r3 = new androidx.media3.common.Metadata.Entry[r3]
            r3[r5] = r2
            r11.<init>((androidx.media3.common.Metadata.Entry[]) r3)
        L_0x02cb:
            oOOO0O0O.o00O000.OooOO0O r2 = new oOOO0O0O.o00O000.OooOO0O
            r2.<init>()
            r2.OoooOo0(r11)
            androidx.media3.common.Wja3o2vx62 r3 = new androidx.media3.common.Wja3o2vx62
            r3.<init>(r2)
            r1.Wja3o2vx62(r3)
            oOOO0O0O.o00O0OoO.OooOOo r1 = r0.extractorOutput
            r1.endTracks()
            oOOO0O0O.o00O0OoO.OooOOo r1 = r0.extractorOutput
            oOOO0O0O.o00O0OoO.Oooo0O0 r2 = new oOOO0O0O.o00O0OoO.Oooo0O0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r3)
            r1.SJowARcXwM(r2)
        L_0x02ef:
            r1 = -1
            return r1
        L_0x02f1:
            r0.atomHeaderBytesRead = r9
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.atomHeader
            r4 = 0
            r3.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.atomHeader
            long r3 = r3.OooOo00()
            r0.atomSize = r3
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.atomHeader
            int r3 = r3.OooO0OO()
            r0.atomType = r3
        L_0x0309:
            long r3 = r0.atomSize
            r7 = 1
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x0328
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.atomHeader
            byte[] r3 = r3.DxDJysLV5r()
            r1.readFully(r3, r9, r9)
            int r3 = r0.atomHeaderBytesRead
            int r3 = r3 + r9
            r0.atomHeaderBytesRead = r3
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.atomHeader
            long r3 = r3.OooOo0o()
            r0.atomSize = r3
            goto L_0x0351
        L_0x0328:
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 != 0) goto L_0x0351
            long r3 = r33.getLength()
            r7 = -1
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x0342
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r5 = r0.containerAtoms
            java.lang.Object r5 = r5.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r5 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r5
            if (r5 == 0) goto L_0x0342
            long r3 = r5.eyd3OXAZgV
        L_0x0342:
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x0351
            long r7 = r33.getPosition()
            long r3 = r3 - r7
            int r5 = r0.atomHeaderBytesRead
            long r7 = (long) r5
            long r3 = r3 + r7
            r0.atomSize = r3
        L_0x0351:
            long r3 = r0.atomSize
            int r5 = r0.atomHeaderBytesRead
            long r7 = (long) r5
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 < 0) goto L_0x04a4
            int r3 = r0.atomType
            r4 = 1751411826(0x68646c72, float:4.3148E24)
            r7 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r8 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r3 == r7) goto L_0x0382
            r7 = 1953653099(0x7472616b, float:7.681346E31)
            if (r3 == r7) goto L_0x0382
            r7 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r3 == r7) goto L_0x0382
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r3 == r7) goto L_0x0382
            r7 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r3 == r7) goto L_0x0382
            r7 = 1701082227(0x65647473, float:6.742798E22)
            if (r3 == r7) goto L_0x0382
            if (r3 != r8) goto L_0x0385
        L_0x0382:
            r3 = 1
            goto L_0x043c
        L_0x0385:
            r7 = 1835296868(0x6d646864, float:4.418049E27)
            if (r3 == r7) goto L_0x0409
            r7 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r3 == r7) goto L_0x0409
            if (r3 == r4) goto L_0x0409
            r4 = 1937011556(0x73747364, float:1.9367383E31)
            if (r3 == r4) goto L_0x0409
            r4 = 1937011827(0x73747473, float:1.9367711E31)
            if (r3 == r4) goto L_0x0409
            r4 = 1937011571(0x73747373, float:1.9367401E31)
            if (r3 == r4) goto L_0x0409
            r4 = 1668576371(0x63747473, float:4.5093966E21)
            if (r3 == r4) goto L_0x0409
            r4 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r3 == r4) goto L_0x0409
            r4 = 1937011555(0x73747363, float:1.9367382E31)
            if (r3 == r4) goto L_0x0409
            r4 = 1937011578(0x7374737a, float:1.936741E31)
            if (r3 == r4) goto L_0x0409
            r4 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r3 == r4) goto L_0x0409
            r4 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r3 == r4) goto L_0x0409
            r4 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r3 == r4) goto L_0x0409
            r4 = 1953196132(0x746b6864, float:7.46037E31)
            if (r3 == r4) goto L_0x0409
            if (r3 == r10) goto L_0x0409
            r4 = 1969517665(0x75647461, float:2.8960062E32)
            if (r3 == r4) goto L_0x0409
            r4 = 1801812339(0x6b657973, float:2.7741754E26)
            if (r3 == r4) goto L_0x0409
            r4 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r3 != r4) goto L_0x03da
            goto L_0x0409
        L_0x03da:
            long r3 = r33.getPosition()
            int r5 = r0.atomHeaderBytesRead
            long r7 = (long) r5
            long r12 = r3 - r7
            int r3 = r0.atomType
            r4 = 1836086884(0x6d707664, float:4.6512205E27)
            if (r3 != r4) goto L_0x03ff
            androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata r3 = new androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata
            long r16 = r12 + r7
            long r4 = r0.atomSize
            long r18 = r4 - r7
            r10 = 0
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = r3
            r9.<init>(r10, r12, r14, r16, r18)
            r0.motionPhotoMetadata = r3
        L_0x03ff:
            r3 = 0
            r0.atomData = r3
            r3 = 1
            r0.parserState = r3
        L_0x0405:
            r4 = 0
            r8 = 4
            goto L_0x04a1
        L_0x0409:
            if (r5 != r9) goto L_0x040d
            r3 = 1
            goto L_0x040e
        L_0x040d:
            r3 = 0
        L_0x040e:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r3)
            long r3 = r0.atomSize
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 > 0) goto L_0x041c
            r3 = 1
            goto L_0x041d
        L_0x041c:
            r3 = 0
        L_0x041d:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r3)
            oOOO0O0O.o00O00O.OooOOOo r3 = new oOOO0O0O.o00O00O.OooOOOo
            long r4 = r0.atomSize
            int r4 = (int) r4
            r3.<init>((int) r4)
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.atomHeader
            byte[] r4 = r4.DxDJysLV5r()
            byte[] r5 = r3.DxDJysLV5r()
            r7 = 0
            java.lang.System.arraycopy(r4, r7, r5, r7, r9)
            r0.atomData = r3
            r3 = 1
            r0.parserState = r3
            goto L_0x0405
        L_0x043c:
            long r10 = r33.getPosition()
            long r12 = r0.atomSize
            long r10 = r10 + r12
            int r5 = r0.atomHeaderBytesRead
            long r14 = (long) r5
            long r10 = r10 - r14
            int r5 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r5 == 0) goto L_0x0481
            int r5 = r0.atomType
            if (r5 != r8) goto L_0x0481
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.scratch
            r5.OooOoOO(r9)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.scratch
            byte[] r5 = r5.DxDJysLV5r()
            r7 = 0
            r1.peekFully(r5, r7, r9)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.scratch
            int r7 = oOOO0O0O.o00OO0O.OooO0O0.HISPj7KHQ7
            int r7 = r5.BsUTWEAMAI()
            r8 = 4
            r5.OooOooo(r8)
            int r9 = r5.OooO0OO()
            if (r9 == r4) goto L_0x0471
            int r7 = r7 + r8
        L_0x0471:
            r5.OooOooO(r7)
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.scratch
            int r4 = r4.BsUTWEAMAI()
            r1.skipFully(r4)
            r33.resetPeekPosition()
            goto L_0x0482
        L_0x0481:
            r8 = 4
        L_0x0482:
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r4 = r0.containerAtoms
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r5 = new oOOO0O0O.o00OO0O.HISPj7KHQ7
            int r7 = r0.atomType
            r5.<init>(r7, r10)
            r4.push(r5)
            long r4 = r0.atomSize
            int r7 = r0.atomHeaderBytesRead
            long r12 = (long) r7
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 != 0) goto L_0x049c
            r0.SJowARcXwM(r10)
            r4 = 0
            goto L_0x04a1
        L_0x049c:
            r4 = 0
            r0.parserState = r4
            r0.atomHeaderBytesRead = r4
        L_0x04a1:
            r6 = r3
            goto L_0x0008
        L_0x04a4:
            java.lang.String r1 = "Atom size less than header length (unsupported)."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0O.OooOO0O.Wja3o2vx62(oOOO0O0O.o00O0OoO.OooOOo0, oOOO0O0O.o00O0OoO.Oooo00o):int");
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        if ((this.flags & 16) == 0) {
            oooOOo = new C2267OooOO0(oooOOo, this.subtitleParserFactory);
        }
        this.extractorOutput = oooOOo;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int[] iArr;
        long j6;
        int HISPj7KHQ7;
        OooOO0O oooOO0O = this;
        long j7 = j;
        OooOO0[] oooOO0Arr = oooOO0O.tracks;
        int length = oooOO0Arr.length;
        C2205Oooo0o0 oooo0o0 = C2205Oooo0o0.eyd3OXAZgV;
        if (length == 0) {
            return new Oooo0(oooo0o0, oooo0o0);
        }
        int i = oooOO0O.firstVideoTrackIndex;
        boolean z2 = false;
        if (i != -1) {
            C2253OooOOoo oooOOoo = oooOO0Arr[i].Wja3o2vx62;
            int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(oooOOoo.R7N8DF4OVS, j7, false);
            while (true) {
                if (BsUTWEAMAI < 0) {
                    BsUTWEAMAI = -1;
                    break;
                } else if ((oooOOoo.cWbN6pumKk[BsUTWEAMAI] & 1) != 0) {
                    break;
                } else {
                    BsUTWEAMAI--;
                }
            }
            if (BsUTWEAMAI == -1) {
                BsUTWEAMAI = oooOOoo.HISPj7KHQ7(j7);
            }
            if (BsUTWEAMAI == -1) {
                return new Oooo0(oooo0o0, oooo0o0);
            }
            long[] jArr = oooOOoo.R7N8DF4OVS;
            long j8 = jArr[BsUTWEAMAI];
            long[] jArr2 = oooOOoo.eyd3OXAZgV;
            j2 = jArr2[BsUTWEAMAI];
            if (j8 >= j7 || BsUTWEAMAI >= oooOOoo.Wja3o2vx62 - 1 || (HISPj7KHQ7 = oooOOoo.HISPj7KHQ7(j7)) == -1 || HISPj7KHQ7 == BsUTWEAMAI) {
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
            OooOO0[] oooOO0Arr2 = oooOO0O.tracks;
            if (i2 >= oooOO0Arr2.length) {
                break;
            }
            if (i2 != oooOO0O.firstVideoTrackIndex) {
                C2253OooOOoo oooOOoo2 = oooOO0Arr2[i2].Wja3o2vx62;
                int BsUTWEAMAI2 = C1919OooOo0o.BsUTWEAMAI(oooOOoo2.R7N8DF4OVS, j7, z2);
                while (true) {
                    iArr = oooOOoo2.cWbN6pumKk;
                    if (BsUTWEAMAI2 < 0) {
                        BsUTWEAMAI2 = -1;
                        break;
                    } else if ((iArr[BsUTWEAMAI2] & 1) != 0) {
                        break;
                    } else {
                        BsUTWEAMAI2--;
                    }
                }
                if (BsUTWEAMAI2 == -1) {
                    BsUTWEAMAI2 = oooOOoo2.HISPj7KHQ7(j7);
                }
                long[] jArr3 = oooOOoo2.eyd3OXAZgV;
                if (BsUTWEAMAI2 == -1) {
                    j5 = j7;
                } else {
                    j5 = j7;
                    j9 = Math.min(jArr3[BsUTWEAMAI2], j9);
                }
                if (j4 != C.TIME_UNSET) {
                    z = false;
                    int BsUTWEAMAI3 = C1919OooOo0o.BsUTWEAMAI(oooOOoo2.R7N8DF4OVS, j4, false);
                    while (true) {
                        if (BsUTWEAMAI3 < 0) {
                            BsUTWEAMAI3 = -1;
                            break;
                        } else if ((iArr[BsUTWEAMAI3] & 1) != 0) {
                            break;
                        } else {
                            BsUTWEAMAI3--;
                        }
                    }
                    if (BsUTWEAMAI3 == -1) {
                        BsUTWEAMAI3 = oooOOoo2.HISPj7KHQ7(j4);
                    }
                    if (BsUTWEAMAI3 != -1) {
                        j3 = Math.min(jArr3[BsUTWEAMAI3], j3);
                    }
                } else {
                    z = false;
                }
            } else {
                j5 = j7;
                z = z2;
            }
            i2++;
            oooOO0O = this;
            z2 = z;
            j7 = j5;
        }
        long j10 = j7;
        C2205Oooo0o0 oooo0o02 = new C2205Oooo0o0(j7, j9);
        return j4 == C.TIME_UNSET ? new Oooo0(oooo0o02, oooo0o02) : new Oooo0(oooo0o02, new C2205Oooo0o0(j4, j3));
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
            for (OooOO0 oooOO0 : this.tracks) {
                C2253OooOOoo oooOOoo = oooOO0.Wja3o2vx62;
                int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(oooOOoo.R7N8DF4OVS, j2, false);
                while (true) {
                    if (BsUTWEAMAI < 0) {
                        BsUTWEAMAI = -1;
                        break;
                    } else if ((oooOOoo.cWbN6pumKk[BsUTWEAMAI] & 1) != 0) {
                        break;
                    } else {
                        BsUTWEAMAI--;
                    }
                }
                if (BsUTWEAMAI == -1) {
                    BsUTWEAMAI = oooOOoo.HISPj7KHQ7(j2);
                }
                oooOO0.BsUTWEAMAI = BsUTWEAMAI;
                C2209OoooO0 ooooO0 = oooOO0.DxDJysLV5r;
                if (ooooO0 != null) {
                    ooooO0.Wja3o2vx62();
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
