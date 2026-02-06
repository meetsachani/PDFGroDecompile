package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.LongArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class MatroskaExtractor implements Extractor {
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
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
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() {
        public Extractor[] createExtractors() {
            return new Extractor[]{new MatroskaExtractor()};
        }
    };
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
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
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_PRIVATE = 30322;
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
    public static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final byte[] SSA_TIMECODE_EMPTY = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final byte[] SUBRIP_TIMECODE_EMPTY = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    /* access modifiers changed from: private */
    public static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);
    private long blockDurationUs;
    private int blockFlags;
    private int blockLacingSampleCount;
    private int blockLacingSampleIndex;
    private int[] blockLacingSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private boolean sampleRead;
    private boolean sampleSeenReferenceBlock;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final ParsableByteArray subtitleSample;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public final class InnerEbmlReaderOutput implements EbmlReaderOutput {
        private InnerEbmlReaderOutput() {
        }

        public void binaryElement(int i, int i2, ExtractorInput extractorInput) throws IOException, InterruptedException {
            MatroskaExtractor.this.binaryElement(i, i2, extractorInput);
        }

        public void endMasterElement(int i) throws ParserException {
            MatroskaExtractor.this.endMasterElement(i);
        }

        public void floatElement(int i, double d) throws ParserException {
            MatroskaExtractor.this.floatElement(i, d);
        }

        public int getElementType(int i) {
            switch (i) {
                case 131:
                case 136:
                case MatroskaExtractor.ID_BLOCK_DURATION /*155*/:
                case MatroskaExtractor.ID_CHANNELS /*159*/:
                case MatroskaExtractor.ID_PIXEL_WIDTH /*176*/:
                case MatroskaExtractor.ID_CUE_TIME /*179*/:
                case MatroskaExtractor.ID_PIXEL_HEIGHT /*186*/:
                case 215:
                case MatroskaExtractor.ID_TIME_CODE /*231*/:
                case MatroskaExtractor.ID_CUE_CLUSTER_POSITION /*241*/:
                case MatroskaExtractor.ID_REFERENCE_BLOCK /*251*/:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_ALGORITHM /*16980*/:
                case MatroskaExtractor.ID_DOC_TYPE_READ_VERSION /*17029*/:
                case MatroskaExtractor.ID_EBML_READ_VERSION /*17143*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_ALGORITHM /*18401*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /*18408*/:
                case MatroskaExtractor.ID_CONTENT_ENCODING_ORDER /*20529*/:
                case MatroskaExtractor.ID_CONTENT_ENCODING_SCOPE /*20530*/:
                case MatroskaExtractor.ID_SEEK_POSITION /*21420*/:
                case MatroskaExtractor.ID_STEREO_MODE /*21432*/:
                case MatroskaExtractor.ID_DISPLAY_WIDTH /*21680*/:
                case MatroskaExtractor.ID_DISPLAY_UNIT /*21682*/:
                case MatroskaExtractor.ID_DISPLAY_HEIGHT /*21690*/:
                case MatroskaExtractor.ID_FLAG_FORCED /*21930*/:
                case MatroskaExtractor.ID_COLOUR_RANGE /*21945*/:
                case MatroskaExtractor.ID_COLOUR_TRANSFER /*21946*/:
                case MatroskaExtractor.ID_COLOUR_PRIMARIES /*21947*/:
                case MatroskaExtractor.ID_MAX_CLL /*21948*/:
                case MatroskaExtractor.ID_MAX_FALL /*21949*/:
                case MatroskaExtractor.ID_CODEC_DELAY /*22186*/:
                case MatroskaExtractor.ID_SEEK_PRE_ROLL /*22203*/:
                case MatroskaExtractor.ID_AUDIO_BIT_DEPTH /*25188*/:
                case MatroskaExtractor.ID_DEFAULT_DURATION /*2352003*/:
                case MatroskaExtractor.ID_TIMECODE_SCALE /*2807729*/:
                    return 2;
                case 134:
                case 17026:
                case MatroskaExtractor.ID_LANGUAGE /*2274716*/:
                    return 3;
                case MatroskaExtractor.ID_BLOCK_GROUP /*160*/:
                case MatroskaExtractor.ID_TRACK_ENTRY /*174*/:
                case MatroskaExtractor.ID_CUE_TRACK_POSITIONS /*183*/:
                case MatroskaExtractor.ID_CUE_POINT /*187*/:
                case 224:
                case MatroskaExtractor.ID_AUDIO /*225*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS /*18407*/:
                case MatroskaExtractor.ID_SEEK /*19899*/:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION /*20532*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION /*20533*/:
                case MatroskaExtractor.ID_COLOUR /*21936*/:
                case MatroskaExtractor.ID_MASTERING_METADATA /*21968*/:
                case MatroskaExtractor.ID_CONTENT_ENCODING /*25152*/:
                case MatroskaExtractor.ID_CONTENT_ENCODINGS /*28032*/:
                case MatroskaExtractor.ID_PROJECTION /*30320*/:
                case MatroskaExtractor.ID_SEEK_HEAD /*290298740*/:
                case 357149030:
                case MatroskaExtractor.ID_TRACKS /*374648427*/:
                case MatroskaExtractor.ID_SEGMENT /*408125543*/:
                case MatroskaExtractor.ID_EBML /*440786851*/:
                case MatroskaExtractor.ID_CUES /*475249515*/:
                case MatroskaExtractor.ID_CLUSTER /*524531317*/:
                    return 1;
                case MatroskaExtractor.ID_BLOCK /*161*/:
                case MatroskaExtractor.ID_SIMPLE_BLOCK /*163*/:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_SETTINGS /*16981*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_KEY_ID /*18402*/:
                case MatroskaExtractor.ID_SEEK_ID /*21419*/:
                case MatroskaExtractor.ID_CODEC_PRIVATE /*25506*/:
                case MatroskaExtractor.ID_PROJECTION_PRIVATE /*30322*/:
                    return 4;
                case MatroskaExtractor.ID_SAMPLING_FREQUENCY /*181*/:
                case MatroskaExtractor.ID_DURATION /*17545*/:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_X /*21969*/:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_Y /*21970*/:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_X /*21971*/:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_Y /*21972*/:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_X /*21973*/:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_Y /*21974*/:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_X /*21975*/:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_Y /*21976*/:
                case MatroskaExtractor.ID_LUMNINANCE_MAX /*21977*/:
                case MatroskaExtractor.ID_LUMNINANCE_MIN /*21978*/:
                    return 5;
                default:
                    return 0;
            }
        }

        public void integerElement(int i, long j) throws ParserException {
            MatroskaExtractor.this.integerElement(i, j);
        }

        public boolean isLevel1Element(int i) {
            return i == 357149030 || i == MatroskaExtractor.ID_CLUSTER || i == MatroskaExtractor.ID_CUES || i == MatroskaExtractor.ID_TRACKS;
        }

        public void startMasterElement(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.startMasterElement(i, j, j2);
        }

        public void stringElement(int i, String str) throws ParserException {
            MatroskaExtractor.this.stringElement(i, str);
        }
    }

    public static final class Track {
        private static final int DEFAULT_MAX_CLL = 1000;
        private static final int DEFAULT_MAX_FALL = 200;
        private static final int DISPLAY_UNIT_PIXELS = 0;
        private static final int MAX_CHROMATICITY = 50000;
        public int audioBitDepth;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        /* access modifiers changed from: private */
        public String language;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;
        @Nullable
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        private Track() {
            this.width = -1;
            this.height = -1;
            this.displayWidth = -1;
            this.displayHeight = -1;
            this.displayUnit = 0;
            this.projectionData = null;
            this.stereoMode = -1;
            this.hasColorInfo = false;
            this.colorSpace = -1;
            this.colorTransfer = -1;
            this.colorRange = -1;
            this.maxContentLuminance = 1000;
            this.maxFrameAverageLuminance = 200;
            this.primaryRChromaticityX = -1.0f;
            this.primaryRChromaticityY = -1.0f;
            this.primaryGChromaticityX = -1.0f;
            this.primaryGChromaticityY = -1.0f;
            this.primaryBChromaticityX = -1.0f;
            this.primaryBChromaticityY = -1.0f;
            this.whitePointChromaticityX = -1.0f;
            this.whitePointChromaticityY = -1.0f;
            this.maxMasteringLuminance = -1.0f;
            this.minMasteringLuminance = -1.0f;
            this.channelCount = 1;
            this.audioBitDepth = -1;
            this.sampleRate = 8000;
            this.codecDelayNs = 0;
            this.seekPreRollNs = 0;
            this.flagDefault = true;
            this.language = "eng";
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((int) ((this.primaryRChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryRChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryGChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryGChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryBChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryBChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.whitePointChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.whitePointChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) (this.maxMasteringLuminance + 0.5f)));
            wrap.putShort((short) ((int) (this.minMasteringLuminance + 0.5f)));
            wrap.putShort((short) this.maxContentLuminance);
            wrap.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.skipBytes(16);
                long readLittleEndianUnsignedInt = parsableByteArray.readLittleEndianUnsignedInt();
                if (readLittleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_H263, (Object) null);
                }
                if (readLittleEndianUnsignedInt == 826496599) {
                    byte[] bArr = parsableByteArray.data;
                    for (int position = parsableByteArray.getPosition() + 20; position < bArr.length - 4; position++) {
                        if (bArr[position] == 0 && bArr[position + 1] == 0 && bArr[position + 2] == 1 && bArr[position + 3] == 15) {
                            return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, position, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.w(MatroskaExtractor.TAG, "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, (Object) null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int readLittleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                if (readLittleEndianUnsignedShort == 1) {
                    return true;
                }
                if (readLittleEndianUnsignedShort != MatroskaExtractor.WAVE_FORMAT_EXTENSIBLE) {
                    return false;
                }
                parsableByteArray.setPosition(24);
                return parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits() && parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) throws ParserException {
            byte b2;
            byte b3;
            try {
                if (bArr[0] == 2) {
                    int i = 0;
                    int i2 = 1;
                    while (true) {
                        b2 = bArr[i2];
                        if (b2 != -1) {
                            break;
                        }
                        i += 255;
                        i2++;
                    }
                    int i3 = i2 + 1;
                    int i4 = i + b2;
                    int i5 = 0;
                    while (true) {
                        b3 = bArr[i3];
                        if (b3 != -1) {
                            break;
                        }
                        i5 += 255;
                        i3++;
                    }
                    int i6 = i3 + 1;
                    int i7 = i5 + b3;
                    if (bArr[i6] == 1) {
                        byte[] bArr2 = new byte[i4];
                        System.arraycopy(bArr, i6, bArr2, 0, i4);
                        int i8 = i6 + i4;
                        if (bArr[i8] == 3) {
                            int i9 = i8 + i7;
                            if (bArr[i9] == 5) {
                                byte[] bArr3 = new byte[(bArr.length - i9)];
                                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                                ArrayList arrayList = new ArrayList(2);
                                arrayList.add(bArr2);
                                arrayList.add(bArr3);
                                return arrayList;
                            }
                            throw new ParserException("Error parsing vorbis codec private");
                        }
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    throw new ParserException("Error parsing vorbis codec private");
                }
                throw new ParserException("Error parsing vorbis codec private");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:100:0x0206, code lost:
            r1 = -1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:104:0x0221, code lost:
            r4 = r3;
            r3 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:109:0x0242, code lost:
            r12 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_UNKNOWN;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:123:0x02b4, code lost:
            r3 = null;
            r23 = 4096;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:133:0x0306, code lost:
            r3 = r12;
            r4 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:139:0x0319, code lost:
            r26 = r1;
            r1 = r3;
            r3 = r4;
            r23 = -1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:140:0x031f, code lost:
            r4 = r0.flagDefault;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:141:0x0323, code lost:
            if (r0.flagForced == false) goto L_0x0326;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:142:0x0325, code lost:
            r6 = 2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:143:0x0326, code lost:
            r4 = r4 | r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:144:0x032b, code lost:
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.isAudio(r1) == false) goto L_0x0351;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:145:0x032d, code lost:
            r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createAudioSampleFormat(java.lang.Integer.toString(r36), r1, (java.lang.String) null, -1, r23, r0.channelCount, r0.sampleRate, r26, r3, r0.drmInitData, r4 ? 1 : 0, r0.language);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:147:0x0355, code lost:
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.isVideo(r1) == false) goto L_0x03c8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:149:0x0359, code lost:
            if (r0.displayUnit != 0) goto L_0x036d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:150:0x035b, code lost:
            r2 = r0.displayWidth;
            r4 = -1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:151:0x035e, code lost:
            if (r2 != -1) goto L_0x0362;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:152:0x0360, code lost:
            r2 = r0.width;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:153:0x0362, code lost:
            r0.displayWidth = r2;
            r2 = r0.displayHeight;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:154:0x0366, code lost:
            if (r2 != -1) goto L_0x036a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:155:0x0368, code lost:
            r2 = r0.height;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:156:0x036a, code lost:
            r0.displayHeight = r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:157:0x036d, code lost:
            r4 = -1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:158:0x036e, code lost:
            r2 = r0.displayWidth;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:159:0x0370, code lost:
            if (r2 == r4) goto L_0x0382;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:160:0x0372, code lost:
            r5 = r0.displayHeight;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:161:0x0374, code lost:
            if (r5 == r4) goto L_0x0382;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:162:0x0376, code lost:
            r2 = ((float) (r0.height * r2)) / ((float) (r0.width * r5));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:163:0x037f, code lost:
            r29 = r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:164:0x0382, code lost:
            r2 = -1.0f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:166:0x0387, code lost:
            if (r0.hasColorInfo == false) goto L_0x039b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:167:0x0389, code lost:
            r32 = new com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo(r0.colorSpace, r0.colorRange, r0.colorTransfer, getHdrStaticInfo());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:168:0x039b, code lost:
            r32 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:169:0x039d, code lost:
            r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createVideoSampleFormat(java.lang.Integer.toString(r36), r1, (java.lang.String) null, -1, r23, r0.width, r0.height, -1.0f, r3, -1, r29, r0.projectionData, r0.stereoMode, r32, r0.drmInitData);
            r5 = 2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:171:0x03cc, code lost:
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_SUBRIP.equals(r1) == false) goto L_0x03dd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:172:0x03ce, code lost:
            r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createTextSampleFormat(java.lang.Integer.toString(r36), r1, r4 ? 1 : 0, r0.language, r0.drmInitData);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:173:0x03da, code lost:
            r5 = 3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:175:0x03e1, code lost:
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.TEXT_SSA.equals(r1) == false) goto L_0x0417;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:176:0x03e3, code lost:
            r3 = new java.util.ArrayList(2);
            r3.add(com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.MatroskaExtractor.access$300());
            r3.add(r0.codecPrivate);
            r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createTextSampleFormat(java.lang.Integer.toString(r36), r1, (java.lang.String) null, -1, r4 ? 1 : 0, r0.language, -1, r0.drmInitData, Long.MAX_VALUE, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:178:0x041b, code lost:
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_VOBSUB.equals(r1) != false) goto L_0x0432;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:180:0x0421, code lost:
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_PGS.equals(r1) != false) goto L_0x0432;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:182:0x0427, code lost:
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_DVBSUBS.equals(r1) == false) goto L_0x042a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:184:0x0431, code lost:
            throw new com.mbridge.msdk.playercommon.exoplayer2.ParserException("Unexpected MIME type.");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:185:0x0432, code lost:
            r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createImageSampleFormat(java.lang.Integer.toString(r36), r1, (java.lang.String) null, -1, r4 ? 1 : 0, r3, r0.language, r0.drmInitData);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:186:0x044d, code lost:
            r2 = r35.track(r0.number, r5);
            r0.output = r2;
            r2.format(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:187:0x045a, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:94:0x01f2, code lost:
            r23 = r4;
            r3 = r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:95:0x01f4, code lost:
            r26 = -1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:97:0x0200, code lost:
            r4 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:98:0x0201, code lost:
            r1 = -1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void initializeOutput(com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput r35, int r36) throws com.mbridge.msdk.playercommon.exoplayer2.ParserException {
            /*
                r34 = this;
                r0 = r34
                r1 = 8
                java.lang.String r3 = r0.codecId
                r3.getClass()
                r5 = 1
                r6 = 0
                java.lang.String r7 = "application/dvbsubs"
                java.lang.String r8 = "application/vobsub"
                java.lang.String r9 = "application/pgs"
                java.lang.String r10 = ". Setting mimeType to audio/x-unknown"
                java.lang.String r11 = "Unsupported PCM bit depth: "
                java.lang.String r12 = "audio/raw"
                java.lang.String r13 = "text/x-ssa"
                java.lang.String r14 = "application/x-subrip"
                java.lang.String r15 = "MatroskaExtractor"
                java.lang.String r16 = "audio/x-unknown"
                r2 = 3
                r17 = 0
                int r18 = r3.hashCode()
                switch(r18) {
                    case -2095576542: goto L_0x019c;
                    case -2095575984: goto L_0x0190;
                    case -1985379776: goto L_0x0184;
                    case -1784763192: goto L_0x0178;
                    case -1730367663: goto L_0x016c;
                    case -1482641358: goto L_0x0160;
                    case -1482641357: goto L_0x0154;
                    case -1373388978: goto L_0x0148;
                    case -933872740: goto L_0x013b;
                    case -538363189: goto L_0x012d;
                    case -538363109: goto L_0x011f;
                    case -425012669: goto L_0x0111;
                    case -356037306: goto L_0x0103;
                    case 62923557: goto L_0x00f5;
                    case 62923603: goto L_0x00e7;
                    case 62927045: goto L_0x00d9;
                    case 82338133: goto L_0x00cb;
                    case 82338134: goto L_0x00bd;
                    case 99146302: goto L_0x00af;
                    case 444813526: goto L_0x00a1;
                    case 542569478: goto L_0x0094;
                    case 725957860: goto L_0x0087;
                    case 738597099: goto L_0x007a;
                    case 855502857: goto L_0x006d;
                    case 1422270023: goto L_0x0060;
                    case 1809237540: goto L_0x0053;
                    case 1950749482: goto L_0x0046;
                    case 1950789798: goto L_0x0039;
                    case 1951062397: goto L_0x002c;
                    default: goto L_0x0029;
                }
            L_0x0029:
                r3 = -1
                goto L_0x01a7
            L_0x002c:
                java.lang.String r4 = "A_OPUS"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0035
                goto L_0x0029
            L_0x0035:
                r3 = 28
                goto L_0x01a7
            L_0x0039:
                java.lang.String r4 = "A_FLAC"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0042
                goto L_0x0029
            L_0x0042:
                r3 = 27
                goto L_0x01a7
            L_0x0046:
                java.lang.String r4 = "A_EAC3"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x004f
                goto L_0x0029
            L_0x004f:
                r3 = 26
                goto L_0x01a7
            L_0x0053:
                java.lang.String r4 = "V_MPEG2"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x005c
                goto L_0x0029
            L_0x005c:
                r3 = 25
                goto L_0x01a7
            L_0x0060:
                java.lang.String r4 = "S_TEXT/UTF8"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0069
                goto L_0x0029
            L_0x0069:
                r3 = 24
                goto L_0x01a7
            L_0x006d:
                java.lang.String r4 = "V_MPEGH/ISO/HEVC"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0076
                goto L_0x0029
            L_0x0076:
                r3 = 23
                goto L_0x01a7
            L_0x007a:
                java.lang.String r4 = "S_TEXT/ASS"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0083
                goto L_0x0029
            L_0x0083:
                r3 = 22
                goto L_0x01a7
            L_0x0087:
                java.lang.String r4 = "A_PCM/INT/LIT"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0090
                goto L_0x0029
            L_0x0090:
                r3 = 21
                goto L_0x01a7
            L_0x0094:
                java.lang.String r4 = "A_DTS/EXPRESS"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x009d
                goto L_0x0029
            L_0x009d:
                r3 = 20
                goto L_0x01a7
            L_0x00a1:
                java.lang.String r4 = "V_THEORA"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x00ab
                goto L_0x0029
            L_0x00ab:
                r3 = 19
                goto L_0x01a7
            L_0x00af:
                java.lang.String r4 = "S_HDMV/PGS"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x00b9
                goto L_0x0029
            L_0x00b9:
                r3 = 18
                goto L_0x01a7
            L_0x00bd:
                java.lang.String r4 = "V_VP9"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x00c7
                goto L_0x0029
            L_0x00c7:
                r3 = 17
                goto L_0x01a7
            L_0x00cb:
                java.lang.String r4 = "V_VP8"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x00d5
                goto L_0x0029
            L_0x00d5:
                r3 = 16
                goto L_0x01a7
            L_0x00d9:
                java.lang.String r4 = "A_DTS"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x00e3
                goto L_0x0029
            L_0x00e3:
                r3 = 15
                goto L_0x01a7
            L_0x00e7:
                java.lang.String r4 = "A_AC3"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x00f1
                goto L_0x0029
            L_0x00f1:
                r3 = 14
                goto L_0x01a7
            L_0x00f5:
                java.lang.String r4 = "A_AAC"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x00ff
                goto L_0x0029
            L_0x00ff:
                r3 = 13
                goto L_0x01a7
            L_0x0103:
                java.lang.String r4 = "A_DTS/LOSSLESS"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x010d
                goto L_0x0029
            L_0x010d:
                r3 = 12
                goto L_0x01a7
            L_0x0111:
                java.lang.String r4 = "S_VOBSUB"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x011b
                goto L_0x0029
            L_0x011b:
                r3 = 11
                goto L_0x01a7
            L_0x011f:
                java.lang.String r4 = "V_MPEG4/ISO/AVC"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0129
                goto L_0x0029
            L_0x0129:
                r3 = 10
                goto L_0x01a7
            L_0x012d:
                java.lang.String r4 = "V_MPEG4/ISO/ASP"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0137
                goto L_0x0029
            L_0x0137:
                r3 = 9
                goto L_0x01a7
            L_0x013b:
                java.lang.String r4 = "S_DVBSUB"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0145
                goto L_0x0029
            L_0x0145:
                r3 = r1
                goto L_0x01a7
            L_0x0148:
                java.lang.String r4 = "V_MS/VFW/FOURCC"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0152
                goto L_0x0029
            L_0x0152:
                r3 = 7
                goto L_0x01a7
            L_0x0154:
                java.lang.String r4 = "A_MPEG/L3"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x015e
                goto L_0x0029
            L_0x015e:
                r3 = 6
                goto L_0x01a7
            L_0x0160:
                java.lang.String r4 = "A_MPEG/L2"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x016a
                goto L_0x0029
            L_0x016a:
                r3 = 5
                goto L_0x01a7
            L_0x016c:
                java.lang.String r4 = "A_VORBIS"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0176
                goto L_0x0029
            L_0x0176:
                r3 = 4
                goto L_0x01a7
            L_0x0178:
                java.lang.String r4 = "A_TRUEHD"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x0182
                goto L_0x0029
            L_0x0182:
                r3 = r2
                goto L_0x01a7
            L_0x0184:
                java.lang.String r4 = "A_MS/ACM"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x018e
                goto L_0x0029
            L_0x018e:
                r3 = 2
                goto L_0x01a7
            L_0x0190:
                java.lang.String r4 = "V_MPEG4/ISO/SP"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x019a
                goto L_0x0029
            L_0x019a:
                r3 = r5
                goto L_0x01a7
            L_0x019c:
                java.lang.String r4 = "V_MPEG4/ISO/AP"
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L_0x01a6
                goto L_0x0029
            L_0x01a6:
                r3 = r6
            L_0x01a7:
                switch(r3) {
                    case 0: goto L_0x030a;
                    case 1: goto L_0x030a;
                    case 2: goto L_0x02d4;
                    case 3: goto L_0x02c9;
                    case 4: goto L_0x02bd;
                    case 5: goto L_0x02ba;
                    case 6: goto L_0x02b2;
                    case 7: goto L_0x029d;
                    case 8: goto L_0x027f;
                    case 9: goto L_0x030a;
                    case 10: goto L_0x026b;
                    case 11: goto L_0x0262;
                    case 12: goto L_0x025f;
                    case 13: goto L_0x0256;
                    case 14: goto L_0x0253;
                    case 15: goto L_0x0250;
                    case 16: goto L_0x024d;
                    case 17: goto L_0x024a;
                    case 18: goto L_0x0248;
                    case 19: goto L_0x0245;
                    case 20: goto L_0x0250;
                    case 21: goto L_0x0226;
                    case 22: goto L_0x0224;
                    case 23: goto L_0x020e;
                    case 24: goto L_0x020c;
                    case 25: goto L_0x0209;
                    case 26: goto L_0x0204;
                    case 27: goto L_0x01f8;
                    case 28: goto L_0x01b2;
                    default: goto L_0x01aa;
                }
            L_0x01aa:
                com.mbridge.msdk.playercommon.exoplayer2.ParserException r1 = new com.mbridge.msdk.playercommon.exoplayer2.ParserException
                java.lang.String r2 = "Unrecognized codec identifier."
                r1.<init>((java.lang.String) r2)
                throw r1
            L_0x01b2:
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>(r2)
                byte[] r4 = r0.codecPrivate
                r3.add(r4)
                java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r1)
                java.nio.ByteOrder r10 = java.nio.ByteOrder.nativeOrder()
                java.nio.ByteBuffer r4 = r4.order(r10)
                long r10 = r0.codecDelayNs
                java.nio.ByteBuffer r4 = r4.putLong(r10)
                byte[] r4 = r4.array()
                r3.add(r4)
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
                java.nio.ByteOrder r4 = java.nio.ByteOrder.nativeOrder()
                java.nio.ByteBuffer r1 = r1.order(r4)
                long r10 = r0.seekPreRollNs
                java.nio.ByteBuffer r1 = r1.putLong(r10)
                byte[] r1 = r1.array()
                r3.add(r1)
                java.lang.String r1 = "audio/opus"
                r4 = 5760(0x1680, float:8.071E-42)
            L_0x01f2:
                r23 = r4
            L_0x01f4:
                r26 = -1
                goto L_0x031f
            L_0x01f8:
                byte[] r1 = r0.codecPrivate
                java.util.List r1 = java.util.Collections.singletonList(r1)
                java.lang.String r3 = "audio/flac"
            L_0x0200:
                r4 = r1
            L_0x0201:
                r1 = -1
                goto L_0x0319
            L_0x0204:
                java.lang.String r12 = "audio/eac3"
            L_0x0206:
                r1 = -1
                goto L_0x0306
            L_0x0209:
                java.lang.String r12 = "video/mpeg2"
                goto L_0x0206
            L_0x020c:
                r12 = r14
                goto L_0x0206
            L_0x020e:
                com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray r1 = new com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray
                byte[] r3 = r0.codecPrivate
                r1.<init>((byte[]) r3)
                com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig r1 = com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig.parse(r1)
                java.util.List<byte[]> r3 = r1.initializationData
                int r1 = r1.nalUnitLengthFieldLength
                r0.nalUnitLengthFieldLength = r1
                java.lang.String r1 = "video/hevc"
            L_0x0221:
                r4 = r3
                r3 = r1
                goto L_0x0201
            L_0x0224:
                r12 = r13
                goto L_0x0206
            L_0x0226:
                int r1 = r0.audioBitDepth
                int r1 = com.mbridge.msdk.playercommon.exoplayer2.util.Util.getPcmEncoding(r1)
                if (r1 != 0) goto L_0x0306
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r11)
                int r3 = r0.audioBitDepth
                r1.append(r3)
                r1.append(r10)
                java.lang.String r1 = r1.toString()
                android.util.Log.w(r15, r1)
            L_0x0242:
                r12 = r16
                goto L_0x0206
            L_0x0245:
                java.lang.String r12 = "video/x-unknown"
                goto L_0x0206
            L_0x0248:
                r12 = r9
                goto L_0x0206
            L_0x024a:
                java.lang.String r12 = "video/x-vnd.on2.vp9"
                goto L_0x0206
            L_0x024d:
                java.lang.String r12 = "video/x-vnd.on2.vp8"
                goto L_0x0206
            L_0x0250:
                java.lang.String r12 = "audio/vnd.dts"
                goto L_0x0206
            L_0x0253:
                java.lang.String r12 = "audio/ac3"
                goto L_0x0206
            L_0x0256:
                byte[] r1 = r0.codecPrivate
                java.util.List r1 = java.util.Collections.singletonList(r1)
                java.lang.String r3 = "audio/mp4a-latm"
                goto L_0x0200
            L_0x025f:
                java.lang.String r12 = "audio/vnd.dts.hd"
                goto L_0x0206
            L_0x0262:
                byte[] r1 = r0.codecPrivate
                java.util.List r1 = java.util.Collections.singletonList(r1)
                r4 = r1
                r3 = r8
                goto L_0x0201
            L_0x026b:
                com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray r1 = new com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray
                byte[] r3 = r0.codecPrivate
                r1.<init>((byte[]) r3)
                com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig r1 = com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig.parse(r1)
                java.util.List<byte[]> r3 = r1.initializationData
                int r1 = r1.nalUnitLengthFieldLength
                r0.nalUnitLengthFieldLength = r1
                java.lang.String r1 = "video/avc"
                goto L_0x0221
            L_0x027f:
                byte[] r1 = r0.codecPrivate
                byte r3 = r1[r6]
                byte r4 = r1[r5]
                r10 = 2
                byte r11 = r1[r10]
                byte r1 = r1[r2]
                r12 = 4
                byte[] r12 = new byte[r12]
                r12[r6] = r3
                r12[r5] = r4
                r12[r10] = r11
                r12[r2] = r1
                java.util.List r1 = java.util.Collections.singletonList(r12)
                r4 = r1
                r3 = r7
                goto L_0x0201
            L_0x029d:
                com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray r1 = new com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray
                byte[] r3 = r0.codecPrivate
                r1.<init>((byte[]) r3)
                android.util.Pair r1 = parseFourCcPrivate(r1)
                java.lang.Object r3 = r1.first
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r1 = r1.second
                java.util.List r1 = (java.util.List) r1
                goto L_0x0200
            L_0x02b2:
                java.lang.String r1 = "audio/mpeg"
            L_0x02b4:
                r3 = r17
                r23 = 4096(0x1000, float:5.74E-42)
                goto L_0x01f4
            L_0x02ba:
                java.lang.String r1 = "audio/mpeg-L2"
                goto L_0x02b4
            L_0x02bd:
                byte[] r1 = r0.codecPrivate
                java.util.List r3 = parseVorbisCodecPrivate(r1)
                java.lang.String r1 = "audio/vorbis"
                r4 = 8192(0x2000, float:1.14794E-41)
                goto L_0x01f2
            L_0x02c9:
                com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker r1 = new com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker
                r1.<init>()
                r0.trueHdSampleRechunker = r1
                java.lang.String r12 = "audio/true-hd"
                goto L_0x0206
            L_0x02d4:
                com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray r1 = new com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray
                byte[] r3 = r0.codecPrivate
                r1.<init>((byte[]) r3)
                boolean r1 = parseMsAcmCodecPrivate(r1)
                if (r1 == 0) goto L_0x02ff
                int r1 = r0.audioBitDepth
                int r1 = com.mbridge.msdk.playercommon.exoplayer2.util.Util.getPcmEncoding(r1)
                if (r1 != 0) goto L_0x0306
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r11)
                int r3 = r0.audioBitDepth
                r1.append(r3)
                r1.append(r10)
                java.lang.String r1 = r1.toString()
                android.util.Log.w(r15, r1)
                goto L_0x0242
            L_0x02ff:
                java.lang.String r1 = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"
                android.util.Log.w(r15, r1)
                goto L_0x0242
            L_0x0306:
                r3 = r12
                r4 = r17
                goto L_0x0319
            L_0x030a:
                byte[] r1 = r0.codecPrivate
                if (r1 != 0) goto L_0x0311
                r1 = r17
                goto L_0x0315
            L_0x0311:
                java.util.List r1 = java.util.Collections.singletonList(r1)
            L_0x0315:
                java.lang.String r3 = "video/mp4v-es"
                goto L_0x0200
            L_0x0319:
                r26 = r1
                r1 = r3
                r3 = r4
                r23 = -1
            L_0x031f:
                boolean r4 = r0.flagDefault
                boolean r10 = r0.flagForced
                if (r10 == 0) goto L_0x0326
                r6 = 2
            L_0x0326:
                r4 = r4 | r6
                boolean r6 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.isAudio(r1)
                if (r6 == 0) goto L_0x0351
                java.lang.String r19 = java.lang.Integer.toString(r36)
                int r2 = r0.channelCount
                int r6 = r0.sampleRate
                com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData r7 = r0.drmInitData
                java.lang.String r8 = r0.language
                r21 = 0
                r22 = -1
                r20 = r1
                r24 = r2
                r25 = r6
                r27 = r3
                r28 = r7
                r29 = r4
                r30 = r8
                com.mbridge.msdk.playercommon.exoplayer2.Format r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createAudioSampleFormat(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
                goto L_0x044d
            L_0x0351:
                boolean r5 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.isVideo(r1)
                if (r5 == 0) goto L_0x03c8
                int r2 = r0.displayUnit
                if (r2 != 0) goto L_0x036d
                int r2 = r0.displayWidth
                r4 = -1
                if (r2 != r4) goto L_0x0362
                int r2 = r0.width
            L_0x0362:
                r0.displayWidth = r2
                int r2 = r0.displayHeight
                if (r2 != r4) goto L_0x036a
                int r2 = r0.height
            L_0x036a:
                r0.displayHeight = r2
                goto L_0x036e
            L_0x036d:
                r4 = -1
            L_0x036e:
                int r2 = r0.displayWidth
                if (r2 == r4) goto L_0x0382
                int r5 = r0.displayHeight
                if (r5 == r4) goto L_0x0382
                int r4 = r0.height
                int r4 = r4 * r2
                float r2 = (float) r4
                int r4 = r0.width
                int r4 = r4 * r5
                float r4 = (float) r4
                float r2 = r2 / r4
            L_0x037f:
                r29 = r2
                goto L_0x0385
            L_0x0382:
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                goto L_0x037f
            L_0x0385:
                boolean r2 = r0.hasColorInfo
                if (r2 == 0) goto L_0x039b
                byte[] r2 = r34.getHdrStaticInfo()
                com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo r4 = new com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo
                int r5 = r0.colorSpace
                int r6 = r0.colorRange
                int r7 = r0.colorTransfer
                r4.<init>(r5, r6, r7, r2)
                r32 = r4
                goto L_0x039d
            L_0x039b:
                r32 = r17
            L_0x039d:
                java.lang.String r19 = java.lang.Integer.toString(r36)
                int r2 = r0.width
                int r4 = r0.height
                byte[] r5 = r0.projectionData
                int r6 = r0.stereoMode
                com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData r7 = r0.drmInitData
                r26 = -1082130432(0xffffffffbf800000, float:-1.0)
                r28 = -1
                r21 = 0
                r22 = -1
                r20 = r1
                r24 = r2
                r25 = r4
                r27 = r3
                r30 = r5
                r31 = r6
                r33 = r7
                com.mbridge.msdk.playercommon.exoplayer2.Format r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createVideoSampleFormat(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
                r5 = 2
                goto L_0x044d
            L_0x03c8:
                boolean r5 = r14.equals(r1)
                if (r5 == 0) goto L_0x03dd
                java.lang.String r3 = java.lang.Integer.toString(r36)
                java.lang.String r5 = r0.language
                com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData r6 = r0.drmInitData
                com.mbridge.msdk.playercommon.exoplayer2.Format r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createTextSampleFormat(r3, r1, r4, r5, r6)
            L_0x03da:
                r5 = r2
                goto L_0x044d
            L_0x03dd:
                boolean r5 = r13.equals(r1)
                if (r5 == 0) goto L_0x0417
                java.util.ArrayList r3 = new java.util.ArrayList
                r5 = 2
                r3.<init>(r5)
                byte[] r5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.MatroskaExtractor.SSA_DIALOGUE_FORMAT
                r3.add(r5)
                byte[] r5 = r0.codecPrivate
                r3.add(r5)
                java.lang.String r19 = java.lang.Integer.toString(r36)
                java.lang.String r5 = r0.language
                com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData r6 = r0.drmInitData
                r25 = -1
                r27 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r21 = 0
                r22 = -1
                r20 = r1
                r23 = r4
                r24 = r5
                r26 = r6
                r29 = r3
                com.mbridge.msdk.playercommon.exoplayer2.Format r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createTextSampleFormat(r19, r20, r21, r22, r23, r24, r25, r26, r27, r29)
                goto L_0x03da
            L_0x0417:
                boolean r5 = r8.equals(r1)
                if (r5 != 0) goto L_0x0432
                boolean r5 = r9.equals(r1)
                if (r5 != 0) goto L_0x0432
                boolean r5 = r7.equals(r1)
                if (r5 == 0) goto L_0x042a
                goto L_0x0432
            L_0x042a:
                com.mbridge.msdk.playercommon.exoplayer2.ParserException r1 = new com.mbridge.msdk.playercommon.exoplayer2.ParserException
                java.lang.String r2 = "Unexpected MIME type."
                r1.<init>((java.lang.String) r2)
                throw r1
            L_0x0432:
                java.lang.String r19 = java.lang.Integer.toString(r36)
                java.lang.String r5 = r0.language
                com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData r6 = r0.drmInitData
                r21 = 0
                r22 = -1
                r20 = r1
                r23 = r4
                r24 = r3
                r25 = r5
                r26 = r6
                com.mbridge.msdk.playercommon.exoplayer2.Format r1 = com.mbridge.msdk.playercommon.exoplayer2.Format.createImageSampleFormat(r19, r20, r21, r22, r23, r24, r25, r26)
                goto L_0x03da
            L_0x044d:
                int r2 = r0.number
                r3 = r35
                com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput r2 = r3.track(r2, r5)
                r0.output = r2
                r2.format(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.MatroskaExtractor.Track.initializeOutput(com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput, int):void");
        }

        public void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker2 = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker2 != null) {
                trueHdSampleRechunker2.outputPendingSampleMetadata(this);
            }
        }

        public void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker2 = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker2 != null) {
                trueHdSampleRechunker2.reset();
            }
        }
    }

    public static final class TrueHdSampleRechunker {
        private int blockFlags;
        private int chunkSize;
        private boolean foundSyncframe;
        private int sampleCount;
        private final byte[] syncframePrefix = new byte[10];
        private long timeUs;

        public void outputPendingSampleMetadata(Track track) {
            if (this.foundSyncframe && this.sampleCount > 0) {
                track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
                this.sampleCount = 0;
            }
        }

        public void reset() {
            this.foundSyncframe = false;
        }

        public void sampleMetadata(Track track, long j) {
            if (this.foundSyncframe) {
                int i = this.sampleCount;
                int i2 = i + 1;
                this.sampleCount = i2;
                if (i == 0) {
                    this.timeUs = j;
                }
                if (i2 >= 16) {
                    track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
                    this.sampleCount = 0;
                }
            }
        }

        public void startSample(ExtractorInput extractorInput, int i, int i2) throws IOException, InterruptedException {
            if (!this.foundSyncframe) {
                extractorInput.peekFully(this.syncframePrefix, 0, 10);
                extractorInput.resetPeekPosition();
                if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.syncframePrefix) != -1) {
                    this.foundSyncframe = true;
                    this.sampleCount = 0;
                } else {
                    return;
                }
            }
            if (this.sampleCount == 0) {
                this.blockFlags = i;
                this.chunkSize = 0;
            }
            this.chunkSize += i2;
        }
    }

    public MatroskaExtractor() {
        this(0);
    }

    private SeekMap buildSeekMap() {
        LongArray longArray;
        LongArray longArray2;
        if (this.segmentContentPosition == -1 || this.durationUs == C.TIME_UNSET || (longArray = this.cueTimesUs) == null || longArray.size() == 0 || (longArray2 = this.cueClusterPositions) == null || longArray2.size() != this.cueTimesUs.size()) {
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
            return new SeekMap.Unseekable(this.durationUs);
        }
        int size = this.cueTimesUs.size();
        int[] iArr = new int[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        long[] jArr3 = new long[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jArr3[i2] = this.cueTimesUs.get(i2);
            jArr[i2] = this.cueClusterPositions.get(i2) + this.segmentContentPosition;
        }
        while (true) {
            int i3 = size - 1;
            if (i < i3) {
                int i4 = i + 1;
                iArr[i] = (int) (jArr[i4] - jArr[i]);
                jArr2[i] = jArr3[i4] - jArr3[i];
                i = i4;
            } else {
                iArr[i3] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArr[i3]);
                jArr2[i3] = this.durationUs - jArr3[i3];
                this.cueTimesUs = null;
                this.cueClusterPositions = null;
                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    private void commitSampleToOutput(Track track, long j) {
        Track track2 = track;
        TrueHdSampleRechunker trueHdSampleRechunker = track2.trueHdSampleRechunker;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.sampleMetadata(track2, j);
        } else {
            long j2 = j;
            if (CODEC_ID_SUBRIP.equals(track2.codecId)) {
                commitSubtitleSample(track, SUBRIP_TIMECODE_FORMAT, 19, 1000, SUBRIP_TIMECODE_EMPTY);
            } else if (CODEC_ID_ASS.equals(track2.codecId)) {
                commitSubtitleSample(track, SSA_TIMECODE_FORMAT, 21, SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR, SSA_TIMECODE_EMPTY);
            }
            track2.output.sampleMetadata(j, this.blockFlags, this.sampleBytesWritten, 0, track2.cryptoData);
        }
        this.sampleRead = true;
        resetSample();
    }

    private void commitSubtitleSample(Track track, String str, int i, long j, byte[] bArr) {
        setSampleDuration(this.subtitleSample.data, this.blockDurationUs, str, i, j, bArr);
        TrackOutput trackOutput = track.output;
        ParsableByteArray parsableByteArray = this.subtitleSample;
        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
        this.sampleBytesWritten = this.subtitleSample.limit() + this.sampleBytesWritten;
    }

    private static int[] ensureArrayCapacity(int[] iArr, int i) {
        return iArr == null ? new int[i] : iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private static boolean isCodecSupported(String str) {
        return CODEC_ID_VP8.equals(str) || CODEC_ID_VP9.equals(str) || CODEC_ID_MPEG2.equals(str) || CODEC_ID_MPEG4_SP.equals(str) || CODEC_ID_MPEG4_ASP.equals(str) || CODEC_ID_MPEG4_AP.equals(str) || CODEC_ID_H264.equals(str) || CODEC_ID_H265.equals(str) || CODEC_ID_FOURCC.equals(str) || CODEC_ID_THEORA.equals(str) || CODEC_ID_OPUS.equals(str) || CODEC_ID_VORBIS.equals(str) || CODEC_ID_AAC.equals(str) || CODEC_ID_MP2.equals(str) || CODEC_ID_MP3.equals(str) || CODEC_ID_AC3.equals(str) || CODEC_ID_E_AC3.equals(str) || CODEC_ID_TRUEHD.equals(str) || CODEC_ID_DTS.equals(str) || CODEC_ID_DTS_EXPRESS.equals(str) || CODEC_ID_DTS_LOSSLESS.equals(str) || CODEC_ID_FLAC.equals(str) || CODEC_ID_ACM.equals(str) || CODEC_ID_PCM_INT_LIT.equals(str) || CODEC_ID_SUBRIP.equals(str) || CODEC_ID_ASS.equals(str) || CODEC_ID_VOBSUB.equals(str) || CODEC_ID_PGS.equals(str) || CODEC_ID_DVBSUB.equals(str);
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j2 = this.seekPositionAfterBuildingCues;
            if (j2 != -1) {
                positionHolder.position = j2;
                this.seekPositionAfterBuildingCues = -1;
                return true;
            }
        }
        return false;
    }

    private void readScratch(ExtractorInput extractorInput, int i) throws IOException, InterruptedException {
        if (this.scratch.limit() < i) {
            if (this.scratch.capacity() < i) {
                ParsableByteArray parsableByteArray = this.scratch;
                byte[] bArr = parsableByteArray.data;
                parsableByteArray.reset(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i)), this.scratch.limit());
            }
            ParsableByteArray parsableByteArray2 = this.scratch;
            extractorInput.readFully(parsableByteArray2.data, parsableByteArray2.limit(), i - this.scratch.limit());
            this.scratch.setLimit(i);
        }
    }

    private int readToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i) throws IOException, InterruptedException {
        int i2;
        int bytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (bytesLeft > 0) {
            i2 = Math.min(i, bytesLeft);
            trackOutput.sampleData(this.sampleStrippedBytes, i2);
        } else {
            i2 = trackOutput.sampleData(extractorInput, i, false);
        }
        this.sampleBytesRead += i2;
        this.sampleBytesWritten += i2;
        return i2;
    }

    private void readToTarget(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int min = Math.min(i2, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i, min);
        }
        this.sampleBytesRead += i2;
    }

    private void resetSample() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset();
    }

    private long scaleTimecodeToUs(long j) throws ParserException {
        long j2 = this.timecodeScale;
        if (j2 != C.TIME_UNSET) {
            return Util.scaleLargeTimestamp(j, j2, 1000);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    private static void setSampleDuration(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] bArr3;
        if (j == C.TIME_UNSET) {
            bArr3 = bArr2;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - (((long) (i2 * 3600)) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - (((long) (i3 * 60)) * 1000000);
            int i4 = (int) (j4 / 1000000);
            bArr3 = Util.getUtf8Bytes(String.format(Locale.US, str, new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (((long) i4) * 1000000)) / j2))}));
        }
        System.arraycopy(bArr3, 0, bArr, i, bArr2.length);
    }

    private void writeSampleData(ExtractorInput extractorInput, Track track, int i) throws IOException, InterruptedException {
        int i2;
        if (CODEC_ID_SUBRIP.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i);
        } else if (CODEC_ID_ASS.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i);
        } else {
            TrackOutput trackOutput = track.output;
            boolean z = true;
            if (!this.sampleEncodingHandled) {
                if (track.hasContentEncryption) {
                    this.blockFlags &= -1073741825;
                    int i3 = 128;
                    if (!this.sampleSignalByteRead) {
                        extractorInput.readFully(this.scratch.data, 0, 1);
                        this.sampleBytesRead++;
                        byte b2 = this.scratch.data[0];
                        if ((b2 & 128) != 128) {
                            this.sampleSignalByte = b2;
                            this.sampleSignalByteRead = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    byte b3 = this.sampleSignalByte;
                    if ((b3 & 1) == 1) {
                        boolean z2 = (b3 & 2) == 2;
                        this.blockFlags |= 1073741824;
                        if (!this.sampleInitializationVectorRead) {
                            extractorInput.readFully(this.encryptionInitializationVector.data, 0, 8);
                            this.sampleBytesRead += 8;
                            this.sampleInitializationVectorRead = true;
                            ParsableByteArray parsableByteArray = this.scratch;
                            byte[] bArr = parsableByteArray.data;
                            if (!z2) {
                                i3 = 0;
                            }
                            bArr[0] = (byte) (i3 | 8);
                            parsableByteArray.setPosition(0);
                            trackOutput.sampleData(this.scratch, 1);
                            this.sampleBytesWritten++;
                            this.encryptionInitializationVector.setPosition(0);
                            trackOutput.sampleData(this.encryptionInitializationVector, 8);
                            this.sampleBytesWritten += 8;
                        }
                        if (z2) {
                            if (!this.samplePartitionCountRead) {
                                extractorInput.readFully(this.scratch.data, 0, 1);
                                this.sampleBytesRead++;
                                this.scratch.setPosition(0);
                                this.samplePartitionCount = this.scratch.readUnsignedByte();
                                this.samplePartitionCountRead = true;
                            }
                            int i4 = this.samplePartitionCount * 4;
                            this.scratch.reset(i4);
                            extractorInput.readFully(this.scratch.data, 0, i4);
                            this.sampleBytesRead += i4;
                            short s = (short) ((this.samplePartitionCount / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i5);
                            }
                            this.encryptionSubsampleDataBuffer.position(0);
                            this.encryptionSubsampleDataBuffer.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.samplePartitionCount;
                                if (i6 >= i2) {
                                    break;
                                }
                                int readUnsignedIntToInt = this.scratch.readUnsignedIntToInt();
                                if (i6 % 2 == 0) {
                                    this.encryptionSubsampleDataBuffer.putShort((short) (readUnsignedIntToInt - i7));
                                } else {
                                    this.encryptionSubsampleDataBuffer.putInt(readUnsignedIntToInt - i7);
                                }
                                i6++;
                                i7 = readUnsignedIntToInt;
                            }
                            int i8 = (i - this.sampleBytesRead) - i7;
                            if (i2 % 2 == 1) {
                                this.encryptionSubsampleDataBuffer.putInt(i8);
                            } else {
                                this.encryptionSubsampleDataBuffer.putShort((short) i8);
                                this.encryptionSubsampleDataBuffer.putInt(0);
                            }
                            this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i5);
                            trackOutput.sampleData(this.encryptionSubsampleData, i5);
                            this.sampleBytesWritten += i5;
                        }
                    }
                } else {
                    byte[] bArr2 = track.sampleStrippedBytes;
                    if (bArr2 != null) {
                        this.sampleStrippedBytes.reset(bArr2, bArr2.length);
                    }
                }
                this.sampleEncodingHandled = true;
            }
            int limit = this.sampleStrippedBytes.limit() + i;
            if (!CODEC_ID_H264.equals(track.codecId) && !CODEC_ID_H265.equals(track.codecId)) {
                if (track.trueHdSampleRechunker != null) {
                    if (this.sampleStrippedBytes.limit() != 0) {
                        z = false;
                    }
                    Assertions.checkState(z);
                    track.trueHdSampleRechunker.startSample(extractorInput, this.blockFlags, limit);
                }
                while (true) {
                    int i9 = this.sampleBytesRead;
                    if (i9 >= limit) {
                        break;
                    }
                    readToOutput(extractorInput, trackOutput, limit - i9);
                }
            } else {
                byte[] bArr3 = this.nalLength.data;
                bArr3[0] = 0;
                bArr3[1] = 0;
                bArr3[2] = 0;
                int i10 = track.nalUnitLengthFieldLength;
                int i11 = 4 - i10;
                while (this.sampleBytesRead < limit) {
                    int i12 = this.sampleCurrentNalBytesRemaining;
                    if (i12 == 0) {
                        readToTarget(extractorInput, bArr3, i11, i10);
                        this.nalLength.setPosition(0);
                        this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                        this.nalStartCode.setPosition(0);
                        trackOutput.sampleData(this.nalStartCode, 4);
                        this.sampleBytesWritten += 4;
                    } else {
                        this.sampleCurrentNalBytesRemaining = i12 - readToOutput(extractorInput, trackOutput, i12);
                    }
                }
            }
            if (CODEC_ID_VORBIS.equals(track.codecId)) {
                this.vorbisNumPageSamples.setPosition(0);
                trackOutput.sampleData(this.vorbisNumPageSamples, 4);
                this.sampleBytesWritten += 4;
            }
        }
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.data = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.data, 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.data, bArr.length, i);
        this.subtitleSample.reset(length);
    }

    public void binaryElement(int i, int i2, ExtractorInput extractorInput) throws IOException, InterruptedException {
        int i3;
        long j;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        int i8 = i2;
        ExtractorInput extractorInput2 = extractorInput;
        int i9 = 1;
        int i10 = 0;
        if (i7 == ID_BLOCK || i7 == ID_SIMPLE_BLOCK) {
            if (this.blockState == 0) {
                this.blockTrackNumber = (int) this.varintReader.readUnsignedVarint(extractorInput2, false, true, 8);
                this.blockTrackNumberLength = this.varintReader.getLastLength();
                this.blockDurationUs = C.TIME_UNSET;
                this.blockState = 1;
                this.scratch.reset();
            }
            Track track = this.tracks.get(this.blockTrackNumber);
            if (track == null) {
                extractorInput2.skipFully(i8 - this.blockTrackNumberLength);
                this.blockState = 0;
                return;
            }
            if (this.blockState == 1) {
                readScratch(extractorInput2, 3);
                int i11 = (this.scratch.data[2] & 6) >> 1;
                byte b2 = AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i11 == 0) {
                    this.blockLacingSampleCount = 1;
                    int[] ensureArrayCapacity = ensureArrayCapacity(this.blockLacingSampleSizes, 1);
                    this.blockLacingSampleSizes = ensureArrayCapacity;
                    ensureArrayCapacity[0] = (i8 - this.blockTrackNumberLength) - 3;
                } else if (i7 == ID_SIMPLE_BLOCK) {
                    int i12 = 4;
                    readScratch(extractorInput2, 4);
                    int i13 = (this.scratch.data[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1;
                    this.blockLacingSampleCount = i13;
                    int[] ensureArrayCapacity2 = ensureArrayCapacity(this.blockLacingSampleSizes, i13);
                    this.blockLacingSampleSizes = ensureArrayCapacity2;
                    if (i11 == 2) {
                        int i14 = this.blockLacingSampleCount;
                        Arrays.fill(ensureArrayCapacity2, 0, i14, ((i8 - this.blockTrackNumberLength) - 4) / i14);
                    } else if (i11 == 1) {
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            i4 = this.blockLacingSampleCount - 1;
                            if (i15 >= i4) {
                                break;
                            }
                            this.blockLacingSampleSizes[i15] = 0;
                            while (true) {
                                i5 = i12 + 1;
                                readScratch(extractorInput2, i5);
                                byte b3 = this.scratch.data[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                int[] iArr = this.blockLacingSampleSizes;
                                i6 = iArr[i15] + b3;
                                iArr[i15] = i6;
                                if (b3 != 255) {
                                    break;
                                }
                                i12 = i5;
                            }
                            i16 += i6;
                            i15++;
                            i12 = i5;
                        }
                        this.blockLacingSampleSizes[i4] = ((i8 - this.blockTrackNumberLength) - i12) - i16;
                    } else if (i11 == 3) {
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            int i19 = this.blockLacingSampleCount - i9;
                            if (i17 >= i19) {
                                this.blockLacingSampleSizes[i19] = ((i8 - this.blockTrackNumberLength) - i12) - i18;
                                break;
                            }
                            this.blockLacingSampleSizes[i17] = i10;
                            int i20 = i12 + 1;
                            readScratch(extractorInput2, i20);
                            if (this.scratch.data[i12] != 0) {
                                int i21 = i10;
                                while (true) {
                                    if (i21 >= 8) {
                                        j = 0;
                                        break;
                                    }
                                    int i22 = i9 << (7 - i21);
                                    if ((this.scratch.data[i12] & i22) != 0) {
                                        i20 += i21;
                                        readScratch(extractorInput2, i20);
                                        j = (long) ((~i22) & this.scratch.data[i12] & b2);
                                        int i23 = i12 + 1;
                                        while (i23 < i20) {
                                            j = (j << 8) | ((long) (this.scratch.data[i23] & b2));
                                            i23++;
                                            b2 = AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                        }
                                        if (i17 > 0) {
                                            j -= (1 << ((i21 * 7) + 6)) - 1;
                                        }
                                    } else {
                                        i21++;
                                        i9 = 1;
                                        b2 = AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                    }
                                }
                                i12 = i20;
                                if (j >= -2147483648L && j <= 2147483647L) {
                                    int i24 = (int) j;
                                    int[] iArr2 = this.blockLacingSampleSizes;
                                    if (i17 != 0) {
                                        i24 += iArr2[i17 - 1];
                                    }
                                    iArr2[i17] = i24;
                                    i18 += i24;
                                    i17++;
                                    i9 = 1;
                                    i10 = 0;
                                    b2 = AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                }
                            } else {
                                throw new ParserException("No valid varint length mask found");
                            }
                        }
                        throw new ParserException("EBML lacing sample size out of range.");
                    } else {
                        throw new ParserException(C2371HISPj7KHQ7.cWbN6pumKk(i11, "Unexpected lacing value: "));
                    }
                } else {
                    throw new ParserException("Lacing only supported in SimpleBlocks.");
                }
                byte[] bArr = this.scratch.data;
                this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((long) ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[0] << 8)));
                byte b4 = this.scratch.data[2];
                this.blockFlags = ((track.type == 2 || (i7 == ID_SIMPLE_BLOCK && (b4 & 128) == 128)) ? 1 : 0) | ((b4 & 8) == 8 ? Integer.MIN_VALUE : 0);
                this.blockState = 2;
                this.blockLacingSampleIndex = 0;
                i3 = ID_SIMPLE_BLOCK;
            } else {
                i3 = ID_SIMPLE_BLOCK;
            }
            if (i7 == i3) {
                while (true) {
                    int i25 = this.blockLacingSampleIndex;
                    if (i25 < this.blockLacingSampleCount) {
                        writeSampleData(extractorInput2, track, this.blockLacingSampleSizes[i25]);
                        commitSampleToOutput(track, this.blockTimeUs + ((long) ((this.blockLacingSampleIndex * track.defaultSampleDurationNs) / 1000)));
                        this.blockLacingSampleIndex++;
                    } else {
                        this.blockState = 0;
                        return;
                    }
                }
            } else {
                writeSampleData(extractorInput2, track, this.blockLacingSampleSizes[0]);
            }
        } else if (i7 == ID_CONTENT_COMPRESSION_SETTINGS) {
            byte[] bArr2 = new byte[i8];
            this.currentTrack.sampleStrippedBytes = bArr2;
            extractorInput2.readFully(bArr2, 0, i8);
        } else if (i7 == ID_CONTENT_ENCRYPTION_KEY_ID) {
            byte[] bArr3 = new byte[i8];
            extractorInput2.readFully(bArr3, 0, i8);
            this.currentTrack.cryptoData = new TrackOutput.CryptoData(1, bArr3, 0, 0);
        } else if (i7 == ID_SEEK_ID) {
            Arrays.fill(this.seekEntryIdBytes.data, (byte) 0);
            extractorInput2.readFully(this.seekEntryIdBytes.data, 4 - i8, i8);
            this.seekEntryIdBytes.setPosition(0);
            this.seekEntryId = (int) this.seekEntryIdBytes.readUnsignedInt();
        } else if (i7 == ID_CODEC_PRIVATE) {
            byte[] bArr4 = new byte[i8];
            this.currentTrack.codecPrivate = bArr4;
            extractorInput2.readFully(bArr4, 0, i8);
        } else if (i7 == ID_PROJECTION_PRIVATE) {
            byte[] bArr5 = new byte[i8];
            this.currentTrack.projectionData = bArr5;
            extractorInput2.readFully(bArr5, 0, i8);
        } else {
            throw new ParserException(C2371HISPj7KHQ7.cWbN6pumKk(i7, "Unexpected id: "));
        }
    }

    public void endMasterElement(int i) throws ParserException {
        if (i != ID_BLOCK_GROUP) {
            if (i == ID_TRACK_ENTRY) {
                if (isCodecSupported(this.currentTrack.codecId)) {
                    Track track = this.currentTrack;
                    track.initializeOutput(this.extractorOutput, track.number);
                    SparseArray<Track> sparseArray = this.tracks;
                    Track track2 = this.currentTrack;
                    sparseArray.put(track2.number, track2);
                }
                this.currentTrack = null;
            } else if (i == ID_SEEK) {
                int i2 = this.seekEntryId;
                if (i2 != -1) {
                    long j = this.seekEntryPosition;
                    if (j != -1) {
                        if (i2 == ID_CUES) {
                            this.cuesContentPosition = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i == ID_CONTENT_ENCODING) {
                Track track3 = this.currentTrack;
                if (!track3.hasContentEncryption) {
                    return;
                }
                if (track3.cryptoData != null) {
                    track3.drmInitData = new DrmInitData(new DrmInitData.SchemeData(C.UUID_NIL, MimeTypes.VIDEO_WEBM, this.currentTrack.cryptoData.encryptionKey));
                    return;
                }
                throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
            } else if (i == ID_CONTENT_ENCODINGS) {
                Track track4 = this.currentTrack;
                if (track4.hasContentEncryption && track4.sampleStrippedBytes != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (i == 357149030) {
                if (this.timecodeScale == C.TIME_UNSET) {
                    this.timecodeScale = 1000000;
                }
                long j2 = this.durationTimecode;
                if (j2 != C.TIME_UNSET) {
                    this.durationUs = scaleTimecodeToUs(j2);
                }
            } else if (i != ID_TRACKS) {
                if (i == ID_CUES && !this.sentSeekMap) {
                    this.extractorOutput.seekMap(buildSeekMap());
                    this.sentSeekMap = true;
                }
            } else if (this.tracks.size() != 0) {
                this.extractorOutput.endTracks();
            } else {
                throw new ParserException("No valid tracks were found");
            }
        } else if (this.blockState == 2) {
            if (!this.sampleSeenReferenceBlock) {
                this.blockFlags |= 1;
            }
            commitSampleToOutput(this.tracks.get(this.blockTrackNumber), this.blockTimeUs);
            this.blockState = 0;
        }
    }

    public void floatElement(int i, double d) {
        if (i == ID_SAMPLING_FREQUENCY) {
            this.currentTrack.sampleRate = (int) d;
        } else if (i != ID_DURATION) {
            switch (i) {
                case ID_PRIMARY_R_CHROMATICITY_X /*21969*/:
                    this.currentTrack.primaryRChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_R_CHROMATICITY_Y /*21970*/:
                    this.currentTrack.primaryRChromaticityY = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_X /*21971*/:
                    this.currentTrack.primaryGChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_Y /*21972*/:
                    this.currentTrack.primaryGChromaticityY = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_X /*21973*/:
                    this.currentTrack.primaryBChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_Y /*21974*/:
                    this.currentTrack.primaryBChromaticityY = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_X /*21975*/:
                    this.currentTrack.whitePointChromaticityX = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_Y /*21976*/:
                    this.currentTrack.whitePointChromaticityY = (float) d;
                    return;
                case ID_LUMNINANCE_MAX /*21977*/:
                    this.currentTrack.maxMasteringLuminance = (float) d;
                    return;
                case ID_LUMNINANCE_MIN /*21978*/:
                    this.currentTrack.minMasteringLuminance = (float) d;
                    return;
                default:
                    return;
            }
        } else {
            this.durationTimecode = (long) d;
        }
    }

    public void init(ExtractorOutput extractorOutput2) {
        this.extractorOutput = extractorOutput2;
    }

    public void integerElement(int i, long j) throws ParserException {
        if (i != ID_CONTENT_ENCODING_ORDER) {
            if (i != ID_CONTENT_ENCODING_SCOPE) {
                boolean z = false;
                switch (i) {
                    case 131:
                        this.currentTrack.type = (int) j;
                        return;
                    case 136:
                        Track track = this.currentTrack;
                        if (j == 1) {
                            z = true;
                        }
                        track.flagDefault = z;
                        return;
                    case ID_BLOCK_DURATION /*155*/:
                        this.blockDurationUs = scaleTimecodeToUs(j);
                        return;
                    case ID_CHANNELS /*159*/:
                        this.currentTrack.channelCount = (int) j;
                        return;
                    case ID_PIXEL_WIDTH /*176*/:
                        this.currentTrack.width = (int) j;
                        return;
                    case ID_CUE_TIME /*179*/:
                        this.cueTimesUs.add(scaleTimecodeToUs(j));
                        return;
                    case ID_PIXEL_HEIGHT /*186*/:
                        this.currentTrack.height = (int) j;
                        return;
                    case 215:
                        this.currentTrack.number = (int) j;
                        return;
                    case ID_TIME_CODE /*231*/:
                        this.clusterTimecodeUs = scaleTimecodeToUs(j);
                        return;
                    case ID_CUE_CLUSTER_POSITION /*241*/:
                        if (!this.seenClusterPositionForCurrentCuePoint) {
                            this.cueClusterPositions.add(j);
                            this.seenClusterPositionForCurrentCuePoint = true;
                            return;
                        }
                        return;
                    case ID_REFERENCE_BLOCK /*251*/:
                        this.sampleSeenReferenceBlock = true;
                        return;
                    case ID_CONTENT_COMPRESSION_ALGORITHM /*16980*/:
                        if (j != 3) {
                            throw new ParserException(C0810OooO0o.OooO0oO("ContentCompAlgo ", " not supported", j));
                        }
                        return;
                    case ID_DOC_TYPE_READ_VERSION /*17029*/:
                        if (j < 1 || j > 2) {
                            throw new ParserException(C0810OooO0o.OooO0oO("DocTypeReadVersion ", " not supported", j));
                        }
                        return;
                    case ID_EBML_READ_VERSION /*17143*/:
                        if (j != 1) {
                            throw new ParserException(C0810OooO0o.OooO0oO("EBMLReadVersion ", " not supported", j));
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_ALGORITHM /*18401*/:
                        if (j != 5) {
                            throw new ParserException(C0810OooO0o.OooO0oO("ContentEncAlgo ", " not supported", j));
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /*18408*/:
                        if (j != 1) {
                            throw new ParserException(C0810OooO0o.OooO0oO("AESSettingsCipherMode ", " not supported", j));
                        }
                        return;
                    case ID_SEEK_POSITION /*21420*/:
                        this.seekEntryPosition = j + this.segmentContentPosition;
                        return;
                    case ID_STEREO_MODE /*21432*/:
                        int i2 = (int) j;
                        if (i2 == 0) {
                            this.currentTrack.stereoMode = 0;
                            return;
                        } else if (i2 == 1) {
                            this.currentTrack.stereoMode = 2;
                            return;
                        } else if (i2 == 3) {
                            this.currentTrack.stereoMode = 1;
                            return;
                        } else if (i2 == 15) {
                            this.currentTrack.stereoMode = 3;
                            return;
                        } else {
                            return;
                        }
                    case ID_DISPLAY_WIDTH /*21680*/:
                        this.currentTrack.displayWidth = (int) j;
                        return;
                    case ID_DISPLAY_UNIT /*21682*/:
                        this.currentTrack.displayUnit = (int) j;
                        return;
                    case ID_DISPLAY_HEIGHT /*21690*/:
                        this.currentTrack.displayHeight = (int) j;
                        return;
                    case ID_FLAG_FORCED /*21930*/:
                        Track track2 = this.currentTrack;
                        if (j == 1) {
                            z = true;
                        }
                        track2.flagForced = z;
                        return;
                    case ID_CODEC_DELAY /*22186*/:
                        this.currentTrack.codecDelayNs = j;
                        return;
                    case ID_SEEK_PRE_ROLL /*22203*/:
                        this.currentTrack.seekPreRollNs = j;
                        return;
                    case ID_AUDIO_BIT_DEPTH /*25188*/:
                        this.currentTrack.audioBitDepth = (int) j;
                        return;
                    case ID_DEFAULT_DURATION /*2352003*/:
                        this.currentTrack.defaultSampleDurationNs = (int) j;
                        return;
                    case ID_TIMECODE_SCALE /*2807729*/:
                        this.timecodeScale = j;
                        return;
                    default:
                        switch (i) {
                            case ID_COLOUR_RANGE /*21945*/:
                                int i3 = (int) j;
                                if (i3 == 1) {
                                    this.currentTrack.colorRange = 2;
                                    return;
                                } else if (i3 == 2) {
                                    this.currentTrack.colorRange = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case ID_COLOUR_TRANSFER /*21946*/:
                                int i4 = (int) j;
                                if (i4 != 1) {
                                    if (i4 == 16) {
                                        this.currentTrack.colorTransfer = 6;
                                        return;
                                    } else if (i4 == 18) {
                                        this.currentTrack.colorTransfer = 7;
                                        return;
                                    } else if (!(i4 == 6 || i4 == 7)) {
                                        return;
                                    }
                                }
                                this.currentTrack.colorTransfer = 3;
                                return;
                            case ID_COLOUR_PRIMARIES /*21947*/:
                                Track track3 = this.currentTrack;
                                track3.hasColorInfo = true;
                                int i5 = (int) j;
                                if (i5 == 1) {
                                    track3.colorSpace = 1;
                                    return;
                                } else if (i5 == 9) {
                                    track3.colorSpace = 6;
                                    return;
                                } else if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                    track3.colorSpace = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case ID_MAX_CLL /*21948*/:
                                this.currentTrack.maxContentLuminance = (int) j;
                                return;
                            case ID_MAX_FALL /*21949*/:
                                this.currentTrack.maxFrameAverageLuminance = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                throw new ParserException(C0810OooO0o.OooO0oO("ContentEncodingScope ", " not supported", j));
            }
        } else if (j != 0) {
            throw new ParserException(C0810OooO0o.OooO0oO("ContentEncodingOrder ", " not supported", j));
        }
    }

    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        this.sampleRead = false;
        boolean z = true;
        while (z && !this.sampleRead) {
            z = this.reader.read(extractorInput);
            if (z && maybeSeekForCues(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.tracks.size(); i++) {
            this.tracks.valueAt(i).outputPendingSampleMetadata();
        }
        return -1;
    }

    public void release() {
    }

    public void seek(long j, long j2) {
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetSample();
        for (int i = 0; i < this.tracks.size(); i++) {
            this.tracks.valueAt(i).reset();
        }
    }

    public boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return new Sniffer().sniff(extractorInput);
    }

    public void startMasterElement(int i, long j, long j2) throws ParserException {
        if (i == ID_BLOCK_GROUP) {
            this.sampleSeenReferenceBlock = false;
        } else if (i == ID_TRACK_ENTRY) {
            this.currentTrack = new Track();
        } else if (i == ID_CUE_POINT) {
            this.seenClusterPositionForCurrentCuePoint = false;
        } else if (i == ID_SEEK) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1;
        } else if (i == ID_CONTENT_ENCRYPTION) {
            this.currentTrack.hasContentEncryption = true;
        } else if (i == ID_MASTERING_METADATA) {
            this.currentTrack.hasColorInfo = true;
        } else if (i == ID_SEGMENT) {
            long j3 = this.segmentContentPosition;
            if (j3 == -1 || j3 == j) {
                this.segmentContentPosition = j;
                this.segmentContentSize = j2;
                return;
            }
            throw new ParserException("Multiple Segment elements not supported");
        } else if (i == ID_CUES) {
            this.cueTimesUs = new LongArray();
            this.cueClusterPositions = new LongArray();
        } else if (i != ID_CLUSTER || this.sentSeekMap) {
        } else {
            if (!this.seekForCuesEnabled || this.cuesContentPosition == -1) {
                this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                this.sentSeekMap = true;
                return;
            }
            this.seekForCues = true;
        }
    }

    public void stringElement(int i, String str) throws ParserException {
        if (i == 134) {
            this.currentTrack.codecId = str;
        } else if (i != 17026) {
            if (i == ID_LANGUAGE) {
                String unused = this.currentTrack.language = str;
            }
        } else if (!DOC_TYPE_WEBM.equals(str) && !DOC_TYPE_MATROSKA.equals(str)) {
            throw new ParserException(OooOOO0.OooO00o("DocType ", str, " not supported"));
        }
    }

    public MatroskaExtractor(int i) {
        this(new DefaultEbmlReader(), i);
    }

    public MatroskaExtractor(EbmlReader ebmlReader, int i) {
        this.segmentContentPosition = -1;
        this.timecodeScale = C.TIME_UNSET;
        this.durationTimecode = C.TIME_UNSET;
        this.durationUs = C.TIME_UNSET;
        this.cuesContentPosition = -1;
        this.seekPositionAfterBuildingCues = -1;
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.reader = ebmlReader;
        ebmlReader.init(new InnerEbmlReaderOutput());
        this.seekForCuesEnabled = (i & 1) != 0 ? false : true;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
    }
}
