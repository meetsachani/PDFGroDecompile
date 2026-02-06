package oOOO0O0O.OooO0o0;

import android.content.res.AssetManager;
import android.util.Log;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class BsUTWEAMAI {
    private static final C0400eyd3OXAZgV A;
    private static final C0400eyd3OXAZgV B;
    public static final int[] BsUTWEAMAI = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    private static final HashMap<Integer, C0400eyd3OXAZgV>[] C = new HashMap[10];
    private static final HashMap<String, C0400eyd3OXAZgV>[] D = new HashMap[10];
    public static final String[] DxDJysLV5r = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};
    private static final HashSet<String> E = new HashSet<>(Arrays.asList(new String[]{"FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"}));
    private static final HashMap<Integer, Integer> F = new HashMap<>();
    public static final int[] HISPj7KHQ7 = {8, 8, 8};
    public static final byte[] OyIbF7L6XB;
    public static final byte[] R7N8DF4OVS = {65, 83, 67, 73, 73, 0, 0, 0};
    public static final Charset SJowARcXwM;
    public static final int[] Wja3o2vx62 = {8};
    private static final Pattern X = Pattern.compile(".*[1-9].*");
    private static final Pattern Y = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
    public static final C0400eyd3OXAZgV[][] cWbN6pumKk;
    public static final byte[] eyd3OXAZgV = {-1, -40, -1};
    private static final List<Integer> k = Arrays.asList(new Integer[]{1, 6, 3, 8});
    private static final List<Integer> l = Arrays.asList(new Integer[]{2, 7, 4, 5});
    private static final byte[] m = {79, 76, 89, 77, 80, 0};
    private static final byte[] n = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static SimpleDateFormat o;
    private static final C0400eyd3OXAZgV[] p;
    private static final C0400eyd3OXAZgV[] q;
    private static final C0400eyd3OXAZgV[] r;
    private static final C0400eyd3OXAZgV[] s;
    private static final C0400eyd3OXAZgV[] t;
    private static final C0400eyd3OXAZgV u = new C0400eyd3OXAZgV("StripOffsets", 273, 3);
    private static final C0400eyd3OXAZgV[] v;
    private static final C0400eyd3OXAZgV[] w;
    private static final C0400eyd3OXAZgV[] x;
    private static final C0400eyd3OXAZgV[] y;
    private static final C0400eyd3OXAZgV[] z;
    private final String G = null;
    private final AssetManager.AssetInputStream H = null;
    private int I;
    private final HashMap<String, C0399Wja3o2vx62>[] J;
    private Set<Integer> K;
    private ByteOrder L = ByteOrder.BIG_ENDIAN;
    private boolean M;
    private int N;
    private int O;
    private byte[] P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private boolean W;

    static {
        C0400eyd3OXAZgV eyd3oxazgv = r0;
        C0400eyd3OXAZgV eyd3oxazgv2 = new C0400eyd3OXAZgV("NewSubfileType", 254, 4);
        C0400eyd3OXAZgV eyd3oxazgv3 = r0;
        C0400eyd3OXAZgV eyd3oxazgv4 = new C0400eyd3OXAZgV("SubfileType", 255, 4);
        C0400eyd3OXAZgV eyd3oxazgv5 = r0;
        C0400eyd3OXAZgV eyd3oxazgv6 = new C0400eyd3OXAZgV("ImageWidth", 256);
        C0400eyd3OXAZgV eyd3oxazgv7 = r0;
        C0400eyd3OXAZgV eyd3oxazgv8 = new C0400eyd3OXAZgV("ImageLength", 257);
        C0400eyd3OXAZgV eyd3oxazgv9 = r0;
        C0400eyd3OXAZgV eyd3oxazgv10 = new C0400eyd3OXAZgV("BitsPerSample", 258, 3);
        C0400eyd3OXAZgV eyd3oxazgv11 = r0;
        C0400eyd3OXAZgV eyd3oxazgv12 = new C0400eyd3OXAZgV("Compression", 259, 3);
        C0400eyd3OXAZgV eyd3oxazgv13 = r0;
        C0400eyd3OXAZgV eyd3oxazgv14 = new C0400eyd3OXAZgV("PhotometricInterpretation", 262, 3);
        C0400eyd3OXAZgV eyd3oxazgv15 = r0;
        C0400eyd3OXAZgV eyd3oxazgv16 = new C0400eyd3OXAZgV("ImageDescription", 270, 2);
        C0400eyd3OXAZgV eyd3oxazgv17 = r0;
        C0400eyd3OXAZgV eyd3oxazgv18 = new C0400eyd3OXAZgV("Make", 271, 2);
        C0400eyd3OXAZgV eyd3oxazgv19 = r0;
        C0400eyd3OXAZgV eyd3oxazgv20 = new C0400eyd3OXAZgV("Model", 272, 2);
        C0400eyd3OXAZgV eyd3oxazgv21 = r0;
        C0400eyd3OXAZgV eyd3oxazgv22 = new C0400eyd3OXAZgV("StripOffsets", 273);
        C0400eyd3OXAZgV eyd3oxazgv23 = r0;
        C0400eyd3OXAZgV eyd3oxazgv24 = new C0400eyd3OXAZgV("Orientation", 274, 3);
        C0400eyd3OXAZgV eyd3oxazgv25 = r0;
        C0400eyd3OXAZgV eyd3oxazgv26 = new C0400eyd3OXAZgV("SamplesPerPixel", 277, 3);
        C0400eyd3OXAZgV eyd3oxazgv27 = r0;
        C0400eyd3OXAZgV eyd3oxazgv28 = new C0400eyd3OXAZgV("RowsPerStrip", 278);
        C0400eyd3OXAZgV eyd3oxazgv29 = r0;
        C0400eyd3OXAZgV eyd3oxazgv30 = new C0400eyd3OXAZgV("StripByteCounts", 279);
        C0400eyd3OXAZgV eyd3oxazgv31 = r0;
        C0400eyd3OXAZgV eyd3oxazgv32 = new C0400eyd3OXAZgV("XResolution", 282, 5);
        C0400eyd3OXAZgV eyd3oxazgv33 = r0;
        C0400eyd3OXAZgV eyd3oxazgv34 = new C0400eyd3OXAZgV("YResolution", 283, 5);
        C0400eyd3OXAZgV eyd3oxazgv35 = r0;
        C0400eyd3OXAZgV eyd3oxazgv36 = new C0400eyd3OXAZgV("PlanarConfiguration", 284, 3);
        C0400eyd3OXAZgV eyd3oxazgv37 = r0;
        C0400eyd3OXAZgV eyd3oxazgv38 = new C0400eyd3OXAZgV("ResolutionUnit", 296, 3);
        C0400eyd3OXAZgV eyd3oxazgv39 = r0;
        C0400eyd3OXAZgV eyd3oxazgv40 = new C0400eyd3OXAZgV("TransferFunction", Sdk$SDKError.Reason.MRAID_ERROR_VALUE, 3);
        C0400eyd3OXAZgV eyd3oxazgv41 = r0;
        C0400eyd3OXAZgV eyd3oxazgv42 = new C0400eyd3OXAZgV("Software", Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2);
        C0400eyd3OXAZgV eyd3oxazgv43 = r0;
        C0400eyd3OXAZgV eyd3oxazgv44 = new C0400eyd3OXAZgV("DateTime", 306, 2);
        C0400eyd3OXAZgV eyd3oxazgv45 = r0;
        C0400eyd3OXAZgV eyd3oxazgv46 = new C0400eyd3OXAZgV("Artist", Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2);
        C0400eyd3OXAZgV eyd3oxazgv47 = r0;
        C0400eyd3OXAZgV eyd3oxazgv48 = new C0400eyd3OXAZgV("WhitePoint", Sdk$SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5);
        C0400eyd3OXAZgV eyd3oxazgv49 = r0;
        C0400eyd3OXAZgV eyd3oxazgv50 = new C0400eyd3OXAZgV("PrimaryChromaticities", Sdk$SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5);
        C0400eyd3OXAZgV eyd3oxazgv51 = r0;
        C0400eyd3OXAZgV eyd3oxazgv52 = new C0400eyd3OXAZgV("SubIFDPointer", 330, 4);
        C0400eyd3OXAZgV eyd3oxazgv53 = r0;
        C0400eyd3OXAZgV eyd3oxazgv54 = new C0400eyd3OXAZgV("JPEGInterchangeFormat", 513, 4);
        C0400eyd3OXAZgV eyd3oxazgv55 = r0;
        C0400eyd3OXAZgV eyd3oxazgv56 = new C0400eyd3OXAZgV("JPEGInterchangeFormatLength", 514, 4);
        C0400eyd3OXAZgV eyd3oxazgv57 = r0;
        C0400eyd3OXAZgV eyd3oxazgv58 = new C0400eyd3OXAZgV("YCbCrCoefficients", 529, 5);
        C0400eyd3OXAZgV eyd3oxazgv59 = r0;
        C0400eyd3OXAZgV eyd3oxazgv60 = new C0400eyd3OXAZgV("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3);
        C0400eyd3OXAZgV eyd3oxazgv61 = r0;
        C0400eyd3OXAZgV eyd3oxazgv62 = new C0400eyd3OXAZgV("YCbCrPositioning", 531, 3);
        C0400eyd3OXAZgV eyd3oxazgv63 = r0;
        C0400eyd3OXAZgV eyd3oxazgv64 = new C0400eyd3OXAZgV("ReferenceBlackWhite", 532, 5);
        C0400eyd3OXAZgV eyd3oxazgv65 = r0;
        C0400eyd3OXAZgV eyd3oxazgv66 = new C0400eyd3OXAZgV("Copyright", 33432, 2);
        C0400eyd3OXAZgV eyd3oxazgv67 = r0;
        C0400eyd3OXAZgV eyd3oxazgv68 = new C0400eyd3OXAZgV("ExifIFDPointer", 34665, 4);
        C0400eyd3OXAZgV eyd3oxazgv69 = r0;
        C0400eyd3OXAZgV eyd3oxazgv70 = new C0400eyd3OXAZgV("GPSInfoIFDPointer", 34853, 4);
        C0400eyd3OXAZgV eyd3oxazgv71 = r0;
        C0400eyd3OXAZgV eyd3oxazgv72 = new C0400eyd3OXAZgV("SensorTopBorder", 4, 4);
        C0400eyd3OXAZgV eyd3oxazgv73 = r0;
        C0400eyd3OXAZgV eyd3oxazgv74 = new C0400eyd3OXAZgV("SensorLeftBorder", 5, 4);
        C0400eyd3OXAZgV eyd3oxazgv75 = r0;
        C0400eyd3OXAZgV eyd3oxazgv76 = new C0400eyd3OXAZgV("SensorBottomBorder", 6, 4);
        C0400eyd3OXAZgV eyd3oxazgv77 = r0;
        C0400eyd3OXAZgV eyd3oxazgv78 = new C0400eyd3OXAZgV("SensorRightBorder", 7, 4);
        C0400eyd3OXAZgV eyd3oxazgv79 = r0;
        C0400eyd3OXAZgV eyd3oxazgv80 = new C0400eyd3OXAZgV("ISO", 23, 3);
        C0400eyd3OXAZgV eyd3oxazgv81 = r0;
        C0400eyd3OXAZgV eyd3oxazgv82 = new C0400eyd3OXAZgV("JpgFromRaw", 46, 7);
        C0400eyd3OXAZgV[] eyd3oxazgvArr = {eyd3oxazgv, eyd3oxazgv3, eyd3oxazgv5, eyd3oxazgv7, eyd3oxazgv9, eyd3oxazgv11, eyd3oxazgv13, eyd3oxazgv15, eyd3oxazgv17, eyd3oxazgv19, eyd3oxazgv21, eyd3oxazgv23, eyd3oxazgv25, eyd3oxazgv27, eyd3oxazgv29, eyd3oxazgv31, eyd3oxazgv33, eyd3oxazgv35, eyd3oxazgv37, eyd3oxazgv39, eyd3oxazgv41, eyd3oxazgv43, eyd3oxazgv45, eyd3oxazgv47, eyd3oxazgv49, eyd3oxazgv51, eyd3oxazgv53, eyd3oxazgv55, eyd3oxazgv57, eyd3oxazgv59, eyd3oxazgv61, eyd3oxazgv63, eyd3oxazgv65, eyd3oxazgv67, eyd3oxazgv69, eyd3oxazgv71, eyd3oxazgv73, eyd3oxazgv75, eyd3oxazgv77, eyd3oxazgv79, eyd3oxazgv81};
        p = eyd3oxazgvArr;
        C0400eyd3OXAZgV eyd3oxazgv83 = r0;
        C0400eyd3OXAZgV eyd3oxazgv84 = new C0400eyd3OXAZgV("ExposureTime", 33434, 5);
        C0400eyd3OXAZgV eyd3oxazgv85 = r0;
        C0400eyd3OXAZgV eyd3oxazgv86 = new C0400eyd3OXAZgV("FNumber", 33437, 5);
        C0400eyd3OXAZgV eyd3oxazgv87 = r0;
        C0400eyd3OXAZgV eyd3oxazgv88 = new C0400eyd3OXAZgV("ExposureProgram", 34850, 3);
        C0400eyd3OXAZgV eyd3oxazgv89 = r0;
        C0400eyd3OXAZgV eyd3oxazgv90 = new C0400eyd3OXAZgV("SpectralSensitivity", 34852, 2);
        C0400eyd3OXAZgV eyd3oxazgv91 = r0;
        C0400eyd3OXAZgV eyd3oxazgv92 = new C0400eyd3OXAZgV("PhotographicSensitivity", 34855, 3);
        C0400eyd3OXAZgV eyd3oxazgv93 = r0;
        C0400eyd3OXAZgV eyd3oxazgv94 = new C0400eyd3OXAZgV("OECF", 34856, 7);
        C0400eyd3OXAZgV eyd3oxazgv95 = r0;
        C0400eyd3OXAZgV eyd3oxazgv96 = new C0400eyd3OXAZgV("ExifVersion", 36864, 2);
        C0400eyd3OXAZgV eyd3oxazgv97 = r0;
        C0400eyd3OXAZgV eyd3oxazgv98 = new C0400eyd3OXAZgV("DateTimeOriginal", 36867, 2);
        C0400eyd3OXAZgV eyd3oxazgv99 = r0;
        C0400eyd3OXAZgV eyd3oxazgv100 = new C0400eyd3OXAZgV("DateTimeDigitized", 36868, 2);
        C0400eyd3OXAZgV eyd3oxazgv101 = r0;
        C0400eyd3OXAZgV eyd3oxazgv102 = new C0400eyd3OXAZgV("ComponentsConfiguration", 37121, 7);
        C0400eyd3OXAZgV eyd3oxazgv103 = r0;
        C0400eyd3OXAZgV eyd3oxazgv104 = new C0400eyd3OXAZgV("CompressedBitsPerPixel", 37122, 5);
        C0400eyd3OXAZgV eyd3oxazgv105 = r0;
        C0400eyd3OXAZgV eyd3oxazgv106 = new C0400eyd3OXAZgV("ShutterSpeedValue", 37377, 10);
        C0400eyd3OXAZgV eyd3oxazgv107 = r0;
        C0400eyd3OXAZgV eyd3oxazgv108 = new C0400eyd3OXAZgV("ApertureValue", 37378, 5);
        C0400eyd3OXAZgV eyd3oxazgv109 = r0;
        C0400eyd3OXAZgV eyd3oxazgv110 = new C0400eyd3OXAZgV("BrightnessValue", 37379, 10);
        C0400eyd3OXAZgV eyd3oxazgv111 = r0;
        C0400eyd3OXAZgV eyd3oxazgv112 = new C0400eyd3OXAZgV("ExposureBiasValue", 37380, 10);
        C0400eyd3OXAZgV eyd3oxazgv113 = r0;
        C0400eyd3OXAZgV eyd3oxazgv114 = new C0400eyd3OXAZgV("MaxApertureValue", 37381, 5);
        C0400eyd3OXAZgV eyd3oxazgv115 = r0;
        C0400eyd3OXAZgV eyd3oxazgv116 = new C0400eyd3OXAZgV("SubjectDistance", 37382, 5);
        C0400eyd3OXAZgV eyd3oxazgv117 = r0;
        C0400eyd3OXAZgV eyd3oxazgv118 = new C0400eyd3OXAZgV("MeteringMode", 37383, 3);
        C0400eyd3OXAZgV eyd3oxazgv119 = r0;
        C0400eyd3OXAZgV eyd3oxazgv120 = new C0400eyd3OXAZgV("LightSource", 37384, 3);
        C0400eyd3OXAZgV eyd3oxazgv121 = r0;
        C0400eyd3OXAZgV eyd3oxazgv122 = new C0400eyd3OXAZgV("Flash", 37385, 3);
        C0400eyd3OXAZgV eyd3oxazgv123 = r0;
        C0400eyd3OXAZgV eyd3oxazgv124 = new C0400eyd3OXAZgV("FocalLength", 37386, 5);
        C0400eyd3OXAZgV eyd3oxazgv125 = r0;
        C0400eyd3OXAZgV eyd3oxazgv126 = new C0400eyd3OXAZgV("SubjectArea", 37396, 3);
        C0400eyd3OXAZgV eyd3oxazgv127 = r0;
        C0400eyd3OXAZgV eyd3oxazgv128 = new C0400eyd3OXAZgV("MakerNote", 37500, 7);
        C0400eyd3OXAZgV eyd3oxazgv129 = r0;
        C0400eyd3OXAZgV eyd3oxazgv130 = new C0400eyd3OXAZgV("UserComment", 37510, 7);
        C0400eyd3OXAZgV eyd3oxazgv131 = r0;
        C0400eyd3OXAZgV eyd3oxazgv132 = new C0400eyd3OXAZgV("SubSecTime", 37520, 2);
        C0400eyd3OXAZgV eyd3oxazgv133 = r0;
        C0400eyd3OXAZgV eyd3oxazgv134 = new C0400eyd3OXAZgV("SubSecTimeOriginal", 37521, 2);
        C0400eyd3OXAZgV eyd3oxazgv135 = r0;
        C0400eyd3OXAZgV eyd3oxazgv136 = new C0400eyd3OXAZgV("SubSecTimeDigitized", 37522, 2);
        C0400eyd3OXAZgV eyd3oxazgv137 = r0;
        C0400eyd3OXAZgV eyd3oxazgv138 = new C0400eyd3OXAZgV("FlashpixVersion", 40960, 7);
        C0400eyd3OXAZgV eyd3oxazgv139 = r0;
        C0400eyd3OXAZgV eyd3oxazgv140 = new C0400eyd3OXAZgV("ColorSpace", 40961, 3);
        C0400eyd3OXAZgV eyd3oxazgv141 = r0;
        C0400eyd3OXAZgV eyd3oxazgv142 = new C0400eyd3OXAZgV("PixelXDimension", 40962);
        C0400eyd3OXAZgV eyd3oxazgv143 = r0;
        C0400eyd3OXAZgV eyd3oxazgv144 = new C0400eyd3OXAZgV("PixelYDimension", 40963);
        C0400eyd3OXAZgV eyd3oxazgv145 = r0;
        C0400eyd3OXAZgV eyd3oxazgv146 = new C0400eyd3OXAZgV("RelatedSoundFile", 40964, 2);
        C0400eyd3OXAZgV eyd3oxazgv147 = r0;
        C0400eyd3OXAZgV eyd3oxazgv148 = new C0400eyd3OXAZgV("InteroperabilityIFDPointer", 40965, 4);
        C0400eyd3OXAZgV eyd3oxazgv149 = r0;
        C0400eyd3OXAZgV eyd3oxazgv150 = new C0400eyd3OXAZgV("FlashEnergy", 41483, 5);
        C0400eyd3OXAZgV eyd3oxazgv151 = r0;
        C0400eyd3OXAZgV eyd3oxazgv152 = new C0400eyd3OXAZgV("SpatialFrequencyResponse", 41484, 7);
        C0400eyd3OXAZgV eyd3oxazgv153 = r0;
        C0400eyd3OXAZgV eyd3oxazgv154 = new C0400eyd3OXAZgV("FocalPlaneXResolution", 41486, 5);
        C0400eyd3OXAZgV eyd3oxazgv155 = r0;
        C0400eyd3OXAZgV eyd3oxazgv156 = new C0400eyd3OXAZgV("FocalPlaneYResolution", 41487, 5);
        C0400eyd3OXAZgV eyd3oxazgv157 = r0;
        C0400eyd3OXAZgV eyd3oxazgv158 = new C0400eyd3OXAZgV("FocalPlaneResolutionUnit", 41488, 3);
        C0400eyd3OXAZgV eyd3oxazgv159 = r0;
        C0400eyd3OXAZgV eyd3oxazgv160 = new C0400eyd3OXAZgV("SubjectLocation", 41492, 3);
        C0400eyd3OXAZgV eyd3oxazgv161 = r0;
        C0400eyd3OXAZgV eyd3oxazgv162 = new C0400eyd3OXAZgV("ExposureIndex", 41493, 5);
        C0400eyd3OXAZgV eyd3oxazgv163 = r0;
        C0400eyd3OXAZgV eyd3oxazgv164 = new C0400eyd3OXAZgV("SensingMethod", 41495, 3);
        C0400eyd3OXAZgV eyd3oxazgv165 = r0;
        C0400eyd3OXAZgV eyd3oxazgv166 = new C0400eyd3OXAZgV("FileSource", 41728, 7);
        C0400eyd3OXAZgV eyd3oxazgv167 = r0;
        C0400eyd3OXAZgV eyd3oxazgv168 = new C0400eyd3OXAZgV("SceneType", 41729, 7);
        C0400eyd3OXAZgV eyd3oxazgv169 = r0;
        C0400eyd3OXAZgV eyd3oxazgv170 = new C0400eyd3OXAZgV("CFAPattern", 41730, 7);
        C0400eyd3OXAZgV eyd3oxazgv171 = r0;
        C0400eyd3OXAZgV eyd3oxazgv172 = new C0400eyd3OXAZgV("CustomRendered", 41985, 3);
        C0400eyd3OXAZgV eyd3oxazgv173 = r0;
        C0400eyd3OXAZgV eyd3oxazgv174 = new C0400eyd3OXAZgV("ExposureMode", 41986, 3);
        C0400eyd3OXAZgV eyd3oxazgv175 = r0;
        C0400eyd3OXAZgV eyd3oxazgv176 = new C0400eyd3OXAZgV("WhiteBalance", 41987, 3);
        C0400eyd3OXAZgV eyd3oxazgv177 = r0;
        C0400eyd3OXAZgV eyd3oxazgv178 = new C0400eyd3OXAZgV("DigitalZoomRatio", 41988, 5);
        C0400eyd3OXAZgV eyd3oxazgv179 = r0;
        C0400eyd3OXAZgV eyd3oxazgv180 = new C0400eyd3OXAZgV("FocalLengthIn35mmFilm", 41989, 3);
        C0400eyd3OXAZgV eyd3oxazgv181 = r0;
        C0400eyd3OXAZgV eyd3oxazgv182 = new C0400eyd3OXAZgV("SceneCaptureType", 41990, 3);
        C0400eyd3OXAZgV eyd3oxazgv183 = r0;
        C0400eyd3OXAZgV eyd3oxazgv184 = new C0400eyd3OXAZgV("GainControl", 41991, 3);
        C0400eyd3OXAZgV eyd3oxazgv185 = r0;
        C0400eyd3OXAZgV eyd3oxazgv186 = new C0400eyd3OXAZgV("Contrast", 41992, 3);
        C0400eyd3OXAZgV eyd3oxazgv187 = r0;
        C0400eyd3OXAZgV eyd3oxazgv188 = new C0400eyd3OXAZgV("Saturation", 41993, 3);
        C0400eyd3OXAZgV eyd3oxazgv189 = r0;
        C0400eyd3OXAZgV eyd3oxazgv190 = new C0400eyd3OXAZgV("Sharpness", 41994, 3);
        C0400eyd3OXAZgV eyd3oxazgv191 = r0;
        C0400eyd3OXAZgV eyd3oxazgv192 = new C0400eyd3OXAZgV("DeviceSettingDescription", 41995, 7);
        C0400eyd3OXAZgV eyd3oxazgv193 = r0;
        C0400eyd3OXAZgV eyd3oxazgv194 = new C0400eyd3OXAZgV("SubjectDistanceRange", 41996, 3);
        C0400eyd3OXAZgV eyd3oxazgv195 = r0;
        C0400eyd3OXAZgV eyd3oxazgv196 = new C0400eyd3OXAZgV("ImageUniqueID", 42016, 2);
        C0400eyd3OXAZgV eyd3oxazgv197 = r0;
        C0400eyd3OXAZgV eyd3oxazgv198 = new C0400eyd3OXAZgV("DNGVersion", 50706, 1);
        C0400eyd3OXAZgV eyd3oxazgv199 = r0;
        C0400eyd3OXAZgV eyd3oxazgv200 = new C0400eyd3OXAZgV("DefaultCropSize", 50720);
        C0400eyd3OXAZgV[] eyd3oxazgvArr2 = {eyd3oxazgv83, eyd3oxazgv85, eyd3oxazgv87, eyd3oxazgv89, eyd3oxazgv91, eyd3oxazgv93, eyd3oxazgv95, eyd3oxazgv97, eyd3oxazgv99, eyd3oxazgv101, eyd3oxazgv103, eyd3oxazgv105, eyd3oxazgv107, eyd3oxazgv109, eyd3oxazgv111, eyd3oxazgv113, eyd3oxazgv115, eyd3oxazgv117, eyd3oxazgv119, eyd3oxazgv121, eyd3oxazgv123, eyd3oxazgv125, eyd3oxazgv127, eyd3oxazgv129, eyd3oxazgv131, eyd3oxazgv133, eyd3oxazgv135, eyd3oxazgv137, eyd3oxazgv139, eyd3oxazgv141, eyd3oxazgv143, eyd3oxazgv145, eyd3oxazgv147, eyd3oxazgv149, eyd3oxazgv151, eyd3oxazgv153, eyd3oxazgv155, eyd3oxazgv157, eyd3oxazgv159, eyd3oxazgv161, eyd3oxazgv163, eyd3oxazgv165, eyd3oxazgv167, eyd3oxazgv169, eyd3oxazgv171, eyd3oxazgv173, eyd3oxazgv175, eyd3oxazgv177, eyd3oxazgv179, eyd3oxazgv181, eyd3oxazgv183, eyd3oxazgv185, eyd3oxazgv187, eyd3oxazgv189, eyd3oxazgv191, eyd3oxazgv193, eyd3oxazgv195, eyd3oxazgv197, eyd3oxazgv199};
        q = eyd3oxazgvArr2;
        C0400eyd3OXAZgV eyd3oxazgv201 = r0;
        C0400eyd3OXAZgV eyd3oxazgv202 = new C0400eyd3OXAZgV("GPSVersionID", 0, 1);
        C0400eyd3OXAZgV eyd3oxazgv203 = r0;
        C0400eyd3OXAZgV eyd3oxazgv204 = new C0400eyd3OXAZgV("GPSLatitudeRef", 1, 2);
        C0400eyd3OXAZgV eyd3oxazgv205 = r0;
        C0400eyd3OXAZgV eyd3oxazgv206 = new C0400eyd3OXAZgV("GPSLatitude", 2, 5);
        C0400eyd3OXAZgV eyd3oxazgv207 = r0;
        C0400eyd3OXAZgV eyd3oxazgv208 = new C0400eyd3OXAZgV("GPSLongitudeRef", 3, 2);
        C0400eyd3OXAZgV eyd3oxazgv209 = r0;
        C0400eyd3OXAZgV eyd3oxazgv210 = new C0400eyd3OXAZgV("GPSLongitude", 4, 5);
        C0400eyd3OXAZgV eyd3oxazgv211 = r0;
        C0400eyd3OXAZgV eyd3oxazgv212 = new C0400eyd3OXAZgV("GPSAltitudeRef", 5, 1);
        C0400eyd3OXAZgV eyd3oxazgv213 = r0;
        C0400eyd3OXAZgV eyd3oxazgv214 = new C0400eyd3OXAZgV("GPSAltitude", 6, 5);
        C0400eyd3OXAZgV eyd3oxazgv215 = r0;
        C0400eyd3OXAZgV eyd3oxazgv216 = new C0400eyd3OXAZgV("GPSTimeStamp", 7, 5);
        C0400eyd3OXAZgV eyd3oxazgv217 = r0;
        C0400eyd3OXAZgV eyd3oxazgv218 = new C0400eyd3OXAZgV("GPSSatellites", 8, 2);
        C0400eyd3OXAZgV eyd3oxazgv219 = r0;
        C0400eyd3OXAZgV eyd3oxazgv220 = new C0400eyd3OXAZgV("GPSStatus", 9, 2);
        C0400eyd3OXAZgV eyd3oxazgv221 = r0;
        C0400eyd3OXAZgV eyd3oxazgv222 = new C0400eyd3OXAZgV("GPSMeasureMode", 10, 2);
        C0400eyd3OXAZgV eyd3oxazgv223 = r0;
        C0400eyd3OXAZgV eyd3oxazgv224 = new C0400eyd3OXAZgV("GPSDOP", 11, 5);
        C0400eyd3OXAZgV eyd3oxazgv225 = r0;
        C0400eyd3OXAZgV eyd3oxazgv226 = new C0400eyd3OXAZgV("GPSSpeedRef", 12, 2);
        C0400eyd3OXAZgV eyd3oxazgv227 = r0;
        C0400eyd3OXAZgV eyd3oxazgv228 = new C0400eyd3OXAZgV("GPSSpeed", 13, 5);
        C0400eyd3OXAZgV eyd3oxazgv229 = r0;
        C0400eyd3OXAZgV eyd3oxazgv230 = new C0400eyd3OXAZgV("GPSTrackRef", 14, 2);
        C0400eyd3OXAZgV eyd3oxazgv231 = r0;
        C0400eyd3OXAZgV eyd3oxazgv232 = new C0400eyd3OXAZgV("GPSTrack", 15, 5);
        C0400eyd3OXAZgV eyd3oxazgv233 = r0;
        C0400eyd3OXAZgV eyd3oxazgv234 = new C0400eyd3OXAZgV("GPSImgDirectionRef", 16, 2);
        C0400eyd3OXAZgV eyd3oxazgv235 = r0;
        C0400eyd3OXAZgV eyd3oxazgv236 = new C0400eyd3OXAZgV("GPSImgDirection", 17, 5);
        C0400eyd3OXAZgV eyd3oxazgv237 = r0;
        C0400eyd3OXAZgV eyd3oxazgv238 = new C0400eyd3OXAZgV("GPSMapDatum", 18, 2);
        C0400eyd3OXAZgV eyd3oxazgv239 = r0;
        C0400eyd3OXAZgV eyd3oxazgv240 = new C0400eyd3OXAZgV("GPSDestLatitudeRef", 19, 2);
        C0400eyd3OXAZgV eyd3oxazgv241 = r0;
        C0400eyd3OXAZgV eyd3oxazgv242 = new C0400eyd3OXAZgV("GPSDestLatitude", 20, 5);
        C0400eyd3OXAZgV eyd3oxazgv243 = r0;
        C0400eyd3OXAZgV eyd3oxazgv244 = new C0400eyd3OXAZgV("GPSDestLongitudeRef", 21, 2);
        C0400eyd3OXAZgV eyd3oxazgv245 = r0;
        C0400eyd3OXAZgV eyd3oxazgv246 = new C0400eyd3OXAZgV("GPSDestLongitude", 22, 5);
        C0400eyd3OXAZgV eyd3oxazgv247 = r0;
        C0400eyd3OXAZgV eyd3oxazgv248 = new C0400eyd3OXAZgV("GPSDestBearingRef", 23, 2);
        C0400eyd3OXAZgV eyd3oxazgv249 = r0;
        C0400eyd3OXAZgV eyd3oxazgv250 = new C0400eyd3OXAZgV("GPSDestBearing", 24, 5);
        C0400eyd3OXAZgV eyd3oxazgv251 = r0;
        C0400eyd3OXAZgV eyd3oxazgv252 = new C0400eyd3OXAZgV("GPSDestDistanceRef", 25, 2);
        C0400eyd3OXAZgV eyd3oxazgv253 = r0;
        C0400eyd3OXAZgV eyd3oxazgv254 = new C0400eyd3OXAZgV("GPSDestDistance", 26, 5);
        C0400eyd3OXAZgV eyd3oxazgv255 = r0;
        C0400eyd3OXAZgV eyd3oxazgv256 = new C0400eyd3OXAZgV("GPSProcessingMethod", 27, 7);
        C0400eyd3OXAZgV eyd3oxazgv257 = r0;
        C0400eyd3OXAZgV eyd3oxazgv258 = new C0400eyd3OXAZgV("GPSAreaInformation", 28, 7);
        C0400eyd3OXAZgV eyd3oxazgv259 = r0;
        C0400eyd3OXAZgV eyd3oxazgv260 = new C0400eyd3OXAZgV("GPSDateStamp", 29, 2);
        C0400eyd3OXAZgV eyd3oxazgv261 = r0;
        C0400eyd3OXAZgV eyd3oxazgv262 = new C0400eyd3OXAZgV("GPSDifferential", 30, 3);
        C0400eyd3OXAZgV[] eyd3oxazgvArr3 = {eyd3oxazgv201, eyd3oxazgv203, eyd3oxazgv205, eyd3oxazgv207, eyd3oxazgv209, eyd3oxazgv211, eyd3oxazgv213, eyd3oxazgv215, eyd3oxazgv217, eyd3oxazgv219, eyd3oxazgv221, eyd3oxazgv223, eyd3oxazgv225, eyd3oxazgv227, eyd3oxazgv229, eyd3oxazgv231, eyd3oxazgv233, eyd3oxazgv235, eyd3oxazgv237, eyd3oxazgv239, eyd3oxazgv241, eyd3oxazgv243, eyd3oxazgv245, eyd3oxazgv247, eyd3oxazgv249, eyd3oxazgv251, eyd3oxazgv253, eyd3oxazgv255, eyd3oxazgv257, eyd3oxazgv259, eyd3oxazgv261};
        r = eyd3oxazgvArr3;
        C0400eyd3OXAZgV[] eyd3oxazgvArr4 = {new C0400eyd3OXAZgV("InteroperabilityIndex", 1, 2)};
        s = eyd3oxazgvArr4;
        C0400eyd3OXAZgV eyd3oxazgv263 = r0;
        C0400eyd3OXAZgV eyd3oxazgv264 = new C0400eyd3OXAZgV("NewSubfileType", 254, 4);
        C0400eyd3OXAZgV eyd3oxazgv265 = r0;
        C0400eyd3OXAZgV eyd3oxazgv266 = new C0400eyd3OXAZgV("SubfileType", 255, 4);
        C0400eyd3OXAZgV eyd3oxazgv267 = r0;
        C0400eyd3OXAZgV eyd3oxazgv268 = new C0400eyd3OXAZgV("ThumbnailImageWidth", 256);
        C0400eyd3OXAZgV eyd3oxazgv269 = r0;
        C0400eyd3OXAZgV eyd3oxazgv270 = new C0400eyd3OXAZgV("ThumbnailImageLength", 257);
        C0400eyd3OXAZgV eyd3oxazgv271 = r0;
        C0400eyd3OXAZgV eyd3oxazgv272 = new C0400eyd3OXAZgV("BitsPerSample", 258, 3);
        C0400eyd3OXAZgV eyd3oxazgv273 = r0;
        C0400eyd3OXAZgV eyd3oxazgv274 = new C0400eyd3OXAZgV("Compression", 259, 3);
        C0400eyd3OXAZgV eyd3oxazgv275 = r0;
        C0400eyd3OXAZgV eyd3oxazgv276 = new C0400eyd3OXAZgV("PhotometricInterpretation", 262, 3);
        C0400eyd3OXAZgV eyd3oxazgv277 = r0;
        C0400eyd3OXAZgV eyd3oxazgv278 = new C0400eyd3OXAZgV("ImageDescription", 270, 2);
        C0400eyd3OXAZgV eyd3oxazgv279 = r0;
        C0400eyd3OXAZgV eyd3oxazgv280 = new C0400eyd3OXAZgV("Make", 271, 2);
        C0400eyd3OXAZgV eyd3oxazgv281 = r0;
        C0400eyd3OXAZgV eyd3oxazgv282 = new C0400eyd3OXAZgV("Model", 272, 2);
        C0400eyd3OXAZgV eyd3oxazgv283 = r0;
        C0400eyd3OXAZgV eyd3oxazgv284 = new C0400eyd3OXAZgV("StripOffsets", 273);
        C0400eyd3OXAZgV eyd3oxazgv285 = r0;
        C0400eyd3OXAZgV eyd3oxazgv286 = new C0400eyd3OXAZgV("Orientation", 274, 3);
        C0400eyd3OXAZgV eyd3oxazgv287 = r0;
        C0400eyd3OXAZgV eyd3oxazgv288 = new C0400eyd3OXAZgV("SamplesPerPixel", 277, 3);
        C0400eyd3OXAZgV eyd3oxazgv289 = r0;
        C0400eyd3OXAZgV eyd3oxazgv290 = new C0400eyd3OXAZgV("RowsPerStrip", 278);
        C0400eyd3OXAZgV eyd3oxazgv291 = r0;
        C0400eyd3OXAZgV eyd3oxazgv292 = new C0400eyd3OXAZgV("StripByteCounts", 279);
        C0400eyd3OXAZgV eyd3oxazgv293 = r0;
        C0400eyd3OXAZgV eyd3oxazgv294 = new C0400eyd3OXAZgV("XResolution", 282, 5);
        C0400eyd3OXAZgV eyd3oxazgv295 = r0;
        C0400eyd3OXAZgV eyd3oxazgv296 = new C0400eyd3OXAZgV("YResolution", 283, 5);
        C0400eyd3OXAZgV eyd3oxazgv297 = r0;
        C0400eyd3OXAZgV eyd3oxazgv298 = new C0400eyd3OXAZgV("PlanarConfiguration", 284, 3);
        C0400eyd3OXAZgV eyd3oxazgv299 = r0;
        C0400eyd3OXAZgV eyd3oxazgv300 = new C0400eyd3OXAZgV("ResolutionUnit", 296, 3);
        C0400eyd3OXAZgV eyd3oxazgv301 = r0;
        C0400eyd3OXAZgV eyd3oxazgv302 = new C0400eyd3OXAZgV("TransferFunction", Sdk$SDKError.Reason.MRAID_ERROR_VALUE, 3);
        C0400eyd3OXAZgV eyd3oxazgv303 = r0;
        C0400eyd3OXAZgV eyd3oxazgv304 = new C0400eyd3OXAZgV("Software", Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2);
        C0400eyd3OXAZgV eyd3oxazgv305 = r0;
        C0400eyd3OXAZgV eyd3oxazgv306 = new C0400eyd3OXAZgV("DateTime", 306, 2);
        C0400eyd3OXAZgV eyd3oxazgv307 = r0;
        C0400eyd3OXAZgV eyd3oxazgv308 = new C0400eyd3OXAZgV("Artist", Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2);
        C0400eyd3OXAZgV eyd3oxazgv309 = r0;
        C0400eyd3OXAZgV eyd3oxazgv310 = new C0400eyd3OXAZgV("WhitePoint", Sdk$SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5);
        C0400eyd3OXAZgV eyd3oxazgv311 = r0;
        C0400eyd3OXAZgV eyd3oxazgv312 = new C0400eyd3OXAZgV("PrimaryChromaticities", Sdk$SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5);
        C0400eyd3OXAZgV eyd3oxazgv313 = r0;
        String str = "SubIFDPointer";
        C0400eyd3OXAZgV eyd3oxazgv314 = new C0400eyd3OXAZgV(str, 330, 4);
        C0400eyd3OXAZgV eyd3oxazgv315 = r0;
        String str2 = "JPEGInterchangeFormat";
        C0400eyd3OXAZgV eyd3oxazgv316 = new C0400eyd3OXAZgV(str2, 513, 4);
        C0400eyd3OXAZgV eyd3oxazgv317 = r0;
        String str3 = "JPEGInterchangeFormatLength";
        C0400eyd3OXAZgV eyd3oxazgv318 = new C0400eyd3OXAZgV(str3, 514, 4);
        C0400eyd3OXAZgV eyd3oxazgv319 = r0;
        C0400eyd3OXAZgV eyd3oxazgv320 = new C0400eyd3OXAZgV("YCbCrCoefficients", 529, 5);
        C0400eyd3OXAZgV eyd3oxazgv321 = r0;
        C0400eyd3OXAZgV eyd3oxazgv322 = new C0400eyd3OXAZgV("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3);
        C0400eyd3OXAZgV eyd3oxazgv323 = r0;
        C0400eyd3OXAZgV eyd3oxazgv324 = new C0400eyd3OXAZgV("YCbCrPositioning", 531, 3);
        C0400eyd3OXAZgV eyd3oxazgv325 = r0;
        C0400eyd3OXAZgV eyd3oxazgv326 = new C0400eyd3OXAZgV("ReferenceBlackWhite", 532, 5);
        C0400eyd3OXAZgV eyd3oxazgv327 = r0;
        C0400eyd3OXAZgV eyd3oxazgv328 = new C0400eyd3OXAZgV("Copyright", 33432, 2);
        C0400eyd3OXAZgV eyd3oxazgv329 = r0;
        String str4 = "ExifIFDPointer";
        C0400eyd3OXAZgV eyd3oxazgv330 = new C0400eyd3OXAZgV(str4, 34665, 4);
        C0400eyd3OXAZgV eyd3oxazgv331 = r0;
        String str5 = "GPSInfoIFDPointer";
        C0400eyd3OXAZgV eyd3oxazgv332 = new C0400eyd3OXAZgV(str5, 34853, 4);
        C0400eyd3OXAZgV eyd3oxazgv333 = r0;
        C0400eyd3OXAZgV eyd3oxazgv334 = new C0400eyd3OXAZgV("DNGVersion", 50706, 1);
        C0400eyd3OXAZgV eyd3oxazgv335 = r0;
        C0400eyd3OXAZgV eyd3oxazgv336 = new C0400eyd3OXAZgV("DefaultCropSize", 50720);
        C0400eyd3OXAZgV[] eyd3oxazgvArr5 = {eyd3oxazgv263, eyd3oxazgv265, eyd3oxazgv267, eyd3oxazgv269, eyd3oxazgv271, eyd3oxazgv273, eyd3oxazgv275, eyd3oxazgv277, eyd3oxazgv279, eyd3oxazgv281, eyd3oxazgv283, eyd3oxazgv285, eyd3oxazgv287, eyd3oxazgv289, eyd3oxazgv291, eyd3oxazgv293, eyd3oxazgv295, eyd3oxazgv297, eyd3oxazgv299, eyd3oxazgv301, eyd3oxazgv303, eyd3oxazgv305, eyd3oxazgv307, eyd3oxazgv309, eyd3oxazgv311, eyd3oxazgv313, eyd3oxazgv315, eyd3oxazgv317, eyd3oxazgv319, eyd3oxazgv321, eyd3oxazgv323, eyd3oxazgv325, eyd3oxazgv327, eyd3oxazgv329, eyd3oxazgv331, eyd3oxazgv333, eyd3oxazgv335};
        t = eyd3oxazgvArr5;
        C0400eyd3OXAZgV[] eyd3oxazgvArr6 = {new C0400eyd3OXAZgV("ThumbnailImage", 256, 7), new C0400eyd3OXAZgV("CameraSettingsIFDPointer", 8224, 4), new C0400eyd3OXAZgV("ImageProcessingIFDPointer", 8256, 4)};
        v = eyd3oxazgvArr6;
        C0400eyd3OXAZgV[] eyd3oxazgvArr7 = {new C0400eyd3OXAZgV("PreviewImageStart", 257, 4), new C0400eyd3OXAZgV("PreviewImageLength", 258, 4)};
        w = eyd3oxazgvArr7;
        C0400eyd3OXAZgV[] eyd3oxazgvArr8 = {new C0400eyd3OXAZgV("AspectFrame", 4371, 3)};
        x = eyd3oxazgvArr8;
        C0400eyd3OXAZgV[] eyd3oxazgvArr9 = {new C0400eyd3OXAZgV("ColorSpace", 55, 3)};
        y = eyd3oxazgvArr9;
        cWbN6pumKk = new C0400eyd3OXAZgV[][]{eyd3oxazgvArr, eyd3oxazgvArr2, eyd3oxazgvArr3, eyd3oxazgvArr4, eyd3oxazgvArr5, eyd3oxazgvArr, eyd3oxazgvArr6, eyd3oxazgvArr7, eyd3oxazgvArr8, eyd3oxazgvArr9};
        z = new C0400eyd3OXAZgV[]{new C0400eyd3OXAZgV(str, 330, 4), new C0400eyd3OXAZgV(str4, 34665, 4), new C0400eyd3OXAZgV(str5, 34853, 4), new C0400eyd3OXAZgV("InteroperabilityIFDPointer", 40965, 4), new C0400eyd3OXAZgV("CameraSettingsIFDPointer", 8224, 1), new C0400eyd3OXAZgV("ImageProcessingIFDPointer", 8256, 1)};
        A = new C0400eyd3OXAZgV(str2, 513, 4);
        B = new C0400eyd3OXAZgV(str3, 514, 4);
        Charset forName = Charset.forName(C.ASCII_NAME);
        SJowARcXwM = forName;
        OyIbF7L6XB = "Exif\u0000\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        o = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C0400eyd3OXAZgV[][] eyd3oxazgvArr10 = cWbN6pumKk;
            if (i < eyd3oxazgvArr10.length) {
                C[i] = new HashMap<>();
                D[i] = new HashMap<>();
                for (C0400eyd3OXAZgV eyd3oxazgv337 : eyd3oxazgvArr10[i]) {
                    C[i].put(Integer.valueOf(eyd3oxazgv337.HISPj7KHQ7), eyd3oxazgv337);
                    D[i].put(eyd3oxazgv337.Wja3o2vx62, eyd3oxazgv337);
                }
                i++;
            } else {
                HashMap<Integer, Integer> hashMap = F;
                C0400eyd3OXAZgV[] eyd3oxazgvArr11 = z;
                hashMap.put(Integer.valueOf(eyd3oxazgvArr11[0].HISPj7KHQ7), 5);
                hashMap.put(Integer.valueOf(eyd3oxazgvArr11[1].HISPj7KHQ7), 1);
                hashMap.put(Integer.valueOf(eyd3oxazgvArr11[2].HISPj7KHQ7), 2);
                hashMap.put(Integer.valueOf(eyd3oxazgvArr11[3].HISPj7KHQ7), 3);
                hashMap.put(Integer.valueOf(eyd3oxazgvArr11[4].HISPj7KHQ7), 7);
                hashMap.put(Integer.valueOf(eyd3oxazgvArr11[5].HISPj7KHQ7), 8);
                return;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:16|17) */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r5.W = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0066, code lost:
        DxDJysLV5r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002c, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0060 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BsUTWEAMAI(com.artifex.solib.m r6) {
        /*
            r5 = this;
            r5.<init>()
            oOOO0O0O.OooO0o0.eyd3OXAZgV[][] r0 = cWbN6pumKk
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r5.J = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r2 = r0.length
            r1.<init>(r2)
            r5.K = r1
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r5.L = r1
            r1 = 0
            r5.G = r1
            r5.H = r1
            r1 = 0
            r2 = r1
        L_0x001d:
            int r3 = r0.length     // Catch:{ IOException -> 0x0060 }
            if (r2 >= r3) goto L_0x002e
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r3 = r5.J     // Catch:{ IOException -> 0x0060 }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ IOException -> 0x0060 }
            r4.<init>()     // Catch:{ IOException -> 0x0060 }
            r3[r2] = r4     // Catch:{ IOException -> 0x0060 }
            int r2 = r2 + 1
            goto L_0x001d
        L_0x002c:
            r6 = move-exception
            goto L_0x0066
        L_0x002e:
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x0060 }
            r2 = 5000(0x1388, float:7.006E-42)
            r0.<init>(r6, r2)     // Catch:{ IOException -> 0x0060 }
            int r6 = r5.Wja3o2vx62(r0)     // Catch:{ IOException -> 0x0060 }
            r5.I = r6     // Catch:{ IOException -> 0x0060 }
            oOOO0O0O.OooO0o0.HISPj7KHQ7 r6 = new oOOO0O0O.OooO0o0.HISPj7KHQ7     // Catch:{ IOException -> 0x0060 }
            r6.<init>((java.io.InputStream) r0)     // Catch:{ IOException -> 0x0060 }
            int r0 = r5.I     // Catch:{ IOException -> 0x0060 }
            switch(r0) {
                case 0: goto L_0x0056;
                case 1: goto L_0x0056;
                case 2: goto L_0x0056;
                case 3: goto L_0x0056;
                case 4: goto L_0x0052;
                case 5: goto L_0x0056;
                case 6: goto L_0x0056;
                case 7: goto L_0x004e;
                case 8: goto L_0x0056;
                case 9: goto L_0x004a;
                case 10: goto L_0x0046;
                case 11: goto L_0x0056;
                default: goto L_0x0045;
            }     // Catch:{ IOException -> 0x0060 }
        L_0x0045:
            goto L_0x0059
        L_0x0046:
            r5.OooO0o(r6)     // Catch:{ IOException -> 0x0060 }
            goto L_0x0059
        L_0x004a:
            r5.OooO0O0(r6)     // Catch:{ IOException -> 0x0060 }
            goto L_0x0059
        L_0x004e:
            r5.OooO0o0(r6)     // Catch:{ IOException -> 0x0060 }
            goto L_0x0059
        L_0x0052:
            r5.SJowARcXwM(r6, r1, r1)     // Catch:{ IOException -> 0x0060 }
            goto L_0x0059
        L_0x0056:
            r5.R7N8DF4OVS(r6)     // Catch:{ IOException -> 0x0060 }
        L_0x0059:
            r5.OooO(r6)     // Catch:{ IOException -> 0x0060 }
            r6 = 1
            r5.W = r6     // Catch:{ IOException -> 0x0060 }
            goto L_0x0062
        L_0x0060:
            r5.W = r1     // Catch:{ all -> 0x002c }
        L_0x0062:
            r5.DxDJysLV5r()
            return
        L_0x0066:
            r5.DxDJysLV5r()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO0o0.BsUTWEAMAI.<init>(com.artifex.solib.m):void");
    }

    public static ByteOrder OooO0oo(C0398HISPj7KHQ7 hISPj7KHQ7) {
        short readShort = hISPj7KHQ7.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    public static long[] OyIbF7L6XB(Serializable serializable) {
        if (serializable instanceof int[]) {
            int[] iArr = (int[]) serializable;
            long[] jArr = new long[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                jArr[i] = (long) iArr[i];
            }
            return jArr;
        } else if (serializable instanceof long[]) {
            return (long[]) serializable;
        } else {
            return null;
        }
    }

    public final void BsUTWEAMAI(int i, int i2) {
        if (!this.J[i].isEmpty() && !this.J[i2].isEmpty()) {
            C0399Wja3o2vx62 wja3o2vx62 = this.J[i].get("ImageLength");
            C0399Wja3o2vx62 wja3o2vx622 = this.J[i].get("ImageWidth");
            C0399Wja3o2vx62 wja3o2vx623 = this.J[i2].get("ImageLength");
            C0399Wja3o2vx62 wja3o2vx624 = this.J[i2].get("ImageWidth");
            if (wja3o2vx62 != null && wja3o2vx622 != null && wja3o2vx623 != null && wja3o2vx624 != null) {
                int R7N8DF4OVS2 = wja3o2vx62.R7N8DF4OVS(this.L);
                int R7N8DF4OVS3 = wja3o2vx622.R7N8DF4OVS(this.L);
                int R7N8DF4OVS4 = wja3o2vx623.R7N8DF4OVS(this.L);
                int R7N8DF4OVS5 = wja3o2vx624.R7N8DF4OVS(this.L);
                if (R7N8DF4OVS2 < R7N8DF4OVS4 && R7N8DF4OVS3 < R7N8DF4OVS5) {
                    HashMap<String, C0399Wja3o2vx62>[] hashMapArr = this.J;
                    HashMap<String, C0399Wja3o2vx62> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            }
        }
    }

    public final void DxDJysLV5r() {
        String eyd3OXAZgV2 = eyd3OXAZgV("DateTimeOriginal");
        if (eyd3OXAZgV2 != null && eyd3OXAZgV("DateTime") == null) {
            HashMap<String, C0399Wja3o2vx62> hashMap = this.J[0];
            byte[] bytes = eyd3OXAZgV2.concat("\u0000").getBytes(SJowARcXwM);
            hashMap.put("DateTime", new C0399Wja3o2vx62(2, bytes.length, bytes));
        }
        if (eyd3OXAZgV("ImageWidth") == null) {
            this.J[0].put("ImageWidth", C0399Wja3o2vx62.eyd3OXAZgV(0, this.L));
        }
        if (eyd3OXAZgV("ImageLength") == null) {
            this.J[0].put("ImageLength", C0399Wja3o2vx62.eyd3OXAZgV(0, this.L));
        }
        if (eyd3OXAZgV("Orientation") == null) {
            this.J[0].put("Orientation", C0399Wja3o2vx62.eyd3OXAZgV(0, this.L));
        }
        if (eyd3OXAZgV("LightSource") == null) {
            this.J[1].put("LightSource", C0399Wja3o2vx62.eyd3OXAZgV(0, this.L));
        }
    }

    public final int HISPj7KHQ7() {
        C0399Wja3o2vx62 OooO00o = OooO00o("Orientation");
        if (OooO00o == null) {
            return 1;
        }
        try {
            return OooO00o.R7N8DF4OVS(this.L);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final void OooO(C0398HISPj7KHQ7 hISPj7KHQ7) {
        int i;
        String str;
        C0399Wja3o2vx62 wja3o2vx62;
        HashMap<String, C0399Wja3o2vx62> hashMap = this.J[4];
        C0399Wja3o2vx62 wja3o2vx622 = hashMap.get("Compression");
        if (wja3o2vx622 != null) {
            int R7N8DF4OVS2 = wja3o2vx622.R7N8DF4OVS(this.L);
            this.Q = R7N8DF4OVS2;
            if (R7N8DF4OVS2 != 1) {
                if (R7N8DF4OVS2 != 6) {
                    if (R7N8DF4OVS2 != 7) {
                        return;
                    }
                }
            }
            C0399Wja3o2vx62 wja3o2vx623 = hashMap.get("BitsPerSample");
            if (wja3o2vx623 != null) {
                int[] iArr = (int[]) wja3o2vx623.HISPj7KHQ7(this.L);
                int[] iArr2 = HISPj7KHQ7;
                if (!Arrays.equals(iArr2, iArr)) {
                    if (this.I == 3 && (wja3o2vx62 = hashMap.get("PhotometricInterpretation")) != null) {
                        int R7N8DF4OVS3 = wja3o2vx62.R7N8DF4OVS(this.L);
                        if ((R7N8DF4OVS3 != 1 || !Arrays.equals(iArr, Wja3o2vx62)) && (R7N8DF4OVS3 != 6 || !Arrays.equals(iArr, iArr2))) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                C0399Wja3o2vx62 wja3o2vx624 = hashMap.get("StripOffsets");
                C0399Wja3o2vx62 wja3o2vx625 = hashMap.get("StripByteCounts");
                if (wja3o2vx624 != null && wja3o2vx625 != null) {
                    long[] OyIbF7L6XB2 = OyIbF7L6XB(wja3o2vx624.HISPj7KHQ7(this.L));
                    long[] OyIbF7L6XB3 = OyIbF7L6XB(wja3o2vx625.HISPj7KHQ7(this.L));
                    if (OyIbF7L6XB2 == null) {
                        str = "stripOffsets should not be null.";
                    } else if (OyIbF7L6XB3 == null) {
                        str = "stripByteCounts should not be null.";
                    } else {
                        long j = 0;
                        for (long j2 : OyIbF7L6XB3) {
                            j += j2;
                        }
                        int i2 = (int) j;
                        byte[] bArr = new byte[i2];
                        int i3 = 0;
                        int i4 = 0;
                        for (int i5 = 0; i5 < OyIbF7L6XB2.length; i5++) {
                            int i6 = (int) OyIbF7L6XB3[i5];
                            int i7 = ((int) OyIbF7L6XB2[i5]) - i3;
                            if (i7 < 0) {
                                Log.d("ExifInterface", "Invalid strip offset value");
                            }
                            hISPj7KHQ7.Wja3o2vx62((long) i7);
                            byte[] bArr2 = new byte[i6];
                            hISPj7KHQ7.read(bArr2);
                            i3 = i3 + i7 + i6;
                            System.arraycopy(bArr2, 0, bArr, i4, i6);
                            i4 += i6;
                        }
                        this.M = true;
                        this.P = bArr;
                        this.O = i2;
                        return;
                    }
                    Log.w("ExifInterface", str);
                    return;
                }
                return;
            }
            return;
        }
        this.Q = 6;
        C0399Wja3o2vx62 wja3o2vx626 = hashMap.get("JPEGInterchangeFormat");
        C0399Wja3o2vx62 wja3o2vx627 = hashMap.get("JPEGInterchangeFormatLength");
        if (wja3o2vx626 != null && wja3o2vx627 != null) {
            int R7N8DF4OVS4 = wja3o2vx626.R7N8DF4OVS(this.L);
            int min = Math.min(wja3o2vx627.R7N8DF4OVS(this.L), hISPj7KHQ7.available() - R7N8DF4OVS4);
            int i8 = this.I;
            if (i8 == 4 || i8 == 9 || i8 == 10) {
                i = this.R;
            } else {
                if (i8 == 7) {
                    i = this.S;
                }
                if (R7N8DF4OVS4 > 0 && min > 0) {
                    this.M = true;
                    this.N = R7N8DF4OVS4;
                    this.O = min;
                    if (this.G == null && this.H == null) {
                        byte[] bArr3 = new byte[min];
                        hISPj7KHQ7.Wja3o2vx62((long) R7N8DF4OVS4);
                        hISPj7KHQ7.readFully(bArr3);
                        this.P = bArr3;
                        return;
                    }
                    return;
                }
            }
            R7N8DF4OVS4 += i;
            if (R7N8DF4OVS4 > 0) {
            }
        }
    }

    public final C0399Wja3o2vx62 OooO00o(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < cWbN6pumKk.length; i++) {
            C0399Wja3o2vx62 wja3o2vx62 = this.J[i].get(str);
            if (wja3o2vx62 != null) {
                return wja3o2vx62;
            }
        }
        return null;
    }

    public final void OooO0O0(C0398HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        hISPj7KHQ7.read(bArr);
        hISPj7KHQ7.skipBytes(4);
        hISPj7KHQ7.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        SJowARcXwM(hISPj7KHQ7, i, 5);
        hISPj7KHQ7.Wja3o2vx62((long) i2);
        hISPj7KHQ7.eyd3OXAZgV(ByteOrder.BIG_ENDIAN);
        int readInt = hISPj7KHQ7.readInt();
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = hISPj7KHQ7.readUnsignedShort();
            int readUnsignedShort2 = hISPj7KHQ7.readUnsignedShort();
            if (readUnsignedShort == u.HISPj7KHQ7) {
                short readShort = hISPj7KHQ7.readShort();
                short readShort2 = hISPj7KHQ7.readShort();
                C0399Wja3o2vx62 Wja3o2vx622 = C0399Wja3o2vx62.Wja3o2vx62(readShort, this.L);
                C0399Wja3o2vx62 Wja3o2vx623 = C0399Wja3o2vx62.Wja3o2vx62(readShort2, this.L);
                this.J[0].put("ImageLength", Wja3o2vx622);
                this.J[0].put("ImageWidth", Wja3o2vx623);
                return;
            }
            hISPj7KHQ7.skipBytes(readUnsignedShort2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00f5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0OO(oOOO0O0O.OooO0o0.C0398HISPj7KHQ7 r24, int r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            java.util.Set<java.lang.Integer> r3 = r0.K
            int r4 = r1.o0000OO
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            int r3 = r1.o0000OO
            int r3 = r3 + 2
            int r4 = r1.o0000OO0
            if (r3 <= r4) goto L_0x001a
            return
        L_0x001a:
            short r3 = r24.readShort()
            int r5 = r1.o0000OO
            int r6 = r3 * 12
            int r6 = r6 + r5
            if (r6 > r4) goto L_0x02ef
            if (r3 > 0) goto L_0x0029
            goto L_0x02ef
        L_0x0029:
            r6 = 0
        L_0x002a:
            java.lang.String r9 = "ExifInterface"
            if (r6 >= r3) goto L_0x0295
            int r11 = r24.readUnsignedShort()
            int r12 = r24.readUnsignedShort()
            int r13 = r24.readInt()
            int r14 = r1.o0000OO
            long r14 = (long) r14
            r16 = 4
            long r14 = r14 + r16
            java.util.HashMap<java.lang.Integer, oOOO0O0O.OooO0o0.eyd3OXAZgV>[] r18 = C
            r5 = r18[r2]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r11)
            java.lang.Object r5 = r5.get(r7)
            oOOO0O0O.OooO0o0.eyd3OXAZgV r5 = (oOOO0O0O.OooO0o0.C0400eyd3OXAZgV) r5
            r7 = 7
            if (r5 != 0) goto L_0x005c
            java.lang.String r8 = "Skip the tag entry since tag number is not defined: "
            java.lang.String r8 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r11, r8)
            r19 = r3
            goto L_0x00ba
        L_0x005c:
            if (r12 <= 0) goto L_0x0063
            int[] r8 = BsUTWEAMAI
            int r10 = r8.length
            if (r12 < r10) goto L_0x006a
        L_0x0063:
            r19 = r3
            r3 = r6
            r20 = r11
            goto L_0x00e4
        L_0x006a:
            int r10 = r5.eyd3OXAZgV
            if (r10 == r7) goto L_0x0070
            if (r12 != r7) goto L_0x0073
        L_0x0070:
            r19 = r3
            goto L_0x0088
        L_0x0073:
            if (r10 == r12) goto L_0x0070
            int r7 = r5.DxDJysLV5r
            if (r7 != r12) goto L_0x007a
            goto L_0x0070
        L_0x007a:
            r19 = r3
            r3 = 4
            if (r10 == r3) goto L_0x0081
            if (r7 != r3) goto L_0x0083
        L_0x0081:
            r3 = 3
            goto L_0x0086
        L_0x0083:
            r3 = 9
            goto L_0x008a
        L_0x0086:
            if (r12 != r3) goto L_0x0083
        L_0x0088:
            r3 = 7
            goto L_0x00c1
        L_0x008a:
            if (r10 == r3) goto L_0x008e
            if (r7 != r3) goto L_0x0093
        L_0x008e:
            r3 = 8
            if (r12 != r3) goto L_0x0093
            goto L_0x0088
        L_0x0093:
            r3 = 12
            if (r10 == r3) goto L_0x0099
            if (r7 != r3) goto L_0x009e
        L_0x0099:
            r3 = 11
            if (r12 != r3) goto L_0x009e
            goto L_0x0088
        L_0x009e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "Skip the tag entry since data format ("
            r3.<init>(r7)
            java.lang.String[] r7 = DxDJysLV5r
            r7 = r7[r12]
            r3.append(r7)
            java.lang.String r7 = ") is unexpected for tag: "
            r3.append(r7)
            java.lang.String r7 = r5.Wja3o2vx62
            r3.append(r7)
            java.lang.String r8 = r3.toString()
        L_0x00ba:
            android.util.Log.w(r9, r8)
            r3 = r6
            r20 = r11
            goto L_0x00e9
        L_0x00c1:
            if (r12 != r3) goto L_0x00c6
            r3 = r6
            r12 = r10
            goto L_0x00c7
        L_0x00c6:
            r3 = r6
        L_0x00c7:
            long r6 = (long) r13
            r8 = r8[r12]
            r20 = r11
            long r10 = (long) r8
            long r6 = r6 * r10
            r10 = 0
            int r8 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r8 < 0) goto L_0x00de
            r10 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r8 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r8 <= 0) goto L_0x00dc
            goto L_0x00de
        L_0x00dc:
            r8 = 1
            goto L_0x00ec
        L_0x00de:
            java.lang.String r8 = "Skip the tag entry since the number of components is invalid: "
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOo0(r13, r8, r9)
            goto L_0x00eb
        L_0x00e4:
            java.lang.String r6 = "Skip the tag entry since data format is invalid: "
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOo0(r12, r6, r9)
        L_0x00e9:
            r6 = 0
        L_0x00eb:
            r8 = 0
        L_0x00ec:
            if (r8 != 0) goto L_0x00f5
            r1.Wja3o2vx62(r14)
            r16 = r3
            goto L_0x028c
        L_0x00f5:
            int r8 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            java.lang.String r10 = "Compression"
            if (r8 <= 0) goto L_0x018b
            int r8 = r24.readInt()
            int r11 = r0.I
            r16 = r3
            r3 = 7
            if (r11 != r3) goto L_0x015c
            java.lang.String r3 = r5.Wja3o2vx62
            java.lang.String r11 = "MakerNote"
            boolean r3 = r11.equals(r3)
            if (r3 == 0) goto L_0x0115
            r0.S = r8
        L_0x0112:
            r21 = r14
            goto L_0x016e
        L_0x0115:
            r3 = 6
            if (r2 != r3) goto L_0x0112
            java.lang.String r11 = "ThumbnailImage"
            java.lang.String r3 = r5.Wja3o2vx62
            boolean r3 = r11.equals(r3)
            if (r3 == 0) goto L_0x0112
            r0.T = r8
            r0.U = r13
            java.nio.ByteOrder r3 = r0.L
            r11 = 6
            oOOO0O0O.OooO0o0.Wja3o2vx62 r3 = oOOO0O0O.OooO0o0.C0399Wja3o2vx62.Wja3o2vx62(r11, r3)
            int r11 = r0.T
            r21 = r14
            long r14 = (long) r11
            java.nio.ByteOrder r11 = r0.L
            oOOO0O0O.OooO0o0.Wja3o2vx62 r11 = oOOO0O0O.OooO0o0.C0399Wja3o2vx62.eyd3OXAZgV(r14, r11)
            int r14 = r0.U
            long r14 = (long) r14
            java.nio.ByteOrder r2 = r0.L
            oOOO0O0O.OooO0o0.Wja3o2vx62 r2 = oOOO0O0O.OooO0o0.C0399Wja3o2vx62.eyd3OXAZgV(r14, r2)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r14 = r0.J
            r15 = 4
            r14 = r14[r15]
            r14.put(r10, r3)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r3 = r0.J
            r3 = r3[r15]
            java.lang.String r14 = "JPEGInterchangeFormat"
            r3.put(r14, r11)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r3 = r0.J
            r3 = r3[r15]
            java.lang.String r11 = "JPEGInterchangeFormatLength"
            r3.put(r11, r2)
            goto L_0x016e
        L_0x015c:
            r21 = r14
            r2 = 10
            if (r11 != r2) goto L_0x016e
            java.lang.String r2 = "JpgFromRaw"
            java.lang.String r3 = r5.Wja3o2vx62
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x016e
            r0.V = r8
        L_0x016e:
            long r2 = (long) r8
            long r14 = r2 + r6
            r17 = r10
            long r10 = (long) r4
            int r10 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r10 > 0) goto L_0x017c
            r1.Wja3o2vx62(r2)
            goto L_0x0191
        L_0x017c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Skip the tag entry since data offset is invalid: "
            r2.append(r3)
            r2.append(r8)
            goto L_0x021f
        L_0x018b:
            r16 = r3
            r17 = r10
            r21 = r14
        L_0x0191:
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r2 = F
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L_0x0227
            r3 = 3
            if (r12 == r3) goto L_0x01cc
            r3 = 4
            if (r12 == r3) goto L_0x01c0
            r3 = 8
            if (r12 == r3) goto L_0x01bb
            r3 = 9
            if (r12 == r3) goto L_0x01b6
            r3 = 13
            if (r12 == r3) goto L_0x01b6
            r5 = -1
        L_0x01b3:
            r7 = 0
            goto L_0x01d2
        L_0x01b6:
            int r3 = r24.readInt()
            goto L_0x01d0
        L_0x01bb:
            short r3 = r24.readShort()
            goto L_0x01d0
        L_0x01c0:
            int r3 = r24.readInt()
            long r5 = (long) r3
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            goto L_0x01b3
        L_0x01cc:
            int r3 = r24.readUnsignedShort()
        L_0x01d0:
            long r5 = (long) r3
            goto L_0x01b3
        L_0x01d2:
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 <= 0) goto L_0x0212
            long r7 = (long) r4
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L_0x0212
            java.util.Set<java.lang.Integer> r3 = r0.K
            int r7 = (int) r5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r3 = r3.contains(r7)
            if (r3 != 0) goto L_0x01f6
            r1.Wja3o2vx62(r5)
            int r2 = r2.intValue()
            r0.OooO0OO(r1, r2)
        L_0x01f2:
            r14 = r21
            goto L_0x0289
        L_0x01f6:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "Skip jump into the IFD since it has already been read: IfdType "
            r3.<init>(r7)
            r3.append(r2)
            java.lang.String r2 = " (at "
            r3.append(r2)
            r3.append(r5)
            java.lang.String r2 = ")"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            goto L_0x0223
        L_0x0212:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Skip jump into the IFD since its offset is invalid: "
            r2.append(r3)
            r2.append(r5)
        L_0x021f:
            java.lang.String r2 = r2.toString()
        L_0x0223:
            android.util.Log.w(r9, r2)
            goto L_0x01f2
        L_0x0227:
            int r2 = (int) r6
            byte[] r2 = new byte[r2]
            r1.readFully(r2)
            oOOO0O0O.OooO0o0.Wja3o2vx62 r3 = new oOOO0O0O.OooO0o0.Wja3o2vx62
            r3.<init>(r12, r13, r2)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r2 = r0.J
            r2 = r2[r25]
            java.lang.String r6 = r5.Wja3o2vx62
            r2.put(r6, r3)
            java.lang.String r2 = "DNGVersion"
            java.lang.String r5 = r5.Wja3o2vx62
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x0248
            r2 = 3
            r0.I = r2
        L_0x0248:
            java.lang.String r2 = "Make"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x025c
            java.lang.String r2 = "Model"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x0259
            goto L_0x025c
        L_0x0259:
            r2 = r17
            goto L_0x026b
        L_0x025c:
            java.nio.ByteOrder r2 = r0.L
            java.lang.String r2 = r3.cWbN6pumKk(r2)
            java.lang.String r6 = "PENTAX"
            boolean r2 = r2.contains(r6)
            if (r2 != 0) goto L_0x027c
            goto L_0x0259
        L_0x026b:
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x0280
            java.nio.ByteOrder r2 = r0.L
            int r2 = r3.R7N8DF4OVS(r2)
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r2 != r3) goto L_0x0280
        L_0x027c:
            r2 = 8
            r0.I = r2
        L_0x0280:
            int r2 = r1.o0000OO
            long r2 = (long) r2
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x028c
            goto L_0x01f2
        L_0x0289:
            r1.Wja3o2vx62(r14)
        L_0x028c:
            int r6 = r16 + 1
            short r6 = (short) r6
            r2 = r25
            r3 = r19
            goto L_0x002a
        L_0x0295:
            int r2 = r1.o0000OO
            r3 = 4
            int r2 = r2 + r3
            if (r2 > r4) goto L_0x02ef
            int r2 = r24.readInt()
            long r5 = (long) r2
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 <= 0) goto L_0x02db
            if (r2 >= r4) goto L_0x02db
            java.util.Set<java.lang.Integer> r3 = r0.K
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto L_0x02d3
            r1.Wja3o2vx62(r5)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r2 = r0.J
            r3 = 4
            r2 = r2[r3]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x02c4
            r10 = r3
            goto L_0x02cf
        L_0x02c4:
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r2 = r0.J
            r10 = 5
            r2 = r2[r10]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x02ef
        L_0x02cf:
            r0.OooO0OO(r1, r10)
            goto L_0x02ef
        L_0x02d3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Stop reading file since re-reading an IFD may cause an infinite loop: "
            goto L_0x02e2
        L_0x02db:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Stop reading file since a wrong offset may cause an infinite loop: "
        L_0x02e2:
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.w(r9, r1)
        L_0x02ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO0o0.BsUTWEAMAI.OooO0OO(oOOO0O0O.OooO0o0.HISPj7KHQ7, int):void");
    }

    public final boolean OooO0Oo(HashMap hashMap) {
        C0399Wja3o2vx62 wja3o2vx62 = (C0399Wja3o2vx62) hashMap.get("ImageLength");
        C0399Wja3o2vx62 wja3o2vx622 = (C0399Wja3o2vx62) hashMap.get("ImageWidth");
        if (wja3o2vx62 == null || wja3o2vx622 == null) {
            return false;
        }
        return wja3o2vx62.R7N8DF4OVS(this.L) <= 512 && wja3o2vx622.R7N8DF4OVS(this.L) <= 512;
    }

    public final void OooO0o(C0398HISPj7KHQ7 hISPj7KHQ7) {
        R7N8DF4OVS(hISPj7KHQ7);
        if (this.J[0].get("JpgFromRaw") != null) {
            SJowARcXwM(hISPj7KHQ7, this.V, 5);
        }
        C0399Wja3o2vx62 wja3o2vx62 = this.J[0].get("ISO");
        C0399Wja3o2vx62 wja3o2vx622 = this.J[1].get("PhotographicSensitivity");
        if (wja3o2vx62 != null && wja3o2vx622 == null) {
            this.J[1].put("PhotographicSensitivity", wja3o2vx62);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0o0(oOOO0O0O.OooO0o0.C0398HISPj7KHQ7 r6) {
        /*
            r5 = this;
            r5.R7N8DF4OVS(r6)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r6 = r5.J
            r0 = 1
            r6 = r6[r0]
            java.lang.String r1 = "MakerNote"
            java.lang.Object r6 = r6.get(r1)
            oOOO0O0O.OooO0o0.Wja3o2vx62 r6 = (oOOO0O0O.OooO0o0.C0399Wja3o2vx62) r6
            if (r6 == 0) goto L_0x00e9
            oOOO0O0O.OooO0o0.HISPj7KHQ7 r1 = new oOOO0O0O.OooO0o0.HISPj7KHQ7
            byte[] r6 = r6.eyd3OXAZgV
            r1.<init>((byte[]) r6)
            java.nio.ByteOrder r6 = r5.L
            r1.eyd3OXAZgV(r6)
            byte[] r6 = m
            int r2 = r6.length
            byte[] r2 = new byte[r2]
            r1.readFully(r2)
            r3 = 0
            r1.Wja3o2vx62(r3)
            byte[] r3 = n
            int r4 = r3.length
            byte[] r4 = new byte[r4]
            r1.readFully(r4)
            boolean r6 = java.util.Arrays.equals(r2, r6)
            if (r6 == 0) goto L_0x003c
            r2 = 8
            goto L_0x0044
        L_0x003c:
            boolean r6 = java.util.Arrays.equals(r4, r3)
            if (r6 == 0) goto L_0x0047
            r2 = 12
        L_0x0044:
            r1.Wja3o2vx62(r2)
        L_0x0047:
            r6 = 6
            r5.OooO0OO(r1, r6)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r6 = r5.J
            r1 = 7
            r6 = r6[r1]
            java.lang.String r2 = "PreviewImageStart"
            java.lang.Object r6 = r6.get(r2)
            oOOO0O0O.OooO0o0.Wja3o2vx62 r6 = (oOOO0O0O.OooO0o0.C0399Wja3o2vx62) r6
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r2 = r5.J
            r1 = r2[r1]
            java.lang.String r2 = "PreviewImageLength"
            java.lang.Object r1 = r1.get(r2)
            oOOO0O0O.OooO0o0.Wja3o2vx62 r1 = (oOOO0O0O.OooO0o0.C0399Wja3o2vx62) r1
            if (r6 == 0) goto L_0x007b
            if (r1 == 0) goto L_0x007b
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r2 = r5.J
            r3 = 5
            r2 = r2[r3]
            java.lang.String r4 = "JPEGInterchangeFormat"
            r2.put(r4, r6)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r6 = r5.J
            r6 = r6[r3]
            java.lang.String r2 = "JPEGInterchangeFormatLength"
            r6.put(r2, r1)
        L_0x007b:
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r6 = r5.J
            r1 = 8
            r6 = r6[r1]
            java.lang.String r1 = "AspectFrame"
            java.lang.Object r6 = r6.get(r1)
            oOOO0O0O.OooO0o0.Wja3o2vx62 r6 = (oOOO0O0O.OooO0o0.C0399Wja3o2vx62) r6
            if (r6 == 0) goto L_0x00e9
            java.nio.ByteOrder r1 = r5.L
            java.io.Serializable r6 = r6.HISPj7KHQ7(r1)
            int[] r6 = (int[]) r6
            if (r6 == 0) goto L_0x00d2
            int r1 = r6.length
            r2 = 4
            if (r1 == r2) goto L_0x009a
            goto L_0x00d2
        L_0x009a:
            r1 = 2
            r1 = r6[r1]
            r2 = 0
            r3 = r6[r2]
            if (r1 <= r3) goto L_0x00e9
            r4 = 3
            r4 = r6[r4]
            r6 = r6[r0]
            if (r4 <= r6) goto L_0x00e9
            int r1 = r1 - r3
            int r1 = r1 + r0
            int r4 = r4 - r6
            int r4 = r4 + r0
            if (r1 >= r4) goto L_0x00b3
            int r1 = r1 + r4
            int r4 = r1 - r4
            int r1 = r1 - r4
        L_0x00b3:
            java.nio.ByteOrder r6 = r5.L
            oOOO0O0O.OooO0o0.Wja3o2vx62 r6 = oOOO0O0O.OooO0o0.C0399Wja3o2vx62.Wja3o2vx62(r1, r6)
            java.nio.ByteOrder r0 = r5.L
            oOOO0O0O.OooO0o0.Wja3o2vx62 r0 = oOOO0O0O.OooO0o0.C0399Wja3o2vx62.Wja3o2vx62(r4, r0)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r1 = r5.J
            r1 = r1[r2]
            java.lang.String r3 = "ImageWidth"
            r1.put(r3, r6)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r6 = r5.J
            r6 = r6[r2]
            java.lang.String r1 = "ImageLength"
            r6.put(r1, r0)
            goto L_0x00e9
        L_0x00d2:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid aspect frame values. frame="
            r0.<init>(r1)
            java.lang.String r6 = java.util.Arrays.toString(r6)
            r0.append(r6)
            java.lang.String r6 = "ExifInterface"
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r6, r0)
        L_0x00e9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO0o0.BsUTWEAMAI.OooO0o0(oOOO0O0O.OooO0o0.HISPj7KHQ7):void");
    }

    public final void OooO0oO(C0398HISPj7KHQ7 hISPj7KHQ7, int i) {
        C0399Wja3o2vx62 wja3o2vx62;
        StringBuilder sb;
        String str;
        C0399Wja3o2vx62 wja3o2vx622;
        C0399Wja3o2vx62 wja3o2vx623;
        C0399Wja3o2vx62 wja3o2vx624 = this.J[i].get("DefaultCropSize");
        C0399Wja3o2vx62 wja3o2vx625 = this.J[i].get("SensorTopBorder");
        C0399Wja3o2vx62 wja3o2vx626 = this.J[i].get("SensorLeftBorder");
        C0399Wja3o2vx62 wja3o2vx627 = this.J[i].get("SensorBottomBorder");
        C0399Wja3o2vx62 wja3o2vx628 = this.J[i].get("SensorRightBorder");
        if (wja3o2vx624 != null) {
            if (wja3o2vx624.HISPj7KHQ7 == 5) {
                DxDJysLV5r[] dxDJysLV5rArr = (DxDJysLV5r[]) wja3o2vx624.HISPj7KHQ7(this.L);
                if (dxDJysLV5rArr == null || dxDJysLV5rArr.length != 2) {
                    sb = C2371HISPj7KHQ7.OooOO0O("Invalid crop size values. cropSize=");
                    str = Arrays.toString(dxDJysLV5rArr);
                    sb.append(str);
                    Log.w("ExifInterface", sb.toString());
                    return;
                }
                wja3o2vx623 = C0399Wja3o2vx62.DxDJysLV5r(dxDJysLV5rArr[0], this.L);
                wja3o2vx622 = C0399Wja3o2vx62.DxDJysLV5r(dxDJysLV5rArr[1], this.L);
            } else {
                int[] iArr = (int[]) wja3o2vx624.HISPj7KHQ7(this.L);
                if (iArr == null || iArr.length != 2) {
                    sb = C2371HISPj7KHQ7.OooOO0O("Invalid crop size values. cropSize=");
                    str = Arrays.toString(iArr);
                    sb.append(str);
                    Log.w("ExifInterface", sb.toString());
                    return;
                }
                wja3o2vx623 = C0399Wja3o2vx62.Wja3o2vx62(iArr[0], this.L);
                wja3o2vx622 = C0399Wja3o2vx62.Wja3o2vx62(iArr[1], this.L);
            }
            this.J[i].put("ImageWidth", wja3o2vx623);
            this.J[i].put("ImageLength", wja3o2vx622);
        } else if (wja3o2vx625 == null || wja3o2vx626 == null || wja3o2vx627 == null || wja3o2vx628 == null) {
            C0399Wja3o2vx62 wja3o2vx629 = this.J[i].get("ImageLength");
            C0399Wja3o2vx62 wja3o2vx6210 = this.J[i].get("ImageWidth");
            if ((wja3o2vx629 == null || wja3o2vx6210 == null) && (wja3o2vx62 = this.J[i].get("JPEGInterchangeFormat")) != null) {
                SJowARcXwM(hISPj7KHQ7, wja3o2vx62.R7N8DF4OVS(this.L), i);
            }
        } else {
            int R7N8DF4OVS2 = wja3o2vx625.R7N8DF4OVS(this.L);
            int R7N8DF4OVS3 = wja3o2vx627.R7N8DF4OVS(this.L);
            int R7N8DF4OVS4 = wja3o2vx628.R7N8DF4OVS(this.L);
            int R7N8DF4OVS5 = wja3o2vx626.R7N8DF4OVS(this.L);
            if (R7N8DF4OVS3 > R7N8DF4OVS2 && R7N8DF4OVS4 > R7N8DF4OVS5) {
                C0399Wja3o2vx62 Wja3o2vx622 = C0399Wja3o2vx62.Wja3o2vx62(R7N8DF4OVS3 - R7N8DF4OVS2, this.L);
                C0399Wja3o2vx62 Wja3o2vx623 = C0399Wja3o2vx62.Wja3o2vx62(R7N8DF4OVS4 - R7N8DF4OVS5, this.L);
                this.J[i].put("ImageLength", Wja3o2vx622);
                this.J[i].put("ImageWidth", Wja3o2vx623);
            }
        }
    }

    public final void R7N8DF4OVS(C0398HISPj7KHQ7 hISPj7KHQ7) {
        C0399Wja3o2vx62 wja3o2vx62;
        cWbN6pumKk(hISPj7KHQ7, hISPj7KHQ7.available());
        OooO0OO(hISPj7KHQ7, 0);
        OooO0oO(hISPj7KHQ7, 0);
        OooO0oO(hISPj7KHQ7, 5);
        OooO0oO(hISPj7KHQ7, 4);
        BsUTWEAMAI(0, 5);
        BsUTWEAMAI(0, 4);
        BsUTWEAMAI(5, 4);
        C0399Wja3o2vx62 wja3o2vx622 = this.J[1].get("PixelXDimension");
        C0399Wja3o2vx62 wja3o2vx623 = this.J[1].get("PixelYDimension");
        if (!(wja3o2vx622 == null || wja3o2vx623 == null)) {
            this.J[0].put("ImageWidth", wja3o2vx622);
            this.J[0].put("ImageLength", wja3o2vx623);
        }
        if (this.J[4].isEmpty() && OooO0Oo(this.J[5])) {
            HashMap<String, C0399Wja3o2vx62>[] hashMapArr = this.J;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!OooO0Oo(this.J[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        if (this.I == 8 && (wja3o2vx62 = this.J[1].get("MakerNote")) != null) {
            C0398HISPj7KHQ7 hISPj7KHQ72 = new C0398HISPj7KHQ7(wja3o2vx62.eyd3OXAZgV);
            hISPj7KHQ72.eyd3OXAZgV(this.L);
            hISPj7KHQ72.Wja3o2vx62(6);
            OooO0OO(hISPj7KHQ72, 9);
            C0399Wja3o2vx62 wja3o2vx624 = this.J[9].get("ColorSpace");
            if (wja3o2vx624 != null) {
                this.J[1].put("ColorSpace", wja3o2vx624);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0086 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x010a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(oOOO0O0O.OooO0o0.C0398HISPj7KHQ7 r10, int r11, int r12) {
        /*
            r9 = this;
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r10.eyd3OXAZgV(r0)
            long r0 = (long) r11
            r10.Wja3o2vx62(r0)
            byte r0 = r10.readByte()
            java.lang.String r1 = "Invalid marker: "
            r2 = -1
            if (r0 != r2) goto L_0x0160
            byte r3 = r10.readByte()
            r4 = -40
            if (r3 != r4) goto L_0x0148
            r0 = 2
            int r11 = r11 + r0
        L_0x001c:
            byte r1 = r10.readByte()
            if (r1 != r2) goto L_0x012e
            byte r1 = r10.readByte()
            r3 = -39
            if (r1 == r3) goto L_0x0128
            r3 = -38
            if (r1 != r3) goto L_0x0030
            goto L_0x0128
        L_0x0030:
            int r3 = r10.readUnsignedShort()
            int r4 = r3 + -2
            int r5 = r11 + 4
            java.lang.String r6 = "Invalid length"
            if (r4 < 0) goto L_0x0122
            r7 = -31
            java.lang.String r8 = "Invalid exif"
            if (r1 == r7) goto L_0x00c3
            r11 = -2
            r7 = 1
            if (r1 == r11) goto L_0x008e
            switch(r1) {
                case -64: goto L_0x0054;
                case -63: goto L_0x0054;
                case -62: goto L_0x0054;
                case -61: goto L_0x0054;
                default: goto L_0x0049;
            }
        L_0x0049:
            switch(r1) {
                case -59: goto L_0x0054;
                case -58: goto L_0x0054;
                case -57: goto L_0x0054;
                default: goto L_0x004c;
            }
        L_0x004c:
            switch(r1) {
                case -55: goto L_0x0054;
                case -54: goto L_0x0054;
                case -53: goto L_0x0054;
                default: goto L_0x004f;
            }
        L_0x004f:
            switch(r1) {
                case -51: goto L_0x0054;
                case -50: goto L_0x0054;
                case -49: goto L_0x0054;
                default: goto L_0x0052;
            }
        L_0x0052:
            goto L_0x00f6
        L_0x0054:
            int r11 = r10.skipBytes(r7)
            if (r11 != r7) goto L_0x0086
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r11 = r9.J
            r11 = r11[r12]
            int r1 = r10.readUnsignedShort()
            long r7 = (long) r1
            java.nio.ByteOrder r1 = r9.L
            oOOO0O0O.OooO0o0.Wja3o2vx62 r1 = oOOO0O0O.OooO0o0.C0399Wja3o2vx62.eyd3OXAZgV(r7, r1)
            java.lang.String r4 = "ImageLength"
            r11.put(r4, r1)
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r11 = r9.J
            r11 = r11[r12]
            int r1 = r10.readUnsignedShort()
            long r7 = (long) r1
            java.nio.ByteOrder r1 = r9.L
            oOOO0O0O.OooO0o0.Wja3o2vx62 r1 = oOOO0O0O.OooO0o0.C0399Wja3o2vx62.eyd3OXAZgV(r7, r1)
            java.lang.String r4 = "ImageWidth"
            r11.put(r4, r1)
            int r4 = r3 + -7
            goto L_0x00f6
        L_0x0086:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r11 = "Invalid SOFx"
            r10.<init>(r11)
            throw r10
        L_0x008e:
            byte[] r11 = new byte[r4]
            int r1 = r10.read(r11)
            if (r1 != r4) goto L_0x00bd
            java.lang.String r1 = "UserComment"
            java.lang.String r3 = r9.eyd3OXAZgV(r1)
            if (r3 != 0) goto L_0x00f5
            java.util.HashMap<java.lang.String, oOOO0O0O.OooO0o0.Wja3o2vx62>[] r3 = r9.J
            r3 = r3[r7]
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r7 = SJowARcXwM
            r4.<init>(r11, r7)
            java.lang.String r11 = "\u0000"
            java.lang.String r11 = r4.concat(r11)
            byte[] r11 = r11.getBytes(r7)
            oOOO0O0O.OooO0o0.Wja3o2vx62 r4 = new oOOO0O0O.OooO0o0.Wja3o2vx62
            int r7 = r11.length
            r4.<init>(r0, r7, r11)
            r3.put(r1, r4)
            goto L_0x00f5
        L_0x00bd:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r8)
            throw r10
        L_0x00c3:
            r1 = 6
            if (r4 >= r1) goto L_0x00c7
            goto L_0x00f6
        L_0x00c7:
            byte[] r4 = new byte[r1]
            int r5 = r10.read(r4)
            if (r5 != r1) goto L_0x011c
            int r5 = r11 + 10
            int r11 = r3 + -8
            byte[] r1 = OyIbF7L6XB
            boolean r1 = java.util.Arrays.equals(r4, r1)
            if (r1 != 0) goto L_0x00dd
            r4 = r11
            goto L_0x00f6
        L_0x00dd:
            if (r11 <= 0) goto L_0x0116
            r9.R = r5
            byte[] r1 = new byte[r11]
            int r3 = r10.read(r1)
            if (r3 != r11) goto L_0x0110
            int r5 = r5 + r11
            oOOO0O0O.OooO0o0.HISPj7KHQ7 r3 = new oOOO0O0O.OooO0o0.HISPj7KHQ7
            r3.<init>((byte[]) r1)
            r9.cWbN6pumKk(r3, r11)
            r9.OooO0OO(r3, r12)
        L_0x00f5:
            r4 = 0
        L_0x00f6:
            if (r4 < 0) goto L_0x010a
            int r11 = r10.skipBytes(r4)
            if (r11 != r4) goto L_0x0102
            int r11 = r5 + r4
            goto L_0x001c
        L_0x0102:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r11 = "Invalid JPEG segment"
            r10.<init>(r11)
            throw r10
        L_0x010a:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r6)
            throw r10
        L_0x0110:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r8)
            throw r10
        L_0x0116:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r8)
            throw r10
        L_0x011c:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r8)
            throw r10
        L_0x0122:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r6)
            throw r10
        L_0x0128:
            java.nio.ByteOrder r11 = r9.L
            r10.eyd3OXAZgV(r11)
            return
        L_0x012e:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Invalid marker:"
            r10.<init>(r11)
            r11 = r1 & 255(0xff, float:3.57E-43)
            java.lang.String r11 = java.lang.Integer.toHexString(r11)
            r10.append(r11)
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        L_0x0148:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r1)
            r11 = r0 & 255(0xff, float:3.57E-43)
            java.lang.String r11 = java.lang.Integer.toHexString(r11)
            r10.append(r11)
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        L_0x0160:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r1)
            r11 = r0 & 255(0xff, float:3.57E-43)
            java.lang.String r11 = java.lang.Integer.toHexString(r11)
            r10.append(r11)
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO0o0.BsUTWEAMAI.SJowARcXwM(oOOO0O0O.OooO0o0.HISPj7KHQ7, int, int):void");
    }

    public final int Wja3o2vx62(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = eyd3OXAZgV;
            if (i >= bArr2.length) {
                return 4;
            }
            if (bArr[i] != bArr2[i]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i2 = 0; i2 < bytes.length; i2++) {
                    if (bArr[i2] != bytes[i2]) {
                        C0398HISPj7KHQ7 hISPj7KHQ7 = new C0398HISPj7KHQ7(bArr);
                        ByteOrder OooO0oo = OooO0oo(hISPj7KHQ7);
                        this.L = OooO0oo;
                        hISPj7KHQ7.eyd3OXAZgV(OooO0oo);
                        short readShort = hISPj7KHQ7.readShort();
                        hISPj7KHQ7.close();
                        if (readShort == 20306 || readShort == 21330) {
                            return 7;
                        }
                        C0398HISPj7KHQ7 hISPj7KHQ72 = new C0398HISPj7KHQ7(bArr);
                        ByteOrder OooO0oo2 = OooO0oo(hISPj7KHQ72);
                        this.L = OooO0oo2;
                        hISPj7KHQ72.eyd3OXAZgV(OooO0oo2);
                        short readShort2 = hISPj7KHQ72.readShort();
                        hISPj7KHQ72.close();
                        return readShort2 == 85 ? 10 : 0;
                    }
                }
                return 9;
            }
            i++;
        }
    }

    public final void cWbN6pumKk(C0398HISPj7KHQ7 hISPj7KHQ7, int i) {
        ByteOrder OooO0oo = OooO0oo(hISPj7KHQ7);
        this.L = OooO0oo;
        hISPj7KHQ7.eyd3OXAZgV(OooO0oo);
        int readUnsignedShort = hISPj7KHQ7.readUnsignedShort();
        int i2 = this.I;
        if (i2 == 7 || i2 == 10 || readUnsignedShort == 42) {
            int readInt = hISPj7KHQ7.readInt();
            if (readInt < 8 || readInt >= i) {
                throw new IOException(C2371HISPj7KHQ7.OooO(readInt, "Invalid first Ifd offset: ").toString());
            }
            int i3 = readInt - 8;
            if (i3 > 0 && hISPj7KHQ7.skipBytes(i3) != i3) {
                throw new IOException(C2371HISPj7KHQ7.OooO(i3, "Couldn't jump to first Ifd: ").toString());
            }
            return;
        }
        throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
    }

    public final String eyd3OXAZgV(String str) {
        String str2;
        C0399Wja3o2vx62 OooO00o = OooO00o(str);
        if (OooO00o != null) {
            if (!E.contains(str)) {
                return OooO00o.cWbN6pumKk(this.L);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = OooO00o.HISPj7KHQ7;
                if (i == 5 || i == 10) {
                    DxDJysLV5r[] dxDJysLV5rArr = (DxDJysLV5r[]) OooO00o.HISPj7KHQ7(this.L);
                    if (dxDJysLV5rArr == null || dxDJysLV5rArr.length != 3) {
                        str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(dxDJysLV5rArr);
                    } else {
                        DxDJysLV5r dxDJysLV5r = dxDJysLV5rArr[0];
                        Integer valueOf = Integer.valueOf((int) (((float) dxDJysLV5r.HISPj7KHQ7) / ((float) dxDJysLV5r.Wja3o2vx62)));
                        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5rArr[1];
                        Integer valueOf2 = Integer.valueOf((int) (((float) dxDJysLV5r2.HISPj7KHQ7) / ((float) dxDJysLV5r2.Wja3o2vx62)));
                        DxDJysLV5r dxDJysLV5r3 = dxDJysLV5rArr[2];
                        return String.format("%02d:%02d:%02d", new Object[]{valueOf, valueOf2, Integer.valueOf((int) (((float) dxDJysLV5r3.HISPj7KHQ7) / ((float) dxDJysLV5r3.Wja3o2vx62)))});
                    }
                } else {
                    str2 = C2371HISPj7KHQ7.cWbN6pumKk(i, "GPS Timestamp format is not rational. format=");
                }
                Log.w("ExifInterface", str2);
                return null;
            }
            try {
                return Double.toString(OooO00o.BsUTWEAMAI(this.L));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }
}
