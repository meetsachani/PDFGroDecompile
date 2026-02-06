package oOOO0O0O.o0OOoO;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0OOo0oO.C4335OooOoO;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4634OooOOo0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo;
import oOOO0O0O.o0Oo0OoO.C4701Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0OOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4351R7N8DF4OVS implements C4316OooO0o {
    private static final int BLOCK_ADDITIONAL_ID_VP9_ITU_T_35 = 4;
    private static final int BLOCK_ADD_ID_TYPE_DVCC = 1685480259;
    private static final int BLOCK_ADD_ID_TYPE_DVVC = 1685485123;
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_AV1 = "V_AV1";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_FLOAT = "A_PCM/FLOAT/IEEE";
    private static final String CODEC_ID_PCM_INT_BIG = "A_PCM/INT/BIG";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String CODEC_ID_VTT = "S_TEXT/WEBVTT";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_H263 = 859189832;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_ADDITIONAL = 165;
    private static final int ID_BLOCK_ADDITIONS = 30113;
    private static final int ID_BLOCK_ADDITION_MAPPING = 16868;
    private static final int ID_BLOCK_ADD_ID = 238;
    private static final int ID_BLOCK_ADD_ID_EXTRA_DATA = 16877;
    private static final int ID_BLOCK_ADD_ID_TYPE = 16871;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_BLOCK_MORE = 166;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISCARD_PADDING = 30114;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_BLOCK_ADDITION_ID = 21998;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_NAME = 21358;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_POSE_PITCH = 30324;
    private static final int ID_PROJECTION_POSE_ROLL = 30325;
    private static final int ID_PROJECTION_POSE_YAW = 30323;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_PROJECTION_TYPE = 30321;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    /* access modifiers changed from: private */
    public static final byte[] SSA_DIALOGUE_FORMAT = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(C5391OyIbF7L6XB.eyd3OXAZgV);
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    /* access modifiers changed from: private */
    public static final Map<String, Integer> TRACK_NAME_TO_ROTATION_DEGREES;
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final byte[] VTT_PREFIX = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    private static final int VTT_PREFIX_END_TIMECODE_OFFSET = 25;
    private static final String VTT_TIMECODE_FORMAT = "%02d:%02d:%02d.%03d";
    private static final long VTT_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    /* access modifiers changed from: private */
    public static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);
    private int blockAdditionalId;
    private long blockDurationUs;
    private int blockFlags;
    private long blockGroupDiscardPaddingNs;
    private boolean blockHasReferenceBlock;
    private int blockSampleCount;
    private int blockSampleIndex;
    private int[] blockSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs = C.TIME_UNSET;
    @Nullable
    private C4634OooOOo0 cueClusterPositions;
    @Nullable
    private C4634OooOOo0 cueTimesUs;
    private long cuesContentPosition = -1;
    @Nullable
    private C4348BsUTWEAMAI currentTrack;
    private long durationTimecode = C.TIME_UNSET;
    private long durationUs = C.TIME_UNSET;
    private final C4643OooOoo0 encryptionInitializationVector;
    private final C4643OooOoo0 encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private C4319OooO0oo extractorOutput;
    private boolean haveOutputSample;
    private final C4643OooOoo0 nalLength;
    private final C4643OooOoo0 nalStartCode;
    private final C4349DxDJysLV5r reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final C4643OooOoo0 sampleStrippedBytes;
    private final C4643OooOoo0 scratch;
    private int seekEntryId;
    private final C4643OooOoo0 seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues = -1;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition = -1;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final C4643OooOoo0 subtitleSample;
    private final C4643OooOoo0 supplementalData;
    private long timecodeScale = C.TIME_UNSET;
    private final SparseArray<C4348BsUTWEAMAI> tracks;
    private final C4352SJowARcXwM varintReader;
    private final C4643OooOoo0 vorbisNumPageSamples;

    static {
        int i = C4650Oooo0o0.HISPj7KHQ7;
        HashMap hashMap = new HashMap();
        OooOOO0.OooOo00(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        OooOOO0.OooOo00(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        TRACK_NAME_TO_ROTATION_DEGREES = Collections.unmodifiableMap(hashMap);
    }

    public C4351R7N8DF4OVS(int i) {
        C4353Wja3o2vx62 wja3o2vx62 = new C4353Wja3o2vx62();
        this.reader = wja3o2vx62;
        wja3o2vx62.HISPj7KHQ7(new SJowARcXwM(this, 12));
        this.seekForCuesEnabled = (i & 1) == 0;
        this.varintReader = new C4352SJowARcXwM();
        this.tracks = new SparseArray<>();
        this.scratch = new C4643OooOoo0(4);
        this.vorbisNumPageSamples = new C4643OooOoo0(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new C4643OooOoo0(4);
        this.nalStartCode = new C4643OooOoo0(OooOo.HISPj7KHQ7);
        this.nalLength = new C4643OooOoo0(4);
        this.sampleStrippedBytes = new C4643OooOoo0();
        this.subtitleSample = new C4643OooOoo0();
        this.encryptionInitializationVector = new C4643OooOoo0(8);
        this.encryptionSubsampleData = new C4643OooOoo0();
        this.supplementalData = new C4643OooOoo0();
        this.blockSampleSizes = new int[1];
    }

    public static byte[] OooO0Oo(long j, long j2, String str) {
        C3607eyd3OXAZgV.OooO00o(j != C.TIME_UNSET);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))});
        int i4 = C4650Oooo0o0.HISPj7KHQ7;
        return format.getBytes(C5391OyIbF7L6XB.eyd3OXAZgV);
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        return new C4354cWbN6pumKk().Wja3o2vx62((C4312OooO00o) oooO0oO);
    }

    public final void OooO(int i, long j, long j2) {
        C3607eyd3OXAZgV.OooO0o0(this.extractorOutput);
        if (i == ID_BLOCK_GROUP) {
            this.blockHasReferenceBlock = false;
            this.blockGroupDiscardPaddingNs = 0;
        } else if (i == ID_TRACK_ENTRY) {
            this.currentTrack = new C4348BsUTWEAMAI();
        } else if (i == ID_CUE_POINT) {
            this.seenClusterPositionForCurrentCuePoint = false;
        } else if (i == ID_SEEK) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1;
        } else if (i == ID_CONTENT_ENCRYPTION) {
            SJowARcXwM(i);
            this.currentTrack.cWbN6pumKk = true;
        } else if (i == ID_MASTERING_METADATA) {
            SJowARcXwM(i);
            this.currentTrack.OooOOO = true;
        } else if (i == ID_SEGMENT) {
            long j3 = this.segmentContentPosition;
            if (j3 == -1 || j3 == j) {
                this.segmentContentPosition = j;
                this.segmentContentSize = j2;
                return;
            }
            throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", (Throwable) null);
        } else if (i == ID_CUES) {
            this.cueTimesUs = new C4634OooOOo0();
            this.cueClusterPositions = new C4634OooOOo0();
        } else if (i != ID_CLUSTER || this.sentSeekMap) {
        } else {
            if (!this.seekForCuesEnabled || this.cuesContentPosition == -1) {
                this.extractorOutput.BsUTWEAMAI(new C4331OooOo0(this.durationUs));
                this.sentSeekMap = true;
                return;
            }
            this.seekForCues = true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(oOOO0O0O.o0OOoO.C4348BsUTWEAMAI r16, long r17, int r19, int r20, int r21) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            java.lang.String r2 = "S_TEXT/WEBVTT"
            java.lang.String r3 = "S_TEXT/ASS"
            r4 = 0
            java.lang.String r5 = "S_TEXT/UTF8"
            oOOO0O0O.o0OOo0oO.OooOoO r6 = r1.Oooo0O0
            r14 = 1
            if (r6 == 0) goto L_0x0020
            oOOO0O0O.o0OOo0oO.OooOoO0 r7 = r1.Oooo0o
            oOOO0O0O.o0OOo0oO.OooOo r13 = r1.OyIbF7L6XB
            r8 = r17
            r10 = r19
            r11 = r20
            r12 = r21
            r6.eyd3OXAZgV(r7, r8, r10, r11, r12, r13)
            goto L_0x0110
        L_0x0020:
            java.lang.String r6 = r1.Wja3o2vx62
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0038
            java.lang.String r6 = r1.Wja3o2vx62
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L_0x0038
            java.lang.String r6 = r1.Wja3o2vx62
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L_0x0054
        L_0x0038:
            int r6 = r0.blockSampleCount
            java.lang.String r7 = "MatroskaExtractor"
            if (r6 <= r14) goto L_0x0044
            java.lang.String r2 = "Skipping subtitle sample in laced block."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r7, r2)
            goto L_0x0054
        L_0x0044:
            long r8 = r0.blockDurationUs
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 != 0) goto L_0x0058
            java.lang.String r2 = "Skipping subtitle sample with no duration."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r7, r2)
        L_0x0054:
            r2 = r20
            goto L_0x00e4
        L_0x0058:
            java.lang.String r6 = r1.Wja3o2vx62
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.subtitleSample
            byte[] r7 = r7.DxDJysLV5r()
            r6.getClass()
            r10 = 1000(0x3e8, double:4.94E-321)
            r12 = -1
            int r13 = r6.hashCode()
            switch(r13) {
                case 738597099: goto L_0x0080;
                case 1045209816: goto L_0x0077;
                case 1422270023: goto L_0x006e;
                default: goto L_0x006d;
            }
        L_0x006d:
            goto L_0x0088
        L_0x006e:
            boolean r2 = r6.equals(r5)
            if (r2 != 0) goto L_0x0075
            goto L_0x0088
        L_0x0075:
            r12 = 2
            goto L_0x0088
        L_0x0077:
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L_0x007e
            goto L_0x0088
        L_0x007e:
            r12 = r14
            goto L_0x0088
        L_0x0080:
            boolean r2 = r6.equals(r3)
            if (r2 != 0) goto L_0x0087
            goto L_0x0088
        L_0x0087:
            r12 = r4
        L_0x0088:
            switch(r12) {
                case 0: goto L_0x00a3;
                case 1: goto L_0x009a;
                case 2: goto L_0x0091;
                default: goto L_0x008b;
            }
        L_0x008b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L_0x0091:
            java.lang.String r2 = "%02d:%02d:%02d,%03d"
            byte[] r2 = OooO0Oo(r8, r10, r2)
            r3 = 19
            goto L_0x00ad
        L_0x009a:
            java.lang.String r2 = "%02d:%02d:%02d.%03d"
            byte[] r2 = OooO0Oo(r8, r10, r2)
            r3 = 25
            goto L_0x00ad
        L_0x00a3:
            java.lang.String r2 = "%01d:%02d:%02d:%02d"
            r5 = 10000(0x2710, double:4.9407E-320)
            byte[] r2 = OooO0Oo(r8, r5, r2)
            r3 = 21
        L_0x00ad:
            int r5 = r2.length
            java.lang.System.arraycopy(r2, r4, r7, r3, r5)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.subtitleSample
            int r2 = r2.BsUTWEAMAI()
        L_0x00b7:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.subtitleSample
            int r3 = r3.R7N8DF4OVS()
            if (r2 >= r3) goto L_0x00d1
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.subtitleSample
            byte[] r3 = r3.DxDJysLV5r()
            byte r3 = r3[r2]
            if (r3 != 0) goto L_0x00cf
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.subtitleSample
            r3.OooOoO(r2)
            goto L_0x00d1
        L_0x00cf:
            int r2 = r2 + r14
            goto L_0x00b7
        L_0x00d1:
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r1.Oooo0o
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.subtitleSample
            int r5 = r3.R7N8DF4OVS()
            r2.DxDJysLV5r(r5, r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.subtitleSample
            int r2 = r2.R7N8DF4OVS()
            int r2 = r2 + r20
        L_0x00e4:
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r19 & r3
            if (r3 == 0) goto L_0x0102
            int r3 = r0.blockSampleCount
            if (r3 <= r14) goto L_0x00f4
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.supplementalData
            r3.OooOo(r4)
            goto L_0x0102
        L_0x00f4:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.supplementalData
            int r3 = r3.R7N8DF4OVS()
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r1.Oooo0o
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.supplementalData
            r4.DxDJysLV5r(r3, r5)
            int r2 = r2 + r3
        L_0x0102:
            r9 = r2
            oOOO0O0O.o0OOo0oO.OooOoO0 r5 = r1.Oooo0o
            oOOO0O0O.o0OOo0oO.OooOo r11 = r1.OyIbF7L6XB
            r6 = r17
            r8 = r19
            r10 = r21
            r5.HISPj7KHQ7(r6, r8, r9, r10, r11)
        L_0x0110:
            r0.haveOutputSample = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoO.C4351R7N8DF4OVS.OooO00o(oOOO0O0O.o0OOoO.BsUTWEAMAI, long, int, int, int):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x02dc, code lost:
        if (r5.equals(CODEC_ID_DVBSUB) == false) goto L_0x018f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0O0(int r20) {
        /*
            r19 = this;
            r7 = r19
            r0 = r20
            java.lang.String r1 = "A_OPUS"
            r2 = 8
            r3 = 2
            r4 = -1
            r8 = 0
            r9 = 1
            oOOO0O0O.o0OOo0oO.OooO0oo r5 = r7.extractorOutput
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r5)
            r5 = 160(0xa0, float:2.24E-43)
            if (r0 == r5) goto L_0x035c
            r5 = 174(0xae, float:2.44E-43)
            r6 = 0
            if (r0 == r5) goto L_0x017f
            r1 = 19899(0x4dbb, float:2.7884E-41)
            r2 = -1
            r5 = 475249515(0x1c53bb6b, float:7.0056276E-22)
            if (r0 == r1) goto L_0x0168
            r1 = 25152(0x6240, float:3.5245E-41)
            if (r0 == r1) goto L_0x013c
            r1 = 28032(0x6d80, float:3.9281E-41)
            if (r0 == r1) goto L_0x0126
            r1 = 357149030(0x1549a966, float:4.072526E-26)
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == r1) goto L_0x010d
            r1 = 374648427(0x1654ae6b, float:1.718026E-25)
            if (r0 == r1) goto L_0x00f7
            if (r0 == r5) goto L_0x003e
            goto L_0x03d5
        L_0x003e:
            boolean r0 = r7.sentSeekMap
            if (r0 != 0) goto L_0x00f1
            oOOO0O0O.o0OOo0oO.OooO0oo r0 = r7.extractorOutput
            oOOO0O0O.o0Oo0Oo.OooOOo0 r1 = r7.cueTimesUs
            oOOO0O0O.o0Oo0Oo.OooOOo0 r4 = r7.cueClusterPositions
            long r14 = r7.segmentContentPosition
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x00e5
            long r2 = r7.durationUs
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 == 0) goto L_0x00e5
            if (r1 == 0) goto L_0x00e5
            int r2 = r1.eyd3OXAZgV()
            if (r2 == 0) goto L_0x00e5
            if (r4 == 0) goto L_0x00e5
            int r2 = r4.eyd3OXAZgV()
            int r3 = r1.eyd3OXAZgV()
            if (r2 == r3) goto L_0x006a
            goto L_0x00e5
        L_0x006a:
            int r2 = r1.eyd3OXAZgV()
            int[] r3 = new int[r2]
            long[] r5 = new long[r2]
            long[] r12 = new long[r2]
            long[] r13 = new long[r2]
            r14 = r8
        L_0x0077:
            if (r14 >= r2) goto L_0x008b
            long r15 = r1.Wja3o2vx62(r14)
            r13[r14] = r15
            long r10 = r7.segmentContentPosition
            long r17 = r4.Wja3o2vx62(r14)
            long r17 = r17 + r10
            r5[r14] = r17
            int r14 = r14 + r9
            goto L_0x0077
        L_0x008b:
            int r1 = r2 + -1
            if (r8 >= r1) goto L_0x00a4
            int r1 = r8 + 1
            r10 = r5[r1]
            r17 = r5[r8]
            long r10 = r10 - r17
            int r4 = (int) r10
            r3[r8] = r4
            r10 = r13[r1]
            r17 = r13[r8]
            long r10 = r10 - r17
            r12[r8] = r10
            r8 = r1
            goto L_0x008b
        L_0x00a4:
            long r10 = r7.segmentContentPosition
            long r14 = r7.segmentContentSize
            long r10 = r10 + r14
            r14 = r5[r1]
            long r10 = r10 - r14
            int r2 = (int) r10
            r3[r1] = r2
            long r10 = r7.durationUs
            r14 = r13[r1]
            long r10 = r10 - r14
            r12[r1] = r10
            r14 = 0
            int r2 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r2 > 0) goto L_0x00df
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Discarding last cue point with unexpected duration: "
            r2.<init>(r4)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "MatroskaExtractor"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r4, r2)
            int[] r3 = java.util.Arrays.copyOf(r3, r1)
            long[] r5 = java.util.Arrays.copyOf(r5, r1)
            long[] r12 = java.util.Arrays.copyOf(r12, r1)
            long[] r13 = java.util.Arrays.copyOf(r13, r1)
        L_0x00df:
            oOOO0O0O.o0OOo0oO.SJowARcXwM r1 = new oOOO0O0O.o0OOo0oO.SJowARcXwM
            r1.<init>(r3, r5, r12, r13)
            goto L_0x00ec
        L_0x00e5:
            oOOO0O0O.o0OOo0oO.OooOo0 r1 = new oOOO0O0O.o0OOo0oO.OooOo0
            long r2 = r7.durationUs
            r1.<init>(r2)
        L_0x00ec:
            r0.BsUTWEAMAI(r1)
            r7.sentSeekMap = r9
        L_0x00f1:
            r7.cueTimesUs = r6
            r7.cueClusterPositions = r6
            goto L_0x03d5
        L_0x00f7:
            android.util.SparseArray<oOOO0O0O.o0OOoO.BsUTWEAMAI> r0 = r7.tracks
            int r0 = r0.size()
            if (r0 == 0) goto L_0x0106
            oOOO0O0O.o0OOo0oO.OooO0oo r0 = r7.extractorOutput
            r0.endTracks()
            goto L_0x03d5
        L_0x0106:
            java.lang.String r0 = "No valid tracks were found"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r6)
            throw r0
        L_0x010d:
            long r0 = r7.timecodeScale
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r0 != 0) goto L_0x0118
            r0 = 1000000(0xf4240, double:4.940656E-318)
            r7.timecodeScale = r0
        L_0x0118:
            long r0 = r7.durationTimecode
            int r2 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r2 == 0) goto L_0x03d5
            long r0 = r7.OooO0oo(r0)
            r7.durationUs = r0
            goto L_0x03d5
        L_0x0126:
            r19.SJowARcXwM(r20)
            oOOO0O0O.o0OOoO.BsUTWEAMAI r0 = r7.currentTrack
            boolean r1 = r0.cWbN6pumKk
            if (r1 == 0) goto L_0x03d5
            byte[] r0 = r0.SJowARcXwM
            if (r0 != 0) goto L_0x0135
            goto L_0x03d5
        L_0x0135:
            java.lang.String r0 = "Combining encryption and compression is not supported"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r6)
            throw r0
        L_0x013c:
            r19.SJowARcXwM(r20)
            oOOO0O0O.o0OOoO.BsUTWEAMAI r0 = r7.currentTrack
            boolean r1 = r0.cWbN6pumKk
            if (r1 == 0) goto L_0x03d5
            oOOO0O0O.o0OOo0oO.OooOo r1 = r0.OyIbF7L6XB
            if (r1 == 0) goto L_0x0161
            com.google.android.exoplayer2.drm.DrmInitData r2 = new com.google.android.exoplayer2.drm.DrmInitData
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r3 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            java.util.UUID r4 = oOOO0O0O.o0OOo0O.C4144OooO0OO.HISPj7KHQ7
            java.lang.String r5 = "video/webm"
            byte[] r1 = r1.Wja3o2vx62
            r3.<init>(r4, r6, r5, r1)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r1 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]{r3}
            r2.<init>(r6, r9, r1)
            r0.OooO0O0 = r2
            goto L_0x03d5
        L_0x0161:
            java.lang.String r0 = "Encrypted Track found but ContentEncKeyID was not found"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r6)
            throw r0
        L_0x0168:
            int r0 = r7.seekEntryId
            if (r0 == r4) goto L_0x0178
            long r8 = r7.seekEntryPosition
            int r1 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x0178
            if (r0 != r5) goto L_0x03d5
            r7.cuesContentPosition = r8
            goto L_0x03d5
        L_0x0178:
            java.lang.String r0 = "Mandatory element SeekID or SeekPosition not found"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r6)
            throw r0
        L_0x017f:
            oOOO0O0O.o0OOoO.BsUTWEAMAI r0 = r7.currentTrack
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r0)
            java.lang.String r5 = r0.Wja3o2vx62
            if (r5 == 0) goto L_0x0355
            int r10 = r5.hashCode()
            switch(r10) {
                case -2095576542: goto L_0x0334;
                case -2095575984: goto L_0x0328;
                case -1985379776: goto L_0x031c;
                case -1784763192: goto L_0x0310;
                case -1730367663: goto L_0x0304;
                case -1482641358: goto L_0x02f8;
                case -1482641357: goto L_0x02ec;
                case -1373388978: goto L_0x02e0;
                case -933872740: goto L_0x02d6;
                case -538363189: goto L_0x02c8;
                case -538363109: goto L_0x02ba;
                case -425012669: goto L_0x02ac;
                case -356037306: goto L_0x029e;
                case 62923557: goto L_0x0290;
                case 62923603: goto L_0x0282;
                case 62927045: goto L_0x0274;
                case 82318131: goto L_0x0266;
                case 82338133: goto L_0x0258;
                case 82338134: goto L_0x024a;
                case 99146302: goto L_0x023c;
                case 444813526: goto L_0x022e;
                case 542569478: goto L_0x0220;
                case 635596514: goto L_0x0212;
                case 725948237: goto L_0x0205;
                case 725957860: goto L_0x01f8;
                case 738597099: goto L_0x01eb;
                case 855502857: goto L_0x01de;
                case 1045209816: goto L_0x01d1;
                case 1422270023: goto L_0x01c4;
                case 1809237540: goto L_0x01b7;
                case 1950749482: goto L_0x01aa;
                case 1950789798: goto L_0x019d;
                case 1951062397: goto L_0x0192;
                default: goto L_0x018f;
            }
        L_0x018f:
            r2 = r4
            goto L_0x033f
        L_0x0192:
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0199
            goto L_0x018f
        L_0x0199:
            r2 = 32
            goto L_0x033f
        L_0x019d:
            java.lang.String r1 = "A_FLAC"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x01a6
            goto L_0x018f
        L_0x01a6:
            r2 = 31
            goto L_0x033f
        L_0x01aa:
            java.lang.String r1 = "A_EAC3"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x01b3
            goto L_0x018f
        L_0x01b3:
            r2 = 30
            goto L_0x033f
        L_0x01b7:
            java.lang.String r1 = "V_MPEG2"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x01c0
            goto L_0x018f
        L_0x01c0:
            r2 = 29
            goto L_0x033f
        L_0x01c4:
            java.lang.String r1 = "S_TEXT/UTF8"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x01cd
            goto L_0x018f
        L_0x01cd:
            r2 = 28
            goto L_0x033f
        L_0x01d1:
            java.lang.String r1 = "S_TEXT/WEBVTT"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x01da
            goto L_0x018f
        L_0x01da:
            r2 = 27
            goto L_0x033f
        L_0x01de:
            java.lang.String r1 = "V_MPEGH/ISO/HEVC"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x01e7
            goto L_0x018f
        L_0x01e7:
            r2 = 26
            goto L_0x033f
        L_0x01eb:
            java.lang.String r1 = "S_TEXT/ASS"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x01f4
            goto L_0x018f
        L_0x01f4:
            r2 = 25
            goto L_0x033f
        L_0x01f8:
            java.lang.String r1 = "A_PCM/INT/LIT"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0201
            goto L_0x018f
        L_0x0201:
            r2 = 24
            goto L_0x033f
        L_0x0205:
            java.lang.String r1 = "A_PCM/INT/BIG"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x020e
            goto L_0x018f
        L_0x020e:
            r2 = 23
            goto L_0x033f
        L_0x0212:
            java.lang.String r1 = "A_PCM/FLOAT/IEEE"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x021c
            goto L_0x018f
        L_0x021c:
            r2 = 22
            goto L_0x033f
        L_0x0220:
            java.lang.String r1 = "A_DTS/EXPRESS"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x022a
            goto L_0x018f
        L_0x022a:
            r2 = 21
            goto L_0x033f
        L_0x022e:
            java.lang.String r1 = "V_THEORA"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0238
            goto L_0x018f
        L_0x0238:
            r2 = 20
            goto L_0x033f
        L_0x023c:
            java.lang.String r1 = "S_HDMV/PGS"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0246
            goto L_0x018f
        L_0x0246:
            r2 = 19
            goto L_0x033f
        L_0x024a:
            java.lang.String r1 = "V_VP9"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0254
            goto L_0x018f
        L_0x0254:
            r2 = 18
            goto L_0x033f
        L_0x0258:
            java.lang.String r1 = "V_VP8"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0262
            goto L_0x018f
        L_0x0262:
            r2 = 17
            goto L_0x033f
        L_0x0266:
            java.lang.String r1 = "V_AV1"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0270
            goto L_0x018f
        L_0x0270:
            r2 = 16
            goto L_0x033f
        L_0x0274:
            java.lang.String r1 = "A_DTS"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x027e
            goto L_0x018f
        L_0x027e:
            r2 = 15
            goto L_0x033f
        L_0x0282:
            java.lang.String r1 = "A_AC3"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x028c
            goto L_0x018f
        L_0x028c:
            r2 = 14
            goto L_0x033f
        L_0x0290:
            java.lang.String r1 = "A_AAC"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x029a
            goto L_0x018f
        L_0x029a:
            r2 = 13
            goto L_0x033f
        L_0x029e:
            java.lang.String r1 = "A_DTS/LOSSLESS"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02a8
            goto L_0x018f
        L_0x02a8:
            r2 = 12
            goto L_0x033f
        L_0x02ac:
            java.lang.String r1 = "S_VOBSUB"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02b6
            goto L_0x018f
        L_0x02b6:
            r2 = 11
            goto L_0x033f
        L_0x02ba:
            java.lang.String r1 = "V_MPEG4/ISO/AVC"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02c4
            goto L_0x018f
        L_0x02c4:
            r2 = 10
            goto L_0x033f
        L_0x02c8:
            java.lang.String r1 = "V_MPEG4/ISO/ASP"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02d2
            goto L_0x018f
        L_0x02d2:
            r2 = 9
            goto L_0x033f
        L_0x02d6:
            java.lang.String r1 = "S_DVBSUB"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x033f
            goto L_0x018f
        L_0x02e0:
            java.lang.String r1 = "V_MS/VFW/FOURCC"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02ea
            goto L_0x018f
        L_0x02ea:
            r2 = 7
            goto L_0x033f
        L_0x02ec:
            java.lang.String r1 = "A_MPEG/L3"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02f6
            goto L_0x018f
        L_0x02f6:
            r2 = 6
            goto L_0x033f
        L_0x02f8:
            java.lang.String r1 = "A_MPEG/L2"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0302
            goto L_0x018f
        L_0x0302:
            r2 = 5
            goto L_0x033f
        L_0x0304:
            java.lang.String r1 = "A_VORBIS"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x030e
            goto L_0x018f
        L_0x030e:
            r2 = 4
            goto L_0x033f
        L_0x0310:
            java.lang.String r1 = "A_TRUEHD"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x031a
            goto L_0x018f
        L_0x031a:
            r2 = 3
            goto L_0x033f
        L_0x031c:
            java.lang.String r1 = "A_MS/ACM"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0326
            goto L_0x018f
        L_0x0326:
            r2 = r3
            goto L_0x033f
        L_0x0328:
            java.lang.String r1 = "V_MPEG4/ISO/SP"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x0332
            goto L_0x018f
        L_0x0332:
            r2 = r9
            goto L_0x033f
        L_0x0334:
            java.lang.String r1 = "V_MPEG4/ISO/AP"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x033e
            goto L_0x018f
        L_0x033e:
            r2 = r8
        L_0x033f:
            switch(r2) {
                case 0: goto L_0x0343;
                case 1: goto L_0x0343;
                case 2: goto L_0x0343;
                case 3: goto L_0x0343;
                case 4: goto L_0x0343;
                case 5: goto L_0x0343;
                case 6: goto L_0x0343;
                case 7: goto L_0x0343;
                case 8: goto L_0x0343;
                case 9: goto L_0x0343;
                case 10: goto L_0x0343;
                case 11: goto L_0x0343;
                case 12: goto L_0x0343;
                case 13: goto L_0x0343;
                case 14: goto L_0x0343;
                case 15: goto L_0x0343;
                case 16: goto L_0x0343;
                case 17: goto L_0x0343;
                case 18: goto L_0x0343;
                case 19: goto L_0x0343;
                case 20: goto L_0x0343;
                case 21: goto L_0x0343;
                case 22: goto L_0x0343;
                case 23: goto L_0x0343;
                case 24: goto L_0x0343;
                case 25: goto L_0x0343;
                case 26: goto L_0x0343;
                case 27: goto L_0x0343;
                case 28: goto L_0x0343;
                case 29: goto L_0x0343;
                case 30: goto L_0x0343;
                case 31: goto L_0x0343;
                case 32: goto L_0x0343;
                default: goto L_0x0342;
            }
        L_0x0342:
            goto L_0x0351
        L_0x0343:
            oOOO0O0O.o0OOo0oO.OooO0oo r1 = r7.extractorOutput
            int r2 = r0.eyd3OXAZgV
            r0.BsUTWEAMAI(r1, r2)
            android.util.SparseArray<oOOO0O0O.o0OOoO.BsUTWEAMAI> r1 = r7.tracks
            int r2 = r0.eyd3OXAZgV
            r1.put(r2, r0)
        L_0x0351:
            r7.currentTrack = r6
            goto L_0x03d5
        L_0x0355:
            java.lang.String r0 = "CodecId is missing in TrackEntry element"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r6)
            throw r0
        L_0x035c:
            int r0 = r7.blockState
            if (r0 == r3) goto L_0x0361
            return
        L_0x0361:
            android.util.SparseArray<oOOO0O0O.o0OOoO.BsUTWEAMAI> r0 = r7.tracks
            int r3 = r7.blockTrackNumber
            java.lang.Object r0 = r0.get(r3)
            r10 = r0
            oOOO0O0O.o0OOoO.BsUTWEAMAI r10 = (oOOO0O0O.o0OOoO.C4348BsUTWEAMAI) r10
            oOOO0O0O.o0OOo0oO.OooOoO0 r0 = r10.Oooo0o
            r0.getClass()
            long r3 = r7.blockGroupDiscardPaddingNs
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x039e
            java.lang.String r0 = r10.Wja3o2vx62
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x039e
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r7.supplementalData
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r1 = r1.order(r2)
            long r2 = r7.blockGroupDiscardPaddingNs
            java.nio.ByteBuffer r1 = r1.putLong(r2)
            byte[] r1 = r1.array()
            r0.getClass()
            int r2 = r1.length
            r0.OooOoO0(r1, r2)
        L_0x039e:
            r0 = r8
            r1 = r0
        L_0x03a0:
            int r2 = r7.blockSampleCount
            if (r0 >= r2) goto L_0x03ab
            int[] r2 = r7.blockSampleSizes
            r2 = r2[r0]
            int r1 = r1 + r2
            int r0 = r0 + r9
            goto L_0x03a0
        L_0x03ab:
            r11 = r8
        L_0x03ac:
            int r0 = r7.blockSampleCount
            if (r11 >= r0) goto L_0x03d3
            long r2 = r7.blockTimeUs
            int r0 = r10.BsUTWEAMAI
            int r0 = r0 * r11
            int r0 = r0 / 1000
            long r4 = (long) r0
            long r2 = r2 + r4
            int r0 = r7.blockFlags
            if (r11 != 0) goto L_0x03c2
            boolean r4 = r7.blockHasReferenceBlock
            if (r4 != 0) goto L_0x03c2
            r0 = r0 | r9
        L_0x03c2:
            r4 = r0
            int[] r0 = r7.blockSampleSizes
            r5 = r0[r11]
            int r12 = r1 - r5
            r0 = r19
            r1 = r10
            r6 = r12
            r0.OooO00o(r1, r2, r4, r5, r6)
            int r11 = r11 + r9
            r1 = r12
            goto L_0x03ac
        L_0x03d3:
            r7.blockState = r8
        L_0x03d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoO.C4351R7N8DF4OVS.OooO0O0(int):void");
    }

    public final void OooO0OO(int i, double d) {
        if (i == ID_SAMPLING_FREQUENCY) {
            SJowARcXwM(i);
            this.currentTrack.Oooo00O = (int) d;
        } else if (i != ID_DURATION) {
            switch (i) {
                case ID_PRIMARY_R_CHROMATICITY_X /*21969*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOo00 = (float) d;
                    return;
                case ID_PRIMARY_R_CHROMATICITY_Y /*21970*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOo0 = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_X /*21971*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOo0O = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_Y /*21972*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOo0o = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_X /*21973*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOo = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_Y /*21974*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOoO0 = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_X /*21975*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOoO = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_Y /*21976*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOoOO = (float) d;
                    return;
                case ID_LUMNINANCE_MAX /*21977*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOoo0 = (float) d;
                    return;
                case ID_LUMNINANCE_MIN /*21978*/:
                    SJowARcXwM(i);
                    this.currentTrack.OooOoo = (float) d;
                    return;
                default:
                    switch (i) {
                        case ID_PROJECTION_POSE_YAW /*30323*/:
                            SJowARcXwM(i);
                            this.currentTrack.OooO = (float) d;
                            return;
                        case ID_PROJECTION_POSE_PITCH /*30324*/:
                            SJowARcXwM(i);
                            this.currentTrack.OooOO0 = (float) d;
                            return;
                        case ID_PROJECTION_POSE_ROLL /*30325*/:
                            SJowARcXwM(i);
                            this.currentTrack.OooOO0O = (float) d;
                            return;
                        default:
                            return;
                    }
            }
        } else {
            this.durationTimecode = (long) d;
        }
    }

    public final void OooO0o(C4318OooO0oO oooO0oO, int i) {
        if (this.scratch.R7N8DF4OVS() < i) {
            if (this.scratch.Wja3o2vx62() < i) {
                C4643OooOoo0 oooOoo0 = this.scratch;
                oooOoo0.eyd3OXAZgV(Math.max(oooOoo0.Wja3o2vx62() * 2, i));
            }
            oooO0oO.readFully(this.scratch.DxDJysLV5r(), this.scratch.R7N8DF4OVS(), i - this.scratch.R7N8DF4OVS());
            this.scratch.OooOoO(i);
        }
    }

    public final void OooO0o0(int i, long j) {
        if (i != ID_CONTENT_ENCODING_ORDER) {
            if (i != ID_CONTENT_ENCODING_SCOPE) {
                boolean z = true;
                int i2 = 3;
                switch (i) {
                    case 131:
                        SJowARcXwM(i);
                        this.currentTrack.DxDJysLV5r = (int) j;
                        return;
                    case 136:
                        SJowARcXwM(i);
                        C4348BsUTWEAMAI bsUTWEAMAI = this.currentTrack;
                        if (j != 1) {
                            z = false;
                        }
                        bsUTWEAMAI.Oooo0o0 = z;
                        return;
                    case ID_BLOCK_DURATION /*155*/:
                        this.blockDurationUs = OooO0oo(j);
                        return;
                    case ID_CHANNELS /*159*/:
                        SJowARcXwM(i);
                        this.currentTrack.OooOooo = (int) j;
                        return;
                    case ID_PIXEL_WIDTH /*176*/:
                        SJowARcXwM(i);
                        this.currentTrack.OooO0OO = (int) j;
                        return;
                    case ID_CUE_TIME /*179*/:
                        cWbN6pumKk(i);
                        this.cueTimesUs.HISPj7KHQ7(OooO0oo(j));
                        return;
                    case ID_PIXEL_HEIGHT /*186*/:
                        SJowARcXwM(i);
                        this.currentTrack.OooO0Oo = (int) j;
                        return;
                    case 215:
                        SJowARcXwM(i);
                        this.currentTrack.eyd3OXAZgV = (int) j;
                        return;
                    case ID_TIME_CODE /*231*/:
                        this.clusterTimecodeUs = OooO0oo(j);
                        return;
                    case ID_BLOCK_ADD_ID /*238*/:
                        this.blockAdditionalId = (int) j;
                        return;
                    case ID_CUE_CLUSTER_POSITION /*241*/:
                        if (!this.seenClusterPositionForCurrentCuePoint) {
                            cWbN6pumKk(i);
                            this.cueClusterPositions.HISPj7KHQ7(j);
                            this.seenClusterPositionForCurrentCuePoint = true;
                            return;
                        }
                        return;
                    case ID_REFERENCE_BLOCK /*251*/:
                        this.blockHasReferenceBlock = true;
                        return;
                    case ID_BLOCK_ADD_ID_TYPE /*16871*/:
                        SJowARcXwM(i);
                        this.currentTrack.blockAddIdType = (int) j;
                        return;
                    case ID_CONTENT_COMPRESSION_ALGORITHM /*16980*/:
                        if (j != 3) {
                            throw ParserException.createForMalformedContainer("ContentCompAlgo " + j + " not supported", (Throwable) null);
                        }
                        return;
                    case ID_DOC_TYPE_READ_VERSION /*17029*/:
                        if (j < 1 || j > 2) {
                            throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j + " not supported", (Throwable) null);
                        }
                        return;
                    case ID_EBML_READ_VERSION /*17143*/:
                        if (j != 1) {
                            throw ParserException.createForMalformedContainer("EBMLReadVersion " + j + " not supported", (Throwable) null);
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_ALGORITHM /*18401*/:
                        if (j != 5) {
                            throw ParserException.createForMalformedContainer("ContentEncAlgo " + j + " not supported", (Throwable) null);
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /*18408*/:
                        if (j != 1) {
                            throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j + " not supported", (Throwable) null);
                        }
                        return;
                    case ID_SEEK_POSITION /*21420*/:
                        this.seekEntryPosition = j + this.segmentContentPosition;
                        return;
                    case ID_STEREO_MODE /*21432*/:
                        int i3 = (int) j;
                        SJowARcXwM(i);
                        if (i3 == 0) {
                            this.currentTrack.OooOOO0 = 0;
                            return;
                        } else if (i3 == 1) {
                            this.currentTrack.OooOOO0 = 2;
                            return;
                        } else if (i3 == 3) {
                            this.currentTrack.OooOOO0 = 1;
                            return;
                        } else if (i3 == 15) {
                            this.currentTrack.OooOOO0 = 3;
                            return;
                        } else {
                            return;
                        }
                    case ID_DISPLAY_WIDTH /*21680*/:
                        SJowARcXwM(i);
                        this.currentTrack.OooO0o0 = (int) j;
                        return;
                    case ID_DISPLAY_UNIT /*21682*/:
                        SJowARcXwM(i);
                        this.currentTrack.OooO0oO = (int) j;
                        return;
                    case ID_DISPLAY_HEIGHT /*21690*/:
                        SJowARcXwM(i);
                        this.currentTrack.OooO0o = (int) j;
                        return;
                    case ID_FLAG_FORCED /*21930*/:
                        SJowARcXwM(i);
                        C4348BsUTWEAMAI bsUTWEAMAI2 = this.currentTrack;
                        if (j != 1) {
                            z = false;
                        }
                        bsUTWEAMAI2.Oooo0OO = z;
                        return;
                    case ID_MAX_BLOCK_ADDITION_ID /*21998*/:
                        SJowARcXwM(i);
                        this.currentTrack.R7N8DF4OVS = (int) j;
                        return;
                    case ID_CODEC_DELAY /*22186*/:
                        SJowARcXwM(i);
                        this.currentTrack.Oooo00o = j;
                        return;
                    case ID_SEEK_PRE_ROLL /*22203*/:
                        SJowARcXwM(i);
                        this.currentTrack.Oooo0 = j;
                        return;
                    case ID_AUDIO_BIT_DEPTH /*25188*/:
                        SJowARcXwM(i);
                        this.currentTrack.Oooo000 = (int) j;
                        return;
                    case ID_DISCARD_PADDING /*30114*/:
                        this.blockGroupDiscardPaddingNs = j;
                        return;
                    case ID_PROJECTION_TYPE /*30321*/:
                        SJowARcXwM(i);
                        int i4 = (int) j;
                        if (i4 == 0) {
                            this.currentTrack.OooO0oo = 0;
                            return;
                        } else if (i4 == 1) {
                            this.currentTrack.OooO0oo = 1;
                            return;
                        } else if (i4 == 2) {
                            this.currentTrack.OooO0oo = 2;
                            return;
                        } else if (i4 == 3) {
                            this.currentTrack.OooO0oo = 3;
                            return;
                        } else {
                            return;
                        }
                    case ID_DEFAULT_DURATION /*2352003*/:
                        SJowARcXwM(i);
                        this.currentTrack.BsUTWEAMAI = (int) j;
                        return;
                    case ID_TIMECODE_SCALE /*2807729*/:
                        this.timecodeScale = j;
                        return;
                    default:
                        switch (i) {
                            case ID_COLOUR_RANGE /*21945*/:
                                SJowARcXwM(i);
                                int i5 = (int) j;
                                if (i5 == 1) {
                                    this.currentTrack.OooOOo0 = 2;
                                    return;
                                } else if (i5 == 2) {
                                    this.currentTrack.OooOOo0 = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case ID_COLOUR_TRANSFER /*21946*/:
                                SJowARcXwM(i);
                                int i6 = (int) j;
                                if (i6 != 1) {
                                    if (i6 == 16) {
                                        i2 = 6;
                                    } else if (i6 == 18) {
                                        i2 = 7;
                                    } else if (!(i6 == 6 || i6 == 7)) {
                                        i2 = -1;
                                    }
                                }
                                if (i2 != -1) {
                                    this.currentTrack.OooOOOo = i2;
                                    return;
                                }
                                return;
                            case ID_COLOUR_PRIMARIES /*21947*/:
                                SJowARcXwM(i);
                                this.currentTrack.OooOOO = true;
                                int HISPj7KHQ7 = C4701Wja3o2vx62.HISPj7KHQ7((int) j);
                                if (HISPj7KHQ7 != -1) {
                                    this.currentTrack.OooOOOO = HISPj7KHQ7;
                                    return;
                                }
                                return;
                            case ID_MAX_CLL /*21948*/:
                                SJowARcXwM(i);
                                this.currentTrack.OooOOo = (int) j;
                                return;
                            case ID_MAX_FALL /*21949*/:
                                SJowARcXwM(i);
                                this.currentTrack.OooOOoo = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                throw ParserException.createForMalformedContainer("ContentEncodingScope " + j + " not supported", (Throwable) null);
            }
        } else if (j != 0) {
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j + " not supported", (Throwable) null);
        }
    }

    public final void OooO0oO() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.OooOo(0);
    }

    public final long OooO0oo(long j) {
        long j2 = this.timecodeScale;
        if (j2 != C.TIME_UNSET) {
            return C4650Oooo0o0.OooOoO0(j, j2, 1000);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", (Throwable) null);
    }

    public final void OooOO0(int i, String str) {
        if (i == 134) {
            SJowARcXwM(i);
            this.currentTrack.Wja3o2vx62 = str;
        } else if (i != 17026) {
            if (i == ID_NAME) {
                SJowARcXwM(i);
                this.currentTrack.HISPj7KHQ7 = str;
            } else if (i == ID_LANGUAGE) {
                SJowARcXwM(i);
                this.currentTrack.language = str;
            }
        } else if (!DOC_TYPE_WEBM.equals(str) && !DOC_TYPE_MATROSKA.equals(str)) {
            throw ParserException.createForMalformedContainer("DocType " + str + " not supported", (Throwable) null);
        }
    }

    public final int OooOO0O(C4318OooO0oO oooO0oO, C4348BsUTWEAMAI bsUTWEAMAI, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (CODEC_ID_SUBRIP.equals(bsUTWEAMAI.Wja3o2vx62)) {
            OooOO0o(oooO0oO, SUBRIP_PREFIX, i);
            int i5 = this.sampleBytesWritten;
            OooO0oO();
            return i5;
        } else if (CODEC_ID_ASS.equals(bsUTWEAMAI.Wja3o2vx62)) {
            OooOO0o(oooO0oO, SSA_PREFIX, i);
            int i6 = this.sampleBytesWritten;
            OooO0oO();
            return i6;
        } else if (CODEC_ID_VTT.equals(bsUTWEAMAI.Wja3o2vx62)) {
            OooOO0o(oooO0oO, VTT_PREFIX, i);
            int i7 = this.sampleBytesWritten;
            OooO0oO();
            return i7;
        } else {
            C4336OooOoO0 oooOoO0 = bsUTWEAMAI.Oooo0o;
            boolean z2 = true;
            if (!this.sampleEncodingHandled) {
                if (bsUTWEAMAI.cWbN6pumKk) {
                    this.blockFlags &= -1073741825;
                    int i8 = 128;
                    if (!this.sampleSignalByteRead) {
                        oooO0oO.readFully(this.scratch.DxDJysLV5r(), 0, 1);
                        this.sampleBytesRead++;
                        if ((this.scratch.DxDJysLV5r()[0] & 128) != 128) {
                            this.sampleSignalByte = this.scratch.DxDJysLV5r()[0];
                            this.sampleSignalByteRead = true;
                        } else {
                            throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", (Throwable) null);
                        }
                    }
                    byte b2 = this.sampleSignalByte;
                    if ((b2 & 1) == 1) {
                        boolean z3 = (b2 & 2) == 2;
                        this.blockFlags |= 1073741824;
                        if (!this.sampleInitializationVectorRead) {
                            oooO0oO.readFully(this.encryptionInitializationVector.DxDJysLV5r(), 0, 8);
                            this.sampleBytesRead += 8;
                            this.sampleInitializationVectorRead = true;
                            byte[] DxDJysLV5r = this.scratch.DxDJysLV5r();
                            if (!z3) {
                                i8 = 0;
                            }
                            DxDJysLV5r[0] = (byte) (i8 | 8);
                            this.scratch.OooOoOO(0);
                            oooOoO0.DxDJysLV5r(1, this.scratch);
                            this.sampleBytesWritten++;
                            this.encryptionInitializationVector.OooOoOO(0);
                            oooOoO0.DxDJysLV5r(8, this.encryptionInitializationVector);
                            this.sampleBytesWritten += 8;
                        }
                        if (z3) {
                            if (!this.samplePartitionCountRead) {
                                oooO0oO.readFully(this.scratch.DxDJysLV5r(), 0, 1);
                                this.sampleBytesRead++;
                                this.scratch.OooOoOO(0);
                                this.samplePartitionCount = this.scratch.OooOOOo();
                                this.samplePartitionCountRead = true;
                            }
                            int i9 = this.samplePartitionCount * 4;
                            this.scratch.OooOo(i9);
                            oooO0oO.readFully(this.scratch.DxDJysLV5r(), 0, i9);
                            this.sampleBytesRead += i9;
                            short s = (short) ((this.samplePartitionCount / 2) + 1);
                            int i10 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                            if (byteBuffer == null || byteBuffer.capacity() < i10) {
                                this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i10);
                            }
                            this.encryptionSubsampleDataBuffer.position(0);
                            this.encryptionSubsampleDataBuffer.putShort(s);
                            int i11 = 0;
                            int i12 = 0;
                            while (true) {
                                i4 = this.samplePartitionCount;
                                if (i11 >= i4) {
                                    break;
                                }
                                int OooOo00 = this.scratch.OooOo00();
                                if (i11 % 2 == 0) {
                                    this.encryptionSubsampleDataBuffer.putShort((short) (OooOo00 - i12));
                                } else {
                                    this.encryptionSubsampleDataBuffer.putInt(OooOo00 - i12);
                                }
                                i11++;
                                i12 = OooOo00;
                            }
                            int i13 = (i - this.sampleBytesRead) - i12;
                            if (i4 % 2 == 1) {
                                this.encryptionSubsampleDataBuffer.putInt(i13);
                            } else {
                                this.encryptionSubsampleDataBuffer.putShort((short) i13);
                                this.encryptionSubsampleDataBuffer.putInt(0);
                            }
                            this.encryptionSubsampleData.OooOoO0(this.encryptionSubsampleDataBuffer.array(), i10);
                            oooOoO0.DxDJysLV5r(i10, this.encryptionSubsampleData);
                            this.sampleBytesWritten += i10;
                        }
                    }
                } else {
                    byte[] bArr = bsUTWEAMAI.SJowARcXwM;
                    if (bArr != null) {
                        this.sampleStrippedBytes.OooOoO0(bArr, bArr.length);
                    }
                }
                if (!CODEC_ID_OPUS.equals(bsUTWEAMAI.Wja3o2vx62)) {
                    z = bsUTWEAMAI.R7N8DF4OVS > 0;
                }
                if (z) {
                    this.blockFlags |= 268435456;
                    this.supplementalData.OooOo(0);
                    int R7N8DF4OVS = (this.sampleStrippedBytes.R7N8DF4OVS() + i) - this.sampleBytesRead;
                    this.scratch.OooOo(4);
                    this.scratch.DxDJysLV5r()[0] = (byte) ((R7N8DF4OVS >> 24) & 255);
                    this.scratch.DxDJysLV5r()[1] = (byte) ((R7N8DF4OVS >> 16) & 255);
                    this.scratch.DxDJysLV5r()[2] = (byte) ((R7N8DF4OVS >> 8) & 255);
                    this.scratch.DxDJysLV5r()[3] = (byte) (R7N8DF4OVS & 255);
                    oooOoO0.DxDJysLV5r(4, this.scratch);
                    this.sampleBytesWritten += 4;
                }
                this.sampleEncodingHandled = true;
            }
            int R7N8DF4OVS2 = this.sampleStrippedBytes.R7N8DF4OVS() + i;
            if (!CODEC_ID_H264.equals(bsUTWEAMAI.Wja3o2vx62) && !CODEC_ID_H265.equals(bsUTWEAMAI.Wja3o2vx62)) {
                if (bsUTWEAMAI.Oooo0O0 != null) {
                    if (this.sampleStrippedBytes.R7N8DF4OVS() != 0) {
                        z2 = false;
                    }
                    C3607eyd3OXAZgV.OooO0Oo(z2);
                    bsUTWEAMAI.Oooo0O0.DxDJysLV5r(oooO0oO);
                }
                while (true) {
                    int i14 = this.sampleBytesRead;
                    if (i14 >= R7N8DF4OVS2) {
                        break;
                    }
                    int i15 = R7N8DF4OVS2 - i14;
                    int HISPj7KHQ7 = this.sampleStrippedBytes.HISPj7KHQ7();
                    if (HISPj7KHQ7 > 0) {
                        i3 = Math.min(i15, HISPj7KHQ7);
                        oooOoO0.DxDJysLV5r(i3, this.sampleStrippedBytes);
                    } else {
                        i3 = oooOoO0.eyd3OXAZgV(oooO0oO, i15, false);
                    }
                    this.sampleBytesRead += i3;
                    this.sampleBytesWritten += i3;
                }
            } else {
                byte[] DxDJysLV5r2 = this.nalLength.DxDJysLV5r();
                DxDJysLV5r2[0] = 0;
                DxDJysLV5r2[1] = 0;
                DxDJysLV5r2[2] = 0;
                int i16 = bsUTWEAMAI.Oooo0oO;
                int i17 = 4 - i16;
                while (this.sampleBytesRead < R7N8DF4OVS2) {
                    int i18 = this.sampleCurrentNalBytesRemaining;
                    if (i18 == 0) {
                        int min = Math.min(i16, this.sampleStrippedBytes.HISPj7KHQ7());
                        oooO0oO.readFully(DxDJysLV5r2, i17 + min, i16 - min);
                        if (min > 0) {
                            this.sampleStrippedBytes.OyIbF7L6XB(DxDJysLV5r2, i17, min);
                        }
                        this.sampleBytesRead += i16;
                        this.nalLength.OooOoOO(0);
                        this.sampleCurrentNalBytesRemaining = this.nalLength.OooOo00();
                        this.nalStartCode.OooOoOO(0);
                        oooOoO0.DxDJysLV5r(4, this.nalStartCode);
                        this.sampleBytesWritten += 4;
                    } else {
                        int HISPj7KHQ72 = this.sampleStrippedBytes.HISPj7KHQ7();
                        if (HISPj7KHQ72 > 0) {
                            i2 = Math.min(i18, HISPj7KHQ72);
                            oooOoO0.DxDJysLV5r(i2, this.sampleStrippedBytes);
                        } else {
                            i2 = oooOoO0.eyd3OXAZgV(oooO0oO, i18, false);
                        }
                        this.sampleBytesRead += i2;
                        this.sampleBytesWritten += i2;
                        this.sampleCurrentNalBytesRemaining -= i2;
                    }
                }
            }
            if (CODEC_ID_VORBIS.equals(bsUTWEAMAI.Wja3o2vx62)) {
                this.vorbisNumPageSamples.OooOoOO(0);
                oooOoO0.DxDJysLV5r(4, this.vorbisNumPageSamples);
                this.sampleBytesWritten += 4;
            }
            int i19 = this.sampleBytesWritten;
            OooO0oO();
            return i19;
        }
    }

    public final void OooOO0o(C4318OooO0oO oooO0oO, byte[] bArr, int i) {
        int length = bArr.length + i;
        if (this.subtitleSample.Wja3o2vx62() < length) {
            C4643OooOoo0 oooOoo0 = this.subtitleSample;
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            oooOoo0.getClass();
            oooOoo0.OooOoO0(copyOf, copyOf.length);
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.DxDJysLV5r(), 0, bArr.length);
        }
        oooO0oO.readFully(this.subtitleSample.DxDJysLV5r(), bArr.length, i);
        this.subtitleSample.OooOoOO(0);
        this.subtitleSample.OooOoO(length);
    }

    public final void OyIbF7L6XB(int i, int i2, C4318OooO0oO oooO0oO) {
        C4348BsUTWEAMAI bsUTWEAMAI;
        int i3;
        C4348BsUTWEAMAI bsUTWEAMAI2;
        C4348BsUTWEAMAI bsUTWEAMAI3;
        long j;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        int i8 = i2;
        C4318OooO0oO oooO0oO2 = oooO0oO;
        int i9 = 4;
        int i10 = 1;
        if (i7 == ID_BLOCK || i7 == ID_SIMPLE_BLOCK) {
            int i11 = 8;
            if (this.blockState == 0) {
                this.blockTrackNumber = (int) this.varintReader.DxDJysLV5r(oooO0oO2, false, true, 8);
                this.blockTrackNumberLength = this.varintReader.Wja3o2vx62();
                this.blockDurationUs = C.TIME_UNSET;
                this.blockState = 1;
                this.scratch.OooOo(0);
            }
            C4348BsUTWEAMAI bsUTWEAMAI4 = this.tracks.get(this.blockTrackNumber);
            if (bsUTWEAMAI4 == null) {
                oooO0oO2.skipFully(i8 - this.blockTrackNumberLength);
                this.blockState = 0;
                return;
            }
            bsUTWEAMAI4.Oooo0o.getClass();
            if (this.blockState == 1) {
                OooO0o(oooO0oO2, 3);
                int i12 = (this.scratch.DxDJysLV5r()[2] & 6) >> 1;
                byte b2 = AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i12 == 0) {
                    this.blockSampleCount = 1;
                    int[] iArr = this.blockSampleSizes;
                    if (iArr == null) {
                        iArr = new int[1];
                    } else if (iArr.length < 1) {
                        iArr = new int[Math.max(iArr.length * 2, 1)];
                    }
                    this.blockSampleSizes = iArr;
                    iArr[0] = (i8 - this.blockTrackNumberLength) - 3;
                } else {
                    OooO0o(oooO0oO2, 4);
                    int i13 = (this.scratch.DxDJysLV5r()[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1;
                    this.blockSampleCount = i13;
                    int[] iArr2 = this.blockSampleSizes;
                    if (iArr2 == null) {
                        iArr2 = new int[i13];
                    } else if (iArr2.length < i13) {
                        iArr2 = new int[Math.max(iArr2.length * 2, i13)];
                    }
                    this.blockSampleSizes = iArr2;
                    if (i12 == 2) {
                        int i14 = this.blockSampleCount;
                        Arrays.fill(iArr2, 0, i14, ((i8 - this.blockTrackNumberLength) - 4) / i14);
                    } else if (i12 == 1) {
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            i4 = this.blockSampleCount - 1;
                            if (i15 >= i4) {
                                break;
                            }
                            this.blockSampleSizes[i15] = 0;
                            while (true) {
                                i5 = i9 + 1;
                                OooO0o(oooO0oO2, i5);
                                byte b3 = this.scratch.DxDJysLV5r()[i9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                int[] iArr3 = this.blockSampleSizes;
                                i6 = iArr3[i15] + b3;
                                iArr3[i15] = i6;
                                if (b3 != 255) {
                                    break;
                                }
                                i9 = i5;
                            }
                            i16 += i6;
                            i15++;
                            i9 = i5;
                        }
                        this.blockSampleSizes[i4] = ((i8 - this.blockTrackNumberLength) - i9) - i16;
                    } else if (i12 == 3) {
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            int i19 = this.blockSampleCount - i10;
                            if (i17 >= i19) {
                                bsUTWEAMAI2 = bsUTWEAMAI4;
                                this.blockSampleSizes[i19] = ((i8 - this.blockTrackNumberLength) - i9) - i18;
                                break;
                            }
                            this.blockSampleSizes[i17] = 0;
                            int i20 = i9 + 1;
                            OooO0o(oooO0oO2, i20);
                            if (this.scratch.DxDJysLV5r()[i9] != 0) {
                                int i21 = 0;
                                while (true) {
                                    if (i21 >= i11) {
                                        bsUTWEAMAI3 = bsUTWEAMAI4;
                                        j = 0;
                                        i9 = i20;
                                        break;
                                    }
                                    int i22 = i10 << (7 - i21);
                                    if ((this.scratch.DxDJysLV5r()[i9] & i22) != 0) {
                                        int i23 = i20 + i21;
                                        OooO0o(oooO0oO2, i23);
                                        j = (long) (this.scratch.DxDJysLV5r()[i9] & b2 & (~i22));
                                        while (i20 < i23) {
                                            j = (j << i11) | ((long) (this.scratch.DxDJysLV5r()[i20] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                                            i20++;
                                            bsUTWEAMAI4 = bsUTWEAMAI4;
                                            i11 = 8;
                                        }
                                        bsUTWEAMAI3 = bsUTWEAMAI4;
                                        if (i17 > 0) {
                                            j -= (1 << ((i21 * 7) + 6)) - 1;
                                        }
                                        i9 = i23;
                                    } else {
                                        C4348BsUTWEAMAI bsUTWEAMAI5 = bsUTWEAMAI4;
                                        i21++;
                                        i10 = 1;
                                        i11 = 8;
                                        b2 = AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                    }
                                }
                                if (j >= -2147483648L && j <= 2147483647L) {
                                    int i24 = (int) j;
                                    int[] iArr4 = this.blockSampleSizes;
                                    if (i17 != 0) {
                                        i24 += iArr4[i17 - 1];
                                    }
                                    iArr4[i17] = i24;
                                    i18 += i24;
                                    i17++;
                                    bsUTWEAMAI4 = bsUTWEAMAI3;
                                    i10 = 1;
                                    i11 = 8;
                                    b2 = AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                }
                            } else {
                                throw ParserException.createForMalformedContainer("No valid varint length mask found", (Throwable) null);
                            }
                        }
                        throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", (Throwable) null);
                    } else {
                        throw ParserException.createForMalformedContainer("Unexpected lacing value: " + i12, (Throwable) null);
                    }
                }
                bsUTWEAMAI2 = bsUTWEAMAI4;
                this.blockTimeUs = OooO0oo((long) ((this.scratch.DxDJysLV5r()[0] << 8) | (this.scratch.DxDJysLV5r()[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) + this.clusterTimecodeUs;
                bsUTWEAMAI = bsUTWEAMAI2;
                this.blockFlags = (bsUTWEAMAI.DxDJysLV5r == 2 || (i7 == ID_SIMPLE_BLOCK && (this.scratch.DxDJysLV5r()[2] & 128) == 128)) ? 1 : 0;
                this.blockState = 2;
                this.blockSampleIndex = 0;
                i3 = ID_SIMPLE_BLOCK;
            } else {
                bsUTWEAMAI = bsUTWEAMAI4;
                i3 = ID_SIMPLE_BLOCK;
            }
            if (i7 == i3) {
                while (true) {
                    int i25 = this.blockSampleIndex;
                    if (i25 < this.blockSampleCount) {
                        OooO00o(bsUTWEAMAI, ((long) ((this.blockSampleIndex * bsUTWEAMAI.BsUTWEAMAI) / 1000)) + this.blockTimeUs, this.blockFlags, OooOO0O(oooO0oO2, bsUTWEAMAI, this.blockSampleSizes[i25], false), 0);
                        this.blockSampleIndex++;
                    } else {
                        this.blockState = 0;
                        return;
                    }
                }
            } else {
                while (true) {
                    int i26 = this.blockSampleIndex;
                    if (i26 < this.blockSampleCount) {
                        int[] iArr5 = this.blockSampleSizes;
                        iArr5[i26] = OooOO0O(oooO0oO2, bsUTWEAMAI, iArr5[i26], true);
                        this.blockSampleIndex++;
                    } else {
                        return;
                    }
                }
            }
        } else if (i7 != ID_BLOCK_ADDITIONAL) {
            if (i7 == ID_BLOCK_ADD_ID_EXTRA_DATA) {
                SJowARcXwM(i);
                C4348BsUTWEAMAI bsUTWEAMAI6 = this.currentTrack;
                if (bsUTWEAMAI6.blockAddIdType == BLOCK_ADD_ID_TYPE_DVVC || bsUTWEAMAI6.blockAddIdType == BLOCK_ADD_ID_TYPE_DVCC) {
                    byte[] bArr = new byte[i8];
                    bsUTWEAMAI6.OooOooO = bArr;
                    oooO0oO2.readFully(bArr, 0, i8);
                    return;
                }
                oooO0oO2.skipFully(i8);
            } else if (i7 == ID_CONTENT_COMPRESSION_SETTINGS) {
                SJowARcXwM(i);
                byte[] bArr2 = new byte[i8];
                this.currentTrack.SJowARcXwM = bArr2;
                oooO0oO2.readFully(bArr2, 0, i8);
            } else if (i7 == ID_CONTENT_ENCRYPTION_KEY_ID) {
                byte[] bArr3 = new byte[i8];
                oooO0oO2.readFully(bArr3, 0, i8);
                SJowARcXwM(i);
                this.currentTrack.OyIbF7L6XB = new C4330OooOo(1, bArr3, 0, 0);
            } else if (i7 == ID_SEEK_ID) {
                Arrays.fill(this.seekEntryIdBytes.DxDJysLV5r(), (byte) 0);
                oooO0oO2.readFully(this.seekEntryIdBytes.DxDJysLV5r(), 4 - i8, i8);
                this.seekEntryIdBytes.OooOoOO(0);
                this.seekEntryId = (int) this.seekEntryIdBytes.OooOOo();
            } else if (i7 == ID_CODEC_PRIVATE) {
                SJowARcXwM(i);
                byte[] bArr4 = new byte[i8];
                this.currentTrack.OooO00o = bArr4;
                oooO0oO2.readFully(bArr4, 0, i8);
            } else if (i7 == ID_PROJECTION_PRIVATE) {
                SJowARcXwM(i);
                byte[] bArr5 = new byte[i8];
                this.currentTrack.OooOO0o = bArr5;
                oooO0oO2.readFully(bArr5, 0, i8);
            } else {
                throw ParserException.createForMalformedContainer("Unexpected id: " + i7, (Throwable) null);
            }
        } else if (this.blockState == 2) {
            C4348BsUTWEAMAI bsUTWEAMAI7 = this.tracks.get(this.blockTrackNumber);
            if (this.blockAdditionalId != 4 || !CODEC_ID_VP9.equals(bsUTWEAMAI7.Wja3o2vx62)) {
                oooO0oO2.skipFully(i8);
                return;
            }
            this.supplementalData.OooOo(i8);
            oooO0oO2.readFully(this.supplementalData.DxDJysLV5r(), 0, i8);
        }
    }

    public final void SJowARcXwM(int i) {
        if (this.currentTrack == null) {
            throw ParserException.createForMalformedContainer("Element " + i + " must be in a TrackEntry", (Throwable) null);
        }
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
    }

    public final void cWbN6pumKk(int i) {
        if (this.cueTimesUs == null || this.cueClusterPositions == null) {
            throw ParserException.createForMalformedContainer("Element " + i + " must be in a Cues", (Throwable) null);
        }
    }

    public final int eyd3OXAZgV(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        this.haveOutputSample = false;
        boolean z = true;
        while (z && !this.haveOutputSample) {
            z = ((C4353Wja3o2vx62) this.reader).Wja3o2vx62(oooO0oO);
            if (z) {
                long position = oooO0oO.getPosition();
                if (this.seekForCues) {
                    this.seekPositionAfterBuildingCues = position;
                    oooOOoo.HISPj7KHQ7 = this.cuesContentPosition;
                    this.seekForCues = false;
                } else if (this.sentSeekMap) {
                    long j = this.seekPositionAfterBuildingCues;
                    if (j != -1) {
                        oooOOoo.HISPj7KHQ7 = j;
                        this.seekPositionAfterBuildingCues = -1;
                    }
                } else {
                    continue;
                }
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.tracks.size(); i++) {
            C4348BsUTWEAMAI valueAt = this.tracks.valueAt(i);
            valueAt.Oooo0o.getClass();
            C4335OooOoO oooOoO = valueAt.Oooo0O0;
            if (oooOoO != null) {
                oooOoO.HISPj7KHQ7(valueAt.Oooo0o, valueAt.OyIbF7L6XB);
            }
        }
        return -1;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.blockState = 0;
        ((C4353Wja3o2vx62) this.reader).DxDJysLV5r();
        this.varintReader.BsUTWEAMAI();
        OooO0oO();
        for (int i = 0; i < this.tracks.size(); i++) {
            C4335OooOoO oooOoO = this.tracks.valueAt(i).Oooo0O0;
            if (oooOoO != null) {
                oooOoO.Wja3o2vx62();
            }
        }
    }
}
