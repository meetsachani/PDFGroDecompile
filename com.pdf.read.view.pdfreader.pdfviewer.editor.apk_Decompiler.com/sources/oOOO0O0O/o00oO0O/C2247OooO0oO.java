package oOOO0O0O.o00OO0O;

import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2207Oooo0oo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0oo0.C2243Wja3o2vx62;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.o00OO0o.C2267OooOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO00O.DxDJysLV5r;

/* renamed from: oOOO0O0O.o00OO0O.OooO0oO  reason: case insensitive filesystem */
public final class C2247OooO0oO implements C2185OooOOOo {
    private static final Wja3o2vx62 EMSG_FORMAT;
    private static final int EXTRA_TRACKS_BASE_ID = 100;
    private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final int SAMPLE_GROUP_TYPE_seig = 1936025959;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_ENCRYPTION_DATA = 2;
    private static final int STATE_READING_SAMPLE_CONTINUE = 4;
    private static final int STATE_READING_SAMPLE_START = 3;
    private static final String TAG = "FragmentedMp4Extractor";
    private final C2210OoooO00 additionalEmsgTrackOutput;
    private C1913OooOOOo atomData;
    private final C1913OooOOOo atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private C2210OoooO00[] ceaTrackOutputs;
    private final List<Wja3o2vx62> closedCaptionFormats;
    private final ArrayDeque<HISPj7KHQ7> containerAtoms;
    private OooO0o currentTrackBundle;
    private long durationUs;
    private C2210OoooO00[] emsgTrackOutputs;
    private long endOfMdatPosition;
    private final C2243Wja3o2vx62 eventMessageEncoder;
    private C2186OooOOo extractorOutput;
    private final int flags;
    private boolean haveOutputSeekMap;
    private ImmutableList<C2207Oooo0oo> lastSniffFailures;
    private final C1913OooOOOo nalBuffer;
    private final C1913OooOOOo nalPrefix;
    private final C1913OooOOOo nalStartCode;
    private int parserState;
    private int pendingMetadataSampleBytes;
    private final ArrayDeque<C2246OooO0o0> pendingMetadataSampleInfos;
    private long pendingSeekTimeUs;
    private boolean processSeiNalUnitPayload;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private final C1913OooOOOo scratch;
    private final byte[] scratchBytes;
    private long segmentIndexEarliestPresentationTimeUs;
    private final C2250OooOOOo sideloadedTrack = null;
    private final C2263OooO0o subtitleParserFactory;
    private final C1918OooOo0O timestampAdjuster = null;
    private final SparseArray<OooO0o> trackBundles;

    static {
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OooooOo(MimeTypes.APPLICATION_EMSG);
        EMSG_FORMAT = new Wja3o2vx62(oooOO0O);
    }

    public C2247OooO0oO(int i, C2263OooO0o oooO0o) {
        ImmutableList of = ImmutableList.of();
        this.subtitleParserFactory = oooO0o;
        this.flags = i;
        this.closedCaptionFormats = Collections.unmodifiableList(of);
        this.additionalEmsgTrackOutput = null;
        this.eventMessageEncoder = new C2243Wja3o2vx62();
        this.atomHeader = new C1913OooOOOo(16);
        this.nalStartCode = new C1913OooOOOo(DxDJysLV5r.HISPj7KHQ7);
        this.nalPrefix = new C1913OooOOOo(5);
        this.nalBuffer = new C1913OooOOOo();
        byte[] bArr = new byte[16];
        this.scratchBytes = bArr;
        this.scratch = new C1913OooOOOo(bArr);
        this.containerAtoms = new ArrayDeque<>();
        this.pendingMetadataSampleInfos = new ArrayDeque<>();
        this.trackBundles = new SparseArray<>();
        this.lastSniffFailures = ImmutableList.of();
        this.durationUs = C.TIME_UNSET;
        this.pendingSeekTimeUs = C.TIME_UNSET;
        this.segmentIndexEarliestPresentationTimeUs = C.TIME_UNSET;
        this.extractorOutput = C2186OooOOo.OooO0OO;
        this.emsgTrackOutputs = new C2210OoooO00[0];
        this.ceaTrackOutputs = new C2210OoooO00[0];
    }

    public static DrmInitData HISPj7KHQ7(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) arrayList.get(i);
            if (wja3o2vx62.Wja3o2vx62 == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] DxDJysLV5r = wja3o2vx62.eyd3OXAZgV.DxDJysLV5r();
                OyIbF7L6XB HISPj7KHQ7 = C2249OooOO0o.HISPj7KHQ7(DxDJysLV5r);
                UUID uuid = HISPj7KHQ7 == null ? null : (UUID) HISPj7KHQ7.o0000OOO;
                if (uuid == null) {
                    OooO.R7N8DF4OVS(TAG, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new DrmInitData.SchemeData(uuid, (String) null, MimeTypes.VIDEO_MP4, DxDJysLV5r));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new DrmInitData((String) null, false, (DrmInitData.SchemeData[]) arrayList2.toArray(new DrmInitData.SchemeData[0]));
    }

    public static void cWbN6pumKk(C1913OooOOOo oooOOOo, int i, C2251OooOOo oooOOo) {
        oooOOOo.OooOooO(i + 8);
        int OooO0OO = oooOOOo.OooO0OO();
        if ((OooO0OO & 1) == 0) {
            boolean z = (OooO0OO & 2) != 0;
            int OooOo0O = oooOOOo.OooOo0O();
            if (OooOo0O == 0) {
                Arrays.fill(oooOOo.OooO0O0, 0, oooOOo.DxDJysLV5r, false);
            } else if (OooOo0O == oooOOo.DxDJysLV5r) {
                Arrays.fill(oooOOo.OooO0O0, 0, OooOo0O, z);
                int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
                C1913OooOOOo oooOOOo2 = (C1913OooOOOo) oooOOo.OooO0oo;
                oooOOOo2.OooOoOO(HISPj7KHQ7);
                oooOOo.OooO00o = true;
                oooOOo.OooO0OO = true;
                oooOOOo.OooO00o(oooOOOo2.DxDJysLV5r(), 0, oooOOOo2.R7N8DF4OVS());
                oooOOOo2.OooOooO(0);
                oooOOo.OooO0OO = false;
            } else {
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(OooOo0O, "Senc sample count ", " is different from fragment sample count");
                OooOO0.append(oooOOo.DxDJysLV5r);
                throw ParserException.createForMalformedContainer(OooOO0.toString(), (Throwable) null);
            }
        } else {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
    }

    public final ImmutableList BsUTWEAMAI() {
        return this.lastSniffFailures;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        C2207Oooo0oo Wja3o2vx62 = OooOOOO.Wja3o2vx62(oooOOo0, true, false);
        this.lastSniffFailures = Wja3o2vx62 != null ? ImmutableList.of(Wja3o2vx62) : ImmutableList.of();
        return Wja3o2vx62 == null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v56, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v41, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v24, resolved type: oOOO0O0O.o00OO0O.OooO0OO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v68, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v69, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x03eb  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x03ed  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x03ff  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(long r54) {
        /*
            r53 = this;
            r0 = r53
            r2 = 8
            r6 = 1
        L_0x0005:
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r7 = r0.containerAtoms
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x0821
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r7 = r0.containerAtoms
            java.lang.Object r7 = r7.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r7 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r7
            long r7 = r7.eyd3OXAZgV
            int r7 = (r7 > r54 ? 1 : (r7 == r54 ? 0 : -1))
            if (r7 != 0) goto L_0x0821
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r7 = r0.containerAtoms
            java.lang.Object r7 = r7.pop()
            r8 = r7
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r8 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r8
            int r7 = r8.Wja3o2vx62
            java.util.ArrayList r9 = r8.DxDJysLV5r
            r10 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r11 = 12
            if (r7 != r10) goto L_0x0194
            oOOO0O0O.o00OO0O.OooOOOo r7 = r0.sideloadedTrack
            if (r7 != 0) goto L_0x0035
            r7 = r6
            goto L_0x0036
        L_0x0035:
            r7 = 0
        L_0x0036:
            java.lang.String r10 = "Unexpected moov box."
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO(r7, r10)
            androidx.media3.common.DrmInitData r7 = HISPj7KHQ7(r9)
            r9 = 1836475768(0x6d766578, float:4.7659988E27)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r9 = r8.BsUTWEAMAI(r9)
            r9.getClass()
            android.util.SparseArray r15 = new android.util.SparseArray
            r15.<init>()
            java.util.ArrayList r9 = r9.DxDJysLV5r
            int r10 = r9.size()
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
        L_0x005a:
            if (r14 >= r10) goto L_0x00c5
            java.lang.Object r16 = r9.get(r14)
            r1 = r16
            oOOO0O0O.o00OO0O.Wja3o2vx62 r1 = (oOOO0O0O.o00OO0O.Wja3o2vx62) r1
            int r5 = r1.Wja3o2vx62
            r4 = 1953654136(0x74726578, float:7.6818474E31)
            oOOO0O0O.o00O00O.OooOOOo r1 = r1.eyd3OXAZgV
            if (r5 != r4) goto L_0x00a2
            r1.OooOooO(r11)
            int r4 = r1.OooO0OO()
            int r5 = r1.OooO0OO()
            int r5 = r5 - r6
            int r11 = r1.OooO0OO()
            int r3 = r1.OooO0OO()
            int r1 = r1.OooO0OO()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            oOOO0O0O.o00OO0O.OooO0OO r6 = new oOOO0O0O.o00OO0O.OooO0OO
            r6.<init>(r5, r11, r3, r1)
            android.util.Pair r1 = android.util.Pair.create(r4, r6)
            java.lang.Object r3 = r1.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r1 = r1.second
            oOOO0O0O.o00OO0O.OooO0OO r1 = (oOOO0O0O.o00OO0O.OooO0OO) r1
            r15.put(r3, r1)
            goto L_0x00bf
        L_0x00a2:
            r3 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r5 != r3) goto L_0x00bf
            r1.OooOooO(r2)
            int r3 = r1.OooO0OO()
            int r3 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r3)
            if (r3 != 0) goto L_0x00ba
            long r3 = r1.OooOo00()
        L_0x00b8:
            r12 = r3
            goto L_0x00bf
        L_0x00ba:
            long r3 = r1.OooOo0o()
            goto L_0x00b8
        L_0x00bf:
            r1 = 1
            int r14 = r14 + r1
            r6 = r1
            r11 = 12
            goto L_0x005a
        L_0x00c5:
            oOOO0O0O.o00O0OoO.OooOoOO r9 = new oOOO0O0O.o00O0OoO.OooOoOO
            r9.<init>()
            int r1 = r0.flags
            r3 = 16
            r1 = r1 & r3
            if (r1 == 0) goto L_0x00d3
            r1 = 1
            goto L_0x00d4
        L_0x00d3:
            r1 = 0
        L_0x00d4:
            oOOO0O0O.o00OO0O.OooO0Oo r3 = new oOOO0O0O.o00OO0O.OooO0Oo
            r4 = 0
            r3.<init>(r0, r4)
            r14 = 0
            r10 = r12
            r12 = r7
            r13 = r1
            r1 = r15
            r15 = r3
            java.util.ArrayList r3 = oOOO0O0O.o00OO0O.OooO0O0.R7N8DF4OVS(r8, r9, r10, r12, r13, r14, r15)
            int r4 = r3.size()
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r5 = r0.trackBundles
            int r5 = r5.size()
            if (r5 != 0) goto L_0x013b
            r5 = 0
        L_0x00f1:
            if (r5 >= r4) goto L_0x0135
            java.lang.Object r6 = r3.get(r5)
            oOOO0O0O.o00OO0O.OooOOoo r6 = (oOOO0O0O.o00OO0O.C2253OooOOoo) r6
            oOOO0O0O.o00OO0O.OooOOOo r7 = r6.HISPj7KHQ7
            oOOO0O0O.o00OO0O.OooO0o r8 = new oOOO0O0O.o00OO0O.OooO0o
            oOOO0O0O.o00O0OoO.OooOOo r9 = r0.extractorOutput
            int r10 = r7.Wja3o2vx62
            oOOO0O0O.o00O0OoO.OoooO00 r9 = r9.track(r5, r10)
            int r10 = r1.size()
            int r11 = r7.HISPj7KHQ7
            r12 = 1
            if (r10 != r12) goto L_0x0116
            r10 = 0
            java.lang.Object r12 = r1.valueAt(r10)
            oOOO0O0O.o00OO0O.OooO0OO r12 = (oOOO0O0O.o00OO0O.OooO0OO) r12
            goto L_0x0120
        L_0x0116:
            java.lang.Object r10 = r1.get(r11)
            r12 = r10
            oOOO0O0O.o00OO0O.OooO0OO r12 = (oOOO0O0O.o00OO0O.OooO0OO) r12
            r12.getClass()
        L_0x0120:
            r8.<init>(r9, r6, r12)
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r6 = r0.trackBundles
            r6.put(r11, r8)
            long r8 = r0.durationUs
            long r6 = r7.BsUTWEAMAI
            long r6 = java.lang.Math.max(r8, r6)
            r0.durationUs = r6
            r6 = 1
            int r5 = r5 + r6
            goto L_0x00f1
        L_0x0135:
            oOOO0O0O.o00O0OoO.OooOOo r1 = r0.extractorOutput
            r1.endTracks()
            goto L_0x018b
        L_0x013b:
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r5 = r0.trackBundles
            int r5 = r5.size()
            if (r5 != r4) goto L_0x0145
            r5 = 1
            goto L_0x0146
        L_0x0145:
            r5 = 0
        L_0x0146:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r5)
            r5 = 0
        L_0x014a:
            if (r5 >= r4) goto L_0x018b
            java.lang.Object r6 = r3.get(r5)
            oOOO0O0O.o00OO0O.OooOOoo r6 = (oOOO0O0O.o00OO0O.C2253OooOOoo) r6
            oOOO0O0O.o00OO0O.OooOOOo r7 = r6.HISPj7KHQ7
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r8 = r0.trackBundles
            int r9 = r7.HISPj7KHQ7
            java.lang.Object r8 = r8.get(r9)
            oOOO0O0O.o00OO0O.OooO0o r8 = (oOOO0O0O.o00OO0O.OooO0o) r8
            int r9 = r1.size()
            r10 = 1
            if (r9 != r10) goto L_0x016d
            r9 = 0
            java.lang.Object r7 = r1.valueAt(r9)
            oOOO0O0O.o00OO0O.OooO0OO r7 = (oOOO0O0O.o00OO0O.OooO0OO) r7
            goto L_0x0178
        L_0x016d:
            int r7 = r7.HISPj7KHQ7
            java.lang.Object r7 = r1.get(r7)
            oOOO0O0O.o00OO0O.OooO0OO r7 = (oOOO0O0O.o00OO0O.OooO0OO) r7
            r7.getClass()
        L_0x0178:
            r8.DxDJysLV5r = r6
            r8.BsUTWEAMAI = r7
            oOOO0O0O.o00OO0O.OooOOOo r6 = r6.HISPj7KHQ7
            androidx.media3.common.Wja3o2vx62 r6 = r6.R7N8DF4OVS
            oOOO0O0O.o00O0OoO.OoooO00 r7 = r8.HISPj7KHQ7
            r7.Wja3o2vx62(r6)
            r8.OooO00o()
            r6 = 1
            int r5 = r5 + r6
            goto L_0x014a
        L_0x018b:
            r1 = r0
            r3 = r2
            r7 = 16
            r9 = 1
            r13 = 4
            r14 = 2
            goto L_0x081c
        L_0x0194:
            r1 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r7 != r1) goto L_0x0800
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r1 = r0.trackBundles
            oOOO0O0O.o00OO0O.OooOOOo r3 = r0.sideloadedTrack
            if (r3 == 0) goto L_0x01a1
            r3 = 1
            goto L_0x01a2
        L_0x01a1:
            r3 = 0
        L_0x01a2:
            int r4 = r0.flags
            byte[] r5 = r0.scratchBytes
            java.util.ArrayList r6 = r8.BsUTWEAMAI
            int r7 = r6.size()
            r8 = 0
        L_0x01ad:
            if (r8 >= r7) goto L_0x075e
            java.lang.Object r11 = r6.get(r8)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r11 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r11
            int r14 = r11.Wja3o2vx62
            r15 = 1953653094(0x74726166, float:7.6813435E31)
            if (r14 != r15) goto L_0x0735
            r14 = 1952868452(0x74666864, float:7.301914E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r14 = r11.R7N8DF4OVS(r14)
            r14.getClass()
            oOOO0O0O.o00O00O.OooOOOo r14 = r14.eyd3OXAZgV
            r14.OooOooO(r2)
            int r15 = r14.OooO0OO()
            int r12 = r14.OooO0OO()
            if (r3 == 0) goto L_0x01dd
            r13 = 0
            java.lang.Object r12 = r1.valueAt(r13)
        L_0x01da:
            oOOO0O0O.o00OO0O.OooO0o r12 = (oOOO0O0O.o00OO0O.OooO0o) r12
            goto L_0x01e2
        L_0x01dd:
            java.lang.Object r12 = r1.get(r12)
            goto L_0x01da
        L_0x01e2:
            if (r12 != 0) goto L_0x01ea
            r22 = r1
            r20 = r11
            r12 = 0
            goto L_0x0242
        L_0x01ea:
            r13 = 1
            r19 = r15 & 1
            oOOO0O0O.o00OO0O.OooOOo r13 = r12.Wja3o2vx62
            r20 = r11
            if (r19 == 0) goto L_0x01fb
            long r10 = r14.OooOo0o()
            r13.HISPj7KHQ7 = r10
            r13.Wja3o2vx62 = r10
        L_0x01fb:
            oOOO0O0O.o00OO0O.OooO0OO r10 = r12.BsUTWEAMAI
            r11 = 2
            r21 = r15 & 2
            if (r21 == 0) goto L_0x020b
            int r11 = r14.OooO0OO()
            r18 = 1
            int r11 = r11 + -1
            goto L_0x020d
        L_0x020b:
            int r11 = r10.HISPj7KHQ7
        L_0x020d:
            r21 = r15 & 8
            if (r21 == 0) goto L_0x021a
            int r21 = r14.OooO0OO()
            r2 = r21
        L_0x0217:
            r17 = 16
            goto L_0x021d
        L_0x021a:
            int r2 = r10.Wja3o2vx62
            goto L_0x0217
        L_0x021d:
            r22 = r15 & 16
            if (r22 == 0) goto L_0x022c
            int r22 = r14.OooO0OO()
            r52 = r22
            r22 = r1
            r1 = r52
            goto L_0x0230
        L_0x022c:
            r22 = r1
            int r1 = r10.eyd3OXAZgV
        L_0x0230:
            r15 = r15 & 32
            if (r15 == 0) goto L_0x0239
            int r10 = r14.OooO0OO()
            goto L_0x023b
        L_0x0239:
            int r10 = r10.DxDJysLV5r
        L_0x023b:
            oOOO0O0O.o00OO0O.OooO0OO r14 = new oOOO0O0O.o00OO0O.OooO0OO
            r14.<init>(r11, r2, r1, r10)
            r13.OooO0o = r14
        L_0x0242:
            if (r12 != 0) goto L_0x025b
            r23 = r3
            r39 = r4
            r20 = r6
            r24 = r7
            r30 = r8
            r29 = r9
            r2 = 1
            r3 = 8
            r7 = 16
            r12 = 12
            r13 = 4
            r14 = 2
            goto L_0x074b
        L_0x025b:
            oOOO0O0O.o00OO0O.OooOOo r1 = r12.Wja3o2vx62
            long r10 = r1.OooO0Oo
            boolean r2 = r1.OooO0o0
            r12.OooO00o()
            r12.currentlyInFragment = true
            r13 = 1952867444(0x74666474, float:7.3014264E31)
            r14 = r20
            oOOO0O0O.o00OO0O.Wja3o2vx62 r13 = r14.R7N8DF4OVS(r13)
            if (r13 == 0) goto L_0x029b
            r15 = 2
            r20 = r4 & 2
            if (r20 != 0) goto L_0x029b
            oOOO0O0O.o00O00O.OooOOOo r2 = r13.eyd3OXAZgV
            r10 = 8
            r2.OooOooO(r10)
            int r10 = r2.OooO0OO()
            int r10 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r10)
            r11 = 1
            if (r10 != r11) goto L_0x0291
            long r23 = r2.OooOo0o()
        L_0x028d:
            r13 = r3
            r2 = r23
            goto L_0x0296
        L_0x0291:
            long r23 = r2.OooOo00()
            goto L_0x028d
        L_0x0296:
            r1.OooO0Oo = r2
            r1.OooO0o0 = r11
            goto L_0x02a0
        L_0x029b:
            r13 = r3
            r1.OooO0Oo = r10
            r1.OooO0o0 = r2
        L_0x02a0:
            java.util.ArrayList r2 = r14.DxDJysLV5r
            int r3 = r2.size()
            r20 = r6
            r10 = 0
            r11 = 0
            r15 = 0
        L_0x02ab:
            r6 = 1953658222(0x7472756e, float:7.683823E31)
            if (r10 >= r3) goto L_0x02d8
            java.lang.Object r23 = r2.get(r10)
            r24 = r7
            r7 = r23
            oOOO0O0O.o00OO0O.Wja3o2vx62 r7 = (oOOO0O0O.o00OO0O.Wja3o2vx62) r7
            r23 = r13
            int r13 = r7.Wja3o2vx62
            if (r13 != r6) goto L_0x02d1
            oOOO0O0O.o00O00O.OooOOOo r6 = r7.eyd3OXAZgV
            r7 = 12
            r6.OooOooO(r7)
            int r6 = r6.OooOo0O()
            if (r6 <= 0) goto L_0x02d1
            int r15 = r15 + r6
            r6 = 1
            int r11 = r11 + r6
            goto L_0x02d2
        L_0x02d1:
            r6 = 1
        L_0x02d2:
            int r10 = r10 + r6
            r13 = r23
            r7 = r24
            goto L_0x02ab
        L_0x02d8:
            r24 = r7
            r23 = r13
            r7 = 0
            r12.SJowARcXwM = r7
            r12.cWbN6pumKk = r7
            r12.R7N8DF4OVS = r7
            r1.eyd3OXAZgV = r11
            r1.DxDJysLV5r = r15
            int[] r7 = r1.R7N8DF4OVS
            int r7 = r7.length
            if (r7 >= r11) goto L_0x02f4
            long[] r7 = new long[r11]
            r1.BsUTWEAMAI = r7
            int[] r7 = new int[r11]
            r1.R7N8DF4OVS = r7
        L_0x02f4:
            int[] r7 = r1.cWbN6pumKk
            int r7 = r7.length
            if (r7 >= r15) goto L_0x030d
            int r15 = r15 * 125
            int r15 = r15 / 100
            int[] r7 = new int[r15]
            r1.cWbN6pumKk = r7
            long[] r7 = new long[r15]
            r1.SJowARcXwM = r7
            boolean[] r7 = new boolean[r15]
            r1.OyIbF7L6XB = r7
            boolean[] r7 = new boolean[r15]
            r1.OooO0O0 = r7
        L_0x030d:
            r7 = 0
            r10 = 0
            r11 = 0
        L_0x0310:
            r25 = 0
            if (r7 >= r3) goto L_0x0508
            java.lang.Object r13 = r2.get(r7)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r13 = (oOOO0O0O.o00OO0O.Wja3o2vx62) r13
            int r15 = r13.Wja3o2vx62
            if (r15 != r6) goto L_0x04d8
            r15 = 1
            int r27 = r10 + 1
            oOOO0O0O.o00O00O.OooOOOo r13 = r13.eyd3OXAZgV
            r15 = 8
            r13.OooOooO(r15)
            int r15 = r13.OooO0OO()
            oOOO0O0O.o00OO0O.OooOOoo r6 = r12.DxDJysLV5r
            oOOO0O0O.o00OO0O.OooOOOo r6 = r6.HISPj7KHQ7
            r28 = r3
            java.lang.Object r3 = r1.OooO0o
            oOOO0O0O.o00OO0O.OooO0OO r3 = (oOOO0O0O.o00OO0O.OooO0OO) r3
            int r29 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            int[] r0 = r1.R7N8DF4OVS
            int r29 = r13.OooOo0O()
            r0[r10] = r29
            long[] r0 = r1.BsUTWEAMAI
            r30 = r8
            r29 = r9
            long r8 = r1.HISPj7KHQ7
            r0[r10] = r8
            r18 = 1
            r31 = r15 & 1
            if (r31 == 0) goto L_0x0360
            r31 = r5
            int r5 = r13.OooO0OO()
            r33 = r11
            r32 = r12
            long r11 = (long) r5
            long r8 = r8 + r11
            r0[r10] = r8
        L_0x035e:
            r0 = 4
            goto L_0x0367
        L_0x0360:
            r31 = r5
            r33 = r11
            r32 = r12
            goto L_0x035e
        L_0x0367:
            r5 = r15 & 4
            if (r5 == 0) goto L_0x036d
            r0 = 1
            goto L_0x036e
        L_0x036d:
            r0 = 0
        L_0x036e:
            int r5 = r3.DxDJysLV5r
            if (r0 == 0) goto L_0x0376
            int r5 = r13.OooO0OO()
        L_0x0376:
            r8 = r15 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L_0x037c
            r8 = 1
            goto L_0x037d
        L_0x037c:
            r8 = 0
        L_0x037d:
            r9 = r15 & 512(0x200, float:7.175E-43)
            if (r9 == 0) goto L_0x0383
            r9 = 1
            goto L_0x0384
        L_0x0383:
            r9 = 0
        L_0x0384:
            r11 = r15 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x038a
            r11 = 1
            goto L_0x038b
        L_0x038a:
            r11 = 0
        L_0x038b:
            r12 = r15 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L_0x0391
            r12 = 1
            goto L_0x0392
        L_0x0391:
            r12 = 0
        L_0x0392:
            long[] r15 = r6.SJowARcXwM
            if (r15 == 0) goto L_0x03d6
            r34 = r5
            int r5 = r15.length
            r35 = r2
            r2 = 1
            if (r5 != r2) goto L_0x03a2
            long[] r2 = r6.OyIbF7L6XB
            if (r2 != 0) goto L_0x03a8
        L_0x03a2:
            r36 = r11
            r37 = r12
            r5 = r14
            goto L_0x03db
        L_0x03a8:
            r5 = 0
            r36 = r15[r5]
            int r15 = (r36 > r25 ? 1 : (r36 == r25 ? 0 : -1))
            if (r15 != 0) goto L_0x03b6
            r36 = r11
            r37 = r12
            r11 = r5
            r5 = r14
            goto L_0x03d3
        L_0x03b6:
            r38 = r2[r5]
            long r40 = r36 + r38
            java.math.RoundingMode r46 = java.math.RoundingMode.FLOOR
            r42 = 1000000(0xf4240, double:4.940656E-318)
            r5 = r14
            long r14 = r6.DxDJysLV5r
            r44 = r14
            long r14 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r40, r42, r44, r46)
            r36 = r11
            r37 = r12
            long r11 = r6.BsUTWEAMAI
            int r11 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r11 < 0) goto L_0x03db
            r11 = 0
        L_0x03d3:
            r25 = r2[r11]
            goto L_0x03db
        L_0x03d6:
            r35 = r2
            r34 = r5
            goto L_0x03a2
        L_0x03db:
            int[] r2 = r1.cWbN6pumKk
            long[] r11 = r1.SJowARcXwM
            boolean[] r12 = r1.OyIbF7L6XB
            int r14 = r6.Wja3o2vx62
            r15 = 2
            if (r14 != r15) goto L_0x03ed
            r14 = 1
            r15 = r4 & 1
            if (r15 == 0) goto L_0x03ed
            r14 = 1
            goto L_0x03ee
        L_0x03ed:
            r14 = 0
        L_0x03ee:
            int[] r15 = r1.R7N8DF4OVS
            r10 = r15[r10]
            int r10 = r33 + r10
            r15 = r4
            r38 = r5
            long r4 = r1.OooO0Oo
            r39 = r15
            r15 = r33
        L_0x03fd:
            if (r15 >= r10) goto L_0x04c9
            if (r8 == 0) goto L_0x040c
            int r33 = r13.OooO0OO()
            r40 = r8
            r41 = r10
            r8 = r33
            goto L_0x0412
        L_0x040c:
            r40 = r8
            int r8 = r3.Wja3o2vx62
            r41 = r10
        L_0x0412:
            java.lang.String r10 = "Unexpected negative value: "
            if (r8 < 0) goto L_0x04b7
            if (r9 == 0) goto L_0x0421
            int r33 = r13.OooO0OO()
            r42 = r9
            r9 = r33
            goto L_0x0425
        L_0x0421:
            r42 = r9
            int r9 = r3.eyd3OXAZgV
        L_0x0425:
            if (r9 < 0) goto L_0x04a5
            if (r36 == 0) goto L_0x042e
            int r10 = r13.OooO0OO()
            goto L_0x0437
        L_0x042e:
            if (r15 != 0) goto L_0x0435
            if (r0 == 0) goto L_0x0435
            r10 = r34
            goto L_0x0437
        L_0x0435:
            int r10 = r3.DxDJysLV5r
        L_0x0437:
            if (r37 == 0) goto L_0x0446
            int r33 = r13.OooO0OO()
            r43 = r0
            r44 = r7
            r0 = r33
            r33 = r8
            goto L_0x044d
        L_0x0446:
            r43 = r0
            r44 = r7
            r33 = r8
            r0 = 0
        L_0x044d:
            long r7 = (long) r0
            long r7 = r7 + r4
            long r45 = r7 - r25
            java.math.RoundingMode r51 = java.math.RoundingMode.FLOOR
            r47 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r6.eyd3OXAZgV
            r49 = r7
            long r7 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r45, r47, r49, r51)
            r11[r15] = r7
            boolean r0 = r1.OooO0o0
            if (r0 != 0) goto L_0x0474
            r0 = r32
            r32 = r3
            oOOO0O0O.o00OO0O.OooOOoo r3 = r0.DxDJysLV5r
            r46 = r0
            r45 = r1
            long r0 = r3.SJowARcXwM
            long r7 = r7 + r0
            r11[r15] = r7
            goto L_0x047a
        L_0x0474:
            r45 = r1
            r46 = r32
            r32 = r3
        L_0x047a:
            r2[r15] = r9
            r0 = 16
            int r1 = r10 >> 16
            r0 = 1
            r1 = r1 & r0
            if (r1 != 0) goto L_0x048a
            if (r14 == 0) goto L_0x0488
            if (r15 != 0) goto L_0x048a
        L_0x0488:
            r0 = 1
            goto L_0x048b
        L_0x048a:
            r0 = 0
        L_0x048b:
            r12[r15] = r0
            r8 = r33
            long r0 = (long) r8
            long r4 = r4 + r0
            r0 = 1
            int r15 = r15 + r0
            r3 = r32
            r8 = r40
            r10 = r41
            r9 = r42
            r0 = r43
            r7 = r44
            r1 = r45
            r32 = r46
            goto L_0x03fd
        L_0x04a5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            r1 = 0
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x04b7:
            r1 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x04c9:
            r0 = r1
            r44 = r7
            r41 = r10
            r46 = r32
            r0.OooO0Oo = r4
            r10 = r27
            r11 = r41
        L_0x04d6:
            r1 = 1
            goto L_0x04ee
        L_0x04d8:
            r0 = r1
            r35 = r2
            r28 = r3
            r39 = r4
            r31 = r5
            r44 = r7
            r30 = r8
            r29 = r9
            r33 = r11
            r46 = r12
            r38 = r14
            goto L_0x04d6
        L_0x04ee:
            int r7 = r44 + 1
            r1 = r0
            r3 = r28
            r9 = r29
            r8 = r30
            r5 = r31
            r2 = r35
            r14 = r38
            r4 = r39
            r12 = r46
            r6 = 1953658222(0x7472756e, float:7.683823E31)
            r0 = r53
            goto L_0x0310
        L_0x0508:
            r0 = r1
            r35 = r2
            r39 = r4
            r31 = r5
            r30 = r8
            r29 = r9
            r10 = r12
            r38 = r14
            oOOO0O0O.o00OO0O.OooOOoo r1 = r10.DxDJysLV5r
            oOOO0O0O.o00OO0O.OooOOOo r1 = r1.HISPj7KHQ7
            java.lang.Object r2 = r0.OooO0o
            oOOO0O0O.o00OO0O.OooO0OO r2 = (oOOO0O0O.o00OO0O.OooO0OO) r2
            r2.getClass()
            int r2 = r2.HISPj7KHQ7
            oOOO0O0O.o00OO0O.OooOOo0 r1 = r1.HISPj7KHQ7(r2)
            r2 = 1935763834(0x7361697a, float:1.785898E31)
            r11 = r38
            oOOO0O0O.o00OO0O.Wja3o2vx62 r2 = r11.R7N8DF4OVS(r2)
            if (r2 == 0) goto L_0x05a8
            r1.getClass()
            oOOO0O0O.o00O00O.OooOOOo r2 = r2.eyd3OXAZgV
            r3 = 8
            r2.OooOooO(r3)
            int r4 = r2.OooO0OO()
            r5 = 1
            r4 = r4 & r5
            if (r4 != r5) goto L_0x0547
            r2.OooOooo(r3)
        L_0x0547:
            int r3 = r2.OooOOo()
            int r4 = r2.OooOo0O()
            int r5 = r0.DxDJysLV5r
            if (r4 > r5) goto L_0x0591
            int r5 = r1.DxDJysLV5r
            if (r3 != 0) goto L_0x056e
            boolean[] r3 = r0.OooO0O0
            r6 = 0
            r7 = 0
        L_0x055b:
            if (r6 >= r4) goto L_0x056c
            int r8 = r2.OooOOo()
            int r7 = r7 + r8
            if (r8 <= r5) goto L_0x0566
            r8 = 1
            goto L_0x0567
        L_0x0566:
            r8 = 0
        L_0x0567:
            r3[r6] = r8
            r8 = 1
            int r6 = r6 + r8
            goto L_0x055b
        L_0x056c:
            r5 = 0
            goto L_0x057b
        L_0x056e:
            if (r3 <= r5) goto L_0x0572
            r2 = 1
            goto L_0x0573
        L_0x0572:
            r2 = 0
        L_0x0573:
            int r7 = r3 * r4
            boolean[] r3 = r0.OooO0O0
            r5 = 0
            java.util.Arrays.fill(r3, r5, r4, r2)
        L_0x057b:
            boolean[] r2 = r0.OooO0O0
            int r3 = r0.DxDJysLV5r
            java.util.Arrays.fill(r2, r4, r3, r5)
            if (r7 <= 0) goto L_0x05a8
            java.lang.Object r2 = r0.OooO0oo
            oOOO0O0O.o00O00O.OooOOOo r2 = (oOOO0O0O.o00O00O.C1913OooOOOo) r2
            r2.OooOoOO(r7)
            r2 = 1
            r0.OooO00o = r2
            r0.OooO0OO = r2
            goto L_0x05a8
        L_0x0591:
            java.lang.String r1 = "Saiz sample count "
            java.lang.String r2 = " is greater than fragment sample count"
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r4, r1, r2)
            int r0 = r0.DxDJysLV5r
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 0
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x05a8:
            r2 = 1935763823(0x7361696f, float:1.7858967E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r2 = r11.R7N8DF4OVS(r2)
            if (r2 == 0) goto L_0x05de
            oOOO0O0O.o00O00O.OooOOOo r2 = r2.eyd3OXAZgV
            r3 = 8
            r2.OooOooO(r3)
            int r4 = r2.OooO0OO()
            r5 = 1
            r6 = r4 & 1
            if (r6 != r5) goto L_0x05c4
            r2.OooOooo(r3)
        L_0x05c4:
            int r3 = r2.OooOo0O()
            if (r3 != r5) goto L_0x05e0
            int r3 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r4)
            long r4 = r0.Wja3o2vx62
            if (r3 != 0) goto L_0x05d7
            long r2 = r2.OooOo00()
            goto L_0x05db
        L_0x05d7:
            long r2 = r2.OooOo0o()
        L_0x05db:
            long r4 = r4 + r2
            r0.Wja3o2vx62 = r4
        L_0x05de:
            r2 = 0
            goto L_0x05f4
        L_0x05e0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected saio entry count: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r2 = 0
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r2)
            throw r0
        L_0x05f4:
            r3 = 1936027235(0x73656e63, float:1.8177412E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r3 = r11.R7N8DF4OVS(r3)
            if (r3 == 0) goto L_0x0603
            oOOO0O0O.o00O00O.OooOOOo r3 = r3.eyd3OXAZgV
            r4 = 0
            cWbN6pumKk(r3, r4, r0)
        L_0x0603:
            if (r1 == 0) goto L_0x0609
            java.lang.String r1 = r1.Wja3o2vx62
            r5 = r1
            goto L_0x060a
        L_0x0609:
            r5 = r2
        L_0x060a:
            r1 = r2
            r3 = r1
            r4 = 0
        L_0x060d:
            int r6 = r35.size()
            if (r4 >= r6) goto L_0x064b
            r11 = r35
            java.lang.Object r6 = r11.get(r4)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r6 = (oOOO0O0O.o00OO0O.Wja3o2vx62) r6
            oOOO0O0O.o00O00O.OooOOOo r7 = r6.eyd3OXAZgV
            r8 = 1935828848(0x73626770, float:1.7937577E31)
            r9 = 1936025959(0x73656967, float:1.817587E31)
            int r6 = r6.Wja3o2vx62
            if (r6 != r8) goto L_0x0635
            r12 = 12
            r7.OooOooO(r12)
            int r6 = r7.OooO0OO()
            if (r6 != r9) goto L_0x0633
            r1 = r7
        L_0x0633:
            r6 = 1
            goto L_0x0647
        L_0x0635:
            r12 = 12
            r8 = 1936158820(0x73677064, float:1.8336489E31)
            if (r6 != r8) goto L_0x0633
            r7.OooOooO(r12)
            int r6 = r7.OooO0OO()
            if (r6 != r9) goto L_0x0633
            r3 = r7
            goto L_0x0633
        L_0x0647:
            int r4 = r4 + r6
            r35 = r11
            goto L_0x060d
        L_0x064b:
            r11 = r35
            r6 = 1
            r12 = 12
            if (r1 == 0) goto L_0x0654
            if (r3 != 0) goto L_0x0658
        L_0x0654:
            r13 = 4
            r14 = 2
            goto L_0x06f1
        L_0x0658:
            r4 = 8
            r1.OooOooO(r4)
            int r7 = r1.OooO0OO()
            int r7 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r7)
            r13 = 4
            r1.OooOooo(r13)
            if (r7 != r6) goto L_0x066e
            r1.OooOooo(r13)
        L_0x066e:
            int r1 = r1.OooO0OO()
            if (r1 != r6) goto L_0x06ea
            r3.OooOooO(r4)
            int r1 = r3.OooO0OO()
            int r1 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r1)
            r3.OooOooo(r13)
            if (r1 != r6) goto L_0x0695
            long r6 = r3.OooOo00()
            int r1 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r1 == 0) goto L_0x068e
            r14 = 2
            goto L_0x069b
        L_0x068e:
            java.lang.String r0 = "Variable length description in sgpd found (unsupported)"
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r0)
            throw r0
        L_0x0695:
            r14 = 2
            if (r1 < r14) goto L_0x069b
            r3.OooOooo(r13)
        L_0x069b:
            long r6 = r3.OooOo00()
            r8 = 1
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x06e3
            r1 = 1
            r3.OooOooo(r1)
            int r4 = r3.OooOOo()
            r6 = r4 & 240(0xf0, float:3.36E-43)
            int r8 = r6 >> 4
            r9 = r4 & 15
            int r4 = r3.OooOOo()
            if (r4 != r1) goto L_0x06bb
            r4 = 1
            goto L_0x06bc
        L_0x06bb:
            r4 = 0
        L_0x06bc:
            if (r4 != 0) goto L_0x06bf
            goto L_0x06f1
        L_0x06bf:
            int r6 = r3.OooOOo()
            r1 = 16
            byte[] r7 = new byte[r1]
            r10 = 0
            r3.OooO00o(r7, r10, r1)
            if (r6 != 0) goto L_0x06d6
            int r1 = r3.OooOOo()
            byte[] r2 = new byte[r1]
            r3.OooO00o(r2, r10, r1)
        L_0x06d6:
            r10 = r2
            r1 = 1
            r0.OooO00o = r1
            oOOO0O0O.o00OO0O.OooOOo0 r1 = new oOOO0O0O.o00OO0O.OooOOo0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r0.OooO0oO = r1
            goto L_0x06f1
        L_0x06e3:
            java.lang.String r0 = "Entry count in sgpd != 1 (unsupported)."
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r0)
            throw r0
        L_0x06ea:
            java.lang.String r0 = "Entry count in sbgp != 1 (unsupported)."
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r0)
            throw r0
        L_0x06f1:
            int r1 = r11.size()
            r4 = 0
        L_0x06f6:
            if (r4 >= r1) goto L_0x072d
            java.lang.Object r2 = r11.get(r4)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r2 = (oOOO0O0O.o00OO0O.Wja3o2vx62) r2
            int r3 = r2.Wja3o2vx62
            r5 = 1970628964(0x75756964, float:3.1109627E32)
            if (r3 != r5) goto L_0x0722
            oOOO0O0O.o00O00O.OooOOOo r2 = r2.eyd3OXAZgV
            r3 = 8
            r2.OooOooO(r3)
            r5 = r31
            r6 = 0
            r7 = 16
            r2.OooO00o(r5, r6, r7)
            byte[] r6 = PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE
            boolean r6 = java.util.Arrays.equals(r5, r6)
            if (r6 != 0) goto L_0x071d
            goto L_0x0720
        L_0x071d:
            cWbN6pumKk(r2, r7, r0)
        L_0x0720:
            r2 = 1
            goto L_0x0729
        L_0x0722:
            r5 = r31
            r3 = 8
            r7 = 16
            goto L_0x0720
        L_0x0729:
            int r4 = r4 + r2
            r31 = r5
            goto L_0x06f6
        L_0x072d:
            r5 = r31
            r2 = 1
            r3 = 8
            r7 = 16
            goto L_0x074b
        L_0x0735:
            r22 = r1
            r23 = r3
            r39 = r4
            r20 = r6
            r24 = r7
            r30 = r8
            r29 = r9
            r7 = 16
            r12 = 12
            r13 = 4
            r14 = 2
            r3 = r2
            r2 = 1
        L_0x074b:
            int r8 = r30 + 1
            r0 = r53
            r2 = r3
            r6 = r20
            r1 = r22
            r3 = r23
            r7 = r24
            r9 = r29
            r4 = r39
            goto L_0x01ad
        L_0x075e:
            r3 = r2
            r29 = r9
            r2 = 0
            r7 = 16
            r13 = 4
            r14 = 2
            androidx.media3.common.DrmInitData r0 = HISPj7KHQ7(r29)
            r1 = r53
            if (r0 == 0) goto L_0x07b9
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r4 = r1.trackBundles
            int r4 = r4.size()
            r5 = 0
        L_0x0775:
            if (r5 >= r4) goto L_0x07b9
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r6 = r1.trackBundles
            java.lang.Object r6 = r6.valueAt(r5)
            oOOO0O0O.o00OO0O.OooO0o r6 = (oOOO0O0O.o00OO0O.OooO0o) r6
            oOOO0O0O.o00OO0O.OooOOoo r8 = r6.DxDJysLV5r
            oOOO0O0O.o00OO0O.OooOOOo r8 = r8.HISPj7KHQ7
            oOOO0O0O.o00OO0O.OooOOo r9 = r6.Wja3o2vx62
            java.lang.Object r9 = r9.OooO0o
            oOOO0O0O.o00OO0O.OooO0OO r9 = (oOOO0O0O.o00OO0O.OooO0OO) r9
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            int r9 = r9.HISPj7KHQ7
            oOOO0O0O.o00OO0O.OooOOo0 r8 = r8.HISPj7KHQ7(r9)
            if (r8 == 0) goto L_0x0796
            java.lang.String r8 = r8.Wja3o2vx62
            goto L_0x0797
        L_0x0796:
            r8 = r2
        L_0x0797:
            androidx.media3.common.DrmInitData r8 = r0.HISPj7KHQ7(r8)
            oOOO0O0O.o00OO0O.OooOOoo r9 = r6.DxDJysLV5r
            oOOO0O0O.o00OO0O.OooOOOo r9 = r9.HISPj7KHQ7
            androidx.media3.common.Wja3o2vx62 r9 = r9.R7N8DF4OVS
            r9.getClass()
            oOOO0O0O.o00O000.OooOO0O r10 = new oOOO0O0O.o00O000.OooOO0O
            r10.<init>(r9)
            r10.Oooo0o0(r8)
            androidx.media3.common.Wja3o2vx62 r8 = new androidx.media3.common.Wja3o2vx62
            r8.<init>(r10)
            oOOO0O0O.o00O0OoO.OoooO00 r6 = r6.HISPj7KHQ7
            r6.Wja3o2vx62(r8)
            r6 = 1
            int r5 = r5 + r6
            goto L_0x0775
        L_0x07b9:
            long r4 = r1.pendingSeekTimeUs
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x07fe
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r0 = r1.trackBundles
            int r0 = r0.size()
            r4 = 0
        L_0x07cb:
            if (r4 >= r0) goto L_0x07f5
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r2 = r1.trackBundles
            java.lang.Object r2 = r2.valueAt(r4)
            oOOO0O0O.o00OO0O.OooO0o r2 = (oOOO0O0O.o00OO0O.OooO0o) r2
            long r5 = r1.pendingSeekTimeUs
            int r8 = r2.R7N8DF4OVS
        L_0x07d9:
            oOOO0O0O.o00OO0O.OooOOo r9 = r2.Wja3o2vx62
            int r10 = r9.DxDJysLV5r
            if (r8 >= r10) goto L_0x07f2
            long[] r10 = r9.SJowARcXwM
            r10 = r10[r8]
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 > 0) goto L_0x07f2
            boolean[] r9 = r9.OyIbF7L6XB
            boolean r9 = r9[r8]
            if (r9 == 0) goto L_0x07ef
            r2.OyIbF7L6XB = r8
        L_0x07ef:
            r9 = 1
            int r8 = r8 + r9
            goto L_0x07d9
        L_0x07f2:
            r9 = 1
            int r4 = r4 + r9
            goto L_0x07cb
        L_0x07f5:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 1
            r1.pendingSeekTimeUs = r4
            goto L_0x081c
        L_0x07fe:
            r9 = 1
            goto L_0x081c
        L_0x0800:
            r1 = r0
            r3 = r2
            r7 = 16
            r9 = 1
            r13 = 4
            r14 = 2
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r0 = r1.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x081c
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r0 = r1.containerAtoms
            java.lang.Object r0 = r0.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r0 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r0
            java.util.ArrayList r0 = r0.BsUTWEAMAI
            r0.add(r8)
        L_0x081c:
            r0 = r1
            r2 = r3
            r6 = r9
            goto L_0x0005
        L_0x0821:
            r1 = r0
            r0 = 0
            r1.parserState = r0
            r1.atomHeaderBytesRead = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0O.C2247OooO0oO.SJowARcXwM(long):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v53, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v60, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v66, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v68, resolved type: boolean} */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x019c, code lost:
        if ((r8 & 31) != 6) goto L_0x01a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01ab, code lost:
        if (((r8 & 126) >> r2) == 39) goto L_0x01ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01ad, code lost:
        r5 = r2;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(oOOO0O0O.o00O0OoO.C2187OooOOo0 r33, oOOO0O0O.o00O0OoO.C2201Oooo00o r34) {
        /*
            r32 = this;
            r0 = r32
            r1 = r33
        L_0x0004:
            r2 = 1
        L_0x0005:
            int r3 = r0.parserState
            r4 = 0
            r5 = 1701671783(0x656d7367, float:7.0083103E22)
            r6 = 1936286840(0x73696478, float:1.8491255E31)
            r8 = 0
            r9 = 2
            if (r3 == 0) goto L_0x0551
            java.lang.String r11 = "FragmentedMp4Extractor"
            if (r3 == r2) goto L_0x0303
            r5 = 3
            r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 == r9) goto L_0x02a7
            oOOO0O0O.o00OO0O.OooO0o r3 = r0.currentTrackBundle
            if (r3 != 0) goto L_0x0093
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r3 = r0.trackBundles
            int r6 = r3.size()
            r15 = r4
            r13 = r12
            r12 = r8
        L_0x002b:
            if (r15 >= r6) goto L_0x0060
            java.lang.Object r16 = r3.valueAt(r15)
            r9 = r16
            oOOO0O0O.o00OO0O.OooO0o r9 = (oOOO0O0O.o00OO0O.OooO0o) r9
            boolean r16 = r9.currentlyInFragment
            if (r16 != 0) goto L_0x0043
            int r10 = r9.R7N8DF4OVS
            oOOO0O0O.o00OO0O.OooOOoo r7 = r9.DxDJysLV5r
            int r7 = r7.Wja3o2vx62
            if (r10 == r7) goto L_0x005d
        L_0x0043:
            boolean r7 = r9.currentlyInFragment
            if (r7 == 0) goto L_0x0052
            int r7 = r9.SJowARcXwM
            oOOO0O0O.o00OO0O.OooOOo r10 = r9.Wja3o2vx62
            int r10 = r10.eyd3OXAZgV
            if (r7 != r10) goto L_0x0052
            goto L_0x005d
        L_0x0052:
            long r18 = r9.DxDJysLV5r()
            int r7 = (r18 > r13 ? 1 : (r18 == r13 ? 0 : -1))
            if (r7 >= 0) goto L_0x005d
            r12 = r9
            r13 = r18
        L_0x005d:
            int r15 = r15 + r2
            r9 = 2
            goto L_0x002b
        L_0x0060:
            if (r12 != 0) goto L_0x007b
            long r5 = r0.endOfMdatPosition
            long r9 = r33.getPosition()
            long r5 = r5 - r9
            int r3 = (int) r5
            if (r3 < 0) goto L_0x0074
            r1.skipFully(r3)
            r0.parserState = r4
            r0.atomHeaderBytesRead = r4
            goto L_0x0005
        L_0x0074:
            java.lang.String r1 = "Offset to end of mdat was negative."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r8)
            throw r1
        L_0x007b:
            long r6 = r12.DxDJysLV5r()
            long r9 = r33.getPosition()
            long r6 = r6 - r9
            int r3 = (int) r6
            if (r3 >= 0) goto L_0x008d
            java.lang.String r3 = "Ignoring negative offset to sample data."
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r11, r3)
            r3 = r4
        L_0x008d:
            r1.skipFully(r3)
            r0.currentTrackBundle = r12
            r3 = r12
        L_0x0093:
            int r6 = r0.parserState
            r7 = 6
            if (r6 != r5) goto L_0x012d
            int r6 = r3.R7N8DF4OVS()
            r0.sampleSize = r6
            int r9 = r3.R7N8DF4OVS
            int r10 = r3.OyIbF7L6XB
            if (r9 >= r10) goto L_0x00dc
            r1.skipFully(r6)
            oOOO0O0O.o00OO0O.OooOOo0 r1 = r3.cWbN6pumKk()
            if (r1 != 0) goto L_0x00ae
            goto L_0x00cf
        L_0x00ae:
            oOOO0O0O.o00OO0O.OooOOo r2 = r3.Wja3o2vx62
            java.lang.Object r6 = r2.OooO0oo
            oOOO0O0O.o00O00O.OooOOOo r6 = (oOOO0O0O.o00O00O.C1913OooOOOo) r6
            int r1 = r1.DxDJysLV5r
            if (r1 == 0) goto L_0x00bb
            r6.OooOooo(r1)
        L_0x00bb:
            int r1 = r3.R7N8DF4OVS
            boolean r9 = r2.OooO00o
            if (r9 == 0) goto L_0x00cf
            boolean[] r2 = r2.OooO0O0
            boolean r1 = r2[r1]
            if (r1 == 0) goto L_0x00cf
            int r1 = r6.OooOo()
            int r1 = r1 * r7
            r6.OooOooo(r1)
        L_0x00cf:
            boolean r1 = r3.SJowARcXwM()
            if (r1 != 0) goto L_0x00d7
            r0.currentTrackBundle = r8
        L_0x00d7:
            r0.parserState = r5
            r1 = r4
            goto L_0x02a6
        L_0x00dc:
            oOOO0O0O.o00OO0O.OooOOoo r9 = r3.DxDJysLV5r
            oOOO0O0O.o00OO0O.OooOOOo r9 = r9.HISPj7KHQ7
            int r9 = r9.cWbN6pumKk
            if (r9 != r2) goto L_0x00ec
            r9 = 8
            int r6 = r6 - r9
            r0.sampleSize = r6
            r1.skipFully(r9)
        L_0x00ec:
            oOOO0O0O.o00OO0O.OooOOoo r6 = r3.DxDJysLV5r
            oOOO0O0O.o00OO0O.OooOOOo r6 = r6.HISPj7KHQ7
            androidx.media3.common.Wja3o2vx62 r6 = r6.R7N8DF4OVS
            java.lang.String r6 = r6.OooO0o0
            java.lang.String r9 = "audio/ac4"
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x0119
            int r6 = r0.sampleSize
            r9 = 7
            int r6 = r3.OyIbF7L6XB(r6, r9)
            r0.sampleBytesWritten = r6
            int r6 = r0.sampleSize
            oOOO0O0O.o00O00O.OooOOOo r10 = r0.scratch
            oOOO0O0O.o00O0OoO.C2215R7N8DF4OVS.HISPj7KHQ7(r6, r10)
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.scratch
            oOOO0O0O.o00O0OoO.OoooO00 r10 = r3.HISPj7KHQ7
            r10.eyd3OXAZgV(r6, r9, r4)
            int r6 = r0.sampleBytesWritten
            int r6 = r6 + r9
            r0.sampleBytesWritten = r6
            goto L_0x0121
        L_0x0119:
            int r6 = r0.sampleSize
            int r6 = r3.OyIbF7L6XB(r6, r4)
            r0.sampleBytesWritten = r6
        L_0x0121:
            int r6 = r0.sampleSize
            int r9 = r0.sampleBytesWritten
            int r6 = r6 + r9
            r0.sampleSize = r6
            r6 = 4
            r0.parserState = r6
            r0.sampleCurrentNalBytesRemaining = r4
        L_0x012d:
            oOOO0O0O.o00OO0O.OooOOoo r6 = r3.DxDJysLV5r
            oOOO0O0O.o00OO0O.OooOOOo r6 = r6.HISPj7KHQ7
            long r9 = r3.BsUTWEAMAI()
            oOOO0O0O.o00O00O.OooOo0O r11 = r0.timestampAdjuster
            if (r11 == 0) goto L_0x013d
            long r9 = r11.HISPj7KHQ7(r9)
        L_0x013d:
            int r11 = r6.OooO00o
            oOOO0O0O.o00O0OoO.OoooO00 r12 = r3.HISPj7KHQ7
            if (r11 == 0) goto L_0x0226
            oOOO0O0O.o00O00O.OooOOOo r11 = r0.nalPrefix
            byte[] r11 = r11.DxDJysLV5r()
            r11[r4] = r4
            r11[r2] = r4
            r13 = 2
            r11[r13] = r4
            int r13 = r6.OooO00o
            int r14 = r13 + 1
            r15 = 4
            int r13 = 4 - r13
        L_0x0157:
            int r15 = r0.sampleBytesWritten
            int r5 = r0.sampleSize
            if (r15 >= r5) goto L_0x0238
            int r5 = r0.sampleCurrentNalBytesRemaining
            java.lang.String r15 = "video/hevc"
            androidx.media3.common.Wja3o2vx62 r8 = r6.R7N8DF4OVS
            if (r5 != 0) goto L_0x01cb
            r1.readFully(r11, r13, r14)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalPrefix
            r5.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalPrefix
            int r5 = r5.OooO0OO()
            if (r5 < r2) goto L_0x01c3
            int r5 = r5 - r2
            r0.sampleCurrentNalBytesRemaining = r5
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalStartCode
            r5.OooOooO(r4)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalStartCode
            r7 = 4
            r12.eyd3OXAZgV(r5, r7, r4)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalPrefix
            r12.eyd3OXAZgV(r5, r2, r4)
            oOOO0O0O.o00O0OoO.OoooO00[] r5 = r0.ceaTrackOutputs
            int r5 = r5.length
            if (r5 <= 0) goto L_0x01af
            java.lang.String r5 = r8.OooO0o0
            byte r8 = r11[r7]
            java.lang.String r7 = "video/avc"
            boolean r7 = r7.equals(r5)
            if (r7 == 0) goto L_0x019f
            r7 = r8 & 31
            r4 = 6
            if (r7 == r4) goto L_0x01ad
            goto L_0x01a0
        L_0x019f:
            r4 = 6
        L_0x01a0:
            boolean r5 = r15.equals(r5)
            if (r5 == 0) goto L_0x01b0
            r5 = r8 & 126(0x7e, float:1.77E-43)
            int r5 = r5 >> r2
            r7 = 39
            if (r5 != r7) goto L_0x01b0
        L_0x01ad:
            r5 = r2
            goto L_0x01b1
        L_0x01af:
            r4 = 6
        L_0x01b0:
            r5 = 0
        L_0x01b1:
            r0.processSeiNalUnitPayload = r5
            int r5 = r0.sampleBytesWritten
            int r5 = r5 + 5
            r0.sampleBytesWritten = r5
            int r5 = r0.sampleSize
            int r5 = r5 + r13
            r0.sampleSize = r5
            r7 = r4
            r4 = 0
            r5 = 3
        L_0x01c1:
            r8 = 0
            goto L_0x0157
        L_0x01c3:
            java.lang.String r1 = "Invalid NAL length"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x01cb:
            r4 = r7
            boolean r7 = r0.processSeiNalUnitPayload
            if (r7 == 0) goto L_0x0212
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.nalBuffer
            r7.OooOoOO(r5)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalBuffer
            byte[] r5 = r5.DxDJysLV5r()
            int r7 = r0.sampleCurrentNalBytesRemaining
            r4 = 0
            r1.readFully(r5, r4, r7)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalBuffer
            int r7 = r0.sampleCurrentNalBytesRemaining
            r12.eyd3OXAZgV(r5, r7, r4)
            int r4 = r0.sampleCurrentNalBytesRemaining
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalBuffer
            byte[] r5 = r5.DxDJysLV5r()
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.nalBuffer
            int r7 = r7.R7N8DF4OVS()
            int r5 = oOOO0O0O.oOO00O.DxDJysLV5r.R7N8DF4OVS(r5, r7)
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.nalBuffer
            java.lang.String r8 = r8.OooO0o0
            boolean r8 = r15.equals(r8)
            r7.OooOooO(r8)
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.nalBuffer
            r7.OooOoo(r5)
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.nalBuffer
            oOOO0O0O.o00O0OoO.OoooO00[] r7 = r0.ceaTrackOutputs
            oOOO0O0O.o00O0OoO.C2176OooO0o0.HISPj7KHQ7(r9, r5, r7)
            goto L_0x0218
        L_0x0212:
            r4 = 0
            int r5 = r12.DxDJysLV5r(r1, r5, r4)
            r4 = r5
        L_0x0218:
            int r5 = r0.sampleBytesWritten
            int r5 = r5 + r4
            r0.sampleBytesWritten = r5
            int r5 = r0.sampleCurrentNalBytesRemaining
            int r5 = r5 - r4
            r0.sampleCurrentNalBytesRemaining = r5
            r4 = 0
            r5 = 3
            r7 = 6
            goto L_0x01c1
        L_0x0226:
            int r4 = r0.sampleBytesWritten
            int r5 = r0.sampleSize
            if (r4 >= r5) goto L_0x0238
            int r5 = r5 - r4
            r4 = 0
            int r5 = r12.DxDJysLV5r(r1, r5, r4)
            int r4 = r0.sampleBytesWritten
            int r4 = r4 + r5
            r0.sampleBytesWritten = r4
            goto L_0x0226
        L_0x0238:
            int r20 = r3.eyd3OXAZgV()
            oOOO0O0O.o00OO0O.OooOOo0 r1 = r3.cWbN6pumKk()
            if (r1 == 0) goto L_0x0247
            oOOO0O0O.o00O0OoO.Oooo r1 = r1.eyd3OXAZgV
            r23 = r1
            goto L_0x0249
        L_0x0247:
            r23 = 0
        L_0x0249:
            int r1 = r0.sampleSize
            r22 = 0
            r17 = r12
            r18 = r9
            r21 = r1
            r17.HISPj7KHQ7(r18, r20, r21, r22, r23)
        L_0x0256:
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.OooO0o0> r1 = r0.pendingMetadataSampleInfos
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0299
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.OooO0o0> r1 = r0.pendingMetadataSampleInfos
            java.lang.Object r1 = r1.removeFirst()
            oOOO0O0O.o00OO0O.OooO0o0 r1 = (oOOO0O0O.o00OO0O.C2246OooO0o0) r1
            int r4 = r0.pendingMetadataSampleBytes
            int r5 = r1.eyd3OXAZgV
            int r4 = r4 - r5
            r0.pendingMetadataSampleBytes = r4
            boolean r4 = r1.Wja3o2vx62
            long r5 = r1.HISPj7KHQ7
            if (r4 == 0) goto L_0x0274
            long r5 = r5 + r9
        L_0x0274:
            oOOO0O0O.o00O00O.OooOo0O r4 = r0.timestampAdjuster
            if (r4 == 0) goto L_0x027c
            long r5 = r4.HISPj7KHQ7(r5)
        L_0x027c:
            oOOO0O0O.o00O0OoO.OoooO00[] r4 = r0.emsgTrackOutputs
            int r7 = r4.length
            r8 = 0
        L_0x0280:
            if (r8 >= r7) goto L_0x0256
            r11 = r4[r8]
            int r15 = r0.pendingMetadataSampleBytes
            r17 = 0
            r14 = 1
            int r12 = r1.eyd3OXAZgV
            r16 = r12
            r12 = r5
            r18 = r15
            r15 = r16
            r16 = r18
            r11.HISPj7KHQ7(r12, r14, r15, r16, r17)
            int r8 = r8 + r2
            goto L_0x0280
        L_0x0299:
            boolean r1 = r3.SJowARcXwM()
            if (r1 != 0) goto L_0x02a2
            r1 = 0
            r0.currentTrackBundle = r1
        L_0x02a2:
            r1 = 3
            r0.parserState = r1
            r1 = 0
        L_0x02a6:
            return r1
        L_0x02a7:
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r3 = r0.trackBundles
            int r3 = r3.size()
            r4 = 0
            r5 = 0
        L_0x02af:
            if (r5 >= r3) goto L_0x02d0
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r6 = r0.trackBundles
            java.lang.Object r6 = r6.valueAt(r5)
            oOOO0O0O.o00OO0O.OooO0o r6 = (oOOO0O0O.o00OO0O.OooO0o) r6
            oOOO0O0O.o00OO0O.OooOOo r6 = r6.Wja3o2vx62
            boolean r7 = r6.OooO0OO
            if (r7 == 0) goto L_0x02ce
            long r6 = r6.Wja3o2vx62
            int r8 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r8 >= 0) goto L_0x02ce
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r4 = r0.trackBundles
            java.lang.Object r4 = r4.valueAt(r5)
            oOOO0O0O.o00OO0O.OooO0o r4 = (oOOO0O0O.o00OO0O.OooO0o) r4
            r12 = r6
        L_0x02ce:
            int r5 = r5 + r2
            goto L_0x02af
        L_0x02d0:
            if (r4 != 0) goto L_0x02d7
            r3 = 3
            r0.parserState = r3
            goto L_0x0005
        L_0x02d7:
            long r5 = r33.getPosition()
            long r12 = r12 - r5
            int r3 = (int) r12
            if (r3 < 0) goto L_0x02fb
            r1.skipFully(r3)
            oOOO0O0O.o00OO0O.OooOOo r3 = r4.Wja3o2vx62
            java.lang.Object r4 = r3.OooO0oo
            oOOO0O0O.o00O00O.OooOOOo r4 = (oOOO0O0O.o00O00O.C1913OooOOOo) r4
            byte[] r5 = r4.DxDJysLV5r()
            int r6 = r4.R7N8DF4OVS()
            r7 = 0
            r1.readFully(r5, r7, r6)
            r4.OooOooO(r7)
            r3.OooO0OO = r7
            goto L_0x0005
        L_0x02fb:
            java.lang.String r1 = "Offset to encryption data was negative."
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0303:
            long r3 = r0.atomSize
            int r3 = (int) r3
            int r4 = r0.atomHeaderBytesRead
            int r3 = r3 - r4
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.atomData
            if (r4 == 0) goto L_0x0545
            byte[] r7 = r4.DxDJysLV5r()
            r8 = 8
            r1.readFully(r7, r8, r3)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r3 = new oOOO0O0O.o00OO0O.Wja3o2vx62
            int r7 = r0.atomType
            r3.<init>(r7, r4)
            long r8 = r33.getPosition()
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r10 = r0.containerAtoms
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L_0x0338
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r4 = r0.containerAtoms
            java.lang.Object r4 = r4.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r4 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r4
            java.util.ArrayList r4 = r4.DxDJysLV5r
            r4.add(r3)
            goto L_0x0548
        L_0x0338:
            if (r7 != r6) goto L_0x03f6
            r3 = 8
            r4.OooOooO(r3)
            int r3 = r4.OooO0OO()
            int r3 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r3)
            r5 = 4
            r4.OooOooo(r5)
            long r5 = r4.OooOo00()
            if (r3 != 0) goto L_0x035b
            long r10 = r4.OooOo00()
            long r12 = r4.OooOo00()
        L_0x0359:
            long r12 = r12 + r8
            goto L_0x0364
        L_0x035b:
            long r10 = r4.OooOo0o()
            long r12 = r4.OooOo0o()
            goto L_0x0359
        L_0x0364:
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.math.RoundingMode r23 = java.math.RoundingMode.FLOOR
            r19 = 1000000(0xf4240, double:4.940656E-318)
            r17 = r10
            r21 = r5
            long r7 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r17, r19, r21, r23)
            r3 = 2
            r4.OooOooo(r3)
            int r3 = r4.OooOo()
            int[] r9 = new int[r3]
            long[] r14 = new long[r3]
            long[] r15 = new long[r3]
            long[] r2 = new long[r3]
            r17 = r7
            r24 = r12
            r11 = r10
            r10 = 0
        L_0x0389:
            if (r10 >= r3) goto L_0x03d1
            int r13 = r4.OooO0OO()
            r19 = -2147483648(0xffffffff80000000, float:-0.0)
            r19 = r13 & r19
            if (r19 != 0) goto L_0x03c9
            long r19 = r4.OooOo00()
            r21 = 2147483647(0x7fffffff, float:NaN)
            r13 = r13 & r21
            r9[r10] = r13
            r14[r10] = r24
            r2[r10] = r17
            long r11 = r11 + r19
            java.math.RoundingMode r23 = java.math.RoundingMode.FLOOR
            r19 = 1000000(0xf4240, double:4.940656E-318)
            r17 = r11
            r21 = r5
            long r17 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r17, r19, r21, r23)
            r19 = r2[r10]
            long r19 = r17 - r19
            r15[r10] = r19
            r13 = 4
            r4.OooOooo(r13)
            r13 = r9[r10]
            r19 = r5
            long r5 = (long) r13
            long r24 = r24 + r5
            r5 = 1
            int r10 = r10 + r5
            r5 = r19
            goto L_0x0389
        L_0x03c9:
            java.lang.String r1 = "Unhandled indirect reference"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x03d1:
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            oOOO0O0O.o00O0OoO.OooO0o r4 = new oOOO0O0O.o00O0OoO.OooO0o
            r4.<init>(r9, r14, r15, r2)
            android.util.Pair r2 = android.util.Pair.create(r3, r4)
            java.lang.Object r3 = r2.first
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            r0.segmentIndexEarliestPresentationTimeUs = r3
            oOOO0O0O.o00O0OoO.OooOOo r3 = r0.extractorOutput
            java.lang.Object r2 = r2.second
            oOOO0O0O.o00O0OoO.Oooo0OO r2 = (oOOO0O0O.o00O0OoO.C2203Oooo0OO) r2
            r3.SJowARcXwM(r2)
            r2 = 1
            r0.haveOutputSeekMap = r2
            goto L_0x0548
        L_0x03f6:
            if (r7 != r5) goto L_0x0548
            oOOO0O0O.o00O0OoO.OoooO00[] r2 = r0.emsgTrackOutputs
            int r2 = r2.length
            if (r2 != 0) goto L_0x03ff
            goto L_0x0548
        L_0x03ff:
            r2 = 8
            r4.OooOooO(r2)
            int r2 = r4.OooO0OO()
            int r2 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r2)
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto L_0x045c
            r3 = 1
            if (r2 == r3) goto L_0x041d
            java.lang.String r3 = "Skipping unsupported emsg version: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r2, r3, r11)
            goto L_0x0548
        L_0x041d:
            long r2 = r4.OooOo00()
            long r12 = r4.OooOo0o()
            java.math.RoundingMode r7 = java.math.RoundingMode.FLOOR
            r14 = 1000000(0xf4240, double:4.940656E-318)
            r16 = r2
            r18 = r7
            long r8 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r12, r14, r16, r18)
            long r12 = r4.OooOo00()
            r14 = 1000(0x3e8, double:4.94E-321)
            r16 = r2
            r18 = r7
            long r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r12, r14, r16, r18)
            long r10 = r4.OooOo00()
            java.lang.String r7 = r4.OooOOO0()
            r7.getClass()
            java.lang.String r12 = r4.OooOOO0()
            r12.getClass()
            r27 = r2
            r2 = r5
            r25 = r7
            r29 = r10
            r26 = r12
            goto L_0x04a8
        L_0x045c:
            java.lang.String r7 = r4.OooOOO0()
            r7.getClass()
            java.lang.String r12 = r4.OooOOO0()
            r12.getClass()
            long r2 = r4.OooOo00()
            long r13 = r4.OooOo00()
            java.math.RoundingMode r8 = java.math.RoundingMode.FLOOR
            r15 = 1000000(0xf4240, double:4.940656E-318)
            r17 = r2
            r19 = r8
            long r9 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r13, r15, r17, r19)
            long r13 = r0.segmentIndexEarliestPresentationTimeUs
            int r11 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r11 == 0) goto L_0x0489
            long r13 = r13 + r9
            r20 = r13
            goto L_0x048b
        L_0x0489:
            r20 = r5
        L_0x048b:
            long r13 = r4.OooOo00()
            r15 = 1000(0x3e8, double:4.94E-321)
            r17 = r2
            r19 = r8
            long r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r13, r15, r17, r19)
            long r13 = r4.OooOo00()
            r27 = r2
            r25 = r7
            r2 = r9
            r26 = r12
            r29 = r13
            r8 = r20
        L_0x04a8:
            int r7 = r4.HISPj7KHQ7()
            byte[] r7 = new byte[r7]
            int r10 = r4.HISPj7KHQ7()
            r11 = 0
            r4.OooO00o(r7, r11, r10)
            androidx.media3.extractor.metadata.emsg.EventMessage r4 = new androidx.media3.extractor.metadata.emsg.EventMessage
            r24 = r4
            r31 = r7
            r24.<init>(r25, r26, r27, r29, r31)
            oOOO0O0O.o00O00O.OooOOOo r7 = new oOOO0O0O.o00O00O.OooOOOo
            oOOO0O0O.o00O0oo0.Wja3o2vx62 r10 = r0.eventMessageEncoder
            byte[] r4 = r10.HISPj7KHQ7(r4)
            r7.<init>((byte[]) r4)
            int r4 = r7.HISPj7KHQ7()
            oOOO0O0O.o00O0OoO.OoooO00[] r10 = r0.emsgTrackOutputs
            int r11 = r10.length
            r12 = 0
        L_0x04d2:
            if (r12 >= r11) goto L_0x04e0
            r13 = r10[r12]
            r14 = 0
            r7.OooOooO(r14)
            r13.eyd3OXAZgV(r7, r4, r14)
            r13 = 1
            int r12 = r12 + r13
            goto L_0x04d2
        L_0x04e0:
            r13 = 1
            int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x04f5
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.OooO0o0> r5 = r0.pendingMetadataSampleInfos
            oOOO0O0O.o00OO0O.OooO0o0 r6 = new oOOO0O0O.o00OO0O.OooO0o0
            r6.<init>(r2, r13, r4)
            r5.addLast(r6)
            int r2 = r0.pendingMetadataSampleBytes
            int r2 = r2 + r4
            r0.pendingMetadataSampleBytes = r2
            goto L_0x0548
        L_0x04f5:
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.OooO0o0> r2 = r0.pendingMetadataSampleInfos
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x050e
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.OooO0o0> r2 = r0.pendingMetadataSampleInfos
            oOOO0O0O.o00OO0O.OooO0o0 r3 = new oOOO0O0O.o00OO0O.OooO0o0
            r5 = 0
            r3.<init>(r8, r5, r4)
            r2.addLast(r3)
            int r2 = r0.pendingMetadataSampleBytes
            int r2 = r2 + r4
            r0.pendingMetadataSampleBytes = r2
            goto L_0x0548
        L_0x050e:
            oOOO0O0O.o00O00O.OooOo0O r2 = r0.timestampAdjuster
            if (r2 == 0) goto L_0x0529
            boolean r2 = r2.cWbN6pumKk()
            if (r2 != 0) goto L_0x0529
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.OooO0o0> r2 = r0.pendingMetadataSampleInfos
            oOOO0O0O.o00OO0O.OooO0o0 r3 = new oOOO0O0O.o00OO0O.OooO0o0
            r5 = 0
            r3.<init>(r8, r5, r4)
            r2.addLast(r3)
            int r2 = r0.pendingMetadataSampleBytes
            int r2 = r2 + r4
            r0.pendingMetadataSampleBytes = r2
            goto L_0x0548
        L_0x0529:
            oOOO0O0O.o00O00O.OooOo0O r2 = r0.timestampAdjuster
            if (r2 == 0) goto L_0x0531
            long r8 = r2.HISPj7KHQ7(r8)
        L_0x0531:
            oOOO0O0O.o00O0OoO.OoooO00[] r2 = r0.emsgTrackOutputs
            int r3 = r2.length
            r5 = 0
        L_0x0535:
            if (r5 >= r3) goto L_0x0548
            r10 = r2[r5]
            r16 = 0
            r13 = 1
            r15 = 0
            r11 = r8
            r14 = r4
            r10.HISPj7KHQ7(r11, r13, r14, r15, r16)
            r6 = 1
            int r5 = r5 + r6
            goto L_0x0535
        L_0x0545:
            r1.skipFully(r3)
        L_0x0548:
            long r2 = r33.getPosition()
            r0.SJowARcXwM(r2)
            goto L_0x0004
        L_0x0551:
            int r2 = r0.atomHeaderBytesRead
            if (r2 != 0) goto L_0x057e
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.atomHeader
            byte[] r2 = r2.DxDJysLV5r()
            r3 = 0
            r4 = 8
            r7 = 1
            boolean r2 = r1.readFully(r2, r3, r4, r7)
            if (r2 != 0) goto L_0x0567
            r1 = -1
            return r1
        L_0x0567:
            r0.atomHeaderBytesRead = r4
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.atomHeader
            r2.OooOooO(r3)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.atomHeader
            long r2 = r2.OooOo00()
            r0.atomSize = r2
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.atomHeader
            int r2 = r2.OooO0OO()
            r0.atomType = r2
        L_0x057e:
            long r2 = r0.atomSize
            r7 = 1
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 != 0) goto L_0x059f
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.atomHeader
            byte[] r2 = r2.DxDJysLV5r()
            r3 = 8
            r1.readFully(r2, r3, r3)
            int r2 = r0.atomHeaderBytesRead
            int r2 = r2 + r3
            r0.atomHeaderBytesRead = r2
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.atomHeader
            long r2 = r2.OooOo0o()
            r0.atomSize = r2
            goto L_0x05d0
        L_0x059f:
            r7 = 0
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 != 0) goto L_0x05d0
            long r2 = r33.getLength()
            r7 = -1
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 != 0) goto L_0x05c1
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r4 = r0.containerAtoms
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x05c1
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r2 = r0.containerAtoms
            java.lang.Object r2 = r2.peek()
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r2 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r2
            long r2 = r2.eyd3OXAZgV
        L_0x05c1:
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x05d0
            long r7 = r33.getPosition()
            long r2 = r2 - r7
            int r4 = r0.atomHeaderBytesRead
            long r7 = (long) r4
            long r2 = r2 + r7
            r0.atomSize = r2
        L_0x05d0:
            long r2 = r0.atomSize
            int r4 = r0.atomHeaderBytesRead
            long r7 = (long) r4
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 < 0) goto L_0x0760
            long r2 = r33.getPosition()
            int r4 = r0.atomHeaderBytesRead
            long r7 = (long) r4
            long r2 = r2 - r7
            int r4 = r0.atomType
            r7 = 1835295092(0x6d646174, float:4.4175247E27)
            r8 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r4 == r8) goto L_0x05ed
            if (r4 != r7) goto L_0x0600
        L_0x05ed:
            boolean r4 = r0.haveOutputSeekMap
            if (r4 != 0) goto L_0x0600
            oOOO0O0O.o00O0OoO.OooOOo r4 = r0.extractorOutput
            oOOO0O0O.o00O0OoO.Oooo0O0 r9 = new oOOO0O0O.o00O0OoO.Oooo0O0
            long r10 = r0.durationUs
            r9.<init>(r10, r2)
            r4.SJowARcXwM(r9)
            r4 = 1
            r0.haveOutputSeekMap = r4
        L_0x0600:
            int r4 = r0.atomType
            if (r4 != r8) goto L_0x0621
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r4 = r0.trackBundles
            int r4 = r4.size()
            r9 = 0
        L_0x060b:
            if (r9 >= r4) goto L_0x0621
            android.util.SparseArray<oOOO0O0O.o00OO0O.OooO0o> r10 = r0.trackBundles
            java.lang.Object r10 = r10.valueAt(r9)
            oOOO0O0O.o00OO0O.OooO0o r10 = (oOOO0O0O.o00OO0O.OooO0o) r10
            oOOO0O0O.o00OO0O.OooOOo r10 = r10.Wja3o2vx62
            r10.getClass()
            r10.Wja3o2vx62 = r2
            r10.HISPj7KHQ7 = r2
            r10 = 1
            int r9 = r9 + r10
            goto L_0x060b
        L_0x0621:
            int r4 = r0.atomType
            if (r4 != r7) goto L_0x0632
            r7 = 0
            r0.currentTrackBundle = r7
            long r4 = r0.atomSize
            long r2 = r2 + r4
            r0.endOfMdatPosition = r2
            r2 = 2
            r0.parserState = r2
            goto L_0x0004
        L_0x0632:
            r2 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r4 == r2) goto L_0x065c
            r2 = 1953653099(0x7472616b, float:7.681346E31)
            if (r4 == r2) goto L_0x065c
            r2 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r4 == r2) goto L_0x065c
            r2 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r4 == r2) goto L_0x065c
            r2 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r4 == r2) goto L_0x065c
            if (r4 == r8) goto L_0x065c
            r2 = 1953653094(0x74726166, float:7.6813435E31)
            if (r4 == r2) goto L_0x065c
            r2 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r4 == r2) goto L_0x065c
            r2 = 1701082227(0x65647473, float:6.742798E22)
            if (r4 != r2) goto L_0x065f
        L_0x065c:
            r2 = 1
            goto L_0x0735
        L_0x065f:
            r2 = 1751411826(0x68646c72, float:4.3148E24)
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r4 == r2) goto L_0x06fe
            r2 = 1835296868(0x6d646864, float:4.418049E27)
            if (r4 == r2) goto L_0x06fe
            r2 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r4 == r2) goto L_0x06fe
            if (r4 == r6) goto L_0x06fe
            r2 = 1937011556(0x73747364, float:1.9367383E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1937011827(0x73747473, float:1.9367711E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1668576371(0x63747473, float:4.5093966E21)
            if (r4 == r2) goto L_0x06fe
            r2 = 1937011555(0x73747363, float:1.9367382E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1937011578(0x7374737a, float:1.936741E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r4 == r2) goto L_0x06fe
            r2 = 1937011571(0x73747373, float:1.9367401E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1952867444(0x74666474, float:7.3014264E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1952868452(0x74666864, float:7.301914E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1953196132(0x746b6864, float:7.46037E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1953654136(0x74726578, float:7.6818474E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1953658222(0x7472756e, float:7.683823E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1886614376(0x70737368, float:3.013775E29)
            if (r4 == r2) goto L_0x06fe
            r2 = 1935763834(0x7361697a, float:1.785898E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1935763823(0x7361696f, float:1.7858967E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1936027235(0x73656e63, float:1.8177412E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1970628964(0x75756964, float:3.1109627E32)
            if (r4 == r2) goto L_0x06fe
            r2 = 1935828848(0x73626770, float:1.7937577E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1936158820(0x73677064, float:1.8336489E31)
            if (r4 == r2) goto L_0x06fe
            r2 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r4 == r2) goto L_0x06fe
            r2 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r4 == r2) goto L_0x06fe
            if (r4 != r5) goto L_0x06e9
            goto L_0x06fe
        L_0x06e9:
            long r2 = r0.atomSize
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 > 0) goto L_0x06f7
            r2 = 0
            r0.atomData = r2
            r2 = 1
            r0.parserState = r2
            goto L_0x0005
        L_0x06f7:
            java.lang.String r1 = "Skipping atom with length > 2147483647 (unsupported)."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x06fe:
            int r2 = r0.atomHeaderBytesRead
            r3 = 8
            if (r2 != r3) goto L_0x072e
            long r4 = r0.atomSize
            int r2 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r2 > 0) goto L_0x0727
            oOOO0O0O.o00O00O.OooOOOo r2 = new oOOO0O0O.o00O00O.OooOOOo
            long r4 = r0.atomSize
            int r4 = (int) r4
            r2.<init>((int) r4)
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.atomHeader
            byte[] r4 = r4.DxDJysLV5r()
            byte[] r5 = r2.DxDJysLV5r()
            r6 = 0
            java.lang.System.arraycopy(r4, r6, r5, r6, r3)
            r0.atomData = r2
            r2 = 1
            r0.parserState = r2
            goto L_0x0005
        L_0x0727:
            java.lang.String r1 = "Leaf atom with length > 2147483647 (unsupported)."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x072e:
            java.lang.String r1 = "Leaf atom defines extended atom size (unsupported)."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x0735:
            long r3 = r33.getPosition()
            long r5 = r0.atomSize
            long r3 = r3 + r5
            r5 = 8
            long r3 = r3 - r5
            java.util.ArrayDeque<oOOO0O0O.o00OO0O.HISPj7KHQ7> r5 = r0.containerAtoms
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r6 = new oOOO0O0O.o00OO0O.HISPj7KHQ7
            int r7 = r0.atomType
            r6.<init>(r7, r3)
            r5.push(r6)
            long r5 = r0.atomSize
            int r7 = r0.atomHeaderBytesRead
            long r7 = (long) r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x0759
            r0.SJowARcXwM(r3)
            goto L_0x0005
        L_0x0759:
            r3 = 0
            r0.parserState = r3
            r0.atomHeaderBytesRead = r3
            goto L_0x0005
        L_0x0760:
            java.lang.String r1 = "Atom size less than header length (unsupported)."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0O.C2247OooO0oO.Wja3o2vx62(oOOO0O0O.o00O0OoO.OooOOo0, oOOO0O0O.o00O0OoO.Oooo00o):int");
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        int i;
        C2186OooOOo oooOO0 = (this.flags & 32) == 0 ? new C2267OooOO0(oooOOo, this.subtitleParserFactory) : oooOOo;
        this.extractorOutput = oooOO0;
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
        C2210OoooO00[] ooooO00Arr = new C2210OoooO00[2];
        this.emsgTrackOutputs = ooooO00Arr;
        C2210OoooO00 ooooO00 = this.additionalEmsgTrackOutput;
        if (ooooO00 != null) {
            ooooO00Arr[0] = ooooO00;
            i = 1;
        } else {
            i = 0;
        }
        int i2 = 100;
        if ((this.flags & 4) != 0) {
            ooooO00Arr[i] = oooOO0.track(100, 5);
            i2 = 101;
            i++;
        }
        C2210OoooO00[] ooooO00Arr2 = (C2210OoooO00[]) C1919OooOo0o.OooOo(this.emsgTrackOutputs, i);
        this.emsgTrackOutputs = ooooO00Arr2;
        for (C2210OoooO00 Wja3o2vx62 : ooooO00Arr2) {
            Wja3o2vx62.Wja3o2vx62(EMSG_FORMAT);
        }
        this.ceaTrackOutputs = new C2210OoooO00[this.closedCaptionFormats.size()];
        int i3 = 0;
        while (i3 < this.ceaTrackOutputs.length) {
            C2210OoooO00 track = this.extractorOutput.track(i2, 3);
            track.Wja3o2vx62(this.closedCaptionFormats.get(i3));
            this.ceaTrackOutputs[i3] = track;
            i3++;
            i2++;
        }
        C2250OooOOOo oooOOOo = this.sideloadedTrack;
        if (oooOOOo != null) {
            this.trackBundles.put(0, new OooO0o(oooOOo.track(0, oooOOOo.Wja3o2vx62), new C2253OooOOoo(this.sideloadedTrack, new long[0], new int[0], 0, new long[0], new int[0], 0), new OooO0OO(0, 0, 0, 0)));
            this.extractorOutput.endTracks();
        }
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        int size = this.trackBundles.size();
        for (int i = 0; i < size; i++) {
            this.trackBundles.valueAt(i).OooO00o();
        }
        this.pendingMetadataSampleInfos.clear();
        this.pendingMetadataSampleBytes = 0;
        this.pendingSeekTimeUs = j2;
        this.containerAtoms.clear();
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }
}
