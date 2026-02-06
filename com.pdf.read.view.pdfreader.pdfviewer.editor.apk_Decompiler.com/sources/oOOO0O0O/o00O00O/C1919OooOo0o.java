package oOOO0O0O.o00O00O;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.artifex.sonui.editor.R;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0OoooO.C5467OooO0O0;
import oOOO0O0O.o0OoooO.C5472Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.o00O00O.OooOo0o  reason: case insensitive filesystem */
public abstract class C1919OooOo0o {
    public static final String BsUTWEAMAI;
    private static final int[] CRC16_BYTES_MSBF = {0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
    private static final int[] CRC32_BYTES_MSBF = {0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
    private static final int[] CRC8_BYTES_MSBF = {0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, Sdk$SDKError.Reason.TPAT_ERROR_VALUE, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk$SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 168, 175, 166, 161, 180, 179, 186, PsExtractor.PRIVATE_STREAM_1, 199, PsExtractor.AUDIO_STREAM, 201, 206, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, Sdk$SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 171, 172, 165, 162, 143, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, PsExtractor.VIDEO_STREAM_MASK, 229, 226, 235, 236, 193, 198, 207, 200, Sdk$SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 211, Sdk$SDKError.Reason.PLACEMENT_SLEEP_VALUE, 105, 110, 103, 96, 117, 114, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, R.styleable.AppCompatTheme_windowNoTitle, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, ModuleDescriptor.MODULE_VERSION, Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, Sdk$SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, Sdk$SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    public static final String DxDJysLV5r;
    private static final Pattern ESCAPED_CHARACTER_PATTERN = Pattern.compile("%([A-Fa-f0-9]{2})");
    public static final int HISPj7KHQ7;
    private static final String ISM_DASH_FORMAT_EXTENSION = "format=mpd-time-csf";
    private static final String ISM_HLS_FORMAT_EXTENSION = "format=m3u8-aapl";
    private static final Pattern ISM_PATH_PATTERN = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
    public static final byte[] R7N8DF4OVS = new byte[0];
    private static final String TAG = "Util";
    public static final String Wja3o2vx62;
    private static final Pattern XS_DATE_TIME_PATTERN = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
    private static final Pattern XS_DURATION_PATTERN = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
    private static final String[] additionalIsoLanguageReplacements = {"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
    public static final long[] cWbN6pumKk = new long[0];
    public static final String eyd3OXAZgV;
    private static final String[] isoLegacyTagReplacements = {"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
    private static HashMap<String, String> languageTagReplacementMap;

    static {
        int i = Build.VERSION.SDK_INT;
        HISPj7KHQ7 = i;
        String str = Build.DEVICE;
        Wja3o2vx62 = str;
        String str2 = Build.MANUFACTURER;
        eyd3OXAZgV = str2;
        String str3 = Build.MODEL;
        DxDJysLV5r = str3;
        BsUTWEAMAI = str + ", " + str3 + ", " + str2 + ", " + i;
    }

    public static int BsUTWEAMAI(long[] jArr, long j, boolean z) {
        int i;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch < 0) {
            i = -(binarySearch + 2);
        } else {
            while (true) {
                int i2 = binarySearch - 1;
                if (i2 < 0 || jArr[i2] != j) {
                    i = binarySearch;
                } else {
                    binarySearch = i2;
                }
            }
            i = binarySearch;
        }
        return z ? Math.max(0, i) : i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0016  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int DxDJysLV5r(int[] r3, int r4, boolean r5, boolean r6) {
        /*
            int r0 = java.util.Arrays.binarySearch(r3, r4)
            if (r0 >= 0) goto L_0x000a
            int r0 = r0 + 2
            int r3 = -r0
            goto L_0x0019
        L_0x000a:
            int r1 = r0 + -1
            if (r1 < 0) goto L_0x0014
            r2 = r3[r1]
            if (r2 != r4) goto L_0x0014
            r0 = r1
            goto L_0x000a
        L_0x0014:
            if (r5 == 0) goto L_0x0018
            r3 = r0
            goto L_0x0019
        L_0x0018:
            r3 = r1
        L_0x0019:
            if (r6 == 0) goto L_0x0020
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
        L_0x0020:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r(int[], int, boolean, boolean):int");
    }

    public static boolean HISPj7KHQ7(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int OooO(int i) {
        if (i == 2 || i == 4) {
            return 6005;
        }
        if (i == 10) {
            return 6004;
        }
        if (i == 7) {
            return 6005;
        }
        if (i == 8) {
            return 6003;
        }
        switch (i) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int OooO00o(int i, int i2) {
        return (CRC16_BYTES_MSBF[(i ^ ((i2 >> 12) & 255)) & 255] ^ ((i2 << 4) & Settings.DEFAULT_INITIAL_WINDOW_SIZE)) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    }

    public static int OooO0O0(int i, int i2, int i3, byte[] bArr) {
        while (i < i2) {
            i3 = CRC32_BYTES_MSBF[((i3 >>> 24) ^ (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] ^ (i3 << 8);
            i++;
        }
        return i3;
    }

    public static int OooO0OO(int i, int i2, byte[] bArr) {
        int i3 = 0;
        while (i < i2) {
            i3 = CRC8_BYTES_MSBF[i3 ^ (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)];
            i++;
        }
        return i3;
    }

    public static Handler OooO0Oo(Handler.Callback callback) {
        Looper myLooper = Looper.myLooper();
        C8253OooO0Oo.OooOOOO(myLooper);
        return new Handler(myLooper, callback);
    }

    public static int OooO0o(int i) {
        if (i == 20) {
            return 30;
        }
        if (i == 22) {
            return 31;
        }
        if (i == 30) {
            return 34;
        }
        switch (i) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    public static String OooO0o0(byte[] bArr) {
        return new String(bArr, C5391OyIbF7L6XB.eyd3OXAZgV);
    }

    public static AudioFormat OooO0oO(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    public static int OooO0oo(int i) {
        switch (i) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return Sdk$SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                break;
            case 10:
                if (HISPj7KHQ7 >= 32) {
                    return 737532;
                }
                break;
            case 12:
                return 743676;
            default:
                return 0;
        }
        return 6396;
    }

    public static int OooOO0(String str) {
        String[] split;
        int length;
        if (str == null || (length = split.length) < 2) {
            return 0;
        }
        String str2 = (split = str.split("_", -1))[length - 1];
        boolean z = length >= 3 && "neg".equals(split[length - 2]);
        try {
            str2.getClass();
            int parseInt = Integer.parseInt(str2);
            return z ? -parseInt : parseInt;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static long OooOO0O(long j, float f) {
        return f == 1.0f ? j : Math.round(((double) j) * ((double) f));
    }

    public static int OooOO0o(int i) {
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 2;
        }
        if (i != 24) {
            return i != 32 ? 0 : 22;
        }
        return 21;
    }

    public static String[] OooOOO() {
        String[] strArr;
        Configuration configuration = Resources.getSystem().getConfiguration();
        int i = HISPj7KHQ7;
        if (i >= 24) {
            strArr = configuration.getLocales().toLanguageTags().split(",", -1);
        } else {
            Locale locale = configuration.locale;
            strArr = new String[]{i >= 21 ? locale.toLanguageTag() : locale.toString()};
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            strArr[i2] = OooOo0o(strArr[i2]);
        }
        return strArr;
    }

    public static int OooOOO0(int i, int i2) {
        if (i != 2) {
            if (i == 3) {
                return i2;
            }
            if (i != 4) {
                if (i != 21) {
                    if (i != 22) {
                        if (i != 268435456) {
                            if (i != 1342177280) {
                                if (i != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return i2 * 3;
            }
            return i2 * 4;
        }
        return i2 * 2;
    }

    public static String OooOOOO(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", new Class[]{String.class}).invoke(cls, new Object[]{str});
        } catch (Exception e) {
            OooO.DxDJysLV5r(TAG, "Failed to read system property ".concat(str), e);
            return null;
        }
    }

    public static String OooOOOo(int i) {
        switch (i) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return MimeTypes.BASE_TYPE_AUDIO;
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return TtmlNode.TAG_METADATA;
            case 6:
                return "camera motion";
            default:
                return i >= 10000 ? OooOOO0.SJowARcXwM("custom (", i, ")") : "?";
        }
    }

    public static void OooOOo(int i) {
        Integer.toString(i, 36);
    }

    public static int OooOOo0(Uri uri, String str) {
        int i;
        char c = 65535;
        if (str == null) {
            String scheme = uri.getScheme();
            if (scheme != null && C5362HISPj7KHQ7.HISPj7KHQ7("rtsp", scheme)) {
                return 3;
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                int lastIndexOf = lastPathSegment.lastIndexOf(46);
                if (lastIndexOf >= 0) {
                    String eyd3OXAZgV2 = C5362HISPj7KHQ7.eyd3OXAZgV(lastPathSegment.substring(lastIndexOf + 1));
                    eyd3OXAZgV2.getClass();
                    switch (eyd3OXAZgV2.hashCode()) {
                        case 104579:
                            if (eyd3OXAZgV2.equals("ism")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 108321:
                            if (eyd3OXAZgV2.equals("mpd")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 3242057:
                            if (eyd3OXAZgV2.equals("isml")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 3299913:
                            if (eyd3OXAZgV2.equals("m3u8")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 2:
                            i = 1;
                            break;
                        case 1:
                            i = 0;
                            break;
                        case 3:
                            i = 2;
                            break;
                        default:
                            i = 4;
                            break;
                    }
                    if (i != 4) {
                        return i;
                    }
                }
                Pattern pattern = ISM_PATH_PATTERN;
                String path = uri.getPath();
                path.getClass();
                Matcher matcher = pattern.matcher(path);
                if (matcher.matches()) {
                    String group = matcher.group(2);
                    if (group == null) {
                        return 1;
                    }
                    if (group.contains(ISM_DASH_FORMAT_EXTENSION)) {
                        return 0;
                    }
                    return group.contains(ISM_HLS_FORMAT_EXTENSION) ? 2 : 1;
                }
            }
            return 4;
        }
        switch (str.hashCode()) {
            case -979127466:
                if (str.equals(MimeTypes.APPLICATION_M3U8)) {
                    c = 0;
                    break;
                }
                break;
            case -156749520:
                if (str.equals(MimeTypes.APPLICATION_SS)) {
                    c = 1;
                    break;
                }
                break;
            case 64194685:
                if (str.equals(MimeTypes.APPLICATION_MPD)) {
                    c = 2;
                    break;
                }
                break;
            case 1154777587:
                if (str.equals("application/x-rtsp")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 2;
            case 1:
                return 1;
            case 2:
                return 0;
            case 3:
                return 3;
            default:
                return 4;
        }
    }

    public static boolean OooOOoo(int i) {
        return i == 3 || i == 2 || i == 268435456 || i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4;
    }

    public static Object[] OooOo(Object[] objArr, int i) {
        C8253OooO0Oo.OooO0oo(i <= objArr.length);
        return Arrays.copyOf(objArr, i);
    }

    public static boolean OooOo0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static boolean OooOo00(Context context) {
        int i = HISPj7KHQ7;
        if (i >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            if (i == 30) {
                String str = DxDJysLV5r;
                if (C5362HISPj7KHQ7.HISPj7KHQ7(str, "moto g(20)") || C5362HISPj7KHQ7.HISPj7KHQ7(str, "rmx3231")) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public static long OooOo0O(long j) {
        return (j == C.TIME_UNSET || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    public static String OooOo0o(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals(C.LANGUAGE_UNDETERMINED)) {
            str = replace;
        }
        String eyd3OXAZgV2 = C5362HISPj7KHQ7.eyd3OXAZgV(str);
        int i = 0;
        String str2 = eyd3OXAZgV2.split("-", 2)[0];
        if (languageTagReplacementMap == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            HashMap<String, String> hashMap = new HashMap<>(iSOLanguages.length + additionalIsoLanguageReplacements.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            int i2 = 0;
            while (true) {
                String[] strArr = additionalIsoLanguageReplacements;
                if (i2 >= strArr.length) {
                    break;
                }
                hashMap.put(strArr[i2], strArr[i2 + 1]);
                i2 += 2;
            }
            languageTagReplacementMap = hashMap;
        }
        String str4 = languageTagReplacementMap.get(str2);
        if (str4 != null) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str4);
            OooOO0O.append(eyd3OXAZgV2.substring(str2.length()));
            eyd3OXAZgV2 = OooOO0O.toString();
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return eyd3OXAZgV2;
        }
        while (true) {
            String[] strArr2 = isoLegacyTagReplacements;
            if (i >= strArr2.length) {
                return eyd3OXAZgV2;
            }
            if (eyd3OXAZgV2.startsWith(strArr2[i])) {
                return strArr2[i + 1] + eyd3OXAZgV2.substring(strArr2[i].length());
            }
            i += 2;
        }
    }

    public static long OooOoO(int i, long j) {
        return OooOoo0(j, 1000000, (long) i, RoundingMode.FLOOR);
    }

    public static void OooOoO0(Handler handler, Runnable runnable) {
        if (handler.getLooper().getThread().isAlive()) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static void OooOoOO(long[] jArr, long j) {
        RoundingMode roundingMode = RoundingMode.FLOOR;
        int i = (j > 1000000 ? 1 : (j == 1000000 ? 0 : -1));
        int i2 = 0;
        if (i >= 0 && j % 1000000 == 0) {
            long eyd3OXAZgV2 = C5467OooO0O0.eyd3OXAZgV(j, 1000000, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = C5467OooO0O0.eyd3OXAZgV(jArr[i2], eyd3OXAZgV2, roundingMode);
                i2++;
            }
        } else if (i >= 0 || 1000000 % j != 0) {
            for (int i3 = 0; i3 < jArr.length; i3++) {
                long j2 = jArr[i3];
                if (j2 != 0) {
                    int i4 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                    if (i4 >= 0 && j % j2 == 0) {
                        jArr[i3] = C5467OooO0O0.eyd3OXAZgV(1000000, C5467OooO0O0.eyd3OXAZgV(j, j2, RoundingMode.UNNECESSARY), roundingMode);
                    } else if (i4 >= 0 || j2 % j != 0) {
                        jArr[i3] = OooOoo(j2, 1000000, j, roundingMode);
                    } else {
                        jArr[i3] = C5467OooO0O0.BsUTWEAMAI(1000000, C5467OooO0O0.eyd3OXAZgV(j2, j, RoundingMode.UNNECESSARY));
                    }
                }
            }
        } else {
            long eyd3OXAZgV3 = C5467OooO0O0.eyd3OXAZgV(1000000, j, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = C5467OooO0O0.BsUTWEAMAI(jArr[i2], eyd3OXAZgV3);
                i2++;
            }
        }
    }

    public static long OooOoo(long j, long j2, long j3, RoundingMode roundingMode) {
        long BsUTWEAMAI2 = C5467OooO0O0.BsUTWEAMAI(j, j2);
        if (BsUTWEAMAI2 != Long.MAX_VALUE && BsUTWEAMAI2 != Long.MIN_VALUE) {
            return C5467OooO0O0.eyd3OXAZgV(BsUTWEAMAI2, j3, roundingMode);
        }
        long DxDJysLV5r2 = C5467OooO0O0.DxDJysLV5r(Math.abs(j2), Math.abs(j3));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long eyd3OXAZgV2 = C5467OooO0O0.eyd3OXAZgV(j2, DxDJysLV5r2, roundingMode2);
        long eyd3OXAZgV3 = C5467OooO0O0.eyd3OXAZgV(j3, DxDJysLV5r2, roundingMode2);
        long DxDJysLV5r3 = C5467OooO0O0.DxDJysLV5r(Math.abs(j), Math.abs(eyd3OXAZgV3));
        long eyd3OXAZgV4 = C5467OooO0O0.eyd3OXAZgV(j, DxDJysLV5r3, roundingMode2);
        long eyd3OXAZgV5 = C5467OooO0O0.eyd3OXAZgV(eyd3OXAZgV3, DxDJysLV5r3, roundingMode2);
        long BsUTWEAMAI3 = C5467OooO0O0.BsUTWEAMAI(eyd3OXAZgV4, eyd3OXAZgV2);
        if (BsUTWEAMAI3 != Long.MAX_VALUE && BsUTWEAMAI3 != Long.MIN_VALUE) {
            return C5467OooO0O0.eyd3OXAZgV(BsUTWEAMAI3, eyd3OXAZgV5, roundingMode);
        }
        double d = ((double) eyd3OXAZgV4) * (((double) eyd3OXAZgV2) / ((double) eyd3OXAZgV5));
        if (d > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return C5472Wja3o2vx62.Wja3o2vx62(d, roundingMode);
    }

    public static long OooOoo0(long j, long j2, long j3, RoundingMode roundingMode) {
        if (j == 0 || j2 == 0) {
            return 0;
        }
        int i = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
        if (i >= 0 && j3 % j2 == 0) {
            return C5467OooO0O0.eyd3OXAZgV(j, C5467OooO0O0.eyd3OXAZgV(j3, j2, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (i < 0 && j2 % j3 == 0) {
            return C5467OooO0O0.BsUTWEAMAI(j, C5467OooO0O0.eyd3OXAZgV(j2, j3, RoundingMode.UNNECESSARY));
        }
        int i2 = (j3 > j ? 1 : (j3 == j ? 0 : -1));
        return (i2 < 0 || j3 % j != 0) ? (i2 >= 0 || j % j3 != 0) ? OooOoo(j, j2, j3, roundingMode) : C5467OooO0O0.BsUTWEAMAI(j2, C5467OooO0O0.eyd3OXAZgV(j, j3, RoundingMode.UNNECESSARY)) : C5467OooO0O0.eyd3OXAZgV(j2, C5467OooO0O0.eyd3OXAZgV(j3, j, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static String[] OooOooO(String str) {
        return str.split(RemoteSettings.FORWARD_SLASH_STRING, -1);
    }

    public static String OooOooo(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(Character.forDigit((bArr[i] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i] & 15, 16));
        }
        return sb.toString();
    }

    public static long Oooo000(long j) {
        return (j == C.TIME_UNSET || j == Long.MIN_VALUE) ? j : j / 1000;
    }

    public static long OyIbF7L6XB(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    public static int R7N8DF4OVS(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    public static int SJowARcXwM(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int Wja3o2vx62(long[] r4, long r5, boolean r7) {
        /*
            int r0 = java.util.Arrays.binarySearch(r4, r5)
            if (r0 >= 0) goto L_0x0008
            int r4 = ~r0
            goto L_0x001a
        L_0x0008:
            int r1 = r0 + 1
            int r2 = r4.length
            if (r1 >= r2) goto L_0x0015
            r2 = r4[r1]
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0015
            r0 = r1
            goto L_0x0008
        L_0x0015:
            if (r7 == 0) goto L_0x0019
            r4 = r0
            goto L_0x001a
        L_0x0019:
            r4 = r1
        L_0x001a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62(long[], long, boolean):int");
    }

    public static float cWbN6pumKk(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    public static int eyd3OXAZgV(OooOO0 oooOO0, long j) {
        int eyd3OXAZgV2 = oooOO0.eyd3OXAZgV() - 1;
        int i = 0;
        while (i <= eyd3OXAZgV2) {
            int i2 = (i + eyd3OXAZgV2) >>> 1;
            if (oooOO0.Wja3o2vx62(i2) < j) {
                i = i2 + 1;
            } else {
                eyd3OXAZgV2 = i2 - 1;
            }
        }
        int i3 = eyd3OXAZgV2 + 1;
        if (i3 < oooOO0.eyd3OXAZgV() && oooOO0.Wja3o2vx62(i3) == j) {
            return i3;
        }
        if (eyd3OXAZgV2 == -1) {
            return 0;
        }
        return eyd3OXAZgV2;
    }
}
