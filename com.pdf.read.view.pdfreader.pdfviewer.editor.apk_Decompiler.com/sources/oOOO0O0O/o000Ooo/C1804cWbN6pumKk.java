package oOOO0O0O.o000ooO;

import android.content.res.AssetManager;
import android.util.Log;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000ooO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1804cWbN6pumKk {
    public static final int[] BsUTWEAMAI = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    private static final Pattern DATETIME_PRIMARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final Pattern DATETIME_SECONDARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final int DATETIME_VALUE_STRING_LENGTH = 19;
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    public static final String[] DxDJysLV5r = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    private static final C1797DxDJysLV5r[] EXIF_POINTER_TAGS;
    private static final List<Integer> FLIPPED_ROTATION_ORDER = Arrays.asList(new Integer[]{2, 7, 4, 5});
    private static final Pattern GPS_TIMESTAMP_PATTERN = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final byte[] HEIF_BRAND_HEIC = {104, 101, 105, 99};
    private static final byte[] HEIF_BRAND_MIF1 = {109, 105, 102, 49};
    private static final byte[] HEIF_TYPE_FTYP = {102, 116, 121, 112};
    public static final int[] HISPj7KHQ7 = {8, 8, 8};
    private static final byte[] IDENTIFIER_XMP_APP1;
    private static final C1797DxDJysLV5r[] IFD_EXIF_TAGS;
    private static final int IFD_FORMAT_BYTE = 1;
    private static final int IFD_FORMAT_DOUBLE = 12;
    private static final int IFD_FORMAT_IFD = 13;
    private static final int IFD_FORMAT_SBYTE = 6;
    private static final int IFD_FORMAT_SINGLE = 11;
    private static final int IFD_FORMAT_SLONG = 9;
    private static final int IFD_FORMAT_SRATIONAL = 10;
    private static final int IFD_FORMAT_SSHORT = 8;
    private static final int IFD_FORMAT_STRING = 2;
    private static final int IFD_FORMAT_ULONG = 4;
    private static final int IFD_FORMAT_UNDEFINED = 7;
    private static final int IFD_FORMAT_URATIONAL = 5;
    private static final int IFD_FORMAT_USHORT = 3;
    private static final C1797DxDJysLV5r[] IFD_GPS_TAGS;
    private static final C1797DxDJysLV5r[] IFD_INTEROPERABILITY_TAGS;
    private static final int IFD_OFFSET = 8;
    private static final C1797DxDJysLV5r[] IFD_THUMBNAIL_TAGS;
    private static final C1797DxDJysLV5r[] IFD_TIFF_TAGS;
    private static final int IFD_TYPE_EXIF = 1;
    private static final int IFD_TYPE_GPS = 2;
    private static final int IFD_TYPE_INTEROPERABILITY = 3;
    private static final int IFD_TYPE_ORF_CAMERA_SETTINGS = 7;
    private static final int IFD_TYPE_ORF_IMAGE_PROCESSING = 8;
    private static final int IFD_TYPE_ORF_MAKER_NOTE = 6;
    private static final int IFD_TYPE_PEF = 9;
    private static final byte MARKER_COM = -2;
    private static final byte MARKER_SOF0 = -64;
    private static final byte MARKER_SOF1 = -63;
    private static final byte MARKER_SOF10 = -54;
    private static final byte MARKER_SOF11 = -53;
    private static final byte MARKER_SOF13 = -51;
    private static final byte MARKER_SOF14 = -50;
    private static final byte MARKER_SOF15 = -49;
    private static final byte MARKER_SOF2 = -62;
    private static final byte MARKER_SOF3 = -61;
    private static final byte MARKER_SOF5 = -59;
    private static final byte MARKER_SOF6 = -58;
    private static final byte MARKER_SOF7 = -57;
    private static final byte MARKER_SOF9 = -55;
    private static final byte MARKER_SOI = -40;
    private static final byte MARKER_SOS = -38;
    private static final int MAX_THUMBNAIL_SIZE = 512;
    private static final Pattern NON_ZERO_TIME_PATTERN = Pattern.compile(".*[1-9].*");
    private static final C1797DxDJysLV5r[] ORF_CAMERA_SETTINGS_TAGS;
    private static final C1797DxDJysLV5r[] ORF_IMAGE_PROCESSING_TAGS;
    private static final byte[] ORF_MAKER_NOTE_HEADER_1 = {79, 76, 89, 77, 80, 0};
    private static final int ORF_MAKER_NOTE_HEADER_1_SIZE = 8;
    private static final byte[] ORF_MAKER_NOTE_HEADER_2 = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final int ORF_MAKER_NOTE_HEADER_2_SIZE = 12;
    private static final C1797DxDJysLV5r[] ORF_MAKER_NOTE_TAGS;
    private static final short ORF_SIGNATURE_1 = 20306;
    private static final short ORF_SIGNATURE_2 = 21330;
    public static final byte[] OyIbF7L6XB;
    private static final int PEF_MAKER_NOTE_SKIP_SIZE = 6;
    private static final String PEF_SIGNATURE = "PENTAX";
    private static final C1797DxDJysLV5r[] PEF_TAGS;
    private static final int PNG_CHUNK_CRC_BYTE_LENGTH = 4;
    private static final int PNG_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final byte[] PNG_CHUNK_TYPE_EXIF = {101, 88, 73, 102};
    private static final byte[] PNG_CHUNK_TYPE_IEND = {73, 69, 78, 68};
    private static final byte[] PNG_CHUNK_TYPE_IHDR = {73, 72, 68, 82};
    private static final byte[] PNG_SIGNATURE = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] R7N8DF4OVS = {65, 83, 67, 73, 73, 0, 0, 0};
    private static final int RAF_OFFSET_TO_JPEG_IMAGE_OFFSET = 84;
    private static final String RAF_SIGNATURE = "FUJIFILMCCD-RAW";
    private static final List<Integer> ROTATION_ORDER = Arrays.asList(new Integer[]{1, 6, 3, 8});
    private static final short RW2_SIGNATURE = 85;
    private static final int SIGNATURE_CHECK_SIZE = 5000;
    public static final Charset SJowARcXwM;
    private static final int SKIP_BUFFER_SIZE = 8192;
    private static final String TAG = "ExifInterface";
    private static final String TAG_EXIF_IFD_POINTER = "ExifIFDPointer";
    private static final String TAG_GPS_INFO_IFD_POINTER = "GPSInfoIFDPointer";
    private static final String TAG_INTEROPERABILITY_IFD_POINTER = "InteroperabilityIFDPointer";
    private static final String TAG_ORF_CAMERA_SETTINGS_IFD_POINTER = "CameraSettingsIFDPointer";
    private static final String TAG_ORF_IMAGE_PROCESSING_IFD_POINTER = "ImageProcessingIFDPointer";
    private static final C1797DxDJysLV5r TAG_RAF_IMAGE_SIZE = new C1797DxDJysLV5r("StripOffsets", 273, 3);
    private static final String TAG_SUB_IFD_POINTER = "SubIFDPointer";
    private static final int WEBP_CHUNK_SIZE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_CHUNK_TYPE_ANIM = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_ANMF = "ANMF".getBytes(Charset.defaultCharset());
    private static final int WEBP_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_CHUNK_TYPE_EXIF = {69, 88, 73, 70};
    private static final byte[] WEBP_CHUNK_TYPE_VP8 = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_VP8L = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_VP8X = "VP8X".getBytes(Charset.defaultCharset());
    private static final int WEBP_CHUNK_TYPE_VP8X_DEFAULT_LENGTH = 10;
    private static final int WEBP_FILE_SIZE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_SIGNATURE_1 = {82, 73, 70, 70};
    private static final byte[] WEBP_SIGNATURE_2 = {87, 69, 66, 80};
    private static final byte WEBP_VP8L_SIGNATURE = 47;
    private static final byte[] WEBP_VP8_SIGNATURE = {-99, 1, 42};
    public static final int[] Wja3o2vx62 = {8};
    public static final C1797DxDJysLV5r[][] cWbN6pumKk;
    public static final byte[] eyd3OXAZgV = {-1, MARKER_SOI, -1};
    private static final HashMap<Integer, Integer> sExifPointerTagMap = new HashMap<>();
    private static final HashMap<Integer, C1797DxDJysLV5r>[] sExifTagMapsForReading = new HashMap[10];
    private static final HashMap<String, C1797DxDJysLV5r>[] sExifTagMapsForWriting = new HashMap[10];
    private static SimpleDateFormat sFormatterPrimary;
    private static SimpleDateFormat sFormatterSecondary;
    private static final HashSet<String> sTagSetForCompatibility = new HashSet<>(Arrays.asList(new String[]{"FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"}));
    private boolean mAreThumbnailStripsConsecutive;
    private AssetManager.AssetInputStream mAssetInputStream;
    private final HashMap<String, C1805eyd3OXAZgV>[] mAttributes;
    private Set<Integer> mAttributesOffsets;
    private ByteOrder mExifByteOrder = ByteOrder.BIG_ENDIAN;
    private String mFilename;
    private boolean mHasThumbnail;
    private boolean mHasThumbnailStrips;
    private boolean mIsExifDataOnly;
    private int mMimeType;
    private boolean mModified;
    private int mOffsetToExifData;
    private int mOrfMakerNoteOffset;
    private int mOrfThumbnailLength;
    private int mOrfThumbnailOffset;
    private FileDescriptor mSeekableFileDescriptor;
    private byte[] mThumbnailBytes;
    private int mThumbnailCompression;
    private int mThumbnailLength;
    private int mThumbnailOffset;
    private boolean mXmpIsFromSeparateMarker;

    static {
        C1797DxDJysLV5r dxDJysLV5r = r15;
        C1797DxDJysLV5r dxDJysLV5r2 = new C1797DxDJysLV5r("NewSubfileType", 254, 4);
        C1797DxDJysLV5r dxDJysLV5r3 = r15;
        C1797DxDJysLV5r dxDJysLV5r4 = new C1797DxDJysLV5r("SubfileType", 255, 4);
        C1797DxDJysLV5r dxDJysLV5r5 = r15;
        C1797DxDJysLV5r dxDJysLV5r6 = new C1797DxDJysLV5r("ImageWidth", 256, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r7 = r2;
        C1797DxDJysLV5r dxDJysLV5r8 = new C1797DxDJysLV5r("ImageLength", 257, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r9 = r2;
        C1797DxDJysLV5r dxDJysLV5r10 = new C1797DxDJysLV5r("BitsPerSample", 258, 3);
        C1797DxDJysLV5r dxDJysLV5r11 = r2;
        C1797DxDJysLV5r dxDJysLV5r12 = new C1797DxDJysLV5r("Compression", 259, 3);
        C1797DxDJysLV5r dxDJysLV5r13 = r2;
        C1797DxDJysLV5r dxDJysLV5r14 = new C1797DxDJysLV5r("PhotometricInterpretation", 262, 3);
        C1797DxDJysLV5r dxDJysLV5r15 = r2;
        C1797DxDJysLV5r dxDJysLV5r16 = new C1797DxDJysLV5r("ImageDescription", 270, 2);
        C1797DxDJysLV5r dxDJysLV5r17 = r2;
        C1797DxDJysLV5r dxDJysLV5r18 = new C1797DxDJysLV5r("Make", 271, 2);
        C1797DxDJysLV5r dxDJysLV5r19 = r2;
        C1797DxDJysLV5r dxDJysLV5r20 = new C1797DxDJysLV5r("Model", 272, 2);
        C1797DxDJysLV5r dxDJysLV5r21 = r2;
        C1797DxDJysLV5r dxDJysLV5r22 = new C1797DxDJysLV5r("StripOffsets", 273, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r23 = r1;
        C1797DxDJysLV5r dxDJysLV5r24 = new C1797DxDJysLV5r("Orientation", 274, 3);
        C1797DxDJysLV5r dxDJysLV5r25 = r1;
        C1797DxDJysLV5r dxDJysLV5r26 = new C1797DxDJysLV5r("SamplesPerPixel", 277, 3);
        C1797DxDJysLV5r dxDJysLV5r27 = r1;
        C1797DxDJysLV5r dxDJysLV5r28 = new C1797DxDJysLV5r("RowsPerStrip", 278, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r29 = r1;
        C1797DxDJysLV5r dxDJysLV5r30 = new C1797DxDJysLV5r("StripByteCounts", 279, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r31 = r1;
        C1797DxDJysLV5r dxDJysLV5r32 = new C1797DxDJysLV5r("XResolution", 282, 5);
        C1797DxDJysLV5r dxDJysLV5r33 = r1;
        C1797DxDJysLV5r dxDJysLV5r34 = new C1797DxDJysLV5r("YResolution", 283, 5);
        C1797DxDJysLV5r dxDJysLV5r35 = r1;
        C1797DxDJysLV5r dxDJysLV5r36 = new C1797DxDJysLV5r("PlanarConfiguration", 284, 3);
        C1797DxDJysLV5r dxDJysLV5r37 = r1;
        C1797DxDJysLV5r dxDJysLV5r38 = new C1797DxDJysLV5r("ResolutionUnit", 296, 3);
        C1797DxDJysLV5r dxDJysLV5r39 = r1;
        C1797DxDJysLV5r dxDJysLV5r40 = new C1797DxDJysLV5r("TransferFunction", Sdk$SDKError.Reason.MRAID_ERROR_VALUE, 3);
        C1797DxDJysLV5r dxDJysLV5r41 = r1;
        C1797DxDJysLV5r dxDJysLV5r42 = new C1797DxDJysLV5r("Software", Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2);
        C1797DxDJysLV5r dxDJysLV5r43 = r1;
        C1797DxDJysLV5r dxDJysLV5r44 = new C1797DxDJysLV5r("DateTime", 306, 2);
        C1797DxDJysLV5r dxDJysLV5r45 = r1;
        C1797DxDJysLV5r dxDJysLV5r46 = new C1797DxDJysLV5r("Artist", Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2);
        C1797DxDJysLV5r dxDJysLV5r47 = r1;
        C1797DxDJysLV5r dxDJysLV5r48 = new C1797DxDJysLV5r("WhitePoint", Sdk$SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5);
        C1797DxDJysLV5r dxDJysLV5r49 = r1;
        C1797DxDJysLV5r dxDJysLV5r50 = new C1797DxDJysLV5r("PrimaryChromaticities", Sdk$SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5);
        C1797DxDJysLV5r dxDJysLV5r51 = r1;
        C1797DxDJysLV5r dxDJysLV5r52 = new C1797DxDJysLV5r(TAG_SUB_IFD_POINTER, 330, 4);
        C1797DxDJysLV5r dxDJysLV5r53 = r1;
        C1797DxDJysLV5r dxDJysLV5r54 = new C1797DxDJysLV5r("JPEGInterchangeFormat", 513, 4);
        C1797DxDJysLV5r dxDJysLV5r55 = r1;
        C1797DxDJysLV5r dxDJysLV5r56 = new C1797DxDJysLV5r("JPEGInterchangeFormatLength", 514, 4);
        C1797DxDJysLV5r dxDJysLV5r57 = r1;
        C1797DxDJysLV5r dxDJysLV5r58 = new C1797DxDJysLV5r("YCbCrCoefficients", 529, 5);
        C1797DxDJysLV5r dxDJysLV5r59 = r1;
        C1797DxDJysLV5r dxDJysLV5r60 = new C1797DxDJysLV5r("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3);
        C1797DxDJysLV5r dxDJysLV5r61 = r1;
        C1797DxDJysLV5r dxDJysLV5r62 = new C1797DxDJysLV5r("YCbCrPositioning", 531, 3);
        C1797DxDJysLV5r dxDJysLV5r63 = r1;
        C1797DxDJysLV5r dxDJysLV5r64 = new C1797DxDJysLV5r("ReferenceBlackWhite", 532, 5);
        C1797DxDJysLV5r dxDJysLV5r65 = r1;
        C1797DxDJysLV5r dxDJysLV5r66 = new C1797DxDJysLV5r("Copyright", 33432, 2);
        C1797DxDJysLV5r dxDJysLV5r67 = r1;
        C1797DxDJysLV5r dxDJysLV5r68 = new C1797DxDJysLV5r(TAG_EXIF_IFD_POINTER, 34665, 4);
        C1797DxDJysLV5r dxDJysLV5r69 = r1;
        C1797DxDJysLV5r dxDJysLV5r70 = new C1797DxDJysLV5r(TAG_GPS_INFO_IFD_POINTER, 34853, 4);
        C1797DxDJysLV5r dxDJysLV5r71 = r1;
        C1797DxDJysLV5r dxDJysLV5r72 = new C1797DxDJysLV5r("SensorTopBorder", 4, 4);
        C1797DxDJysLV5r dxDJysLV5r73 = r1;
        C1797DxDJysLV5r dxDJysLV5r74 = new C1797DxDJysLV5r("SensorLeftBorder", 5, 4);
        C1797DxDJysLV5r dxDJysLV5r75 = r1;
        C1797DxDJysLV5r dxDJysLV5r76 = new C1797DxDJysLV5r("SensorBottomBorder", 6, 4);
        C1797DxDJysLV5r dxDJysLV5r77 = r1;
        C1797DxDJysLV5r dxDJysLV5r78 = new C1797DxDJysLV5r("SensorRightBorder", 7, 4);
        C1797DxDJysLV5r dxDJysLV5r79 = r1;
        C1797DxDJysLV5r dxDJysLV5r80 = new C1797DxDJysLV5r("ISO", 23, 3);
        C1797DxDJysLV5r dxDJysLV5r81 = r1;
        C1797DxDJysLV5r dxDJysLV5r82 = new C1797DxDJysLV5r("JpgFromRaw", 46, 7);
        C1797DxDJysLV5r dxDJysLV5r83 = r1;
        C1797DxDJysLV5r dxDJysLV5r84 = new C1797DxDJysLV5r("Xmp", 700, 1);
        C1797DxDJysLV5r[] dxDJysLV5rArr = {dxDJysLV5r, dxDJysLV5r3, dxDJysLV5r5, dxDJysLV5r7, dxDJysLV5r9, dxDJysLV5r11, dxDJysLV5r13, dxDJysLV5r15, dxDJysLV5r17, dxDJysLV5r19, dxDJysLV5r21, dxDJysLV5r23, dxDJysLV5r25, dxDJysLV5r27, dxDJysLV5r29, dxDJysLV5r31, dxDJysLV5r33, dxDJysLV5r35, dxDJysLV5r37, dxDJysLV5r39, dxDJysLV5r41, dxDJysLV5r43, dxDJysLV5r45, dxDJysLV5r47, dxDJysLV5r49, dxDJysLV5r51, dxDJysLV5r53, dxDJysLV5r55, dxDJysLV5r57, dxDJysLV5r59, dxDJysLV5r61, dxDJysLV5r63, dxDJysLV5r65, dxDJysLV5r67, dxDJysLV5r69, dxDJysLV5r71, dxDJysLV5r73, dxDJysLV5r75, dxDJysLV5r77, dxDJysLV5r79, dxDJysLV5r81, dxDJysLV5r83};
        IFD_TIFF_TAGS = dxDJysLV5rArr;
        C1797DxDJysLV5r dxDJysLV5r85 = r1;
        C1797DxDJysLV5r dxDJysLV5r86 = new C1797DxDJysLV5r("ExposureTime", 33434, 5);
        C1797DxDJysLV5r dxDJysLV5r87 = r1;
        C1797DxDJysLV5r dxDJysLV5r88 = new C1797DxDJysLV5r("FNumber", 33437, 5);
        C1797DxDJysLV5r dxDJysLV5r89 = r1;
        C1797DxDJysLV5r dxDJysLV5r90 = new C1797DxDJysLV5r("ExposureProgram", 34850, 3);
        C1797DxDJysLV5r dxDJysLV5r91 = r1;
        C1797DxDJysLV5r dxDJysLV5r92 = new C1797DxDJysLV5r("SpectralSensitivity", 34852, 2);
        C1797DxDJysLV5r dxDJysLV5r93 = r1;
        C1797DxDJysLV5r dxDJysLV5r94 = new C1797DxDJysLV5r("PhotographicSensitivity", 34855, 3);
        C1797DxDJysLV5r dxDJysLV5r95 = r1;
        C1797DxDJysLV5r dxDJysLV5r96 = new C1797DxDJysLV5r("OECF", 34856, 7);
        C1797DxDJysLV5r dxDJysLV5r97 = r1;
        C1797DxDJysLV5r dxDJysLV5r98 = new C1797DxDJysLV5r("SensitivityType", 34864, 3);
        C1797DxDJysLV5r dxDJysLV5r99 = r1;
        C1797DxDJysLV5r dxDJysLV5r100 = new C1797DxDJysLV5r("StandardOutputSensitivity", 34865, 4);
        C1797DxDJysLV5r dxDJysLV5r101 = r1;
        C1797DxDJysLV5r dxDJysLV5r102 = new C1797DxDJysLV5r("RecommendedExposureIndex", 34866, 4);
        C1797DxDJysLV5r dxDJysLV5r103 = r1;
        C1797DxDJysLV5r dxDJysLV5r104 = new C1797DxDJysLV5r("ISOSpeed", 34867, 4);
        C1797DxDJysLV5r dxDJysLV5r105 = r1;
        C1797DxDJysLV5r dxDJysLV5r106 = new C1797DxDJysLV5r("ISOSpeedLatitudeyyy", 34868, 4);
        C1797DxDJysLV5r dxDJysLV5r107 = r1;
        C1797DxDJysLV5r dxDJysLV5r108 = new C1797DxDJysLV5r("ISOSpeedLatitudezzz", 34869, 4);
        C1797DxDJysLV5r dxDJysLV5r109 = r1;
        C1797DxDJysLV5r dxDJysLV5r110 = new C1797DxDJysLV5r("ExifVersion", 36864, 2);
        C1797DxDJysLV5r dxDJysLV5r111 = r1;
        C1797DxDJysLV5r dxDJysLV5r112 = new C1797DxDJysLV5r("DateTimeOriginal", 36867, 2);
        C1797DxDJysLV5r dxDJysLV5r113 = r1;
        C1797DxDJysLV5r dxDJysLV5r114 = new C1797DxDJysLV5r("DateTimeDigitized", 36868, 2);
        C1797DxDJysLV5r dxDJysLV5r115 = r1;
        C1797DxDJysLV5r dxDJysLV5r116 = new C1797DxDJysLV5r("OffsetTime", 36880, 2);
        C1797DxDJysLV5r dxDJysLV5r117 = r1;
        C1797DxDJysLV5r dxDJysLV5r118 = new C1797DxDJysLV5r("OffsetTimeOriginal", 36881, 2);
        C1797DxDJysLV5r dxDJysLV5r119 = r1;
        C1797DxDJysLV5r dxDJysLV5r120 = new C1797DxDJysLV5r("OffsetTimeDigitized", 36882, 2);
        C1797DxDJysLV5r dxDJysLV5r121 = r1;
        C1797DxDJysLV5r dxDJysLV5r122 = new C1797DxDJysLV5r("ComponentsConfiguration", 37121, 7);
        C1797DxDJysLV5r dxDJysLV5r123 = r1;
        C1797DxDJysLV5r dxDJysLV5r124 = new C1797DxDJysLV5r("CompressedBitsPerPixel", 37122, 5);
        C1797DxDJysLV5r dxDJysLV5r125 = r1;
        C1797DxDJysLV5r dxDJysLV5r126 = new C1797DxDJysLV5r("ShutterSpeedValue", 37377, 10);
        C1797DxDJysLV5r dxDJysLV5r127 = r1;
        C1797DxDJysLV5r dxDJysLV5r128 = new C1797DxDJysLV5r("ApertureValue", 37378, 5);
        C1797DxDJysLV5r dxDJysLV5r129 = r1;
        C1797DxDJysLV5r dxDJysLV5r130 = new C1797DxDJysLV5r("BrightnessValue", 37379, 10);
        C1797DxDJysLV5r dxDJysLV5r131 = r1;
        C1797DxDJysLV5r dxDJysLV5r132 = new C1797DxDJysLV5r("ExposureBiasValue", 37380, 10);
        C1797DxDJysLV5r dxDJysLV5r133 = r1;
        C1797DxDJysLV5r dxDJysLV5r134 = new C1797DxDJysLV5r("MaxApertureValue", 37381, 5);
        C1797DxDJysLV5r dxDJysLV5r135 = r1;
        C1797DxDJysLV5r dxDJysLV5r136 = new C1797DxDJysLV5r("SubjectDistance", 37382, 5);
        C1797DxDJysLV5r dxDJysLV5r137 = r1;
        C1797DxDJysLV5r dxDJysLV5r138 = new C1797DxDJysLV5r("MeteringMode", 37383, 3);
        C1797DxDJysLV5r dxDJysLV5r139 = r1;
        C1797DxDJysLV5r dxDJysLV5r140 = new C1797DxDJysLV5r("LightSource", 37384, 3);
        C1797DxDJysLV5r dxDJysLV5r141 = r1;
        C1797DxDJysLV5r dxDJysLV5r142 = new C1797DxDJysLV5r("Flash", 37385, 3);
        C1797DxDJysLV5r dxDJysLV5r143 = r1;
        C1797DxDJysLV5r dxDJysLV5r144 = new C1797DxDJysLV5r("FocalLength", 37386, 5);
        C1797DxDJysLV5r dxDJysLV5r145 = r1;
        C1797DxDJysLV5r dxDJysLV5r146 = new C1797DxDJysLV5r("SubjectArea", 37396, 3);
        C1797DxDJysLV5r dxDJysLV5r147 = r1;
        C1797DxDJysLV5r dxDJysLV5r148 = new C1797DxDJysLV5r("MakerNote", 37500, 7);
        C1797DxDJysLV5r dxDJysLV5r149 = r1;
        C1797DxDJysLV5r dxDJysLV5r150 = new C1797DxDJysLV5r("UserComment", 37510, 7);
        C1797DxDJysLV5r dxDJysLV5r151 = r1;
        C1797DxDJysLV5r dxDJysLV5r152 = new C1797DxDJysLV5r("SubSecTime", 37520, 2);
        C1797DxDJysLV5r dxDJysLV5r153 = r1;
        C1797DxDJysLV5r dxDJysLV5r154 = new C1797DxDJysLV5r("SubSecTimeOriginal", 37521, 2);
        C1797DxDJysLV5r dxDJysLV5r155 = r1;
        C1797DxDJysLV5r dxDJysLV5r156 = new C1797DxDJysLV5r("SubSecTimeDigitized", 37522, 2);
        C1797DxDJysLV5r dxDJysLV5r157 = r1;
        C1797DxDJysLV5r dxDJysLV5r158 = new C1797DxDJysLV5r("FlashpixVersion", 40960, 7);
        C1797DxDJysLV5r dxDJysLV5r159 = r1;
        C1797DxDJysLV5r dxDJysLV5r160 = new C1797DxDJysLV5r("ColorSpace", 40961, 3);
        C1797DxDJysLV5r dxDJysLV5r161 = r1;
        String str = TAG_GPS_INFO_IFD_POINTER;
        C1797DxDJysLV5r dxDJysLV5r162 = new C1797DxDJysLV5r("PixelXDimension", 40962, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r163 = r1;
        C1797DxDJysLV5r dxDJysLV5r164 = new C1797DxDJysLV5r("PixelYDimension", 40963, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r165 = r1;
        C1797DxDJysLV5r dxDJysLV5r166 = new C1797DxDJysLV5r("RelatedSoundFile", 40964, 2);
        C1797DxDJysLV5r dxDJysLV5r167 = r1;
        C1797DxDJysLV5r dxDJysLV5r168 = new C1797DxDJysLV5r(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4);
        C1797DxDJysLV5r dxDJysLV5r169 = r1;
        C1797DxDJysLV5r dxDJysLV5r170 = new C1797DxDJysLV5r("FlashEnergy", 41483, 5);
        C1797DxDJysLV5r dxDJysLV5r171 = r1;
        C1797DxDJysLV5r dxDJysLV5r172 = new C1797DxDJysLV5r("SpatialFrequencyResponse", 41484, 7);
        C1797DxDJysLV5r dxDJysLV5r173 = r1;
        C1797DxDJysLV5r dxDJysLV5r174 = new C1797DxDJysLV5r("FocalPlaneXResolution", 41486, 5);
        C1797DxDJysLV5r dxDJysLV5r175 = r1;
        C1797DxDJysLV5r dxDJysLV5r176 = new C1797DxDJysLV5r("FocalPlaneYResolution", 41487, 5);
        C1797DxDJysLV5r dxDJysLV5r177 = r1;
        C1797DxDJysLV5r dxDJysLV5r178 = new C1797DxDJysLV5r("FocalPlaneResolutionUnit", 41488, 3);
        C1797DxDJysLV5r dxDJysLV5r179 = r1;
        C1797DxDJysLV5r dxDJysLV5r180 = new C1797DxDJysLV5r("SubjectLocation", 41492, 3);
        C1797DxDJysLV5r dxDJysLV5r181 = r1;
        C1797DxDJysLV5r dxDJysLV5r182 = new C1797DxDJysLV5r("ExposureIndex", 41493, 5);
        C1797DxDJysLV5r dxDJysLV5r183 = r1;
        C1797DxDJysLV5r dxDJysLV5r184 = new C1797DxDJysLV5r("SensingMethod", 41495, 3);
        C1797DxDJysLV5r dxDJysLV5r185 = r1;
        C1797DxDJysLV5r dxDJysLV5r186 = new C1797DxDJysLV5r("FileSource", 41728, 7);
        C1797DxDJysLV5r dxDJysLV5r187 = r1;
        C1797DxDJysLV5r dxDJysLV5r188 = new C1797DxDJysLV5r("SceneType", 41729, 7);
        C1797DxDJysLV5r dxDJysLV5r189 = r1;
        C1797DxDJysLV5r dxDJysLV5r190 = new C1797DxDJysLV5r("CFAPattern", 41730, 7);
        C1797DxDJysLV5r dxDJysLV5r191 = r1;
        C1797DxDJysLV5r dxDJysLV5r192 = new C1797DxDJysLV5r("CustomRendered", 41985, 3);
        C1797DxDJysLV5r dxDJysLV5r193 = r1;
        C1797DxDJysLV5r dxDJysLV5r194 = new C1797DxDJysLV5r("ExposureMode", 41986, 3);
        C1797DxDJysLV5r dxDJysLV5r195 = r1;
        C1797DxDJysLV5r dxDJysLV5r196 = new C1797DxDJysLV5r("WhiteBalance", 41987, 3);
        C1797DxDJysLV5r dxDJysLV5r197 = r1;
        C1797DxDJysLV5r dxDJysLV5r198 = new C1797DxDJysLV5r("DigitalZoomRatio", 41988, 5);
        C1797DxDJysLV5r dxDJysLV5r199 = r1;
        C1797DxDJysLV5r dxDJysLV5r200 = new C1797DxDJysLV5r("FocalLengthIn35mmFilm", 41989, 3);
        C1797DxDJysLV5r dxDJysLV5r201 = r1;
        C1797DxDJysLV5r dxDJysLV5r202 = new C1797DxDJysLV5r("SceneCaptureType", 41990, 3);
        C1797DxDJysLV5r dxDJysLV5r203 = r1;
        C1797DxDJysLV5r dxDJysLV5r204 = new C1797DxDJysLV5r("GainControl", 41991, 3);
        C1797DxDJysLV5r dxDJysLV5r205 = r1;
        C1797DxDJysLV5r dxDJysLV5r206 = new C1797DxDJysLV5r("Contrast", 41992, 3);
        C1797DxDJysLV5r dxDJysLV5r207 = r1;
        C1797DxDJysLV5r dxDJysLV5r208 = new C1797DxDJysLV5r("Saturation", 41993, 3);
        C1797DxDJysLV5r dxDJysLV5r209 = r1;
        C1797DxDJysLV5r dxDJysLV5r210 = new C1797DxDJysLV5r("Sharpness", 41994, 3);
        C1797DxDJysLV5r dxDJysLV5r211 = r1;
        C1797DxDJysLV5r dxDJysLV5r212 = new C1797DxDJysLV5r("DeviceSettingDescription", 41995, 7);
        C1797DxDJysLV5r dxDJysLV5r213 = r1;
        C1797DxDJysLV5r dxDJysLV5r214 = new C1797DxDJysLV5r("SubjectDistanceRange", 41996, 3);
        C1797DxDJysLV5r dxDJysLV5r215 = r1;
        C1797DxDJysLV5r dxDJysLV5r216 = new C1797DxDJysLV5r("ImageUniqueID", 42016, 2);
        C1797DxDJysLV5r dxDJysLV5r217 = r1;
        C1797DxDJysLV5r dxDJysLV5r218 = new C1797DxDJysLV5r("CameraOwnerName", 42032, 2);
        C1797DxDJysLV5r dxDJysLV5r219 = r1;
        C1797DxDJysLV5r dxDJysLV5r220 = new C1797DxDJysLV5r("BodySerialNumber", 42033, 2);
        C1797DxDJysLV5r dxDJysLV5r221 = r1;
        C1797DxDJysLV5r dxDJysLV5r222 = new C1797DxDJysLV5r("LensSpecification", 42034, 5);
        C1797DxDJysLV5r dxDJysLV5r223 = r1;
        C1797DxDJysLV5r dxDJysLV5r224 = new C1797DxDJysLV5r("LensMake", 42035, 2);
        C1797DxDJysLV5r dxDJysLV5r225 = r1;
        C1797DxDJysLV5r dxDJysLV5r226 = new C1797DxDJysLV5r("LensModel", 42036, 2);
        C1797DxDJysLV5r dxDJysLV5r227 = r1;
        C1797DxDJysLV5r dxDJysLV5r228 = new C1797DxDJysLV5r("Gamma", 42240, 5);
        C1797DxDJysLV5r dxDJysLV5r229 = r1;
        C1797DxDJysLV5r dxDJysLV5r230 = new C1797DxDJysLV5r("DNGVersion", 50706, 1);
        C1797DxDJysLV5r dxDJysLV5r231 = r1;
        C1797DxDJysLV5r dxDJysLV5r232 = new C1797DxDJysLV5r("DefaultCropSize", 50720, 3, 4);
        C1797DxDJysLV5r[] dxDJysLV5rArr2 = {dxDJysLV5r85, dxDJysLV5r87, dxDJysLV5r89, dxDJysLV5r91, dxDJysLV5r93, dxDJysLV5r95, dxDJysLV5r97, dxDJysLV5r99, dxDJysLV5r101, dxDJysLV5r103, dxDJysLV5r105, dxDJysLV5r107, dxDJysLV5r109, dxDJysLV5r111, dxDJysLV5r113, dxDJysLV5r115, dxDJysLV5r117, dxDJysLV5r119, dxDJysLV5r121, dxDJysLV5r123, dxDJysLV5r125, dxDJysLV5r127, dxDJysLV5r129, dxDJysLV5r131, dxDJysLV5r133, dxDJysLV5r135, dxDJysLV5r137, dxDJysLV5r139, dxDJysLV5r141, dxDJysLV5r143, dxDJysLV5r145, dxDJysLV5r147, dxDJysLV5r149, dxDJysLV5r151, dxDJysLV5r153, dxDJysLV5r155, dxDJysLV5r157, dxDJysLV5r159, dxDJysLV5r161, dxDJysLV5r163, dxDJysLV5r165, dxDJysLV5r167, dxDJysLV5r169, dxDJysLV5r171, dxDJysLV5r173, dxDJysLV5r175, dxDJysLV5r177, dxDJysLV5r179, dxDJysLV5r181, dxDJysLV5r183, dxDJysLV5r185, dxDJysLV5r187, dxDJysLV5r189, dxDJysLV5r191, dxDJysLV5r193, dxDJysLV5r195, dxDJysLV5r197, dxDJysLV5r199, dxDJysLV5r201, dxDJysLV5r203, dxDJysLV5r205, dxDJysLV5r207, dxDJysLV5r209, dxDJysLV5r211, dxDJysLV5r213, dxDJysLV5r215, dxDJysLV5r217, dxDJysLV5r219, dxDJysLV5r221, dxDJysLV5r223, dxDJysLV5r225, dxDJysLV5r227, dxDJysLV5r229, dxDJysLV5r231};
        IFD_EXIF_TAGS = dxDJysLV5rArr2;
        C1797DxDJysLV5r dxDJysLV5r233 = r1;
        C1797DxDJysLV5r dxDJysLV5r234 = new C1797DxDJysLV5r("GPSVersionID", 0, 1);
        C1797DxDJysLV5r dxDJysLV5r235 = r1;
        C1797DxDJysLV5r dxDJysLV5r236 = new C1797DxDJysLV5r("GPSLatitudeRef", 1, 2);
        C1797DxDJysLV5r dxDJysLV5r237 = r1;
        C1797DxDJysLV5r dxDJysLV5r238 = new C1797DxDJysLV5r("GPSLatitude", 2, 5, 10);
        C1797DxDJysLV5r dxDJysLV5r239 = r1;
        C1797DxDJysLV5r dxDJysLV5r240 = new C1797DxDJysLV5r("GPSLongitudeRef", 3, 2);
        C1797DxDJysLV5r dxDJysLV5r241 = r1;
        C1797DxDJysLV5r dxDJysLV5r242 = new C1797DxDJysLV5r("GPSLongitude", 4, 5, 10);
        C1797DxDJysLV5r dxDJysLV5r243 = r1;
        C1797DxDJysLV5r dxDJysLV5r244 = new C1797DxDJysLV5r("GPSAltitudeRef", 5, 1);
        C1797DxDJysLV5r dxDJysLV5r245 = r1;
        C1797DxDJysLV5r dxDJysLV5r246 = new C1797DxDJysLV5r("GPSAltitude", 6, 5);
        C1797DxDJysLV5r dxDJysLV5r247 = r1;
        C1797DxDJysLV5r dxDJysLV5r248 = new C1797DxDJysLV5r("GPSTimeStamp", 7, 5);
        C1797DxDJysLV5r dxDJysLV5r249 = r1;
        C1797DxDJysLV5r dxDJysLV5r250 = new C1797DxDJysLV5r("GPSSatellites", 8, 2);
        C1797DxDJysLV5r dxDJysLV5r251 = r1;
        C1797DxDJysLV5r dxDJysLV5r252 = new C1797DxDJysLV5r("GPSStatus", 9, 2);
        C1797DxDJysLV5r dxDJysLV5r253 = r1;
        C1797DxDJysLV5r dxDJysLV5r254 = new C1797DxDJysLV5r("GPSMeasureMode", 10, 2);
        C1797DxDJysLV5r dxDJysLV5r255 = r1;
        C1797DxDJysLV5r dxDJysLV5r256 = new C1797DxDJysLV5r("GPSDOP", 11, 5);
        C1797DxDJysLV5r dxDJysLV5r257 = r1;
        C1797DxDJysLV5r dxDJysLV5r258 = new C1797DxDJysLV5r("GPSSpeedRef", 12, 2);
        C1797DxDJysLV5r dxDJysLV5r259 = r1;
        C1797DxDJysLV5r dxDJysLV5r260 = new C1797DxDJysLV5r("GPSSpeed", 13, 5);
        C1797DxDJysLV5r dxDJysLV5r261 = r1;
        C1797DxDJysLV5r dxDJysLV5r262 = new C1797DxDJysLV5r("GPSTrackRef", 14, 2);
        C1797DxDJysLV5r dxDJysLV5r263 = r1;
        C1797DxDJysLV5r dxDJysLV5r264 = new C1797DxDJysLV5r("GPSTrack", 15, 5);
        C1797DxDJysLV5r dxDJysLV5r265 = r1;
        C1797DxDJysLV5r dxDJysLV5r266 = new C1797DxDJysLV5r("GPSImgDirectionRef", 16, 2);
        C1797DxDJysLV5r dxDJysLV5r267 = r1;
        C1797DxDJysLV5r dxDJysLV5r268 = new C1797DxDJysLV5r("GPSImgDirection", 17, 5);
        C1797DxDJysLV5r dxDJysLV5r269 = r1;
        C1797DxDJysLV5r dxDJysLV5r270 = new C1797DxDJysLV5r("GPSMapDatum", 18, 2);
        C1797DxDJysLV5r dxDJysLV5r271 = r1;
        C1797DxDJysLV5r dxDJysLV5r272 = new C1797DxDJysLV5r("GPSDestLatitudeRef", 19, 2);
        C1797DxDJysLV5r dxDJysLV5r273 = r1;
        C1797DxDJysLV5r dxDJysLV5r274 = new C1797DxDJysLV5r("GPSDestLatitude", 20, 5);
        C1797DxDJysLV5r dxDJysLV5r275 = r1;
        C1797DxDJysLV5r dxDJysLV5r276 = new C1797DxDJysLV5r("GPSDestLongitudeRef", 21, 2);
        C1797DxDJysLV5r dxDJysLV5r277 = r1;
        C1797DxDJysLV5r dxDJysLV5r278 = new C1797DxDJysLV5r("GPSDestLongitude", 22, 5);
        C1797DxDJysLV5r dxDJysLV5r279 = r1;
        C1797DxDJysLV5r dxDJysLV5r280 = new C1797DxDJysLV5r("GPSDestBearingRef", 23, 2);
        C1797DxDJysLV5r dxDJysLV5r281 = r1;
        C1797DxDJysLV5r dxDJysLV5r282 = new C1797DxDJysLV5r("GPSDestBearing", 24, 5);
        C1797DxDJysLV5r dxDJysLV5r283 = r1;
        C1797DxDJysLV5r dxDJysLV5r284 = new C1797DxDJysLV5r("GPSDestDistanceRef", 25, 2);
        C1797DxDJysLV5r dxDJysLV5r285 = r1;
        C1797DxDJysLV5r dxDJysLV5r286 = new C1797DxDJysLV5r("GPSDestDistance", 26, 5);
        C1797DxDJysLV5r dxDJysLV5r287 = r1;
        C1797DxDJysLV5r dxDJysLV5r288 = new C1797DxDJysLV5r("GPSProcessingMethod", 27, 7);
        C1797DxDJysLV5r dxDJysLV5r289 = r1;
        C1797DxDJysLV5r dxDJysLV5r290 = new C1797DxDJysLV5r("GPSAreaInformation", 28, 7);
        C1797DxDJysLV5r dxDJysLV5r291 = r1;
        C1797DxDJysLV5r dxDJysLV5r292 = new C1797DxDJysLV5r("GPSDateStamp", 29, 2);
        C1797DxDJysLV5r dxDJysLV5r293 = r1;
        C1797DxDJysLV5r dxDJysLV5r294 = new C1797DxDJysLV5r("GPSDifferential", 30, 3);
        C1797DxDJysLV5r dxDJysLV5r295 = r1;
        C1797DxDJysLV5r dxDJysLV5r296 = new C1797DxDJysLV5r("GPSHPositioningError", 31, 5);
        C1797DxDJysLV5r[] dxDJysLV5rArr3 = {dxDJysLV5r233, dxDJysLV5r235, dxDJysLV5r237, dxDJysLV5r239, dxDJysLV5r241, dxDJysLV5r243, dxDJysLV5r245, dxDJysLV5r247, dxDJysLV5r249, dxDJysLV5r251, dxDJysLV5r253, dxDJysLV5r255, dxDJysLV5r257, dxDJysLV5r259, dxDJysLV5r261, dxDJysLV5r263, dxDJysLV5r265, dxDJysLV5r267, dxDJysLV5r269, dxDJysLV5r271, dxDJysLV5r273, dxDJysLV5r275, dxDJysLV5r277, dxDJysLV5r279, dxDJysLV5r281, dxDJysLV5r283, dxDJysLV5r285, dxDJysLV5r287, dxDJysLV5r289, dxDJysLV5r291, dxDJysLV5r293, dxDJysLV5r295};
        IFD_GPS_TAGS = dxDJysLV5rArr3;
        C1797DxDJysLV5r[] dxDJysLV5rArr4 = {new C1797DxDJysLV5r("InteroperabilityIndex", 1, 2)};
        IFD_INTEROPERABILITY_TAGS = dxDJysLV5rArr4;
        C1797DxDJysLV5r dxDJysLV5r297 = r1;
        C1797DxDJysLV5r dxDJysLV5r298 = new C1797DxDJysLV5r("NewSubfileType", 254, 4);
        C1797DxDJysLV5r dxDJysLV5r299 = r1;
        C1797DxDJysLV5r dxDJysLV5r300 = new C1797DxDJysLV5r("SubfileType", 255, 4);
        C1797DxDJysLV5r dxDJysLV5r301 = r1;
        C1797DxDJysLV5r dxDJysLV5r302 = new C1797DxDJysLV5r("ThumbnailImageWidth", 256, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r303 = r1;
        C1797DxDJysLV5r dxDJysLV5r304 = new C1797DxDJysLV5r("ThumbnailImageLength", 257, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r305 = r1;
        C1797DxDJysLV5r dxDJysLV5r306 = new C1797DxDJysLV5r("BitsPerSample", 258, 3);
        C1797DxDJysLV5r dxDJysLV5r307 = r1;
        C1797DxDJysLV5r dxDJysLV5r308 = new C1797DxDJysLV5r("Compression", 259, 3);
        C1797DxDJysLV5r dxDJysLV5r309 = r1;
        C1797DxDJysLV5r dxDJysLV5r310 = new C1797DxDJysLV5r("PhotometricInterpretation", 262, 3);
        C1797DxDJysLV5r dxDJysLV5r311 = r1;
        C1797DxDJysLV5r dxDJysLV5r312 = new C1797DxDJysLV5r("ImageDescription", 270, 2);
        C1797DxDJysLV5r dxDJysLV5r313 = r1;
        C1797DxDJysLV5r dxDJysLV5r314 = new C1797DxDJysLV5r("Make", 271, 2);
        C1797DxDJysLV5r dxDJysLV5r315 = r0;
        C1797DxDJysLV5r dxDJysLV5r316 = new C1797DxDJysLV5r("Model", 272, 2);
        C1797DxDJysLV5r dxDJysLV5r317 = r0;
        C1797DxDJysLV5r dxDJysLV5r318 = new C1797DxDJysLV5r("StripOffsets", 273, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r319 = r0;
        C1797DxDJysLV5r dxDJysLV5r320 = new C1797DxDJysLV5r("ThumbnailOrientation", 274, 3);
        C1797DxDJysLV5r dxDJysLV5r321 = r0;
        C1797DxDJysLV5r dxDJysLV5r322 = new C1797DxDJysLV5r("SamplesPerPixel", 277, 3);
        C1797DxDJysLV5r dxDJysLV5r323 = r0;
        C1797DxDJysLV5r dxDJysLV5r324 = new C1797DxDJysLV5r("RowsPerStrip", 278, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r325 = r0;
        C1797DxDJysLV5r dxDJysLV5r326 = new C1797DxDJysLV5r("StripByteCounts", 279, 3, 4);
        C1797DxDJysLV5r dxDJysLV5r327 = r0;
        C1797DxDJysLV5r dxDJysLV5r328 = new C1797DxDJysLV5r("XResolution", 282, 5);
        C1797DxDJysLV5r dxDJysLV5r329 = r0;
        C1797DxDJysLV5r dxDJysLV5r330 = new C1797DxDJysLV5r("YResolution", 283, 5);
        C1797DxDJysLV5r dxDJysLV5r331 = r0;
        C1797DxDJysLV5r dxDJysLV5r332 = new C1797DxDJysLV5r("PlanarConfiguration", 284, 3);
        C1797DxDJysLV5r dxDJysLV5r333 = r0;
        C1797DxDJysLV5r dxDJysLV5r334 = new C1797DxDJysLV5r("ResolutionUnit", 296, 3);
        C1797DxDJysLV5r dxDJysLV5r335 = r0;
        C1797DxDJysLV5r dxDJysLV5r336 = new C1797DxDJysLV5r("TransferFunction", Sdk$SDKError.Reason.MRAID_ERROR_VALUE, 3);
        C1797DxDJysLV5r dxDJysLV5r337 = r0;
        C1797DxDJysLV5r dxDJysLV5r338 = new C1797DxDJysLV5r("Software", Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2);
        C1797DxDJysLV5r dxDJysLV5r339 = r0;
        C1797DxDJysLV5r dxDJysLV5r340 = new C1797DxDJysLV5r("DateTime", 306, 2);
        C1797DxDJysLV5r dxDJysLV5r341 = r0;
        C1797DxDJysLV5r dxDJysLV5r342 = new C1797DxDJysLV5r("Artist", Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2);
        C1797DxDJysLV5r dxDJysLV5r343 = r0;
        C1797DxDJysLV5r dxDJysLV5r344 = new C1797DxDJysLV5r("WhitePoint", Sdk$SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5);
        C1797DxDJysLV5r dxDJysLV5r345 = r0;
        C1797DxDJysLV5r dxDJysLV5r346 = new C1797DxDJysLV5r("PrimaryChromaticities", Sdk$SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5);
        C1797DxDJysLV5r dxDJysLV5r347 = r0;
        C1797DxDJysLV5r dxDJysLV5r348 = new C1797DxDJysLV5r(TAG_SUB_IFD_POINTER, 330, 4);
        C1797DxDJysLV5r dxDJysLV5r349 = r0;
        C1797DxDJysLV5r dxDJysLV5r350 = new C1797DxDJysLV5r("JPEGInterchangeFormat", 513, 4);
        C1797DxDJysLV5r dxDJysLV5r351 = r0;
        C1797DxDJysLV5r dxDJysLV5r352 = new C1797DxDJysLV5r("JPEGInterchangeFormatLength", 514, 4);
        C1797DxDJysLV5r dxDJysLV5r353 = r0;
        C1797DxDJysLV5r dxDJysLV5r354 = new C1797DxDJysLV5r("YCbCrCoefficients", 529, 5);
        C1797DxDJysLV5r dxDJysLV5r355 = r0;
        C1797DxDJysLV5r dxDJysLV5r356 = new C1797DxDJysLV5r("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3);
        C1797DxDJysLV5r dxDJysLV5r357 = r0;
        C1797DxDJysLV5r dxDJysLV5r358 = new C1797DxDJysLV5r("YCbCrPositioning", 531, 3);
        C1797DxDJysLV5r dxDJysLV5r359 = r0;
        C1797DxDJysLV5r dxDJysLV5r360 = new C1797DxDJysLV5r("ReferenceBlackWhite", 532, 5);
        C1797DxDJysLV5r dxDJysLV5r361 = r0;
        C1797DxDJysLV5r dxDJysLV5r362 = new C1797DxDJysLV5r("Copyright", 33432, 2);
        C1797DxDJysLV5r dxDJysLV5r363 = r0;
        C1797DxDJysLV5r dxDJysLV5r364 = new C1797DxDJysLV5r(TAG_EXIF_IFD_POINTER, 34665, 4);
        C1797DxDJysLV5r dxDJysLV5r365 = r0;
        String str2 = str;
        C1797DxDJysLV5r dxDJysLV5r366 = new C1797DxDJysLV5r(str2, 34853, 4);
        C1797DxDJysLV5r dxDJysLV5r367 = r0;
        C1797DxDJysLV5r dxDJysLV5r368 = new C1797DxDJysLV5r("DNGVersion", 50706, 1);
        C1797DxDJysLV5r dxDJysLV5r369 = r0;
        C1797DxDJysLV5r dxDJysLV5r370 = new C1797DxDJysLV5r("DefaultCropSize", 50720, 3, 4);
        C1797DxDJysLV5r[] dxDJysLV5rArr5 = {dxDJysLV5r297, dxDJysLV5r299, dxDJysLV5r301, dxDJysLV5r303, dxDJysLV5r305, dxDJysLV5r307, dxDJysLV5r309, dxDJysLV5r311, dxDJysLV5r313, dxDJysLV5r315, dxDJysLV5r317, dxDJysLV5r319, dxDJysLV5r321, dxDJysLV5r323, dxDJysLV5r325, dxDJysLV5r327, dxDJysLV5r329, dxDJysLV5r331, dxDJysLV5r333, dxDJysLV5r335, dxDJysLV5r337, dxDJysLV5r339, dxDJysLV5r341, dxDJysLV5r343, dxDJysLV5r345, dxDJysLV5r347, dxDJysLV5r349, dxDJysLV5r351, dxDJysLV5r353, dxDJysLV5r355, dxDJysLV5r357, dxDJysLV5r359, dxDJysLV5r361, dxDJysLV5r363, dxDJysLV5r365, dxDJysLV5r367, dxDJysLV5r369};
        IFD_THUMBNAIL_TAGS = dxDJysLV5rArr5;
        C1797DxDJysLV5r[] dxDJysLV5rArr6 = {new C1797DxDJysLV5r("ThumbnailImage", 256, 7), new C1797DxDJysLV5r(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 4), new C1797DxDJysLV5r(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 4)};
        ORF_MAKER_NOTE_TAGS = dxDJysLV5rArr6;
        C1797DxDJysLV5r[] dxDJysLV5rArr7 = {new C1797DxDJysLV5r("PreviewImageStart", 257, 4), new C1797DxDJysLV5r("PreviewImageLength", 258, 4)};
        ORF_CAMERA_SETTINGS_TAGS = dxDJysLV5rArr7;
        C1797DxDJysLV5r[] dxDJysLV5rArr8 = {new C1797DxDJysLV5r("AspectFrame", 4371, 3)};
        ORF_IMAGE_PROCESSING_TAGS = dxDJysLV5rArr8;
        C1797DxDJysLV5r[] dxDJysLV5rArr9 = {new C1797DxDJysLV5r("ColorSpace", 55, 3)};
        PEF_TAGS = dxDJysLV5rArr9;
        cWbN6pumKk = new C1797DxDJysLV5r[][]{dxDJysLV5rArr, dxDJysLV5rArr2, dxDJysLV5rArr3, dxDJysLV5rArr4, dxDJysLV5rArr5, dxDJysLV5rArr, dxDJysLV5rArr6, dxDJysLV5rArr7, dxDJysLV5rArr8, dxDJysLV5rArr9};
        EXIF_POINTER_TAGS = new C1797DxDJysLV5r[]{new C1797DxDJysLV5r(TAG_SUB_IFD_POINTER, 330, 4), new C1797DxDJysLV5r(TAG_EXIF_IFD_POINTER, 34665, 4), new C1797DxDJysLV5r(str2, 34853, 4), new C1797DxDJysLV5r(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4), new C1797DxDJysLV5r(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 1), new C1797DxDJysLV5r(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 1)};
        Charset forName = Charset.forName(C.ASCII_NAME);
        SJowARcXwM = forName;
        OyIbF7L6XB = "Exif\u0000\u0000".getBytes(forName);
        IDENTIFIER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        sFormatterPrimary = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        sFormatterSecondary = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C1797DxDJysLV5r[][] dxDJysLV5rArr10 = cWbN6pumKk;
            if (i < dxDJysLV5rArr10.length) {
                sExifTagMapsForReading[i] = new HashMap<>();
                sExifTagMapsForWriting[i] = new HashMap<>();
                for (C1797DxDJysLV5r dxDJysLV5r371 : dxDJysLV5rArr10[i]) {
                    sExifTagMapsForReading[i].put(Integer.valueOf(dxDJysLV5r371.HISPj7KHQ7), dxDJysLV5r371);
                    sExifTagMapsForWriting[i].put(dxDJysLV5r371.Wja3o2vx62, dxDJysLV5r371);
                }
                i++;
            } else {
                HashMap<Integer, Integer> hashMap = sExifPointerTagMap;
                C1797DxDJysLV5r[] dxDJysLV5rArr11 = EXIF_POINTER_TAGS;
                hashMap.put(Integer.valueOf(dxDJysLV5rArr11[0].HISPj7KHQ7), 5);
                hashMap.put(Integer.valueOf(dxDJysLV5rArr11[1].HISPj7KHQ7), 1);
                hashMap.put(Integer.valueOf(dxDJysLV5rArr11[2].HISPj7KHQ7), 2);
                hashMap.put(Integer.valueOf(dxDJysLV5rArr11[3].HISPj7KHQ7), 3);
                hashMap.put(Integer.valueOf(dxDJysLV5rArr11[4].HISPj7KHQ7), 7);
                hashMap.put(Integer.valueOf(dxDJysLV5rArr11[5].HISPj7KHQ7), 8);
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x00ef A[Catch:{ all -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1804cWbN6pumKk(java.io.InputStream r9) {
        /*
            r8 = this;
            r8.<init>()
            oOOO0O0O.o000ooO.DxDJysLV5r[][] r0 = cWbN6pumKk
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r8.mAttributes = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r2 = r0.length
            r1.<init>(r2)
            r8.mAttributesOffsets = r1
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r8.mExifByteOrder = r1
            if (r9 == 0) goto L_0x0106
            r1 = 0
            r8.mFilename = r1
            boolean r2 = r9 instanceof android.content.res.AssetManager.AssetInputStream
            java.lang.String r3 = "ExifInterface"
            if (r2 == 0) goto L_0x0029
            r2 = r9
            android.content.res.AssetManager$AssetInputStream r2 = (android.content.res.AssetManager.AssetInputStream) r2
            r8.mAssetInputStream = r2
            r8.mSeekableFileDescriptor = r1
            goto L_0x0051
        L_0x0029:
            boolean r2 = r9 instanceof java.io.FileInputStream
            if (r2 == 0) goto L_0x004d
            r2 = r9
            java.io.FileInputStream r2 = (java.io.FileInputStream) r2
            java.io.FileDescriptor r4 = r2.getFD()
            int r5 = android.system.OsConstants.SEEK_CUR     // Catch:{ Exception -> 0x0044 }
            r6 = 0
            oOOO0O0O.o000ooO.C1802SJowARcXwM.eyd3OXAZgV(r4, r6, r5)     // Catch:{ Exception -> 0x0044 }
            r8.mAssetInputStream = r1
            java.io.FileDescriptor r1 = r2.getFD()
            r8.mSeekableFileDescriptor = r1
            goto L_0x0051
        L_0x0044:
            boolean r2 = DEBUG
            if (r2 == 0) goto L_0x004d
            java.lang.String r2 = "The file descriptor for the given input is not seekable"
            android.util.Log.d(r3, r2)
        L_0x004d:
            r8.mAssetInputStream = r1
            r8.mSeekableFileDescriptor = r1
        L_0x0051:
            r1 = 0
            r2 = r1
        L_0x0053:
            int r4 = r0.length     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            if (r2 >= r4) goto L_0x006b
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r4 = r8.mAttributes     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            java.util.HashMap r5 = new java.util.HashMap     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r5.<init>()     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r4[r2] = r5     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            int r2 = r2 + 1
            goto L_0x0053
        L_0x0062:
            r9 = move-exception
            goto L_0x00fb
        L_0x0065:
            r9 = move-exception
            goto L_0x00eb
        L_0x0068:
            r9 = move-exception
            goto L_0x00eb
        L_0x006b:
            boolean r0 = r8.mIsExifDataOnly     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            if (r0 != 0) goto L_0x007d
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r2 = 5000(0x1388, float:7.006E-42)
            r0.<init>(r9, r2)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            int r9 = r8.cWbN6pumKk(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r8.mMimeType = r9     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r9 = r0
        L_0x007d:
            int r0 = r8.mMimeType     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r2 = 14
            r4 = 13
            r5 = 9
            r6 = 4
            if (r0 == r6) goto L_0x00c2
            if (r0 == r5) goto L_0x00c2
            if (r0 == r4) goto L_0x00c2
            if (r0 != r2) goto L_0x008f
            goto L_0x00c2
        L_0x008f:
            oOOO0O0O.o000ooO.R7N8DF4OVS r0 = new oOOO0O0O.o000ooO.R7N8DF4OVS     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r0.<init>((java.io.InputStream) r9)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            boolean r9 = r8.mIsExifDataOnly     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            if (r9 == 0) goto L_0x009c
            r8.OooO0Oo(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00b8
        L_0x009c:
            int r9 = r8.mMimeType     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r1 = 12
            if (r9 != r1) goto L_0x00a6
            r8.BsUTWEAMAI(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00b8
        L_0x00a6:
            r1 = 7
            if (r9 != r1) goto L_0x00ad
            r8.SJowARcXwM(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00b8
        L_0x00ad:
            r1 = 10
            if (r9 != r1) goto L_0x00b5
            r8.OooO0OO(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00b8
        L_0x00b5:
            r8.OooO0O0(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
        L_0x00b8:
            int r9 = r8.mOffsetToExifData     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            long r1 = (long) r9     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r0.seek(r1)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r8.OooOOO(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00e0
        L_0x00c2:
            oOOO0O0O.o000ooO.Wja3o2vx62 r0 = new oOOO0O0O.o000ooO.Wja3o2vx62     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            r0.<init>((java.io.InputStream) r9)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            int r9 = r8.mMimeType     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            if (r9 != r6) goto L_0x00cf
            r8.R7N8DF4OVS(r0, r1, r1)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00e0
        L_0x00cf:
            if (r9 != r4) goto L_0x00d5
            r8.OyIbF7L6XB(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00e0
        L_0x00d5:
            if (r9 != r5) goto L_0x00db
            r8.OooO00o(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
            goto L_0x00e0
        L_0x00db:
            if (r9 != r2) goto L_0x00e0
            r8.OooO0o0(r0)     // Catch:{ IOException -> 0x0068, UnsupportedOperationException -> 0x0065 }
        L_0x00e0:
            r8.HISPj7KHQ7()
            boolean r9 = DEBUG
            if (r9 == 0) goto L_0x00fa
        L_0x00e7:
            r8.OooO()
            goto L_0x00fa
        L_0x00eb:
            boolean r0 = DEBUG     // Catch:{ all -> 0x0062 }
            if (r0 == 0) goto L_0x00f4
            java.lang.String r1 = "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface."
            android.util.Log.w(r3, r1, r9)     // Catch:{ all -> 0x0062 }
        L_0x00f4:
            r8.HISPj7KHQ7()
            if (r0 == 0) goto L_0x00fa
            goto L_0x00e7
        L_0x00fa:
            return
        L_0x00fb:
            r8.HISPj7KHQ7()
            boolean r0 = DEBUG
            if (r0 == 0) goto L_0x0105
            r8.OooO()
        L_0x0105:
            throw r9
        L_0x0106:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r0 = "inputStream cannot be null"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO.C1804cWbN6pumKk.<init>(java.io.InputStream):void");
    }

    public static ByteOrder OooOO0(C1803Wja3o2vx62 wja3o2vx62) {
        short readShort = wja3o2vx62.readShort();
        if (readShort == 18761) {
            if (DEBUG) {
                Log.d(TAG, "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (DEBUG) {
                Log.d(TAG, "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException(C0810OooO0o.OyIbF7L6XB(readShort, new StringBuilder("Invalid byte order: ")));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:53|54|55) */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0139, code lost:
        throw new java.lang.UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x013a, code lost:
        r2.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x013d, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0042, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0132 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(oOOO0O0O.o000ooO.C1801R7N8DF4OVS r14) {
        /*
            r13 = this;
            java.lang.String r0 = "yes"
            java.lang.String r1 = "Heif meta: "
            android.media.MediaMetadataRetriever r2 = new android.media.MediaMetadataRetriever
            r2.<init>()
            oOOO0O0O.o000ooO.HISPj7KHQ7 r3 = new oOOO0O0O.o000ooO.HISPj7KHQ7     // Catch:{ RuntimeException -> 0x0132 }
            r3.<init>(r14)     // Catch:{ RuntimeException -> 0x0132 }
            oOOO0O0O.o000ooO.C1800OyIbF7L6XB.HISPj7KHQ7(r2, r3)     // Catch:{ RuntimeException -> 0x0132 }
            r3 = 33
            java.lang.String r3 = r2.extractMetadata(r3)     // Catch:{ RuntimeException -> 0x0132 }
            r4 = 34
            java.lang.String r4 = r2.extractMetadata(r4)     // Catch:{ RuntimeException -> 0x0132 }
            r5 = 26
            java.lang.String r5 = r2.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x0132 }
            r6 = 17
            java.lang.String r6 = r2.extractMetadata(r6)     // Catch:{ RuntimeException -> 0x0132 }
            boolean r5 = r0.equals(r5)     // Catch:{ RuntimeException -> 0x0132 }
            if (r5 == 0) goto L_0x0045
            r0 = 29
            java.lang.String r0 = r2.extractMetadata(r0)     // Catch:{ RuntimeException -> 0x0132 }
            r5 = 30
            java.lang.String r5 = r2.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x0132 }
            r6 = 31
            java.lang.String r6 = r2.extractMetadata(r6)     // Catch:{ RuntimeException -> 0x0132 }
            goto L_0x0061
        L_0x0042:
            r14 = move-exception
            goto L_0x013a
        L_0x0045:
            boolean r0 = r0.equals(r6)     // Catch:{ RuntimeException -> 0x0132 }
            if (r0 == 0) goto L_0x005e
            r0 = 18
            java.lang.String r0 = r2.extractMetadata(r0)     // Catch:{ RuntimeException -> 0x0132 }
            r5 = 19
            java.lang.String r5 = r2.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x0132 }
            r6 = 24
            java.lang.String r6 = r2.extractMetadata(r6)     // Catch:{ RuntimeException -> 0x0132 }
            goto L_0x0061
        L_0x005e:
            r0 = 0
            r5 = r0
            r6 = r5
        L_0x0061:
            r7 = 0
            if (r0 == 0) goto L_0x0077
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r8 = r13.mAttributes     // Catch:{ RuntimeException -> 0x0132 }
            r8 = r8[r7]     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r9 = "ImageWidth"
            int r10 = java.lang.Integer.parseInt(r0)     // Catch:{ RuntimeException -> 0x0132 }
            java.nio.ByteOrder r11 = r13.mExifByteOrder     // Catch:{ RuntimeException -> 0x0132 }
            oOOO0O0O.o000ooO.eyd3OXAZgV r10 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.eyd3OXAZgV(r10, r11)     // Catch:{ RuntimeException -> 0x0132 }
            r8.put(r9, r10)     // Catch:{ RuntimeException -> 0x0132 }
        L_0x0077:
            if (r5 == 0) goto L_0x008c
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r8 = r13.mAttributes     // Catch:{ RuntimeException -> 0x0132 }
            r8 = r8[r7]     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r9 = "ImageLength"
            int r10 = java.lang.Integer.parseInt(r5)     // Catch:{ RuntimeException -> 0x0132 }
            java.nio.ByteOrder r11 = r13.mExifByteOrder     // Catch:{ RuntimeException -> 0x0132 }
            oOOO0O0O.o000ooO.eyd3OXAZgV r10 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.eyd3OXAZgV(r10, r11)     // Catch:{ RuntimeException -> 0x0132 }
            r8.put(r9, r10)     // Catch:{ RuntimeException -> 0x0132 }
        L_0x008c:
            r8 = 6
            if (r6 == 0) goto L_0x00b6
            int r9 = java.lang.Integer.parseInt(r6)     // Catch:{ RuntimeException -> 0x0132 }
            r10 = 90
            if (r9 == r10) goto L_0x00a6
            r10 = 180(0xb4, float:2.52E-43)
            if (r9 == r10) goto L_0x00a4
            r10 = 270(0x10e, float:3.78E-43)
            if (r9 == r10) goto L_0x00a1
            r9 = 1
            goto L_0x00a7
        L_0x00a1:
            r9 = 8
            goto L_0x00a7
        L_0x00a4:
            r9 = 3
            goto L_0x00a7
        L_0x00a6:
            r9 = r8
        L_0x00a7:
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r10 = r13.mAttributes     // Catch:{ RuntimeException -> 0x0132 }
            r10 = r10[r7]     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r11 = "Orientation"
            java.nio.ByteOrder r12 = r13.mExifByteOrder     // Catch:{ RuntimeException -> 0x0132 }
            oOOO0O0O.o000ooO.eyd3OXAZgV r9 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.eyd3OXAZgV(r9, r12)     // Catch:{ RuntimeException -> 0x0132 }
            r10.put(r11, r9)     // Catch:{ RuntimeException -> 0x0132 }
        L_0x00b6:
            if (r3 == 0) goto L_0x0109
            if (r4 == 0) goto L_0x0109
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ RuntimeException -> 0x0132 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ RuntimeException -> 0x0132 }
            if (r4 <= r8) goto L_0x0101
            long r9 = (long) r3     // Catch:{ RuntimeException -> 0x0132 }
            r14.seek(r9)     // Catch:{ RuntimeException -> 0x0132 }
            byte[] r9 = new byte[r8]     // Catch:{ RuntimeException -> 0x0132 }
            int r10 = r14.read(r9)     // Catch:{ RuntimeException -> 0x0132 }
            if (r10 != r8) goto L_0x00f9
            int r3 = r3 + r8
            int r4 = r4 + -6
            byte[] r8 = OyIbF7L6XB     // Catch:{ RuntimeException -> 0x0132 }
            boolean r8 = java.util.Arrays.equals(r9, r8)     // Catch:{ RuntimeException -> 0x0132 }
            if (r8 == 0) goto L_0x00f1
            byte[] r8 = new byte[r4]     // Catch:{ RuntimeException -> 0x0132 }
            int r14 = r14.read(r8)     // Catch:{ RuntimeException -> 0x0132 }
            if (r14 != r4) goto L_0x00e9
            r13.mOffsetToExifData = r3     // Catch:{ RuntimeException -> 0x0132 }
            r13.OooOO0O(r7, r8)     // Catch:{ RuntimeException -> 0x0132 }
            goto L_0x0109
        L_0x00e9:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r0 = "Can't read exif"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0132 }
            throw r14     // Catch:{ RuntimeException -> 0x0132 }
        L_0x00f1:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r0 = "Invalid identifier"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0132 }
            throw r14     // Catch:{ RuntimeException -> 0x0132 }
        L_0x00f9:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r0 = "Can't read identifier"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0132 }
            throw r14     // Catch:{ RuntimeException -> 0x0132 }
        L_0x0101:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r0 = "Invalid exif length"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0132 }
            throw r14     // Catch:{ RuntimeException -> 0x0132 }
        L_0x0109:
            boolean r14 = DEBUG     // Catch:{ RuntimeException -> 0x0132 }
            if (r14 == 0) goto L_0x012e
            java.lang.String r14 = "ExifInterface"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0132 }
            r3.<init>(r1)     // Catch:{ RuntimeException -> 0x0132 }
            r3.append(r0)     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r0 = "x"
            r3.append(r0)     // Catch:{ RuntimeException -> 0x0132 }
            r3.append(r5)     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r0 = ", rotation "
            r3.append(r0)     // Catch:{ RuntimeException -> 0x0132 }
            r3.append(r6)     // Catch:{ RuntimeException -> 0x0132 }
            java.lang.String r0 = r3.toString()     // Catch:{ RuntimeException -> 0x0132 }
            android.util.Log.d(r14, r0)     // Catch:{ RuntimeException -> 0x0132 }
        L_0x012e:
            r2.release()
            return
        L_0x0132:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException     // Catch:{ all -> 0x0042 }
            java.lang.String r0 = "Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported."
            r14.<init>(r0)     // Catch:{ all -> 0x0042 }
            throw r14     // Catch:{ all -> 0x0042 }
        L_0x013a:
            r2.release()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO.C1804cWbN6pumKk.BsUTWEAMAI(oOOO0O0O.o000ooO.R7N8DF4OVS):void");
    }

    public final C1805eyd3OXAZgV DxDJysLV5r(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (DEBUG) {
                Log.d(TAG, "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < cWbN6pumKk.length; i++) {
            C1805eyd3OXAZgV eyd3oxazgv = this.mAttributes[i].get(str);
            if (eyd3oxazgv != null) {
                return eyd3oxazgv;
            }
        }
        return null;
    }

    public final void HISPj7KHQ7() {
        String Wja3o2vx622 = Wja3o2vx62("DateTimeOriginal");
        if (Wja3o2vx622 != null && Wja3o2vx62("DateTime") == null) {
            HashMap<String, C1805eyd3OXAZgV> hashMap = this.mAttributes[0];
            byte[] bytes = Wja3o2vx622.concat("\u0000").getBytes(SJowARcXwM);
            hashMap.put("DateTime", new C1805eyd3OXAZgV(2, bytes.length, bytes));
        }
        if (Wja3o2vx62("ImageWidth") == null) {
            this.mAttributes[0].put("ImageWidth", C1805eyd3OXAZgV.HISPj7KHQ7(0, this.mExifByteOrder));
        }
        if (Wja3o2vx62("ImageLength") == null) {
            this.mAttributes[0].put("ImageLength", C1805eyd3OXAZgV.HISPj7KHQ7(0, this.mExifByteOrder));
        }
        if (Wja3o2vx62("Orientation") == null) {
            this.mAttributes[0].put("Orientation", C1805eyd3OXAZgV.HISPj7KHQ7(0, this.mExifByteOrder));
        }
        if (Wja3o2vx62("LightSource") == null) {
            this.mAttributes[1].put("LightSource", C1805eyd3OXAZgV.HISPj7KHQ7(0, this.mExifByteOrder));
        }
    }

    public final void OooO() {
        for (int i = 0; i < this.mAttributes.length; i++) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "The size of tag group[", "]: ");
            OooOO0.append(this.mAttributes[i].size());
            Log.d(TAG, OooOO0.toString());
            for (Map.Entry next : this.mAttributes[i].entrySet()) {
                C1805eyd3OXAZgV eyd3oxazgv = (C1805eyd3OXAZgV) next.getValue();
                Log.d(TAG, "tagName: " + ((String) next.getKey()) + ", tagType: " + eyd3oxazgv.toString() + ", tagValue: '" + eyd3oxazgv.R7N8DF4OVS(this.mExifByteOrder) + "'");
            }
        }
    }

    public final void OooO00o(C1803Wja3o2vx62 wja3o2vx62) {
        boolean z = DEBUG;
        if (z) {
            Log.d(TAG, "getRafAttributes starting with: " + wja3o2vx62);
        }
        wja3o2vx62.eyd3OXAZgV(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        wja3o2vx62.read(bArr);
        wja3o2vx62.read(bArr2);
        wja3o2vx62.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        wja3o2vx62.eyd3OXAZgV(i - wja3o2vx62.o0000OO);
        wja3o2vx62.read(bArr4);
        R7N8DF4OVS(new C1803Wja3o2vx62(bArr4), i, 5);
        wja3o2vx62.eyd3OXAZgV(i3 - wja3o2vx62.o0000OO);
        wja3o2vx62.Wja3o2vx62(ByteOrder.BIG_ENDIAN);
        int readInt = wja3o2vx62.readInt();
        if (z) {
            Log.d(TAG, "numberOfDirectoryEntry: " + readInt);
        }
        for (int i4 = 0; i4 < readInt; i4++) {
            int readUnsignedShort = wja3o2vx62.readUnsignedShort();
            int readUnsignedShort2 = wja3o2vx62.readUnsignedShort();
            if (readUnsignedShort == TAG_RAF_IMAGE_SIZE.HISPj7KHQ7) {
                short readShort = wja3o2vx62.readShort();
                short readShort2 = wja3o2vx62.readShort();
                C1805eyd3OXAZgV eyd3OXAZgV2 = C1805eyd3OXAZgV.eyd3OXAZgV(readShort, this.mExifByteOrder);
                C1805eyd3OXAZgV eyd3OXAZgV3 = C1805eyd3OXAZgV.eyd3OXAZgV(readShort2, this.mExifByteOrder);
                this.mAttributes[0].put("ImageLength", eyd3OXAZgV2);
                this.mAttributes[0].put("ImageWidth", eyd3OXAZgV3);
                if (DEBUG) {
                    Log.d(TAG, "Updated to length: " + readShort + ", width: " + readShort2);
                    return;
                }
                return;
            }
            wja3o2vx62.eyd3OXAZgV(readUnsignedShort2);
        }
    }

    public final void OooO0O0(C1801R7N8DF4OVS r7n8df4ovs) {
        C1805eyd3OXAZgV eyd3oxazgv;
        OooO0oo(r7n8df4ovs);
        OooOO0o(r7n8df4ovs, 0);
        OooOOOo(r7n8df4ovs, 0);
        OooOOOo(r7n8df4ovs, 5);
        OooOOOo(r7n8df4ovs, 4);
        OooOOo0();
        if (this.mMimeType == 8 && (eyd3oxazgv = this.mAttributes[1].get("MakerNote")) != null) {
            C1801R7N8DF4OVS r7n8df4ovs2 = new C1801R7N8DF4OVS(eyd3oxazgv.DxDJysLV5r);
            r7n8df4ovs2.Wja3o2vx62(this.mExifByteOrder);
            r7n8df4ovs2.eyd3OXAZgV(6);
            OooOO0o(r7n8df4ovs2, 9);
            C1805eyd3OXAZgV eyd3oxazgv2 = this.mAttributes[9].get("ColorSpace");
            if (eyd3oxazgv2 != null) {
                this.mAttributes[1].put("ColorSpace", eyd3oxazgv2);
            }
        }
    }

    public final void OooO0OO(C1801R7N8DF4OVS r7n8df4ovs) {
        if (DEBUG) {
            Log.d(TAG, "getRw2Attributes starting with: " + r7n8df4ovs);
        }
        OooO0O0(r7n8df4ovs);
        C1805eyd3OXAZgV eyd3oxazgv = this.mAttributes[0].get("JpgFromRaw");
        if (eyd3oxazgv != null) {
            R7N8DF4OVS(new C1803Wja3o2vx62(eyd3oxazgv.DxDJysLV5r), (int) eyd3oxazgv.eyd3OXAZgV, 5);
        }
        C1805eyd3OXAZgV eyd3oxazgv2 = this.mAttributes[0].get("ISO");
        C1805eyd3OXAZgV eyd3oxazgv3 = this.mAttributes[1].get("PhotographicSensitivity");
        if (eyd3oxazgv2 != null && eyd3oxazgv3 == null) {
            this.mAttributes[1].put("PhotographicSensitivity", eyd3oxazgv2);
        }
    }

    public final void OooO0Oo(C1801R7N8DF4OVS r7n8df4ovs) {
        byte[] bArr = OyIbF7L6XB;
        r7n8df4ovs.eyd3OXAZgV(bArr.length);
        byte[] bArr2 = new byte[r7n8df4ovs.o0000OO0.available()];
        r7n8df4ovs.readFully(bArr2);
        this.mOffsetToExifData = bArr.length;
        OooOO0O(0, bArr2);
    }

    public final void OooO0o(C1803Wja3o2vx62 wja3o2vx62, HashMap hashMap) {
        C1805eyd3OXAZgV eyd3oxazgv = (C1805eyd3OXAZgV) hashMap.get("JPEGInterchangeFormat");
        C1805eyd3OXAZgV eyd3oxazgv2 = (C1805eyd3OXAZgV) hashMap.get("JPEGInterchangeFormatLength");
        if (eyd3oxazgv != null && eyd3oxazgv2 != null) {
            int BsUTWEAMAI2 = eyd3oxazgv.BsUTWEAMAI(this.mExifByteOrder);
            int BsUTWEAMAI3 = eyd3oxazgv2.BsUTWEAMAI(this.mExifByteOrder);
            if (this.mMimeType == 7) {
                BsUTWEAMAI2 += this.mOrfMakerNoteOffset;
            }
            if (BsUTWEAMAI2 > 0 && BsUTWEAMAI3 > 0) {
                this.mHasThumbnail = true;
                if (this.mFilename == null && this.mAssetInputStream == null && this.mSeekableFileDescriptor == null) {
                    byte[] bArr = new byte[BsUTWEAMAI3];
                    wja3o2vx62.skip((long) BsUTWEAMAI2);
                    wja3o2vx62.read(bArr);
                    this.mThumbnailBytes = bArr;
                }
                this.mThumbnailOffset = BsUTWEAMAI2;
                this.mThumbnailLength = BsUTWEAMAI3;
            }
            if (DEBUG) {
                Log.d(TAG, "Setting thumbnail attributes with offset: " + BsUTWEAMAI2 + ", length: " + BsUTWEAMAI3);
            }
        }
    }

    public final void OooO0o0(C1803Wja3o2vx62 wja3o2vx62) {
        if (DEBUG) {
            Log.d(TAG, "getWebpAttributes starting with: " + wja3o2vx62);
        }
        wja3o2vx62.Wja3o2vx62(ByteOrder.LITTLE_ENDIAN);
        wja3o2vx62.eyd3OXAZgV(WEBP_SIGNATURE_1.length);
        int readInt = wja3o2vx62.readInt() + 8;
        byte[] bArr = WEBP_SIGNATURE_2;
        wja3o2vx62.eyd3OXAZgV(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (wja3o2vx62.read(bArr2) == 4) {
                    int readInt2 = wja3o2vx62.readInt();
                    int i = length + 8;
                    if (Arrays.equals(WEBP_CHUNK_TYPE_EXIF, bArr2)) {
                        byte[] bArr3 = new byte[readInt2];
                        if (wja3o2vx62.read(bArr3) == readInt2) {
                            this.mOffsetToExifData = i;
                            OooOO0O(0, bArr3);
                            OooOOO(new C1803Wja3o2vx62(bArr3));
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + C1799OooO00o.HISPj7KHQ7(bArr2));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    length = i + readInt2;
                    if (length != readInt) {
                        if (length <= readInt) {
                            wja3o2vx62.eyd3OXAZgV(readInt2);
                        } else {
                            throw new IOException("Encountered WebP file with invalid chunk size");
                        }
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final boolean OooO0oO(HashMap hashMap) {
        C1805eyd3OXAZgV eyd3oxazgv = (C1805eyd3OXAZgV) hashMap.get("ImageLength");
        C1805eyd3OXAZgV eyd3oxazgv2 = (C1805eyd3OXAZgV) hashMap.get("ImageWidth");
        if (eyd3oxazgv == null || eyd3oxazgv2 == null) {
            return false;
        }
        return eyd3oxazgv.BsUTWEAMAI(this.mExifByteOrder) <= 512 && eyd3oxazgv2.BsUTWEAMAI(this.mExifByteOrder) <= 512;
    }

    public final void OooO0oo(C1803Wja3o2vx62 wja3o2vx62) {
        ByteOrder OooOO0 = OooOO0(wja3o2vx62);
        this.mExifByteOrder = OooOO0;
        wja3o2vx62.Wja3o2vx62(OooOO0);
        int readUnsignedShort = wja3o2vx62.readUnsignedShort();
        int i = this.mMimeType;
        if (i == 7 || i == 10 || readUnsignedShort == 42) {
            int readInt = wja3o2vx62.readInt();
            if (readInt >= 8) {
                int i2 = readInt - 8;
                if (i2 > 0) {
                    wja3o2vx62.eyd3OXAZgV(i2);
                    return;
                }
                return;
            }
            throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(readInt, "Invalid first Ifd offset: "));
        }
        throw new IOException(C0810OooO0o.OyIbF7L6XB(readUnsignedShort, new StringBuilder("Invalid start code: ")));
    }

    public final void OooOO0O(int i, byte[] bArr) {
        C1801R7N8DF4OVS r7n8df4ovs = new C1801R7N8DF4OVS(bArr);
        OooO0oo(r7n8df4ovs);
        OooOO0o(r7n8df4ovs, i);
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0275  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0141  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0o(oOOO0O0O.o000ooO.C1801R7N8DF4OVS r22, int r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            java.util.Set<java.lang.Integer> r3 = r0.mAttributesOffsets
            int r4 = r1.o0000OO
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            short r3 = r22.readShort()
            boolean r4 = DEBUG
            java.lang.String r5 = "ExifInterface"
            if (r4 == 0) goto L_0x002c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "numberOfDirectoryEntry: "
            r4.<init>(r6)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            android.util.Log.d(r5, r4)
        L_0x002c:
            if (r3 > 0) goto L_0x002f
            return
        L_0x002f:
            r6 = 0
        L_0x0030:
            if (r6 >= r3) goto L_0x0303
            int r10 = r22.readUnsignedShort()
            int r11 = r22.readUnsignedShort()
            int r15 = r22.readInt()
            int r12 = r1.o0000OO
            long r12 = (long) r12
            r16 = 4
            long r13 = r12 + r16
            java.util.HashMap<java.lang.Integer, oOOO0O0O.o000ooO.DxDJysLV5r>[] r12 = sExifTagMapsForReading
            r12 = r12[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r12.get(r4)
            oOOO0O0O.o000ooO.DxDJysLV5r r4 = (oOOO0O0O.o000ooO.C1797DxDJysLV5r) r4
            boolean r12 = DEBUG
            if (r12 == 0) goto L_0x0080
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            if (r4 == 0) goto L_0x0066
            java.lang.String r9 = r4.Wja3o2vx62
        L_0x0063:
            r18 = r3
            goto L_0x0068
        L_0x0066:
            r9 = 0
            goto L_0x0063
        L_0x0068:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            r19 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r3 = new java.lang.Object[]{r7, r8, r9, r3, r6}
            java.lang.String r6 = "ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d"
            java.lang.String r3 = java.lang.String.format(r6, r3)
            android.util.Log.d(r5, r3)
            goto L_0x0084
        L_0x0080:
            r18 = r3
            r19 = r6
        L_0x0084:
            r7 = 3
            r8 = 7
            if (r4 != 0) goto L_0x009d
            if (r12 == 0) goto L_0x0137
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r6 = "Skip the tag entry since tag number is not defined: "
            r9.<init>(r6)
            r9.append(r10)
            java.lang.String r6 = r9.toString()
            android.util.Log.d(r5, r6)
            goto L_0x0137
        L_0x009d:
            if (r11 <= 0) goto L_0x0124
            int[] r6 = BsUTWEAMAI
            int r9 = r6.length
            if (r11 < r9) goto L_0x00a6
            goto L_0x0124
        L_0x00a6:
            int r9 = r4.eyd3OXAZgV
            if (r9 == r8) goto L_0x00bf
            if (r11 != r8) goto L_0x00ad
            goto L_0x00bf
        L_0x00ad:
            if (r9 == r11) goto L_0x00bf
            int r8 = r4.DxDJysLV5r
            if (r8 != r11) goto L_0x00b4
            goto L_0x00bf
        L_0x00b4:
            r3 = 4
            if (r9 == r3) goto L_0x00bd
            if (r8 != r3) goto L_0x00ba
            goto L_0x00bd
        L_0x00ba:
            r3 = 9
            goto L_0x00c1
        L_0x00bd:
            if (r11 != r7) goto L_0x00ba
        L_0x00bf:
            r3 = 7
            goto L_0x00f7
        L_0x00c1:
            if (r9 == r3) goto L_0x00c5
            if (r8 != r3) goto L_0x00ca
        L_0x00c5:
            r3 = 8
            if (r11 != r3) goto L_0x00ca
            goto L_0x00bf
        L_0x00ca:
            r3 = 12
            if (r9 == r3) goto L_0x00d0
            if (r8 != r3) goto L_0x00d5
        L_0x00d0:
            r3 = 11
            if (r11 != r3) goto L_0x00d5
            goto L_0x00bf
        L_0x00d5:
            if (r12 == 0) goto L_0x0137
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "Skip the tag entry since data format ("
            r3.<init>(r6)
            java.lang.String[] r6 = DxDJysLV5r
            r6 = r6[r11]
            r3.append(r6)
            java.lang.String r6 = ") is unexpected for tag: "
            r3.append(r6)
            java.lang.String r6 = r4.Wja3o2vx62
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r5, r3)
            goto L_0x0137
        L_0x00f7:
            if (r11 != r3) goto L_0x00fa
            r11 = r9
        L_0x00fa:
            long r8 = (long) r15
            r3 = r6[r11]
            long r6 = (long) r3
            long r6 = r6 * r8
            r8 = 0
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x010f
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x010d
            goto L_0x010f
        L_0x010d:
            r3 = 1
            goto L_0x013a
        L_0x010f:
            if (r12 == 0) goto L_0x0122
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r8 = "Skip the tag entry since the number of components is invalid: "
            r3.<init>(r8)
            r3.append(r15)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r5, r3)
        L_0x0122:
            r3 = 0
            goto L_0x013a
        L_0x0124:
            if (r12 == 0) goto L_0x0137
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "Skip the tag entry since data format is invalid: "
            r3.<init>(r6)
            r3.append(r11)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r5, r3)
        L_0x0137:
            r3 = 0
            r6 = 0
        L_0x013a:
            if (r3 != 0) goto L_0x0141
            r1.seek(r13)
            goto L_0x02fa
        L_0x0141:
            int r3 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            java.lang.String r8 = "Compression"
            if (r3 <= 0) goto L_0x01c1
            int r3 = r22.readInt()
            if (r12 == 0) goto L_0x0161
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r16 = r13
            java.lang.String r13 = "seek to data offset: "
            r9.<init>(r13)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r5, r9)
            goto L_0x0163
        L_0x0161:
            r16 = r13
        L_0x0163:
            int r9 = r0.mMimeType
            r13 = 7
            if (r9 != r13) goto L_0x0174
            java.lang.String r9 = r4.Wja3o2vx62
            java.lang.String r13 = "MakerNote"
            boolean r9 = r13.equals(r9)
            if (r9 == 0) goto L_0x0177
            r0.mOrfMakerNoteOffset = r3
        L_0x0174:
            r20 = r15
            goto L_0x01bc
        L_0x0177:
            r9 = 6
            if (r2 != r9) goto L_0x0174
            java.lang.String r13 = "ThumbnailImage"
            java.lang.String r14 = r4.Wja3o2vx62
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L_0x0174
            r0.mOrfThumbnailOffset = r3
            r0.mOrfThumbnailLength = r15
            java.nio.ByteOrder r13 = r0.mExifByteOrder
            oOOO0O0O.o000ooO.eyd3OXAZgV r9 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.eyd3OXAZgV(r9, r13)
            int r13 = r0.mOrfThumbnailOffset
            long r13 = (long) r13
            r20 = r15
            java.nio.ByteOrder r15 = r0.mExifByteOrder
            oOOO0O0O.o000ooO.eyd3OXAZgV r13 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.HISPj7KHQ7(r13, r15)
            int r14 = r0.mOrfThumbnailLength
            long r14 = (long) r14
            java.nio.ByteOrder r2 = r0.mExifByteOrder
            oOOO0O0O.o000ooO.eyd3OXAZgV r2 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.HISPj7KHQ7(r14, r2)
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r14 = r0.mAttributes
            r15 = 4
            r14 = r14[r15]
            r14.put(r8, r9)
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r9 = r0.mAttributes
            r9 = r9[r15]
            java.lang.String r14 = "JPEGInterchangeFormat"
            r9.put(r14, r13)
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r9 = r0.mAttributes
            r9 = r9[r15]
            java.lang.String r13 = "JPEGInterchangeFormatLength"
            r9.put(r13, r2)
        L_0x01bc:
            long r2 = (long) r3
            r1.seek(r2)
            goto L_0x01c5
        L_0x01c1:
            r16 = r13
            r20 = r15
        L_0x01c5:
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r2 = sExifPointerTagMap
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r12 == 0) goto L_0x01ec
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r9 = "nextIfdType: "
            r3.<init>(r9)
            r3.append(r2)
            java.lang.String r9 = " byteCount: "
            r3.append(r9)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r5, r3)
        L_0x01ec:
            if (r2 == 0) goto L_0x028d
            r3 = 3
            if (r11 == r3) goto L_0x021a
            r3 = 4
            if (r11 == r3) goto L_0x020e
            r3 = 8
            if (r11 == r3) goto L_0x0209
            r3 = 9
            if (r11 == r3) goto L_0x0203
            r3 = 13
            if (r11 == r3) goto L_0x0203
            r6 = -1
            goto L_0x021f
        L_0x0203:
            int r3 = r22.readInt()
        L_0x0207:
            long r6 = (long) r3
            goto L_0x021f
        L_0x0209:
            short r3 = r22.readShort()
            goto L_0x0207
        L_0x020e:
            int r3 = r22.readInt()
            long r6 = (long) r3
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            goto L_0x021f
        L_0x021a:
            int r3 = r22.readUnsignedShort()
            goto L_0x0207
        L_0x021f:
            if (r12 == 0) goto L_0x0234
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            java.lang.String r4 = r4.Wja3o2vx62
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            java.lang.String r4 = "Offset: %d, tagName: %s"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            android.util.Log.d(r5, r3)
        L_0x0234:
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0275
            java.util.Set<java.lang.Integer> r3 = r0.mAttributesOffsets
            int r4 = (int) r6
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto L_0x0254
            r1.seek(r6)
            int r2 = r2.intValue()
            r0.OooOO0o(r1, r2)
        L_0x0251:
            r2 = r16
            goto L_0x0289
        L_0x0254:
            if (r12 == 0) goto L_0x0251
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Skip jump into the IFD since it has already been read: IfdType "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " (at "
            r3.append(r2)
            r3.append(r6)
            java.lang.String r2 = ")"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            android.util.Log.d(r5, r2)
            goto L_0x0251
        L_0x0275:
            if (r12 == 0) goto L_0x0251
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Skip jump into the IFD since its offset is invalid: "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r5, r2)
            goto L_0x0251
        L_0x0289:
            r1.seek(r2)
            goto L_0x02fa
        L_0x028d:
            r2 = r16
            int r9 = r1.o0000OO
            int r10 = r0.mOffsetToExifData
            int r9 = r9 + r10
            int r6 = (int) r6
            byte[] r15 = new byte[r6]
            r1.readFully(r15)
            oOOO0O0O.o000ooO.eyd3OXAZgV r6 = new oOOO0O0O.o000ooO.eyd3OXAZgV
            long r13 = (long) r9
            r12 = r6
            r7 = r20
            r16 = r11
            r17 = r7
            r12.<init>(r13, r15, r16, r17)
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r7 = r0.mAttributes
            r7 = r7[r23]
            java.lang.String r9 = r4.Wja3o2vx62
            r7.put(r9, r6)
            java.lang.String r7 = "DNGVersion"
            java.lang.String r4 = r4.Wja3o2vx62
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L_0x02bd
            r7 = 3
            r0.mMimeType = r7
        L_0x02bd:
            java.lang.String r7 = "Make"
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L_0x02cd
            java.lang.String r7 = "Model"
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L_0x02db
        L_0x02cd:
            java.nio.ByteOrder r7 = r0.mExifByteOrder
            java.lang.String r7 = r6.R7N8DF4OVS(r7)
            java.lang.String r9 = "PENTAX"
            boolean r7 = r7.contains(r9)
            if (r7 != 0) goto L_0x02ec
        L_0x02db:
            boolean r4 = r8.equals(r4)
            if (r4 == 0) goto L_0x02f0
            java.nio.ByteOrder r4 = r0.mExifByteOrder
            int r4 = r6.BsUTWEAMAI(r4)
            r6 = 65535(0xffff, float:9.1834E-41)
            if (r4 != r6) goto L_0x02f0
        L_0x02ec:
            r4 = 8
            r0.mMimeType = r4
        L_0x02f0:
            int r4 = r1.o0000OO
            long r6 = (long) r4
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x02fa
            r1.seek(r2)
        L_0x02fa:
            int r6 = r19 + 1
            short r6 = (short) r6
            r2 = r23
            r3 = r18
            goto L_0x0030
        L_0x0303:
            int r2 = r22.readInt()
            boolean r3 = DEBUG
            if (r3 == 0) goto L_0x031c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r6 = "nextIfdOffset: %d"
            java.lang.String r4 = java.lang.String.format(r6, r4)
            android.util.Log.d(r5, r4)
        L_0x031c:
            long r6 = (long) r2
            r8 = 0
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 <= 0) goto L_0x0364
            java.util.Set<java.lang.Integer> r4 = r0.mAttributesOffsets
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            boolean r4 = r4.contains(r8)
            if (r4 != 0) goto L_0x0350
            r1.seek(r6)
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r2 = r0.mAttributes
            r3 = 4
            r2 = r2[r3]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0341
            r0.OooOO0o(r1, r3)
            goto L_0x0377
        L_0x0341:
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r2 = r0.mAttributes
            r3 = 5
            r2 = r2[r3]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0377
            r0.OooOO0o(r1, r3)
            goto L_0x0377
        L_0x0350:
            if (r3 == 0) goto L_0x0377
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Stop reading file since re-reading an IFD may cause an infinite loop: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r5, r1)
            goto L_0x0377
        L_0x0364:
            if (r3 == 0) goto L_0x0377
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Stop reading file since a wrong offset may cause an infinite loop: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r5, r1)
        L_0x0377:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO.C1804cWbN6pumKk.OooOO0o(oOOO0O0O.o000ooO.R7N8DF4OVS, int):void");
    }

    public final void OooOOO(C1803Wja3o2vx62 wja3o2vx62) {
        C1805eyd3OXAZgV eyd3oxazgv;
        int BsUTWEAMAI2;
        C1803Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        HashMap<String, C1805eyd3OXAZgV> hashMap = this.mAttributes[4];
        C1805eyd3OXAZgV eyd3oxazgv2 = hashMap.get("Compression");
        if (eyd3oxazgv2 != null) {
            int BsUTWEAMAI3 = eyd3oxazgv2.BsUTWEAMAI(this.mExifByteOrder);
            this.mThumbnailCompression = BsUTWEAMAI3;
            if (BsUTWEAMAI3 != 1) {
                if (BsUTWEAMAI3 == 6) {
                    OooO0o(wja3o2vx622, hashMap);
                    return;
                } else if (BsUTWEAMAI3 != 7) {
                    return;
                }
            }
            C1805eyd3OXAZgV eyd3oxazgv3 = hashMap.get("BitsPerSample");
            if (eyd3oxazgv3 != null) {
                int[] iArr = (int[]) eyd3oxazgv3.cWbN6pumKk(this.mExifByteOrder);
                int[] iArr2 = HISPj7KHQ7;
                if (Arrays.equals(iArr2, iArr) || (this.mMimeType == 3 && (eyd3oxazgv = hashMap.get("PhotometricInterpretation")) != null && (((BsUTWEAMAI2 = eyd3oxazgv.BsUTWEAMAI(this.mExifByteOrder)) == 1 && Arrays.equals(iArr, Wja3o2vx62)) || (BsUTWEAMAI2 == 6 && Arrays.equals(iArr, iArr2))))) {
                    C1805eyd3OXAZgV eyd3oxazgv4 = hashMap.get("StripOffsets");
                    C1805eyd3OXAZgV eyd3oxazgv5 = hashMap.get("StripByteCounts");
                    if (eyd3oxazgv4 != null && eyd3oxazgv5 != null) {
                        long[] Wja3o2vx622 = C1799OooO00o.Wja3o2vx62(eyd3oxazgv4.cWbN6pumKk(this.mExifByteOrder));
                        long[] Wja3o2vx623 = C1799OooO00o.Wja3o2vx62(eyd3oxazgv5.cWbN6pumKk(this.mExifByteOrder));
                        if (Wja3o2vx622 == null || Wja3o2vx622.length == 0) {
                            Log.w(TAG, "stripOffsets should not be null or have zero length.");
                            return;
                        } else if (Wja3o2vx623 == null || Wja3o2vx623.length == 0) {
                            Log.w(TAG, "stripByteCounts should not be null or have zero length.");
                            return;
                        } else if (Wja3o2vx622.length != Wja3o2vx623.length) {
                            Log.w(TAG, "stripOffsets and stripByteCounts should have same length.");
                            return;
                        } else {
                            long j = 0;
                            for (long j2 : Wja3o2vx623) {
                                j += j2;
                            }
                            int i = (int) j;
                            byte[] bArr = new byte[i];
                            this.mAreThumbnailStripsConsecutive = true;
                            this.mHasThumbnailStrips = true;
                            this.mHasThumbnail = true;
                            int i2 = 0;
                            int i3 = 0;
                            for (int i4 = 0; i4 < Wja3o2vx622.length; i4++) {
                                int i5 = (int) Wja3o2vx622[i4];
                                int i6 = (int) Wja3o2vx623[i4];
                                if (i4 < Wja3o2vx622.length - 1 && ((long) (i5 + i6)) != Wja3o2vx622[i4 + 1]) {
                                    this.mAreThumbnailStripsConsecutive = false;
                                }
                                int i7 = i5 - i2;
                                if (i7 < 0) {
                                    Log.d(TAG, "Invalid strip offset value");
                                    return;
                                }
                                long j3 = (long) i7;
                                if (wja3o2vx622.skip(j3) != j3) {
                                    Log.d(TAG, "Failed to skip " + i7 + " bytes.");
                                    return;
                                }
                                int i8 = i2 + i7;
                                byte[] bArr2 = new byte[i6];
                                if (wja3o2vx622.read(bArr2) != i6) {
                                    Log.d(TAG, "Failed to read " + i6 + " bytes.");
                                    return;
                                }
                                i2 = i8 + i6;
                                System.arraycopy(bArr2, 0, bArr, i3, i6);
                                i3 += i6;
                            }
                            this.mThumbnailBytes = bArr;
                            if (this.mAreThumbnailStripsConsecutive) {
                                this.mThumbnailOffset = (int) Wja3o2vx622[0];
                                this.mThumbnailLength = i;
                                return;
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (DEBUG) {
                Log.d(TAG, "Unsupported data type value");
                return;
            }
            return;
        }
        this.mThumbnailCompression = 6;
        OooO0o(wja3o2vx622, hashMap);
    }

    public final void OooOOO0(int i, String str, String str2) {
        if (!this.mAttributes[i].isEmpty() && this.mAttributes[i].get(str) != null) {
            HashMap<String, C1805eyd3OXAZgV> hashMap = this.mAttributes[i];
            hashMap.put(str2, hashMap.get(str));
            this.mAttributes[i].remove(str);
        }
    }

    public final void OooOOOO(int i, int i2) {
        if (!this.mAttributes[i].isEmpty() && !this.mAttributes[i2].isEmpty()) {
            C1805eyd3OXAZgV eyd3oxazgv = this.mAttributes[i].get("ImageLength");
            C1805eyd3OXAZgV eyd3oxazgv2 = this.mAttributes[i].get("ImageWidth");
            C1805eyd3OXAZgV eyd3oxazgv3 = this.mAttributes[i2].get("ImageLength");
            C1805eyd3OXAZgV eyd3oxazgv4 = this.mAttributes[i2].get("ImageWidth");
            if (eyd3oxazgv == null || eyd3oxazgv2 == null) {
                if (DEBUG) {
                    Log.d(TAG, "First image does not contain valid size information");
                }
            } else if (eyd3oxazgv3 != null && eyd3oxazgv4 != null) {
                int BsUTWEAMAI2 = eyd3oxazgv.BsUTWEAMAI(this.mExifByteOrder);
                int BsUTWEAMAI3 = eyd3oxazgv2.BsUTWEAMAI(this.mExifByteOrder);
                int BsUTWEAMAI4 = eyd3oxazgv3.BsUTWEAMAI(this.mExifByteOrder);
                int BsUTWEAMAI5 = eyd3oxazgv4.BsUTWEAMAI(this.mExifByteOrder);
                if (BsUTWEAMAI2 < BsUTWEAMAI4 && BsUTWEAMAI3 < BsUTWEAMAI5) {
                    HashMap<String, C1805eyd3OXAZgV>[] hashMapArr = this.mAttributes;
                    HashMap<String, C1805eyd3OXAZgV> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            } else if (DEBUG) {
                Log.d(TAG, "Second image does not contain valid size information");
            }
        } else if (DEBUG) {
            Log.d(TAG, "Cannot perform swap since only one image data exists");
        }
    }

    public final void OooOOOo(C1801R7N8DF4OVS r7n8df4ovs, int i) {
        C1805eyd3OXAZgV eyd3oxazgv;
        C1805eyd3OXAZgV eyd3oxazgv2;
        C1805eyd3OXAZgV eyd3oxazgv3 = this.mAttributes[i].get("DefaultCropSize");
        C1805eyd3OXAZgV eyd3oxazgv4 = this.mAttributes[i].get("SensorTopBorder");
        C1805eyd3OXAZgV eyd3oxazgv5 = this.mAttributes[i].get("SensorLeftBorder");
        C1805eyd3OXAZgV eyd3oxazgv6 = this.mAttributes[i].get("SensorBottomBorder");
        C1805eyd3OXAZgV eyd3oxazgv7 = this.mAttributes[i].get("SensorRightBorder");
        if (eyd3oxazgv3 != null) {
            if (eyd3oxazgv3.HISPj7KHQ7 == 5) {
                C1796BsUTWEAMAI[] bsUTWEAMAIArr = (C1796BsUTWEAMAI[]) eyd3oxazgv3.cWbN6pumKk(this.mExifByteOrder);
                if (bsUTWEAMAIArr == null || bsUTWEAMAIArr.length != 2) {
                    Log.w(TAG, "Invalid crop size values. cropSize=" + Arrays.toString(bsUTWEAMAIArr));
                    return;
                }
                eyd3oxazgv2 = C1805eyd3OXAZgV.Wja3o2vx62(bsUTWEAMAIArr[0], this.mExifByteOrder);
                eyd3oxazgv = C1805eyd3OXAZgV.Wja3o2vx62(bsUTWEAMAIArr[1], this.mExifByteOrder);
            } else {
                int[] iArr = (int[]) eyd3oxazgv3.cWbN6pumKk(this.mExifByteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w(TAG, "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                eyd3oxazgv2 = C1805eyd3OXAZgV.eyd3OXAZgV(iArr[0], this.mExifByteOrder);
                eyd3oxazgv = C1805eyd3OXAZgV.eyd3OXAZgV(iArr[1], this.mExifByteOrder);
            }
            this.mAttributes[i].put("ImageWidth", eyd3oxazgv2);
            this.mAttributes[i].put("ImageLength", eyd3oxazgv);
        } else if (eyd3oxazgv4 == null || eyd3oxazgv5 == null || eyd3oxazgv6 == null || eyd3oxazgv7 == null) {
            C1805eyd3OXAZgV eyd3oxazgv8 = this.mAttributes[i].get("ImageLength");
            C1805eyd3OXAZgV eyd3oxazgv9 = this.mAttributes[i].get("ImageWidth");
            if (eyd3oxazgv8 == null || eyd3oxazgv9 == null) {
                C1805eyd3OXAZgV eyd3oxazgv10 = this.mAttributes[i].get("JPEGInterchangeFormat");
                C1805eyd3OXAZgV eyd3oxazgv11 = this.mAttributes[i].get("JPEGInterchangeFormatLength");
                if (eyd3oxazgv10 != null && eyd3oxazgv11 != null) {
                    int BsUTWEAMAI2 = eyd3oxazgv10.BsUTWEAMAI(this.mExifByteOrder);
                    int BsUTWEAMAI3 = eyd3oxazgv10.BsUTWEAMAI(this.mExifByteOrder);
                    r7n8df4ovs.seek((long) BsUTWEAMAI2);
                    byte[] bArr = new byte[BsUTWEAMAI3];
                    r7n8df4ovs.read(bArr);
                    R7N8DF4OVS(new C1803Wja3o2vx62(bArr), BsUTWEAMAI2, i);
                }
            }
        } else {
            int BsUTWEAMAI4 = eyd3oxazgv4.BsUTWEAMAI(this.mExifByteOrder);
            int BsUTWEAMAI5 = eyd3oxazgv6.BsUTWEAMAI(this.mExifByteOrder);
            int BsUTWEAMAI6 = eyd3oxazgv7.BsUTWEAMAI(this.mExifByteOrder);
            int BsUTWEAMAI7 = eyd3oxazgv5.BsUTWEAMAI(this.mExifByteOrder);
            if (BsUTWEAMAI5 > BsUTWEAMAI4 && BsUTWEAMAI6 > BsUTWEAMAI7) {
                C1805eyd3OXAZgV eyd3OXAZgV2 = C1805eyd3OXAZgV.eyd3OXAZgV(BsUTWEAMAI5 - BsUTWEAMAI4, this.mExifByteOrder);
                C1805eyd3OXAZgV eyd3OXAZgV3 = C1805eyd3OXAZgV.eyd3OXAZgV(BsUTWEAMAI6 - BsUTWEAMAI7, this.mExifByteOrder);
                this.mAttributes[i].put("ImageLength", eyd3OXAZgV2);
                this.mAttributes[i].put("ImageWidth", eyd3OXAZgV3);
            }
        }
    }

    public final void OooOOo0() {
        OooOOOO(0, 5);
        OooOOOO(0, 4);
        OooOOOO(5, 4);
        C1805eyd3OXAZgV eyd3oxazgv = this.mAttributes[1].get("PixelXDimension");
        C1805eyd3OXAZgV eyd3oxazgv2 = this.mAttributes[1].get("PixelYDimension");
        if (!(eyd3oxazgv == null || eyd3oxazgv2 == null)) {
            this.mAttributes[0].put("ImageWidth", eyd3oxazgv);
            this.mAttributes[0].put("ImageLength", eyd3oxazgv2);
        }
        if (this.mAttributes[4].isEmpty() && OooO0oO(this.mAttributes[5])) {
            HashMap<String, C1805eyd3OXAZgV>[] hashMapArr = this.mAttributes;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!OooO0oO(this.mAttributes[4])) {
            Log.d(TAG, "No image meets the size requirements of a thumbnail image.");
        }
        OooOOO0(0, "ThumbnailOrientation", "Orientation");
        OooOOO0(0, "ThumbnailImageLength", "ImageLength");
        OooOOO0(0, "ThumbnailImageWidth", "ImageWidth");
        OooOOO0(5, "ThumbnailOrientation", "Orientation");
        OooOOO0(5, "ThumbnailImageLength", "ImageLength");
        OooOOO0(5, "ThumbnailImageWidth", "ImageWidth");
        OooOOO0(4, "Orientation", "ThumbnailOrientation");
        OooOOO0(4, "ImageLength", "ThumbnailImageLength");
        OooOOO0(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void OyIbF7L6XB(C1803Wja3o2vx62 wja3o2vx62) {
        if (DEBUG) {
            Log.d(TAG, "getPngAttributes starting with: " + wja3o2vx62);
        }
        wja3o2vx62.Wja3o2vx62(ByteOrder.BIG_ENDIAN);
        byte[] bArr = PNG_SIGNATURE;
        wja3o2vx62.eyd3OXAZgV(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = wja3o2vx62.readInt();
                byte[] bArr2 = new byte[4];
                if (wja3o2vx62.read(bArr2) == 4) {
                    int i = length + 8;
                    if (i == 16) {
                        if (!Arrays.equals(bArr2, PNG_CHUNK_TYPE_IHDR)) {
                            throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                        }
                    }
                    if (!Arrays.equals(bArr2, PNG_CHUNK_TYPE_IEND)) {
                        if (Arrays.equals(bArr2, PNG_CHUNK_TYPE_EXIF)) {
                            byte[] bArr3 = new byte[readInt];
                            if (wja3o2vx62.read(bArr3) == readInt) {
                                int readInt2 = wja3o2vx62.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr2);
                                crc32.update(bArr3);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.mOffsetToExifData = i;
                                    OooOO0O(0, bArr3);
                                    OooOOo0();
                                    OooOOO(new C1803Wja3o2vx62(bArr3));
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + C1799OooO00o.HISPj7KHQ7(bArr2));
                        }
                        int i2 = readInt + 4;
                        wja3o2vx62.eyd3OXAZgV(i2);
                        length = i + i2;
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(oOOO0O0O.o000ooO.C1803Wja3o2vx62 r23, int r24, int r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r25
            boolean r3 = DEBUG
            java.lang.String r4 = "ExifInterface"
            if (r3 == 0) goto L_0x001d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "getJpegAttributes starting with: "
            r3.<init>(r5)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r4, r3)
        L_0x001d:
            java.nio.ByteOrder r3 = java.nio.ByteOrder.BIG_ENDIAN
            r1.Wja3o2vx62(r3)
            byte r3 = r23.readByte()
            java.lang.String r5 = "Invalid marker: "
            r6 = -1
            if (r3 != r6) goto L_0x01d8
            byte r7 = r23.readByte()
            r8 = -40
            if (r7 != r8) goto L_0x01c7
            r3 = 2
            r5 = r3
        L_0x0035:
            byte r7 = r23.readByte()
            if (r7 != r6) goto L_0x01b4
            byte r7 = r23.readByte()
            boolean r8 = DEBUG
            if (r8 == 0) goto L_0x005a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Found JPEG segment indicator: "
            r9.<init>(r10)
            r10 = r7 & 255(0xff, float:3.57E-43)
            java.lang.String r10 = java.lang.Integer.toHexString(r10)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r4, r9)
        L_0x005a:
            r9 = -39
            if (r7 == r9) goto L_0x01ae
            r9 = -38
            if (r7 != r9) goto L_0x0064
            goto L_0x01ae
        L_0x0064:
            int r9 = r23.readUnsignedShort()
            int r10 = r9 + -2
            r11 = 4
            int r5 = r5 + r11
            if (r8 == 0) goto L_0x0092
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r12 = "JPEG segment: "
            r8.<init>(r12)
            r12 = r7 & 255(0xff, float:3.57E-43)
            java.lang.String r12 = java.lang.Integer.toHexString(r12)
            r8.append(r12)
            java.lang.String r12 = " (length: "
            r8.append(r12)
            r8.append(r9)
            java.lang.String r12 = ")"
            r8.append(r12)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r4, r8)
        L_0x0092:
            java.lang.String r8 = "Invalid length"
            if (r10 < 0) goto L_0x01a8
            r12 = -31
            r13 = 0
            r14 = 1
            if (r7 == r12) goto L_0x011f
            r12 = -2
            if (r7 == r12) goto L_0x00e6
            switch(r7) {
                case -64: goto L_0x00ad;
                case -63: goto L_0x00ad;
                case -62: goto L_0x00ad;
                case -61: goto L_0x00ad;
                default: goto L_0x00a2;
            }
        L_0x00a2:
            switch(r7) {
                case -59: goto L_0x00ad;
                case -58: goto L_0x00ad;
                case -57: goto L_0x00ad;
                default: goto L_0x00a5;
            }
        L_0x00a5:
            switch(r7) {
                case -55: goto L_0x00ad;
                case -54: goto L_0x00ad;
                case -53: goto L_0x00ad;
                default: goto L_0x00a8;
            }
        L_0x00a8:
            switch(r7) {
                case -51: goto L_0x00ad;
                case -50: goto L_0x00ad;
                case -49: goto L_0x00ad;
                default: goto L_0x00ab;
            }
        L_0x00ab:
            goto L_0x0199
        L_0x00ad:
            r1.eyd3OXAZgV(r14)
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r7 = r0.mAttributes
            r7 = r7[r2]
            if (r2 == r11) goto L_0x00b9
            java.lang.String r10 = "ImageLength"
            goto L_0x00bb
        L_0x00b9:
            java.lang.String r10 = "ThumbnailImageLength"
        L_0x00bb:
            int r12 = r23.readUnsignedShort()
            long r12 = (long) r12
            java.nio.ByteOrder r14 = r0.mExifByteOrder
            oOOO0O0O.o000ooO.eyd3OXAZgV r12 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.HISPj7KHQ7(r12, r14)
            r7.put(r10, r12)
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r7 = r0.mAttributes
            r7 = r7[r2]
            if (r2 == r11) goto L_0x00d2
            java.lang.String r10 = "ImageWidth"
            goto L_0x00d4
        L_0x00d2:
            java.lang.String r10 = "ThumbnailImageWidth"
        L_0x00d4:
            int r11 = r23.readUnsignedShort()
            long r11 = (long) r11
            java.nio.ByteOrder r13 = r0.mExifByteOrder
            oOOO0O0O.o000ooO.eyd3OXAZgV r11 = oOOO0O0O.o000ooO.C1805eyd3OXAZgV.HISPj7KHQ7(r11, r13)
            r7.put(r10, r11)
            int r10 = r9 + -7
            goto L_0x0199
        L_0x00e6:
            byte[] r7 = new byte[r10]
            int r9 = r1.read(r7)
            if (r9 != r10) goto L_0x0117
            java.lang.String r9 = "UserComment"
            java.lang.String r10 = r0.Wja3o2vx62(r9)
            if (r10 != 0) goto L_0x0114
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r10 = r0.mAttributes
            r10 = r10[r14]
            java.lang.String r11 = new java.lang.String
            java.nio.charset.Charset r12 = SJowARcXwM
            r11.<init>(r7, r12)
            java.lang.String r7 = "\u0000"
            java.lang.String r7 = r11.concat(r7)
            byte[] r7 = r7.getBytes(r12)
            oOOO0O0O.o000ooO.eyd3OXAZgV r11 = new oOOO0O0O.o000ooO.eyd3OXAZgV
            int r12 = r7.length
            r11.<init>(r3, r12, r7)
            r10.put(r9, r11)
        L_0x0114:
            r10 = r13
            goto L_0x0199
        L_0x0117:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Invalid exif"
            r1.<init>(r2)
            throw r1
        L_0x011f:
            byte[] r7 = new byte[r10]
            r1.readFully(r7)
            int r9 = r5 + r10
            byte[] r11 = OyIbF7L6XB
            if (r11 != 0) goto L_0x012b
            goto L_0x0139
        L_0x012b:
            int r12 = r11.length
            if (r10 >= r12) goto L_0x012f
            goto L_0x0139
        L_0x012f:
            r12 = r13
        L_0x0130:
            int r15 = r11.length
            if (r12 >= r15) goto L_0x0181
            byte r15 = r7[r12]
            byte r3 = r11[r12]
            if (r15 == r3) goto L_0x017b
        L_0x0139:
            byte[] r3 = IDENTIFIER_XMP_APP1
            if (r3 != 0) goto L_0x013e
            goto L_0x0197
        L_0x013e:
            int r11 = r3.length
            if (r10 >= r11) goto L_0x0142
            goto L_0x0197
        L_0x0142:
            r11 = r13
        L_0x0143:
            int r12 = r3.length
            if (r11 >= r12) goto L_0x0150
            byte r12 = r7[r11]
            byte r15 = r3[r11]
            if (r12 == r15) goto L_0x014d
            goto L_0x0197
        L_0x014d:
            int r11 = r11 + 1
            goto L_0x0143
        L_0x0150:
            int r11 = r3.length
            int r5 = r5 + r11
            int r3 = r3.length
            byte[] r3 = java.util.Arrays.copyOfRange(r7, r3, r10)
            java.lang.String r7 = "Xmp"
            java.lang.String r10 = r0.Wja3o2vx62(r7)
            if (r10 != 0) goto L_0x0197
            java.util.HashMap<java.lang.String, oOOO0O0O.o000ooO.eyd3OXAZgV>[] r10 = r0.mAttributes
            r10 = r10[r13]
            oOOO0O0O.o000ooO.eyd3OXAZgV r11 = new oOOO0O0O.o000ooO.eyd3OXAZgV
            int r12 = r3.length
            long r13 = (long) r5
            r20 = 1
            r16 = r11
            r17 = r13
            r19 = r3
            r21 = r12
            r16.<init>(r17, r19, r20, r21)
            r10.put(r7, r11)
            r3 = 1
            r0.mXmpIsFromSeparateMarker = r3
            goto L_0x0197
        L_0x017b:
            r3 = r14
            int r12 = r12 + 1
            r3 = 2
            r13 = 0
            goto L_0x0130
        L_0x0181:
            int r3 = r11.length
            byte[] r3 = java.util.Arrays.copyOfRange(r7, r3, r10)
            int r5 = r24 + r5
            int r7 = r11.length
            int r5 = r5 + r7
            r0.mOffsetToExifData = r5
            r0.OooOO0O(r2, r3)
            oOOO0O0O.o000ooO.Wja3o2vx62 r5 = new oOOO0O0O.o000ooO.Wja3o2vx62
            r5.<init>((byte[]) r3)
            r0.OooOOO(r5)
        L_0x0197:
            r5 = r9
            r10 = 0
        L_0x0199:
            if (r10 < 0) goto L_0x01a2
            r1.eyd3OXAZgV(r10)
            int r5 = r5 + r10
            r3 = 2
            goto L_0x0035
        L_0x01a2:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r8)
            throw r1
        L_0x01a8:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r8)
            throw r1
        L_0x01ae:
            java.nio.ByteOrder r2 = r0.mExifByteOrder
            r1.Wja3o2vx62(r2)
            return
        L_0x01b4:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid marker:"
            r2.<init>(r3)
            r3 = r7 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OyIbF7L6XB(r3, r2)
            r1.<init>(r2)
            throw r1
        L_0x01c7:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r3 = r3 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OyIbF7L6XB(r3, r2)
            r1.<init>(r2)
            throw r1
        L_0x01d8:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r3 = r3 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OyIbF7L6XB(r3, r2)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO.C1804cWbN6pumKk.R7N8DF4OVS(oOOO0O0O.o000ooO.Wja3o2vx62, int, int):void");
    }

    public final void SJowARcXwM(C1801R7N8DF4OVS r7n8df4ovs) {
        int i;
        int i2;
        OooO0O0(r7n8df4ovs);
        C1805eyd3OXAZgV eyd3oxazgv = this.mAttributes[1].get("MakerNote");
        if (eyd3oxazgv != null) {
            C1801R7N8DF4OVS r7n8df4ovs2 = new C1801R7N8DF4OVS(eyd3oxazgv.DxDJysLV5r);
            r7n8df4ovs2.Wja3o2vx62(this.mExifByteOrder);
            byte[] bArr = ORF_MAKER_NOTE_HEADER_1;
            byte[] bArr2 = new byte[bArr.length];
            r7n8df4ovs2.readFully(bArr2);
            r7n8df4ovs2.seek(0);
            byte[] bArr3 = ORF_MAKER_NOTE_HEADER_2;
            byte[] bArr4 = new byte[bArr3.length];
            r7n8df4ovs2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                r7n8df4ovs2.seek(8);
            } else if (Arrays.equals(bArr4, bArr3)) {
                r7n8df4ovs2.seek(12);
            }
            OooOO0o(r7n8df4ovs2, 6);
            C1805eyd3OXAZgV eyd3oxazgv2 = this.mAttributes[7].get("PreviewImageStart");
            C1805eyd3OXAZgV eyd3oxazgv3 = this.mAttributes[7].get("PreviewImageLength");
            if (!(eyd3oxazgv2 == null || eyd3oxazgv3 == null)) {
                this.mAttributes[5].put("JPEGInterchangeFormat", eyd3oxazgv2);
                this.mAttributes[5].put("JPEGInterchangeFormatLength", eyd3oxazgv3);
            }
            C1805eyd3OXAZgV eyd3oxazgv4 = this.mAttributes[8].get("AspectFrame");
            if (eyd3oxazgv4 != null) {
                int[] iArr = (int[]) eyd3oxazgv4.cWbN6pumKk(this.mExifByteOrder);
                if (iArr == null || iArr.length != 4) {
                    Log.w(TAG, "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 > i4 && (i = iArr[3]) > (i2 = iArr[1])) {
                    int i5 = (i3 - i4) + 1;
                    int i6 = (i - i2) + 1;
                    if (i5 < i6) {
                        int i7 = i5 + i6;
                        i6 = i7 - i6;
                        i5 = i7 - i6;
                    }
                    C1805eyd3OXAZgV eyd3OXAZgV2 = C1805eyd3OXAZgV.eyd3OXAZgV(i5, this.mExifByteOrder);
                    C1805eyd3OXAZgV eyd3OXAZgV3 = C1805eyd3OXAZgV.eyd3OXAZgV(i6, this.mExifByteOrder);
                    this.mAttributes[0].put("ImageWidth", eyd3OXAZgV2);
                    this.mAttributes[0].put("ImageLength", eyd3OXAZgV3);
                }
            }
        }
    }

    public final String Wja3o2vx62(String str) {
        C1805eyd3OXAZgV DxDJysLV5r2 = DxDJysLV5r(str);
        if (DxDJysLV5r2 != null) {
            if (!sTagSetForCompatibility.contains(str)) {
                return DxDJysLV5r2.R7N8DF4OVS(this.mExifByteOrder);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = DxDJysLV5r2.HISPj7KHQ7;
                if (i == 5 || i == 10) {
                    C1796BsUTWEAMAI[] bsUTWEAMAIArr = (C1796BsUTWEAMAI[]) DxDJysLV5r2.cWbN6pumKk(this.mExifByteOrder);
                    if (bsUTWEAMAIArr == null || bsUTWEAMAIArr.length != 3) {
                        Log.w(TAG, "Invalid GPS Timestamp array. array=" + Arrays.toString(bsUTWEAMAIArr));
                        return null;
                    }
                    C1796BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAIArr[0];
                    Integer valueOf = Integer.valueOf((int) (((float) bsUTWEAMAI.HISPj7KHQ7) / ((float) bsUTWEAMAI.Wja3o2vx62)));
                    C1796BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAIArr[1];
                    Integer valueOf2 = Integer.valueOf((int) (((float) bsUTWEAMAI2.HISPj7KHQ7) / ((float) bsUTWEAMAI2.Wja3o2vx62)));
                    C1796BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAIArr[2];
                    return String.format("%02d:%02d:%02d", new Object[]{valueOf, valueOf2, Integer.valueOf((int) (((float) bsUTWEAMAI3.HISPj7KHQ7) / ((float) bsUTWEAMAI3.Wja3o2vx62)))});
                }
                C2371HISPj7KHQ7.OooOOo0(i, "GPS Timestamp format is not rational. format=", TAG);
                return null;
            }
            try {
                return Double.toString(DxDJysLV5r2.DxDJysLV5r(this.mExifByteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0157, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00bf, code lost:
        if (r8 == null) goto L_0x00c2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0131 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b8 A[Catch:{ all -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00fa A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x00fc A[SYNTHETIC, Splitter:B:88:0x00fc] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int cWbN6pumKk(java.io.BufferedInputStream r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = 5000(0x1388, float:7.006E-42)
            r0.mark(r2)
            byte[] r3 = new byte[r2]
            r0.read(r3)
            r18.reset()
            r4 = 0
            r0 = r4
        L_0x0013:
            byte[] r5 = eyd3OXAZgV
            int r6 = r5.length
            r7 = 4
            if (r0 >= r6) goto L_0x0189
            byte r6 = r3[r0]
            byte r5 = r5[r0]
            if (r6 == r5) goto L_0x0185
            java.lang.String r0 = "FUJIFILMCCD-RAW"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.defaultCharset()
            byte[] r0 = r0.getBytes(r5)
            r5 = r4
        L_0x002a:
            int r6 = r0.length
            if (r5 >= r6) goto L_0x0182
            byte r6 = r3[r5]
            byte r8 = r0[r5]
            if (r6 == r8) goto L_0x017e
            oOOO0O0O.o000ooO.Wja3o2vx62 r8 = new oOOO0O0O.o000ooO.Wja3o2vx62     // Catch:{ Exception -> 0x00b2, all -> 0x00ae }
            r8.<init>((byte[]) r3)     // Catch:{ Exception -> 0x00b2, all -> 0x00ae }
            int r0 = r8.readInt()     // Catch:{ Exception -> 0x0066 }
            long r9 = (long) r0     // Catch:{ Exception -> 0x0066 }
            byte[] r0 = new byte[r7]     // Catch:{ Exception -> 0x0066 }
            r8.read(r0)     // Catch:{ Exception -> 0x0066 }
            byte[] r11 = HEIF_TYPE_FTYP     // Catch:{ Exception -> 0x0066 }
            boolean r0 = java.util.Arrays.equals(r0, r11)     // Catch:{ Exception -> 0x0066 }
            if (r0 != 0) goto L_0x004f
        L_0x004a:
            r8.close()
            goto L_0x00c2
        L_0x004f:
            r11 = 1
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            r13 = 8
            if (r0 != 0) goto L_0x0068
            long r9 = r8.readLong()     // Catch:{ Exception -> 0x0066 }
            r15 = 16
            int r0 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r0 >= 0) goto L_0x0069
            goto L_0x004a
        L_0x0062:
            r0 = move-exception
            r6 = r8
            goto L_0x0178
        L_0x0066:
            r0 = move-exception
            goto L_0x00b4
        L_0x0068:
            r15 = r13
        L_0x0069:
            long r5 = (long) r2     // Catch:{ Exception -> 0x0066 }
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x006f
            r9 = r5
        L_0x006f:
            long r9 = r9 - r15
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x0075
            goto L_0x004a
        L_0x0075:
            byte[] r0 = new byte[r7]     // Catch:{ Exception -> 0x0066 }
            r5 = 0
            r2 = r4
            r13 = r2
        L_0x007b:
            r14 = 4
            long r14 = r9 / r14
            int r14 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r14 >= 0) goto L_0x004a
            int r14 = r8.read(r0)     // Catch:{ Exception -> 0x0066 }
            if (r14 == r7) goto L_0x008a
            goto L_0x004a
        L_0x008a:
            int r14 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r14 != 0) goto L_0x008f
            goto L_0x00ac
        L_0x008f:
            byte[] r14 = HEIF_BRAND_MIF1     // Catch:{ Exception -> 0x0066 }
            boolean r14 = java.util.Arrays.equals(r0, r14)     // Catch:{ Exception -> 0x0066 }
            if (r14 == 0) goto L_0x0099
            r2 = 1
            goto L_0x00a2
        L_0x0099:
            byte[] r14 = HEIF_BRAND_HEIC     // Catch:{ Exception -> 0x0066 }
            boolean r14 = java.util.Arrays.equals(r0, r14)     // Catch:{ Exception -> 0x0066 }
            if (r14 == 0) goto L_0x00a2
            r13 = 1
        L_0x00a2:
            if (r2 == 0) goto L_0x00ac
            if (r13 == 0) goto L_0x00ac
            r8.close()
            r0 = 12
            return r0
        L_0x00ac:
            long r5 = r5 + r11
            goto L_0x007b
        L_0x00ae:
            r0 = move-exception
            r6 = 0
            goto L_0x0178
        L_0x00b2:
            r0 = move-exception
            r8 = 0
        L_0x00b4:
            boolean r2 = DEBUG     // Catch:{ all -> 0x0062 }
            if (r2 == 0) goto L_0x00bf
            java.lang.String r2 = "ExifInterface"
            java.lang.String r5 = "Exception parsing HEIF file type box."
            android.util.Log.d(r2, r5, r0)     // Catch:{ all -> 0x0062 }
        L_0x00bf:
            if (r8 == 0) goto L_0x00c2
            goto L_0x004a
        L_0x00c2:
            oOOO0O0O.o000ooO.Wja3o2vx62 r2 = new oOOO0O0O.o000ooO.Wja3o2vx62     // Catch:{ Exception -> 0x00ea, all -> 0x00e7 }
            r2.<init>((byte[]) r3)     // Catch:{ Exception -> 0x00ea, all -> 0x00e7 }
            java.nio.ByteOrder r0 = OooOO0(r2)     // Catch:{ Exception -> 0x00f2, all -> 0x00e4 }
            r1.mExifByteOrder = r0     // Catch:{ Exception -> 0x00f2, all -> 0x00e4 }
            r2.Wja3o2vx62(r0)     // Catch:{ Exception -> 0x00f2, all -> 0x00e4 }
            short r0 = r2.readShort()     // Catch:{ Exception -> 0x00f2, all -> 0x00e4 }
            r5 = 20306(0x4f52, float:2.8455E-41)
            if (r0 == r5) goto L_0x00df
            r5 = 21330(0x5352, float:2.989E-41)
            if (r0 != r5) goto L_0x00dd
            goto L_0x00df
        L_0x00dd:
            r0 = r4
            goto L_0x00e0
        L_0x00df:
            r0 = 1
        L_0x00e0:
            r2.close()
            goto L_0x00f8
        L_0x00e4:
            r0 = move-exception
            r6 = r2
            goto L_0x00ec
        L_0x00e7:
            r0 = move-exception
            r6 = 0
            goto L_0x00ec
        L_0x00ea:
            r2 = 0
            goto L_0x00f2
        L_0x00ec:
            if (r6 == 0) goto L_0x00f1
            r6.close()
        L_0x00f1:
            throw r0
        L_0x00f2:
            if (r2 == 0) goto L_0x00f7
            r2.close()
        L_0x00f7:
            r0 = r4
        L_0x00f8:
            if (r0 == 0) goto L_0x00fc
            r0 = 7
            return r0
        L_0x00fc:
            oOOO0O0O.o000ooO.Wja3o2vx62 r2 = new oOOO0O0O.o000ooO.Wja3o2vx62     // Catch:{ Exception -> 0x0121, all -> 0x011e }
            r2.<init>((byte[]) r3)     // Catch:{ Exception -> 0x0121, all -> 0x011e }
            java.nio.ByteOrder r0 = OooOO0(r2)     // Catch:{ Exception -> 0x011c, all -> 0x0119 }
            r1.mExifByteOrder = r0     // Catch:{ Exception -> 0x011c, all -> 0x0119 }
            r2.Wja3o2vx62(r0)     // Catch:{ Exception -> 0x011c, all -> 0x0119 }
            short r0 = r2.readShort()     // Catch:{ Exception -> 0x011c, all -> 0x0119 }
            r5 = 85
            if (r0 != r5) goto L_0x0114
            r0 = 1
            goto L_0x0115
        L_0x0114:
            r0 = r4
        L_0x0115:
            r2.close()
            goto L_0x012f
        L_0x0119:
            r0 = move-exception
            r6 = r2
            goto L_0x0123
        L_0x011c:
            r6 = r2
            goto L_0x0129
        L_0x011e:
            r0 = move-exception
            r6 = 0
            goto L_0x0123
        L_0x0121:
            r6 = 0
            goto L_0x0129
        L_0x0123:
            if (r6 == 0) goto L_0x0128
            r6.close()
        L_0x0128:
            throw r0
        L_0x0129:
            if (r6 == 0) goto L_0x012e
            r6.close()
        L_0x012e:
            r0 = r4
        L_0x012f:
            if (r0 == 0) goto L_0x0134
            r0 = 10
            return r0
        L_0x0134:
            r0 = r4
        L_0x0135:
            byte[] r2 = PNG_SIGNATURE
            int r5 = r2.length
            if (r0 >= r5) goto L_0x0145
            byte r5 = r3[r0]
            byte r2 = r2[r0]
            if (r5 == r2) goto L_0x0142
            r0 = r4
            goto L_0x0146
        L_0x0142:
            int r0 = r0 + 1
            goto L_0x0135
        L_0x0145:
            r0 = 1
        L_0x0146:
            if (r0 == 0) goto L_0x014b
            r0 = 13
            return r0
        L_0x014b:
            r0 = r4
        L_0x014c:
            byte[] r2 = WEBP_SIGNATURE_1
            int r5 = r2.length
            if (r0 >= r5) goto L_0x015c
            byte r5 = r3[r0]
            byte r2 = r2[r0]
            if (r5 == r2) goto L_0x0159
        L_0x0157:
            r5 = r4
            goto L_0x0172
        L_0x0159:
            int r0 = r0 + 1
            goto L_0x014c
        L_0x015c:
            r0 = r4
        L_0x015d:
            byte[] r2 = WEBP_SIGNATURE_2
            int r5 = r2.length
            if (r0 >= r5) goto L_0x0171
            byte[] r5 = WEBP_SIGNATURE_1
            int r5 = r5.length
            int r5 = r5 + r0
            int r5 = r5 + r7
            byte r5 = r3[r5]
            byte r2 = r2[r0]
            if (r5 == r2) goto L_0x016e
            goto L_0x0157
        L_0x016e:
            int r0 = r0 + 1
            goto L_0x015d
        L_0x0171:
            r5 = 1
        L_0x0172:
            if (r5 == 0) goto L_0x0177
            r0 = 14
            return r0
        L_0x0177:
            return r4
        L_0x0178:
            if (r6 == 0) goto L_0x017d
            r6.close()
        L_0x017d:
            throw r0
        L_0x017e:
            int r5 = r5 + 1
            goto L_0x002a
        L_0x0182:
            r0 = 9
            return r0
        L_0x0185:
            int r0 = r0 + 1
            goto L_0x0013
        L_0x0189:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO.C1804cWbN6pumKk.cWbN6pumKk(java.io.BufferedInputStream):int");
    }

    public final int eyd3OXAZgV() {
        C1805eyd3OXAZgV DxDJysLV5r2 = DxDJysLV5r("Orientation");
        if (DxDJysLV5r2 == null) {
            return 1;
        }
        try {
            return DxDJysLV5r2.BsUTWEAMAI(this.mExifByteOrder);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }
}
