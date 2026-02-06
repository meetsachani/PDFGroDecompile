package oOOO0O0O.o0OOoOOO;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.o00OO0O.C2251OooOOo;
import oOOO0O0O.o00OO0O.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4227DxDJysLV5r;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOo0oO.C4343SJowARcXwM;
import oOOO0O0O.o0OOo0oO.C4345cWbN6pumKk;
import oOOO0O0O.o0OOooO.C4491Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0OOoOOO.OooO0Oo  reason: case insensitive filesystem */
public final class C4390OooO0Oo implements C4316OooO0o {
    private static final Oooo000 EMSG_FORMAT;
    private static final int EXTRA_TRACKS_BASE_ID = 100;
    private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final int SAMPLE_GROUP_TYPE_seig = 1936025959;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_ENCRYPTION_DATA = 2;
    private static final int STATE_READING_SAMPLE_CONTINUE = 4;
    private static final int STATE_READING_SAMPLE_START = 3;
    private static final String TAG = "FragmentedMp4Extractor";
    @Nullable
    private final C4336OooOoO0 additionalEmsgTrackOutput;
    @Nullable
    private C4643OooOoo0 atomData;
    private final C4643OooOoo0 atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private C4336OooOoO0[] ceaTrackOutputs;
    private final List<Oooo000> closedCaptionFormats;
    private final ArrayDeque<C4385HISPj7KHQ7> containerAtoms;
    @Nullable
    private C4389OooO0OO currentTrackBundle;
    private long durationUs;
    private C4336OooOoO0[] emsgTrackOutputs;
    private long endOfMdatPosition;
    private final C4491Wja3o2vx62 eventMessageEncoder;
    private C4319OooO0oo extractorOutput;
    private final int flags;
    private boolean haveOutputSeekMap;
    private final C4643OooOoo0 nalBuffer;
    private final C4643OooOoo0 nalPrefix;
    private final C4643OooOoo0 nalStartCode;
    private int parserState;
    private int pendingMetadataSampleBytes;
    private final ArrayDeque<C4388OooO0O0> pendingMetadataSampleInfos;
    private long pendingSeekTimeUs;
    private boolean processSeiNalUnitPayload;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private final C4643OooOoo0 scratch;
    private final byte[] scratchBytes;
    private long segmentIndexEarliestPresentationTimeUs;
    @Nullable
    private final C4399OooOOO0 sideloadedTrack = null;
    @Nullable
    private final C4649Oooo0OO timestampAdjuster = null;
    private final SparseArray<C4389OooO0OO> trackBundles;

    static {
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.OoooOO0(MimeTypes.APPLICATION_EMSG);
        EMSG_FORMAT = new Oooo000(oooOooo);
    }

    public C4390OooO0Oo(int i) {
        List emptyList = Collections.emptyList();
        this.flags = i;
        this.closedCaptionFormats = Collections.unmodifiableList(emptyList);
        this.additionalEmsgTrackOutput = null;
        this.eventMessageEncoder = new C4491Wja3o2vx62();
        this.atomHeader = new C4643OooOoo0(16);
        this.nalStartCode = new C4643OooOoo0(OooOo.HISPj7KHQ7);
        this.nalPrefix = new C4643OooOoo0(5);
        this.nalBuffer = new C4643OooOoo0();
        byte[] bArr = new byte[16];
        this.scratchBytes = bArr;
        this.scratch = new C4643OooOoo0(bArr);
        this.containerAtoms = new ArrayDeque<>();
        this.pendingMetadataSampleInfos = new ArrayDeque<>();
        this.trackBundles = new SparseArray<>();
        this.durationUs = C.TIME_UNSET;
        this.pendingSeekTimeUs = C.TIME_UNSET;
        this.segmentIndexEarliestPresentationTimeUs = C.TIME_UNSET;
        this.extractorOutput = C4319OooO0oo.OooOOO;
        this.emsgTrackOutputs = new C4336OooOoO0[0];
        this.ceaTrackOutputs = new C4336OooOoO0[0];
    }

    public static void BsUTWEAMAI(C4643OooOoo0 oooOoo0, int i, C2251OooOOo oooOOo) {
        oooOoo0.OooOoOO(i + 8);
        int OooO00o = oooOoo0.OooO00o();
        if ((OooO00o & 1) == 0) {
            boolean z = (OooO00o & 2) != 0;
            int OooOo00 = oooOoo0.OooOo00();
            if (OooOo00 == 0) {
                Arrays.fill(oooOOo.OooO0O0, 0, oooOOo.DxDJysLV5r, false);
            } else if (OooOo00 == oooOOo.DxDJysLV5r) {
                Arrays.fill(oooOOo.OooO0O0, 0, OooOo00, z);
                int HISPj7KHQ7 = oooOoo0.HISPj7KHQ7();
                C4643OooOoo0 oooOoo02 = (C4643OooOoo0) oooOOo.OooO0oo;
                oooOoo02.OooOo(HISPj7KHQ7);
                oooOOo.OooO00o = true;
                oooOOo.OooO0OO = true;
                oooOoo0.OyIbF7L6XB(oooOoo02.DxDJysLV5r(), 0, oooOoo02.R7N8DF4OVS());
                oooOoo02.OooOoOO(0);
                oooOOo.OooO0OO = false;
            } else {
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(OooOo00, "Senc sample count ", " is different from fragment sample count");
                OooOO0.append(oooOOo.DxDJysLV5r);
                throw ParserException.createForMalformedContainer(OooOO0.toString(), (Throwable) null);
            }
        } else {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
    }

    public static DrmInitData HISPj7KHQ7(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            C4404Wja3o2vx62 wja3o2vx62 = (C4404Wja3o2vx62) arrayList.get(i);
            if (wja3o2vx62.Wja3o2vx62 == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] DxDJysLV5r = wja3o2vx62.eyd3OXAZgV.DxDJysLV5r();
                C4394OooO0oo HISPj7KHQ7 = C4386OooO.HISPj7KHQ7(DxDJysLV5r);
                UUID HISPj7KHQ72 = HISPj7KHQ7 == null ? null : HISPj7KHQ7.uuid;
                if (HISPj7KHQ72 == null) {
                    C4632OooOOOo.R7N8DF4OVS(TAG, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new DrmInitData.SchemeData(HISPj7KHQ72, (String) null, MimeTypes.VIDEO_MP4, DxDJysLV5r));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new DrmInitData((String) null, false, (DrmInitData.SchemeData[]) arrayList2.toArray(new DrmInitData.SchemeData[0]));
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        return C4397OooOO0o.HISPj7KHQ7(oooO0oO, true, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v37, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: oOOO0O0O.o0OOoOOO.OooO00o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x03bf  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x03c1  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x03ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(long r52) {
        /*
            r51 = this;
            r0 = r51
            r2 = 8
            r5 = 1
        L_0x0005:
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r6 = r0.containerAtoms
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x07e0
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r6 = r0.containerAtoms
            java.lang.Object r6 = r6.peek()
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r6 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r6
            long r8 = r6.eyd3OXAZgV
            int r6 = (r8 > r52 ? 1 : (r8 == r52 ? 0 : -1))
            if (r6 != 0) goto L_0x07e0
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r6 = r0.containerAtoms
            java.lang.Object r6 = r6.pop()
            r8 = r6
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r8 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r8
            int r6 = r8.Wja3o2vx62
            java.util.ArrayList r9 = r8.DxDJysLV5r
            r10 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r11 = 12
            if (r6 != r10) goto L_0x0199
            oOOO0O0O.o0OOoOOO.OooOOO0 r6 = r0.sideloadedTrack
            if (r6 != 0) goto L_0x0035
            r6 = r5
            goto L_0x0036
        L_0x0035:
            r6 = 0
        L_0x0036:
            if (r6 == 0) goto L_0x0191
            com.google.android.exoplayer2.drm.DrmInitData r6 = HISPj7KHQ7(r9)
            r9 = 1836475768(0x6d766578, float:4.7659988E27)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r9 = r8.BsUTWEAMAI(r9)
            r9.getClass()
            android.util.SparseArray r15 = new android.util.SparseArray
            r15.<init>()
            java.util.ArrayList r9 = r9.DxDJysLV5r
            int r10 = r9.size()
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
        L_0x0057:
            if (r14 >= r10) goto L_0x00c2
            java.lang.Object r16 = r9.get(r14)
            r1 = r16
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r1 = (oOOO0O0O.o0OOoOOO.C4404Wja3o2vx62) r1
            int r4 = r1.Wja3o2vx62
            r7 = 1953654136(0x74726578, float:7.6818474E31)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r1.eyd3OXAZgV
            if (r4 != r7) goto L_0x009f
            r1.OooOoOO(r11)
            int r4 = r1.OooO00o()
            int r7 = r1.OooO00o()
            int r7 = r7 - r5
            int r11 = r1.OooO00o()
            int r3 = r1.OooO00o()
            int r1 = r1.OooO00o()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            oOOO0O0O.o0OOoOOO.OooO00o r5 = new oOOO0O0O.o0OOoOOO.OooO00o
            r5.<init>(r7, r11, r3, r1)
            android.util.Pair r1 = android.util.Pair.create(r4, r5)
            java.lang.Object r3 = r1.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r1 = r1.second
            oOOO0O0O.o0OOoOOO.OooO00o r1 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r1
            r15.put(r3, r1)
            goto L_0x00bc
        L_0x009f:
            r3 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r4 != r3) goto L_0x00bc
            r1.OooOoOO(r2)
            int r3 = r1.OooO00o()
            int r3 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r3)
            if (r3 != 0) goto L_0x00b7
            long r3 = r1.OooOOo()
        L_0x00b5:
            r12 = r3
            goto L_0x00bc
        L_0x00b7:
            long r3 = r1.OooOo0()
            goto L_0x00b5
        L_0x00bc:
            r1 = 1
            int r14 = r14 + r1
            r5 = r1
            r11 = 12
            goto L_0x0057
        L_0x00c2:
            r1 = r5
            oOOO0O0O.o0OOo0oO.OooOOOo r9 = new oOOO0O0O.o0OOo0oO.OooOOOo
            r9.<init>()
            int r3 = r0.flags
            r4 = 16
            r3 = r3 & r4
            if (r3 == 0) goto L_0x00d1
            r3 = r1
            goto L_0x00d2
        L_0x00d1:
            r3 = 0
        L_0x00d2:
            oOOO0O0O.o00OO0O.OooO0Oo r4 = new oOOO0O0O.o00OO0O.OooO0Oo
            r4.<init>(r0, r1)
            r14 = 0
            r10 = r12
            r12 = r6
            r13 = r3
            r1 = r15
            r15 = r4
            java.util.ArrayList r3 = oOOO0O0O.o0OOoOOO.C4401OyIbF7L6XB.BsUTWEAMAI(r8, r9, r10, r12, r13, r14, r15)
            int r4 = r3.size()
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r5 = r0.trackBundles
            int r5 = r5.size()
            if (r5 != 0) goto L_0x0138
            r5 = 0
        L_0x00ee:
            if (r5 >= r4) goto L_0x0132
            java.lang.Object r6 = r3.get(r5)
            oOOO0O0O.o0OOoOOO.OooOOOO r6 = (oOOO0O0O.o0OOoOOO.C4400OooOOOO) r6
            oOOO0O0O.o0OOoOOO.OooOOO0 r7 = r6.HISPj7KHQ7
            oOOO0O0O.o0OOoOOO.OooO0OO r8 = new oOOO0O0O.o0OOoOOO.OooO0OO
            oOOO0O0O.o0OOo0oO.OooO0oo r9 = r0.extractorOutput
            int r10 = r7.Wja3o2vx62
            oOOO0O0O.o0OOo0oO.OooOoO0 r9 = r9.track(r5, r10)
            int r10 = r1.size()
            int r11 = r7.HISPj7KHQ7
            r12 = 1
            if (r10 != r12) goto L_0x0113
            r10 = 0
            java.lang.Object r12 = r1.valueAt(r10)
            oOOO0O0O.o0OOoOOO.OooO00o r12 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r12
            goto L_0x011d
        L_0x0113:
            java.lang.Object r10 = r1.get(r11)
            r12 = r10
            oOOO0O0O.o0OOoOOO.OooO00o r12 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r12
            r12.getClass()
        L_0x011d:
            r8.<init>(r9, r6, r12)
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r6 = r0.trackBundles
            r6.put(r11, r8)
            long r8 = r0.durationUs
            long r6 = r7.BsUTWEAMAI
            long r6 = java.lang.Math.max(r8, r6)
            r0.durationUs = r6
            r6 = 1
            int r5 = r5 + r6
            goto L_0x00ee
        L_0x0132:
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r0.extractorOutput
            r1.endTracks()
            goto L_0x0188
        L_0x0138:
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r5 = r0.trackBundles
            int r5 = r5.size()
            if (r5 != r4) goto L_0x0142
            r5 = 1
            goto L_0x0143
        L_0x0142:
            r5 = 0
        L_0x0143:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r5)
            r5 = 0
        L_0x0147:
            if (r5 >= r4) goto L_0x0188
            java.lang.Object r6 = r3.get(r5)
            oOOO0O0O.o0OOoOOO.OooOOOO r6 = (oOOO0O0O.o0OOoOOO.C4400OooOOOO) r6
            oOOO0O0O.o0OOoOOO.OooOOO0 r7 = r6.HISPj7KHQ7
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r8 = r0.trackBundles
            int r9 = r7.HISPj7KHQ7
            java.lang.Object r8 = r8.get(r9)
            oOOO0O0O.o0OOoOOO.OooO0OO r8 = (oOOO0O0O.o0OOoOOO.C4389OooO0OO) r8
            int r9 = r1.size()
            r10 = 1
            if (r9 != r10) goto L_0x016a
            r9 = 0
            java.lang.Object r7 = r1.valueAt(r9)
            oOOO0O0O.o0OOoOOO.OooO00o r7 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r7
            goto L_0x0175
        L_0x016a:
            int r7 = r7.HISPj7KHQ7
            java.lang.Object r7 = r1.get(r7)
            oOOO0O0O.o0OOoOOO.OooO00o r7 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r7
            r7.getClass()
        L_0x0175:
            r8.DxDJysLV5r = r6
            r8.BsUTWEAMAI = r7
            oOOO0O0O.o0OOoOOO.OooOOO0 r6 = r6.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.Oooo000 r6 = r6.R7N8DF4OVS
            oOOO0O0O.o0OOo0oO.OooOoO0 r7 = r8.HISPj7KHQ7
            r7.Wja3o2vx62(r6)
            r8.OooO00o()
            r6 = 1
            int r5 = r5 + r6
            goto L_0x0147
        L_0x0188:
            r1 = r0
            r3 = r2
            r6 = 16
            r9 = 1
            r13 = 4
            r14 = 2
            goto L_0x07db
        L_0x0191:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected moov box."
            r1.<init>(r2)
            throw r1
        L_0x0199:
            r1 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r6 != r1) goto L_0x07bf
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r1 = r0.trackBundles
            oOOO0O0O.o0OOoOOO.OooOOO0 r3 = r0.sideloadedTrack
            if (r3 == 0) goto L_0x01a6
            r3 = 1
            goto L_0x01a7
        L_0x01a6:
            r3 = 0
        L_0x01a7:
            int r4 = r0.flags
            byte[] r5 = r0.scratchBytes
            java.util.ArrayList r6 = r8.BsUTWEAMAI
            int r7 = r6.size()
            r10 = 0
        L_0x01b2:
            if (r10 >= r7) goto L_0x071d
            java.lang.Object r11 = r6.get(r10)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r11 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r11
            int r14 = r11.Wja3o2vx62
            r15 = 1953653094(0x74726166, float:7.6813435E31)
            if (r14 != r15) goto L_0x06f4
            r14 = 1952868452(0x74666864, float:7.301914E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r14 = r11.R7N8DF4OVS(r14)
            r14.getClass()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r14 = r14.eyd3OXAZgV
            r14.OooOoOO(r2)
            int r15 = r14.OooO00o()
            int r12 = r14.OooO00o()
            if (r3 == 0) goto L_0x01e2
            r13 = 0
            java.lang.Object r12 = r1.valueAt(r13)
        L_0x01df:
            oOOO0O0O.o0OOoOOO.OooO0OO r12 = (oOOO0O0O.o0OOoOOO.C4389OooO0OO) r12
            goto L_0x01e7
        L_0x01e2:
            java.lang.Object r12 = r1.get(r12)
            goto L_0x01df
        L_0x01e7:
            if (r12 != 0) goto L_0x01ef
            r21 = r1
            r19 = r9
            r12 = 0
            goto L_0x024a
        L_0x01ef:
            r13 = 1
            r19 = r15 & 1
            oOOO0O0O.o00OO0O.OooOOo r13 = r12.Wja3o2vx62
            if (r19 == 0) goto L_0x0201
            r19 = r9
            long r8 = r14.OooOo0()
            r13.HISPj7KHQ7 = r8
            r13.Wja3o2vx62 = r8
            goto L_0x0203
        L_0x0201:
            r19 = r9
        L_0x0203:
            oOOO0O0O.o0OOoOOO.OooO00o r8 = r12.BsUTWEAMAI
            r9 = 2
            r20 = r15 & 2
            if (r20 == 0) goto L_0x0213
            int r9 = r14.OooO00o()
            r18 = 1
            int r9 = r9 + -1
            goto L_0x0215
        L_0x0213:
            int r9 = r8.HISPj7KHQ7
        L_0x0215:
            r20 = r15 & 8
            if (r20 == 0) goto L_0x0222
            int r20 = r14.OooO00o()
            r2 = r20
        L_0x021f:
            r17 = 16
            goto L_0x0225
        L_0x0222:
            int r2 = r8.Wja3o2vx62
            goto L_0x021f
        L_0x0225:
            r21 = r15 & 16
            if (r21 == 0) goto L_0x0234
            int r21 = r14.OooO00o()
            r50 = r21
            r21 = r1
            r1 = r50
            goto L_0x0238
        L_0x0234:
            r21 = r1
            int r1 = r8.eyd3OXAZgV
        L_0x0238:
            r15 = r15 & 32
            if (r15 == 0) goto L_0x0241
            int r8 = r14.OooO00o()
            goto L_0x0243
        L_0x0241:
            int r8 = r8.DxDJysLV5r
        L_0x0243:
            oOOO0O0O.o0OOoOOO.OooO00o r14 = new oOOO0O0O.o0OOoOOO.OooO00o
            r14.<init>(r9, r2, r1, r8)
            r13.OooO0o = r14
        L_0x024a:
            if (r12 != 0) goto L_0x0261
            r23 = r3
            r45 = r4
            r22 = r6
            r27 = r7
            r29 = r10
            r2 = 1
            r3 = 8
            r6 = 16
            r12 = 12
            r13 = 4
            r14 = 2
            goto L_0x070a
        L_0x0261:
            oOOO0O0O.o00OO0O.OooOOo r1 = r12.Wja3o2vx62
            long r8 = r1.OooO0Oo
            boolean r2 = r1.OooO0o0
            r12.OooO00o()
            r12.currentlyInFragment = true
            r13 = 1952867444(0x74666474, float:7.3014264E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r13 = r11.R7N8DF4OVS(r13)
            if (r13 == 0) goto L_0x029b
            r14 = 2
            r15 = r4 & 2
            if (r15 != 0) goto L_0x029b
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r13.eyd3OXAZgV
            r8 = 8
            r2.OooOoOO(r8)
            int r8 = r2.OooO00o()
            int r8 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r8)
            r9 = 1
            if (r8 != r9) goto L_0x0292
            long r13 = r2.OooOo0()
            goto L_0x0296
        L_0x0292:
            long r13 = r2.OooOOo()
        L_0x0296:
            r1.OooO0Oo = r13
            r1.OooO0o0 = r9
            goto L_0x029f
        L_0x029b:
            r1.OooO0Oo = r8
            r1.OooO0o0 = r2
        L_0x029f:
            java.util.ArrayList r2 = r11.DxDJysLV5r
            int r8 = r2.size()
            r9 = 0
            r13 = 0
            r14 = 0
        L_0x02a8:
            r15 = 1953658222(0x7472756e, float:7.683823E31)
            if (r9 >= r8) goto L_0x02d5
            java.lang.Object r22 = r2.get(r9)
            r23 = r3
            r3 = r22
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r3 = (oOOO0O0O.o0OOoOOO.C4404Wja3o2vx62) r3
            r22 = r6
            int r6 = r3.Wja3o2vx62
            if (r6 != r15) goto L_0x02ce
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r3.eyd3OXAZgV
            r6 = 12
            r3.OooOoOO(r6)
            int r3 = r3.OooOo00()
            if (r3 <= 0) goto L_0x02ce
            int r14 = r14 + r3
            r3 = 1
            int r13 = r13 + r3
            goto L_0x02cf
        L_0x02ce:
            r3 = 1
        L_0x02cf:
            int r9 = r9 + r3
            r6 = r22
            r3 = r23
            goto L_0x02a8
        L_0x02d5:
            r23 = r3
            r22 = r6
            r3 = 0
            r12.SJowARcXwM = r3
            r12.cWbN6pumKk = r3
            r12.R7N8DF4OVS = r3
            r1.eyd3OXAZgV = r13
            r1.DxDJysLV5r = r14
            int[] r3 = r1.R7N8DF4OVS
            int r3 = r3.length
            if (r3 >= r13) goto L_0x02f1
            long[] r3 = new long[r13]
            r1.BsUTWEAMAI = r3
            int[] r3 = new int[r13]
            r1.R7N8DF4OVS = r3
        L_0x02f1:
            int[] r3 = r1.cWbN6pumKk
            int r3 = r3.length
            if (r3 >= r14) goto L_0x030a
            int r14 = r14 * 125
            int r14 = r14 / 100
            int[] r3 = new int[r14]
            r1.cWbN6pumKk = r3
            long[] r3 = new long[r14]
            r1.SJowARcXwM = r3
            boolean[] r3 = new boolean[r14]
            r1.OyIbF7L6XB = r3
            boolean[] r3 = new boolean[r14]
            r1.OooO0O0 = r3
        L_0x030a:
            r3 = 0
            r6 = 0
            r9 = 0
        L_0x030d:
            if (r3 >= r8) goto L_0x04c7
            java.lang.Object r24 = r2.get(r3)
            r13 = r24
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r13 = (oOOO0O0O.o0OOoOOO.C4404Wja3o2vx62) r13
            int r14 = r13.Wja3o2vx62
            if (r14 != r15) goto L_0x049f
            r14 = 1
            int r24 = r6 + 1
            oOOO0O0O.o0Oo0Oo.OooOoo0 r13 = r13.eyd3OXAZgV
            r14 = 8
            r13.OooOoOO(r14)
            int r14 = r13.OooO00o()
            oOOO0O0O.o0OOoOOO.OooOOOO r15 = r12.DxDJysLV5r
            oOOO0O0O.o0OOoOOO.OooOOO0 r15 = r15.HISPj7KHQ7
            r27 = r7
            java.lang.Object r7 = r1.OooO0o
            oOOO0O0O.o0OOoOOO.OooO00o r7 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r7
            int r28 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r28 = r8
            int[] r8 = r1.R7N8DF4OVS
            int r29 = r13.OooOo00()
            r8[r6] = r29
            long[] r8 = r1.BsUTWEAMAI
            r29 = r10
            r30 = r11
            long r10 = r1.HISPj7KHQ7
            r8[r6] = r10
            r18 = 1
            r31 = r14 & 1
            if (r31 == 0) goto L_0x035d
            int r0 = r13.OooO00o()
            r31 = r2
            r32 = r3
            long r2 = (long) r0
            long r10 = r10 + r2
            r8[r6] = r10
        L_0x035b:
            r0 = 4
            goto L_0x0362
        L_0x035d:
            r31 = r2
            r32 = r3
            goto L_0x035b
        L_0x0362:
            r2 = r14 & 4
            if (r2 == 0) goto L_0x0368
            r0 = 1
            goto L_0x0369
        L_0x0368:
            r0 = 0
        L_0x0369:
            int r2 = r7.DxDJysLV5r
            if (r0 == 0) goto L_0x0371
            int r2 = r13.OooO00o()
        L_0x0371:
            r3 = r14 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x0377
            r3 = 1
            goto L_0x0378
        L_0x0377:
            r3 = 0
        L_0x0378:
            r8 = r14 & 512(0x200, float:7.175E-43)
            if (r8 == 0) goto L_0x037e
            r8 = 1
            goto L_0x037f
        L_0x037e:
            r8 = 0
        L_0x037f:
            r10 = r14 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L_0x0385
            r10 = 1
            goto L_0x0386
        L_0x0385:
            r10 = 0
        L_0x0386:
            r11 = r14 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L_0x038c
            r11 = 1
            goto L_0x038d
        L_0x038c:
            r11 = 0
        L_0x038d:
            long[] r14 = r15.SJowARcXwM
            r33 = r2
            if (r14 == 0) goto L_0x03a7
            int r2 = r14.length
            r34 = r5
            r5 = 1
            if (r2 != r5) goto L_0x03a9
            r2 = 0
            r35 = r14[r2]
            r25 = 0
            int r5 = (r35 > r25 ? 1 : (r35 == r25 ? 0 : -1))
            if (r5 != 0) goto L_0x03a9
            long[] r5 = r15.OyIbF7L6XB
            r25 = r5[r2]
            goto L_0x03ab
        L_0x03a7:
            r34 = r5
        L_0x03a9:
            r25 = 0
        L_0x03ab:
            int[] r2 = r1.cWbN6pumKk
            long[] r5 = r1.SJowARcXwM
            boolean[] r14 = r1.OyIbF7L6XB
            r35 = r14
            int r14 = r15.Wja3o2vx62
            r36 = r2
            r2 = 2
            if (r14 != r2) goto L_0x03c1
            r2 = 1
            r14 = r4 & 1
            if (r14 == 0) goto L_0x03c1
            r2 = 1
            goto L_0x03c2
        L_0x03c1:
            r2 = 0
        L_0x03c2:
            int[] r14 = r1.R7N8DF4OVS
            r6 = r14[r6]
            int r6 = r6 + r9
            r14 = r4
            r37 = r5
            long r4 = r1.OooO0Oo
        L_0x03cc:
            if (r9 >= r6) goto L_0x0493
            if (r3 == 0) goto L_0x03dd
            int r38 = r13.OooO00o()
            r39 = r6
            r50 = r38
            r38 = r3
            r3 = r50
            goto L_0x03e3
        L_0x03dd:
            r38 = r3
            int r3 = r7.Wja3o2vx62
            r39 = r6
        L_0x03e3:
            java.lang.String r6 = "Unexpected negative value: "
            if (r3 < 0) goto L_0x0481
            if (r8 == 0) goto L_0x03f4
            int r40 = r13.OooO00o()
            r50 = r40
            r40 = r8
            r8 = r50
            goto L_0x03f8
        L_0x03f4:
            r40 = r8
            int r8 = r7.eyd3OXAZgV
        L_0x03f8:
            if (r8 < 0) goto L_0x046f
            if (r10 == 0) goto L_0x0401
            int r6 = r13.OooO00o()
            goto L_0x040a
        L_0x0401:
            if (r9 != 0) goto L_0x0408
            if (r0 == 0) goto L_0x0408
            r6 = r33
            goto L_0x040a
        L_0x0408:
            int r6 = r7.DxDJysLV5r
        L_0x040a:
            if (r11 == 0) goto L_0x041b
            int r41 = r13.OooO00o()
            r42 = r10
            r43 = r11
            r50 = r41
            r41 = r0
            r0 = r50
            goto L_0x0422
        L_0x041b:
            r41 = r0
            r42 = r10
            r43 = r11
            r0 = 0
        L_0x0422:
            long r10 = (long) r0
            long r10 = r10 + r4
            long r44 = r10 - r25
            r46 = 1000000(0xf4240, double:4.940656E-318)
            long r10 = r15.eyd3OXAZgV
            r48 = r10
            long r10 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r44, r46, r48)
            r37[r9] = r10
            boolean r0 = r1.OooO0o0
            if (r0 != 0) goto L_0x0443
            oOOO0O0O.o0OOoOOO.OooOOOO r0 = r12.DxDJysLV5r
            r44 = r13
            r45 = r14
            long r13 = r0.SJowARcXwM
            long r10 = r10 + r13
            r37[r9] = r10
            goto L_0x0447
        L_0x0443:
            r44 = r13
            r45 = r14
        L_0x0447:
            r36[r9] = r8
            r0 = 16
            int r6 = r6 >> r0
            r0 = 1
            r6 = r6 & r0
            if (r6 != 0) goto L_0x0456
            if (r2 == 0) goto L_0x0454
            if (r9 != 0) goto L_0x0456
        L_0x0454:
            r0 = 1
            goto L_0x0457
        L_0x0456:
            r0 = 0
        L_0x0457:
            r35[r9] = r0
            long r10 = (long) r3
            long r4 = r4 + r10
            r0 = 1
            int r9 = r9 + r0
            r3 = r38
            r6 = r39
            r8 = r40
            r0 = r41
            r10 = r42
            r11 = r43
            r13 = r44
            r14 = r45
            goto L_0x03cc
        L_0x046f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x0481:
            r1 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x0493:
            r39 = r6
            r45 = r14
            r1.OooO0Oo = r4
            r6 = r24
            r9 = r39
        L_0x049d:
            r0 = 1
            goto L_0x04b0
        L_0x049f:
            r31 = r2
            r32 = r3
            r45 = r4
            r34 = r5
            r27 = r7
            r28 = r8
            r29 = r10
            r30 = r11
            goto L_0x049d
        L_0x04b0:
            int r3 = r32 + 1
            r0 = r51
            r7 = r27
            r8 = r28
            r10 = r29
            r11 = r30
            r2 = r31
            r5 = r34
            r4 = r45
            r15 = 1953658222(0x7472756e, float:7.683823E31)
            goto L_0x030d
        L_0x04c7:
            r31 = r2
            r45 = r4
            r34 = r5
            r27 = r7
            r29 = r10
            r30 = r11
            oOOO0O0O.o0OOoOOO.OooOOOO r0 = r12.DxDJysLV5r
            oOOO0O0O.o0OOoOOO.OooOOO0 r0 = r0.HISPj7KHQ7
            java.lang.Object r2 = r1.OooO0o
            oOOO0O0O.o0OOoOOO.OooO00o r2 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r2
            r2.getClass()
            int r2 = r2.HISPj7KHQ7
            oOOO0O0O.o0OOoOOO.OooOOO r0 = r0.HISPj7KHQ7(r2)
            r2 = 1935763834(0x7361697a, float:1.785898E31)
            r11 = r30
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r2 = r11.R7N8DF4OVS(r2)
            if (r2 == 0) goto L_0x0565
            r0.getClass()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r2.eyd3OXAZgV
            r3 = 8
            r2.OooOoOO(r3)
            int r4 = r2.OooO00o()
            r5 = 1
            r4 = r4 & r5
            if (r4 != r5) goto L_0x0504
            r2.OooOoo0(r3)
        L_0x0504:
            int r3 = r2.OooOOOo()
            int r4 = r2.OooOo00()
            int r5 = r1.DxDJysLV5r
            if (r4 > r5) goto L_0x054e
            int r5 = r0.DxDJysLV5r
            if (r3 != 0) goto L_0x052b
            boolean[] r3 = r1.OooO0O0
            r6 = 0
            r7 = 0
        L_0x0518:
            if (r6 >= r4) goto L_0x0529
            int r8 = r2.OooOOOo()
            int r7 = r7 + r8
            if (r8 <= r5) goto L_0x0523
            r8 = 1
            goto L_0x0524
        L_0x0523:
            r8 = 0
        L_0x0524:
            r3[r6] = r8
            r8 = 1
            int r6 = r6 + r8
            goto L_0x0518
        L_0x0529:
            r5 = 0
            goto L_0x0538
        L_0x052b:
            if (r3 <= r5) goto L_0x052f
            r2 = 1
            goto L_0x0530
        L_0x052f:
            r2 = 0
        L_0x0530:
            int r7 = r3 * r4
            boolean[] r3 = r1.OooO0O0
            r5 = 0
            java.util.Arrays.fill(r3, r5, r4, r2)
        L_0x0538:
            boolean[] r2 = r1.OooO0O0
            int r3 = r1.DxDJysLV5r
            java.util.Arrays.fill(r2, r4, r3, r5)
            if (r7 <= 0) goto L_0x0565
            java.lang.Object r2 = r1.OooO0oo
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = (oOOO0O0O.o0Oo0Oo.C4643OooOoo0) r2
            r2.OooOo(r7)
            r2 = 1
            r1.OooO00o = r2
            r1.OooO0OO = r2
            goto L_0x0565
        L_0x054e:
            java.lang.String r0 = "Saiz sample count "
            java.lang.String r2 = " is greater than fragment sample count"
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r4, r0, r2)
            int r1 = r1.DxDJysLV5r
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x0565:
            r2 = 1935763823(0x7361696f, float:1.7858967E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r2 = r11.R7N8DF4OVS(r2)
            if (r2 == 0) goto L_0x059b
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r2.eyd3OXAZgV
            r3 = 8
            r2.OooOoOO(r3)
            int r4 = r2.OooO00o()
            r5 = 1
            r6 = r4 & 1
            if (r6 != r5) goto L_0x0581
            r2.OooOoo0(r3)
        L_0x0581:
            int r3 = r2.OooOo00()
            if (r3 != r5) goto L_0x059d
            int r3 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r4)
            long r4 = r1.Wja3o2vx62
            if (r3 != 0) goto L_0x0594
            long r2 = r2.OooOOo()
            goto L_0x0598
        L_0x0594:
            long r2 = r2.OooOo0()
        L_0x0598:
            long r4 = r4 + r2
            r1.Wja3o2vx62 = r4
        L_0x059b:
            r2 = 0
            goto L_0x05b1
        L_0x059d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected saio entry count: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r2 = 0
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r2)
            throw r0
        L_0x05b1:
            r3 = 1936027235(0x73656e63, float:1.8177412E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r3 = r11.R7N8DF4OVS(r3)
            if (r3 == 0) goto L_0x05c0
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r3.eyd3OXAZgV
            r4 = 0
            BsUTWEAMAI(r3, r4, r1)
        L_0x05c0:
            if (r0 == 0) goto L_0x05c6
            java.lang.String r0 = r0.Wja3o2vx62
            r5 = r0
            goto L_0x05c7
        L_0x05c6:
            r5 = r2
        L_0x05c7:
            r0 = r2
            r3 = r0
            r4 = 0
        L_0x05ca:
            int r6 = r31.size()
            if (r4 >= r6) goto L_0x0608
            r11 = r31
            java.lang.Object r6 = r11.get(r4)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r6 = (oOOO0O0O.o0OOoOOO.C4404Wja3o2vx62) r6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r6.eyd3OXAZgV
            r8 = 1935828848(0x73626770, float:1.7937577E31)
            r9 = 1936025959(0x73656967, float:1.817587E31)
            int r6 = r6.Wja3o2vx62
            if (r6 != r8) goto L_0x05f2
            r12 = 12
            r7.OooOoOO(r12)
            int r6 = r7.OooO00o()
            if (r6 != r9) goto L_0x05f0
            r0 = r7
        L_0x05f0:
            r6 = 1
            goto L_0x0604
        L_0x05f2:
            r12 = 12
            r8 = 1936158820(0x73677064, float:1.8336489E31)
            if (r6 != r8) goto L_0x05f0
            r7.OooOoOO(r12)
            int r6 = r7.OooO00o()
            if (r6 != r9) goto L_0x05f0
            r3 = r7
            goto L_0x05f0
        L_0x0604:
            int r4 = r4 + r6
            r31 = r11
            goto L_0x05ca
        L_0x0608:
            r11 = r31
            r6 = 1
            r12 = 12
            if (r0 == 0) goto L_0x0611
            if (r3 != 0) goto L_0x0615
        L_0x0611:
            r13 = 4
            r14 = 2
            goto L_0x06b0
        L_0x0615:
            r4 = 8
            r0.OooOoOO(r4)
            int r7 = r0.OooO00o()
            int r7 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r7)
            r13 = 4
            r0.OooOoo0(r13)
            if (r7 != r6) goto L_0x062b
            r0.OooOoo0(r13)
        L_0x062b:
            int r0 = r0.OooO00o()
            if (r0 != r6) goto L_0x06a9
            r3.OooOoOO(r4)
            int r0 = r3.OooO00o()
            int r0 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r0)
            r3.OooOoo0(r13)
            if (r0 != r6) goto L_0x0654
            long r6 = r3.OooOOo()
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x064d
            r14 = 2
            goto L_0x065a
        L_0x064d:
            java.lang.String r0 = "Variable length description in sgpd found (unsupported)"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForUnsupportedContainerFeature(r0)
            throw r0
        L_0x0654:
            r14 = 2
            if (r0 < r14) goto L_0x065a
            r3.OooOoo0(r13)
        L_0x065a:
            long r6 = r3.OooOOo()
            r8 = 1
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x06a2
            r0 = 1
            r3.OooOoo0(r0)
            int r4 = r3.OooOOOo()
            r6 = r4 & 240(0xf0, float:3.36E-43)
            int r8 = r6 >> 4
            r9 = r4 & 15
            int r4 = r3.OooOOOo()
            if (r4 != r0) goto L_0x067a
            r4 = 1
            goto L_0x067b
        L_0x067a:
            r4 = 0
        L_0x067b:
            if (r4 != 0) goto L_0x067e
            goto L_0x06b0
        L_0x067e:
            int r6 = r3.OooOOOo()
            r0 = 16
            byte[] r7 = new byte[r0]
            r10 = 0
            r3.OyIbF7L6XB(r7, r10, r0)
            if (r6 != 0) goto L_0x0695
            int r0 = r3.OooOOOo()
            byte[] r2 = new byte[r0]
            r3.OyIbF7L6XB(r2, r10, r0)
        L_0x0695:
            r10 = r2
            r0 = 1
            r1.OooO00o = r0
            oOOO0O0O.o0OOoOOO.OooOOO r0 = new oOOO0O0O.o0OOoOOO.OooOOO
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r1.OooO0oO = r0
            goto L_0x06b0
        L_0x06a2:
            java.lang.String r0 = "Entry count in sgpd != 1 (unsupported)."
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForUnsupportedContainerFeature(r0)
            throw r0
        L_0x06a9:
            java.lang.String r0 = "Entry count in sbgp != 1 (unsupported)."
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForUnsupportedContainerFeature(r0)
            throw r0
        L_0x06b0:
            int r0 = r11.size()
            r10 = 0
        L_0x06b5:
            if (r10 >= r0) goto L_0x06ec
            java.lang.Object r2 = r11.get(r10)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r2 = (oOOO0O0O.o0OOoOOO.C4404Wja3o2vx62) r2
            int r3 = r2.Wja3o2vx62
            r4 = 1970628964(0x75756964, float:3.1109627E32)
            if (r3 != r4) goto L_0x06e1
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r2.eyd3OXAZgV
            r3 = 8
            r2.OooOoOO(r3)
            r5 = r34
            r4 = 0
            r6 = 16
            r2.OyIbF7L6XB(r5, r4, r6)
            byte[] r4 = PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE
            boolean r4 = java.util.Arrays.equals(r5, r4)
            if (r4 != 0) goto L_0x06dc
            goto L_0x06df
        L_0x06dc:
            BsUTWEAMAI(r2, r6, r1)
        L_0x06df:
            r2 = 1
            goto L_0x06e8
        L_0x06e1:
            r5 = r34
            r3 = 8
            r6 = 16
            goto L_0x06df
        L_0x06e8:
            int r10 = r10 + r2
            r34 = r5
            goto L_0x06b5
        L_0x06ec:
            r5 = r34
            r2 = 1
            r3 = 8
            r6 = 16
            goto L_0x070a
        L_0x06f4:
            r21 = r1
            r23 = r3
            r45 = r4
            r22 = r6
            r27 = r7
            r19 = r9
            r29 = r10
            r6 = 16
            r12 = 12
            r13 = 4
            r14 = 2
            r3 = r2
            r2 = 1
        L_0x070a:
            int r10 = r29 + 1
            r0 = r51
            r2 = r3
            r9 = r19
            r1 = r21
            r6 = r22
            r3 = r23
            r7 = r27
            r4 = r45
            goto L_0x01b2
        L_0x071d:
            r3 = r2
            r19 = r9
            r2 = 0
            r6 = 16
            r13 = 4
            r14 = 2
            com.google.android.exoplayer2.drm.DrmInitData r0 = HISPj7KHQ7(r19)
            r1 = r51
            if (r0 == 0) goto L_0x0778
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r4 = r1.trackBundles
            int r4 = r4.size()
            r10 = 0
        L_0x0734:
            if (r10 >= r4) goto L_0x0778
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r5 = r1.trackBundles
            java.lang.Object r5 = r5.valueAt(r10)
            oOOO0O0O.o0OOoOOO.OooO0OO r5 = (oOOO0O0O.o0OOoOOO.C4389OooO0OO) r5
            oOOO0O0O.o0OOoOOO.OooOOOO r7 = r5.DxDJysLV5r
            oOOO0O0O.o0OOoOOO.OooOOO0 r7 = r7.HISPj7KHQ7
            oOOO0O0O.o00OO0O.OooOOo r8 = r5.Wja3o2vx62
            java.lang.Object r8 = r8.OooO0o
            oOOO0O0O.o0OOoOOO.OooO00o r8 = (oOOO0O0O.o0OOoOOO.C4387OooO00o) r8
            int r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            int r8 = r8.HISPj7KHQ7
            oOOO0O0O.o0OOoOOO.OooOOO r7 = r7.HISPj7KHQ7(r8)
            if (r7 == 0) goto L_0x0755
            java.lang.String r7 = r7.Wja3o2vx62
            goto L_0x0756
        L_0x0755:
            r7 = r2
        L_0x0756:
            com.google.android.exoplayer2.drm.DrmInitData r7 = r0.HISPj7KHQ7(r7)
            oOOO0O0O.o0OOoOOO.OooOOOO r8 = r5.DxDJysLV5r
            oOOO0O0O.o0OOoOOO.OooOOO0 r8 = r8.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.Oooo000 r8 = r8.R7N8DF4OVS
            r8.getClass()
            oOOO0O0O.o0OOo0O.OooOooo r9 = new oOOO0O0O.o0OOo0O.OooOooo
            r9.<init>(r8)
            r9.OooOoo(r7)
            oOOO0O0O.o0OOo0O.Oooo000 r7 = new oOOO0O0O.o0OOo0O.Oooo000
            r7.<init>(r9)
            oOOO0O0O.o0OOo0oO.OooOoO0 r5 = r5.HISPj7KHQ7
            r5.Wja3o2vx62(r7)
            r5 = 1
            int r10 = r10 + r5
            goto L_0x0734
        L_0x0778:
            long r4 = r1.pendingSeekTimeUs
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 == 0) goto L_0x07bd
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r0 = r1.trackBundles
            int r0 = r0.size()
            r7 = 0
        L_0x078a:
            if (r7 >= r0) goto L_0x07b4
            android.util.SparseArray<oOOO0O0O.o0OOoOOO.OooO0OO> r2 = r1.trackBundles
            java.lang.Object r2 = r2.valueAt(r7)
            oOOO0O0O.o0OOoOOO.OooO0OO r2 = (oOOO0O0O.o0OOoOOO.C4389OooO0OO) r2
            long r4 = r1.pendingSeekTimeUs
            int r8 = r2.R7N8DF4OVS
        L_0x0798:
            oOOO0O0O.o00OO0O.OooOOo r9 = r2.Wja3o2vx62
            int r10 = r9.DxDJysLV5r
            if (r8 >= r10) goto L_0x07b1
            long[] r10 = r9.SJowARcXwM
            r10 = r10[r8]
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 >= 0) goto L_0x07b1
            boolean[] r9 = r9.OyIbF7L6XB
            boolean r9 = r9[r8]
            if (r9 == 0) goto L_0x07ae
            r2.OyIbF7L6XB = r8
        L_0x07ae:
            r9 = 1
            int r8 = r8 + r9
            goto L_0x0798
        L_0x07b1:
            r9 = 1
            int r7 = r7 + r9
            goto L_0x078a
        L_0x07b4:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 1
            r1.pendingSeekTimeUs = r4
            goto L_0x07db
        L_0x07bd:
            r9 = 1
            goto L_0x07db
        L_0x07bf:
            r1 = r0
            r3 = r2
            r6 = 16
            r9 = 1
            r13 = 4
            r14 = 2
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r0 = r1.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x07db
            java.util.ArrayDeque<oOOO0O0O.o0OOoOOO.HISPj7KHQ7> r0 = r1.containerAtoms
            java.lang.Object r0 = r0.peek()
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r0 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r0
            java.util.ArrayList r0 = r0.BsUTWEAMAI
            r0.add(r8)
        L_0x07db:
            r0 = r1
            r2 = r3
            r5 = r9
            goto L_0x0005
        L_0x07e0:
            r1 = r0
            r0 = 0
            r1.parserState = r0
            r1.atomHeaderBytesRead = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOOO.C4390OooO0Oo.R7N8DF4OVS(long):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        int i;
        this.extractorOutput = oooO0oo;
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
        C4336OooOoO0[] oooOoO0Arr = new C4336OooOoO0[2];
        this.emsgTrackOutputs = oooOoO0Arr;
        C4336OooOoO0 oooOoO0 = this.additionalEmsgTrackOutput;
        if (oooOoO0 != null) {
            oooOoO0Arr[0] = oooOoO0;
            i = 1;
        } else {
            i = 0;
        }
        int i2 = 100;
        if ((this.flags & 4) != 0) {
            oooOoO0Arr[i] = oooO0oo.track(100, 5);
            i2 = 101;
            i++;
        }
        C4336OooOoO0[] oooOoO0Arr2 = (C4336OooOoO0[]) C4650Oooo0o0.OooOo0O(this.emsgTrackOutputs, i);
        this.emsgTrackOutputs = oooOoO0Arr2;
        for (C4336OooOoO0 Wja3o2vx62 : oooOoO0Arr2) {
            Wja3o2vx62.Wja3o2vx62(EMSG_FORMAT);
        }
        this.ceaTrackOutputs = new C4336OooOoO0[this.closedCaptionFormats.size()];
        int i3 = 0;
        while (i3 < this.ceaTrackOutputs.length) {
            C4336OooOoO0 track = this.extractorOutput.track(i2, 3);
            track.Wja3o2vx62(this.closedCaptionFormats.get(i3));
            this.ceaTrackOutputs[i3] = track;
            i3++;
            i2++;
        }
        C4399OooOOO0 oooOOO0 = this.sideloadedTrack;
        if (oooOOO0 != null) {
            this.trackBundles.put(0, new C4389OooO0OO(oooO0oo.track(0, oooOOO0.Wja3o2vx62), new C4400OooOOOO(this.sideloadedTrack, new long[0], new int[0], 0, new long[0], new int[0], 0), new C4387OooO00o(0, 0, 0, 0)));
            this.extractorOutput.endTracks();
        }
    }

    public final int eyd3OXAZgV(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        int i;
        long j;
        long j2;
        String str;
        String str2;
        long j3;
        long j4;
        long OooOo0;
        long OooOo02;
        C4389OooO0OO oooO0OO;
        int i2;
        boolean z;
        C4318OooO0oO oooO0oO2 = oooO0oO;
        while (true) {
            int i3 = this.parserState;
            i = 0;
            if (i3 == 0) {
                if (this.atomHeaderBytesRead == 0) {
                    if (!oooO0oO2.readFully(this.atomHeader.DxDJysLV5r(), 0, 8, true)) {
                        return -1;
                    }
                    this.atomHeaderBytesRead = 8;
                    this.atomHeader.OooOoOO(0);
                    this.atomSize = this.atomHeader.OooOOo();
                    this.atomType = this.atomHeader.OooO00o();
                }
                long j5 = this.atomSize;
                if (j5 == 1) {
                    oooO0oO2.readFully(this.atomHeader.DxDJysLV5r(), 8, 8);
                    this.atomHeaderBytesRead += 8;
                    this.atomSize = this.atomHeader.OooOo0();
                } else if (j5 == 0) {
                    long length = oooO0oO.getLength();
                    if (length == -1 && !this.containerAtoms.isEmpty()) {
                        length = this.containerAtoms.peek().eyd3OXAZgV;
                    }
                    if (length != -1) {
                        this.atomSize = (length - oooO0oO.getPosition()) + ((long) this.atomHeaderBytesRead);
                    }
                }
                if (this.atomSize >= ((long) this.atomHeaderBytesRead)) {
                    long position = oooO0oO.getPosition() - ((long) this.atomHeaderBytesRead);
                    int i4 = this.atomType;
                    if ((i4 == 1836019558 || i4 == 1835295092) && !this.haveOutputSeekMap) {
                        this.extractorOutput.BsUTWEAMAI(new C4331OooOo0(this.durationUs, position));
                        this.haveOutputSeekMap = true;
                    }
                    if (this.atomType == 1836019558) {
                        int size = this.trackBundles.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            C2251OooOOo oooOOo = this.trackBundles.valueAt(i5).Wja3o2vx62;
                            oooOOo.getClass();
                            oooOOo.Wja3o2vx62 = position;
                            oooOOo.HISPj7KHQ7 = position;
                        }
                    }
                    int i6 = this.atomType;
                    if (i6 == 1835295092) {
                        this.currentTrackBundle = null;
                        this.endOfMdatPosition = position + this.atomSize;
                        this.parserState = 2;
                    } else if (i6 == 1836019574 || i6 == 1953653099 || i6 == 1835297121 || i6 == 1835626086 || i6 == 1937007212 || i6 == 1836019558 || i6 == 1953653094 || i6 == 1836475768 || i6 == 1701082227) {
                        long position2 = (oooO0oO.getPosition() + this.atomSize) - 8;
                        this.containerAtoms.push(new C4385HISPj7KHQ7(this.atomType, position2));
                        if (this.atomSize == ((long) this.atomHeaderBytesRead)) {
                            R7N8DF4OVS(position2);
                        } else {
                            this.parserState = 0;
                            this.atomHeaderBytesRead = 0;
                        }
                    } else if (i6 == 1751411826 || i6 == 1835296868 || i6 == 1836476516 || i6 == 1936286840 || i6 == 1937011556 || i6 == 1937011827 || i6 == 1668576371 || i6 == 1937011555 || i6 == 1937011578 || i6 == 1937013298 || i6 == 1937007471 || i6 == 1668232756 || i6 == 1937011571 || i6 == 1952867444 || i6 == 1952868452 || i6 == 1953196132 || i6 == 1953654136 || i6 == 1953658222 || i6 == 1886614376 || i6 == 1935763834 || i6 == 1935763823 || i6 == 1936027235 || i6 == 1970628964 || i6 == 1935828848 || i6 == 1936158820 || i6 == 1701606260 || i6 == 1835362404 || i6 == 1701671783) {
                        if (this.atomHeaderBytesRead == 8) {
                            long j6 = this.atomSize;
                            if (j6 <= 2147483647L) {
                                C4643OooOoo0 oooOoo0 = new C4643OooOoo0((int) j6);
                                System.arraycopy(this.atomHeader.DxDJysLV5r(), 0, oooOoo0.DxDJysLV5r(), 0, 8);
                                this.atomData = oooOoo0;
                                this.parserState = 1;
                            } else {
                                throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                            }
                        } else {
                            throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                        }
                    } else if (this.atomSize <= 2147483647L) {
                        this.atomData = null;
                        this.parserState = 1;
                    } else {
                        throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
            } else if (i3 != 1) {
                long j7 = Long.MAX_VALUE;
                if (i3 != 2) {
                    oooO0OO = this.currentTrackBundle;
                    if (oooO0OO != null) {
                        break;
                    }
                    SparseArray<C4389OooO0OO> sparseArray = this.trackBundles;
                    int size2 = sparseArray.size();
                    long j8 = Long.MAX_VALUE;
                    C4389OooO0OO oooO0OO2 = null;
                    for (int i7 = 0; i7 < size2; i7++) {
                        C4389OooO0OO valueAt = sparseArray.valueAt(i7);
                        if ((valueAt.currentlyInFragment || valueAt.R7N8DF4OVS != valueAt.DxDJysLV5r.Wja3o2vx62) && (!valueAt.currentlyInFragment || valueAt.SJowARcXwM != valueAt.Wja3o2vx62.eyd3OXAZgV)) {
                            long DxDJysLV5r = valueAt.DxDJysLV5r();
                            if (DxDJysLV5r < j8) {
                                oooO0OO2 = valueAt;
                                j8 = DxDJysLV5r;
                            }
                        }
                    }
                    if (oooO0OO2 == null) {
                        int position3 = (int) (this.endOfMdatPosition - oooO0oO.getPosition());
                        if (position3 >= 0) {
                            oooO0oO2.skipFully(position3);
                            this.parserState = 0;
                            this.atomHeaderBytesRead = 0;
                        } else {
                            throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", (Throwable) null);
                        }
                    } else {
                        int DxDJysLV5r2 = (int) (oooO0OO2.DxDJysLV5r() - oooO0oO.getPosition());
                        if (DxDJysLV5r2 < 0) {
                            C4632OooOOOo.R7N8DF4OVS(TAG, "Ignoring negative offset to sample data.");
                            DxDJysLV5r2 = 0;
                        }
                        oooO0oO2.skipFully(DxDJysLV5r2);
                        this.currentTrackBundle = oooO0OO2;
                        oooO0OO = oooO0OO2;
                    }
                } else {
                    int size3 = this.trackBundles.size();
                    C4389OooO0OO oooO0OO3 = null;
                    for (int i8 = 0; i8 < size3; i8++) {
                        C2251OooOOo oooOOo2 = this.trackBundles.valueAt(i8).Wja3o2vx62;
                        if (oooOOo2.OooO0OO) {
                            long j9 = oooOOo2.Wja3o2vx62;
                            if (j9 < j7) {
                                oooO0OO3 = this.trackBundles.valueAt(i8);
                                j7 = j9;
                            }
                        }
                    }
                    if (oooO0OO3 == null) {
                        this.parserState = 3;
                    } else {
                        int position4 = (int) (j7 - oooO0oO.getPosition());
                        if (position4 >= 0) {
                            oooO0oO2.skipFully(position4);
                            C2251OooOOo oooOOo3 = oooO0OO3.Wja3o2vx62;
                            C4643OooOoo0 oooOoo02 = (C4643OooOoo0) oooOOo3.OooO0oo;
                            oooO0oO2.readFully(oooOoo02.DxDJysLV5r(), 0, oooOoo02.R7N8DF4OVS());
                            oooOoo02.OooOoOO(0);
                            oooOOo3.OooO0OO = false;
                        } else {
                            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", (Throwable) null);
                        }
                    }
                }
            } else {
                int i9 = ((int) this.atomSize) - this.atomHeaderBytesRead;
                C4643OooOoo0 oooOoo03 = this.atomData;
                if (oooOoo03 != null) {
                    oooO0oO2.readFully(oooOoo03.DxDJysLV5r(), 8, i9);
                    int i10 = this.atomType;
                    C4404Wja3o2vx62 wja3o2vx62 = new C4404Wja3o2vx62(i10, oooOoo03);
                    long position5 = oooO0oO.getPosition();
                    if (!this.containerAtoms.isEmpty()) {
                        this.containerAtoms.peek().DxDJysLV5r.add(wja3o2vx62);
                    } else if (i10 == 1936286840) {
                        oooOoo03.OooOoOO(8);
                        int DxDJysLV5r3 = eyd3OXAZgV.DxDJysLV5r(oooOoo03.OooO00o());
                        oooOoo03.OooOoo0(4);
                        long OooOOo = oooOoo03.OooOOo();
                        if (DxDJysLV5r3 == 0) {
                            OooOo0 = oooOoo03.OooOOo();
                            OooOo02 = oooOoo03.OooOOo();
                        } else {
                            OooOo0 = oooOoo03.OooOo0();
                            OooOo02 = oooOoo03.OooOo0();
                        }
                        long j10 = OooOo02 + position5;
                        long j11 = OooOo0;
                        long OooOoO0 = C4650Oooo0o0.OooOoO0(j11, 1000000, OooOOo);
                        oooOoo03.OooOoo0(2);
                        int OooOo0O = oooOoo03.OooOo0O();
                        int[] iArr = new int[OooOo0O];
                        long[] jArr = new long[OooOo0O];
                        long[] jArr2 = new long[OooOo0O];
                        long[] jArr3 = new long[OooOo0O];
                        long j12 = OooOoO0;
                        int i11 = 0;
                        while (i11 < OooOo0O) {
                            int OooO00o = oooOoo03.OooO00o();
                            if ((Integer.MIN_VALUE & OooO00o) == 0) {
                                long OooOOo2 = oooOoo03.OooOOo();
                                iArr[i11] = OooO00o & Integer.MAX_VALUE;
                                jArr[i11] = j10;
                                jArr3[i11] = j12;
                                long j13 = j11 + OooOOo2;
                                long[] jArr4 = jArr3;
                                int i12 = OooOo0O;
                                long[] jArr5 = jArr2;
                                long OooOoO02 = C4650Oooo0o0.OooOoO0(j13, 1000000, OooOOo);
                                jArr5[i11] = OooOoO02 - jArr4[i11];
                                oooOoo03.OooOoo0(4);
                                j10 += (long) iArr[i11];
                                i11++;
                                jArr2 = jArr5;
                                jArr = jArr;
                                jArr3 = jArr4;
                                OooOo0O = i12;
                                long j14 = OooOoO02;
                                j11 = j13;
                                j12 = j14;
                            } else {
                                throw ParserException.createForMalformedContainer("Unhandled indirect reference", (Throwable) null);
                            }
                        }
                        Pair create = Pair.create(Long.valueOf(OooOoO0), new C4343SJowARcXwM(iArr, jArr, jArr2, jArr3));
                        this.segmentIndexEarliestPresentationTimeUs = ((Long) create.first).longValue();
                        this.extractorOutput.BsUTWEAMAI((C4333OooOo0O) create.second);
                        this.haveOutputSeekMap = true;
                    } else if (i10 == 1701671783 && this.emsgTrackOutputs.length != 0) {
                        oooOoo03.OooOoOO(8);
                        int DxDJysLV5r4 = eyd3OXAZgV.DxDJysLV5r(oooOoo03.OooO00o());
                        if (DxDJysLV5r4 == 0) {
                            String OooOO0O = oooOoo03.OooOO0O();
                            OooOO0O.getClass();
                            String OooOO0O2 = oooOoo03.OooOO0O();
                            OooOO0O2.getClass();
                            long OooOOo3 = oooOoo03.OooOOo();
                            long OooOoO03 = C4650Oooo0o0.OooOoO0(oooOoo03.OooOOo(), 1000000, OooOOo3);
                            long j15 = this.segmentIndexEarliestPresentationTimeUs;
                            long j16 = j15 != C.TIME_UNSET ? j15 + OooOoO03 : -9223372036854775807L;
                            str2 = OooOO0O;
                            j2 = C4650Oooo0o0.OooOoO0(oooOoo03.OooOOo(), 1000, OooOOo3);
                            j = oooOoo03.OooOOo();
                            str = OooOO0O2;
                            j4 = OooOoO03;
                            j3 = j16;
                        } else if (DxDJysLV5r4 != 1) {
                            C3038OoooO.OooOO0(DxDJysLV5r4, "Skipping unsupported emsg version: ", TAG);
                        } else {
                            long OooOOo4 = oooOoo03.OooOOo();
                            j3 = C4650Oooo0o0.OooOoO0(oooOoo03.OooOo0(), 1000000, OooOOo4);
                            long OooOoO04 = C4650Oooo0o0.OooOoO0(oooOoo03.OooOOo(), 1000, OooOOo4);
                            long OooOOo5 = oooOoo03.OooOOo();
                            String OooOO0O3 = oooOoo03.OooOO0O();
                            OooOO0O3.getClass();
                            String OooOO0O4 = oooOoo03.OooOO0O();
                            OooOO0O4.getClass();
                            str2 = OooOO0O3;
                            j2 = OooOoO04;
                            j = OooOOo5;
                            str = OooOO0O4;
                            j4 = -9223372036854775807L;
                        }
                        byte[] bArr = new byte[oooOoo03.HISPj7KHQ7()];
                        oooOoo03.OyIbF7L6XB(bArr, 0, oooOoo03.HISPj7KHQ7());
                        C4643OooOoo0 oooOoo04 = new C4643OooOoo0(this.eventMessageEncoder.HISPj7KHQ7(new EventMessage(str2, str, j2, j, bArr)));
                        int HISPj7KHQ7 = oooOoo04.HISPj7KHQ7();
                        for (C4336OooOoO0 DxDJysLV5r5 : this.emsgTrackOutputs) {
                            oooOoo04.OooOoOO(0);
                            DxDJysLV5r5.DxDJysLV5r(HISPj7KHQ7, oooOoo04);
                        }
                        if (j3 == C.TIME_UNSET) {
                            this.pendingMetadataSampleInfos.addLast(new C4388OooO0O0(j4, true, HISPj7KHQ7));
                            this.pendingMetadataSampleBytes += HISPj7KHQ7;
                        } else if (!this.pendingMetadataSampleInfos.isEmpty()) {
                            this.pendingMetadataSampleInfos.addLast(new C4388OooO0O0(j3, false, HISPj7KHQ7));
                            this.pendingMetadataSampleBytes += HISPj7KHQ7;
                        } else {
                            C4649Oooo0OO oooo0OO = this.timestampAdjuster;
                            if (oooo0OO != null) {
                                j3 = oooo0OO.HISPj7KHQ7(j3);
                            }
                            for (C4336OooOoO0 HISPj7KHQ72 : this.emsgTrackOutputs) {
                                HISPj7KHQ72.HISPj7KHQ7(j3, 1, HISPj7KHQ7, 0, (C4330OooOo) null);
                            }
                        }
                    }
                } else {
                    oooO0oO2.skipFully(i9);
                }
                R7N8DF4OVS(oooO0oO.getPosition());
            }
        }
        byte b2 = 6;
        if (this.parserState == 3) {
            int R7N8DF4OVS = oooO0OO.R7N8DF4OVS();
            this.sampleSize = R7N8DF4OVS;
            if (oooO0OO.R7N8DF4OVS < oooO0OO.OyIbF7L6XB) {
                oooO0oO2.skipFully(R7N8DF4OVS);
                C4398OooOOO cWbN6pumKk = oooO0OO.cWbN6pumKk();
                if (cWbN6pumKk != null) {
                    C2251OooOOo oooOOo4 = oooO0OO.Wja3o2vx62;
                    C4643OooOoo0 oooOoo05 = (C4643OooOoo0) oooOOo4.OooO0oo;
                    int i13 = cWbN6pumKk.DxDJysLV5r;
                    if (i13 != 0) {
                        oooOoo05.OooOoo0(i13);
                    }
                    int i14 = oooO0OO.R7N8DF4OVS;
                    if (oooOOo4.OooO00o && oooOOo4.OooO0O0[i14]) {
                        oooOoo05.OooOoo0(oooOoo05.OooOo0O() * 6);
                    }
                }
                if (!oooO0OO.SJowARcXwM()) {
                    this.currentTrackBundle = null;
                }
                this.parserState = 3;
                return 0;
            }
            if (oooO0OO.DxDJysLV5r.HISPj7KHQ7.cWbN6pumKk == 1) {
                this.sampleSize = R7N8DF4OVS - 8;
                oooO0oO2.skipFully(8);
            }
            if ("audio/ac4".equals(oooO0OO.DxDJysLV5r.HISPj7KHQ7.R7N8DF4OVS.o0000oO0)) {
                this.sampleBytesWritten = oooO0OO.OyIbF7L6XB(this.sampleSize, 7);
                C4227DxDJysLV5r.HISPj7KHQ7(this.sampleSize, this.scratch);
                oooO0OO.HISPj7KHQ7.DxDJysLV5r(7, this.scratch);
                this.sampleBytesWritten += 7;
            } else {
                this.sampleBytesWritten = oooO0OO.OyIbF7L6XB(this.sampleSize, 0);
            }
            this.sampleSize += this.sampleBytesWritten;
            this.parserState = 4;
            this.sampleCurrentNalBytesRemaining = 0;
        }
        C4399OooOOO0 oooOOO0 = oooO0OO.DxDJysLV5r.HISPj7KHQ7;
        long BsUTWEAMAI = oooO0OO.BsUTWEAMAI();
        C4649Oooo0OO oooo0OO2 = this.timestampAdjuster;
        if (oooo0OO2 != null) {
            BsUTWEAMAI = oooo0OO2.HISPj7KHQ7(BsUTWEAMAI);
        }
        int i15 = oooOOO0.OooO00o;
        C4336OooOoO0 oooOoO0 = oooO0OO.HISPj7KHQ7;
        if (i15 == 0) {
            while (true) {
                int i16 = this.sampleBytesWritten;
                int i17 = this.sampleSize;
                if (i16 >= i17) {
                    break;
                }
                this.sampleBytesWritten += oooOoO0.eyd3OXAZgV(oooO0oO2, i17 - i16, false);
            }
        } else {
            byte[] DxDJysLV5r6 = this.nalPrefix.DxDJysLV5r();
            DxDJysLV5r6[0] = 0;
            DxDJysLV5r6[1] = 0;
            DxDJysLV5r6[2] = 0;
            int i18 = oooOOO0.OooO00o;
            int i19 = i18 + 1;
            int i20 = 4 - i18;
            while (this.sampleBytesWritten < this.sampleSize) {
                int i21 = this.sampleCurrentNalBytesRemaining;
                Oooo000 oooo000 = oooOOO0.R7N8DF4OVS;
                if (i21 == 0) {
                    oooO0oO2.readFully(DxDJysLV5r6, i20, i19);
                    this.nalPrefix.OooOoOO(i);
                    int OooO00o2 = this.nalPrefix.OooO00o();
                    if (OooO00o2 >= 1) {
                        this.sampleCurrentNalBytesRemaining = OooO00o2 - 1;
                        this.nalStartCode.OooOoOO(i);
                        oooOoO0.DxDJysLV5r(4, this.nalStartCode);
                        oooOoO0.DxDJysLV5r(1, this.nalPrefix);
                        if (this.ceaTrackOutputs.length > 0) {
                            String str3 = oooo000.o0000oO0;
                            byte b3 = DxDJysLV5r6[4];
                            if ((MimeTypes.VIDEO_H264.equals(str3) && (b3 & 31) == b2) || (MimeTypes.VIDEO_H265.equals(str3) && ((b3 & 126) >> 1) == 39)) {
                                z = true;
                                this.processSeiNalUnitPayload = z;
                                this.sampleBytesWritten += 5;
                                this.sampleSize += i20;
                                i = 0;
                            }
                        }
                        z = false;
                        this.processSeiNalUnitPayload = z;
                        this.sampleBytesWritten += 5;
                        this.sampleSize += i20;
                        i = 0;
                    } else {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", (Throwable) null);
                    }
                } else {
                    if (this.processSeiNalUnitPayload) {
                        this.nalBuffer.OooOo(i21);
                        oooO0oO2.readFully(this.nalBuffer.DxDJysLV5r(), 0, this.sampleCurrentNalBytesRemaining);
                        oooOoO0.DxDJysLV5r(this.sampleCurrentNalBytesRemaining, this.nalBuffer);
                        i2 = this.sampleCurrentNalBytesRemaining;
                        int BsUTWEAMAI2 = OooOo.BsUTWEAMAI(this.nalBuffer.DxDJysLV5r(), this.nalBuffer.R7N8DF4OVS());
                        this.nalBuffer.OooOoOO(MimeTypes.VIDEO_H265.equals(oooo000.o0000oO0) ? 1 : 0);
                        this.nalBuffer.OooOoO(BsUTWEAMAI2);
                        C4345cWbN6pumKk.HISPj7KHQ7(BsUTWEAMAI, this.nalBuffer, this.ceaTrackOutputs);
                    } else {
                        i2 = oooOoO0.eyd3OXAZgV(oooO0oO2, i21, false);
                    }
                    this.sampleBytesWritten += i2;
                    this.sampleCurrentNalBytesRemaining -= i2;
                    i = 0;
                    b2 = 6;
                }
            }
        }
        int eyd3OXAZgV = oooO0OO.eyd3OXAZgV();
        C4398OooOOO cWbN6pumKk2 = oooO0OO.cWbN6pumKk();
        oooOoO0.HISPj7KHQ7(BsUTWEAMAI, eyd3OXAZgV, this.sampleSize, 0, cWbN6pumKk2 != null ? cWbN6pumKk2.eyd3OXAZgV : null);
        while (!this.pendingMetadataSampleInfos.isEmpty()) {
            C4388OooO0O0 removeFirst = this.pendingMetadataSampleInfos.removeFirst();
            this.pendingMetadataSampleBytes -= removeFirst.eyd3OXAZgV;
            boolean z2 = removeFirst.Wja3o2vx62;
            long j17 = removeFirst.HISPj7KHQ7;
            if (z2) {
                j17 += BsUTWEAMAI;
            }
            C4649Oooo0OO oooo0OO3 = this.timestampAdjuster;
            if (oooo0OO3 != null) {
                j17 = oooo0OO3.HISPj7KHQ7(j17);
            }
            for (C4336OooOoO0 HISPj7KHQ73 : this.emsgTrackOutputs) {
                HISPj7KHQ73.HISPj7KHQ7(j17, 1, removeFirst.eyd3OXAZgV, this.pendingMetadataSampleBytes, (C4330OooOo) null);
            }
        }
        if (!oooO0OO.SJowARcXwM()) {
            this.currentTrackBundle = null;
        }
        this.parserState = 3;
        return 0;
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
