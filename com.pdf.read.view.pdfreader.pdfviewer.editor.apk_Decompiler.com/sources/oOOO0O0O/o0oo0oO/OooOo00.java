package oOOO0O0O.o0Oo0Oo;

import android.text.TextUtils;
import com.artifex.sonui.editor.R;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00O00o.C1947OooOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

public abstract class OooOo00 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Pattern MP4A_RFC_6381_CODEC_PATTERN = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
    private static final ArrayList<Object> customMimeTypes = new ArrayList<>();

    public static String BsUTWEAMAI(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static C1947OooOO0 DxDJysLV5r(String str) {
        Matcher matcher = MP4A_RFC_6381_CODEC_PATTERN.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            return new C1947OooOO0(Integer.parseInt(group, 16), group2 != null ? Integer.parseInt(group2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static int HISPj7KHQ7(String str, String str2) {
        C1947OooOO0 DxDJysLV5r;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    c = 0;
                    break;
                }
                break;
            case -1095064472:
                if (str.equals(MimeTypes.AUDIO_DTS)) {
                    c = 1;
                    break;
                }
                break;
            case -53558318:
                if (str.equals(MimeTypes.AUDIO_AAC)) {
                    c = 2;
                    break;
                }
                break;
            case 187078296:
                if (str.equals(MimeTypes.AUDIO_AC3)) {
                    c = 3;
                    break;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    c = 4;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                    c = 5;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals(MimeTypes.AUDIO_MPEG)) {
                    c = 6;
                    break;
                }
                break;
            case 1505942594:
                if (str.equals(MimeTypes.AUDIO_DTS_HD)) {
                    c = 7;
                    break;
                }
                break;
            case 1556697186:
                if (str.equals(MimeTypes.AUDIO_TRUEHD)) {
                    c = 8;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 18;
            case 1:
                return 7;
            case 2:
                if (str2 == null || (DxDJysLV5r = DxDJysLV5r(str2)) == null) {
                    return 0;
                }
                return DxDJysLV5r.HISPj7KHQ7();
            case 3:
                return 5;
            case 4:
                return 17;
            case 5:
                return 6;
            case 6:
                return 9;
            case 7:
                return 8;
            case 8:
                return 14;
            default:
                return 0;
        }
    }

    public static boolean OyIbF7L6XB(String str) {
        return "video".equals(BsUTWEAMAI(str));
    }

    public static int R7N8DF4OVS(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (cWbN6pumKk(str)) {
            return 1;
        }
        if (OyIbF7L6XB(str)) {
            return 2;
        }
        if (SJowARcXwM(str)) {
            return 3;
        }
        if ("image".equals(BsUTWEAMAI(str))) {
            return 4;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        ArrayList<Object> arrayList = customMimeTypes;
        if (arrayList.size() <= 0) {
            return -1;
        }
        C2371HISPj7KHQ7.OooOo00(arrayList.get(0));
        throw null;
    }

    public static boolean SJowARcXwM(String str) {
        return "text".equals(BsUTWEAMAI(str)) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    public static String Wja3o2vx62(String str) {
        C1947OooOO0 DxDJysLV5r;
        String str2 = null;
        if (str == null) {
            return null;
        }
        String eyd3OXAZgV = C5362HISPj7KHQ7.eyd3OXAZgV(str.trim());
        if (eyd3OXAZgV.startsWith("avc1") || eyd3OXAZgV.startsWith("avc3")) {
            return MimeTypes.VIDEO_H264;
        }
        if (eyd3OXAZgV.startsWith("hev1") || eyd3OXAZgV.startsWith("hvc1")) {
            return MimeTypes.VIDEO_H265;
        }
        if (eyd3OXAZgV.startsWith("dvav") || eyd3OXAZgV.startsWith("dva1") || eyd3OXAZgV.startsWith("dvhe") || eyd3OXAZgV.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (eyd3OXAZgV.startsWith("av01")) {
            return "video/av01";
        }
        if (eyd3OXAZgV.startsWith("vp9") || eyd3OXAZgV.startsWith("vp09")) {
            return MimeTypes.VIDEO_VP9;
        }
        if (eyd3OXAZgV.startsWith("vp8") || eyd3OXAZgV.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        if (eyd3OXAZgV.startsWith("mp4a")) {
            if (eyd3OXAZgV.startsWith("mp4a.") && (DxDJysLV5r = DxDJysLV5r(eyd3OXAZgV)) != null) {
                str2 = eyd3OXAZgV(DxDJysLV5r.HISPj7KHQ7);
            }
            return str2 == null ? MimeTypes.AUDIO_AAC : str2;
        } else if (eyd3OXAZgV.startsWith("mha1")) {
            return "audio/mha1";
        } else {
            if (eyd3OXAZgV.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (eyd3OXAZgV.startsWith("ac-3") || eyd3OXAZgV.startsWith("dac3")) {
                return MimeTypes.AUDIO_AC3;
            }
            if (eyd3OXAZgV.startsWith("ec-3") || eyd3OXAZgV.startsWith("dec3")) {
                return MimeTypes.AUDIO_E_AC3;
            }
            if (eyd3OXAZgV.startsWith("ec+3")) {
                return MimeTypes.AUDIO_E_AC3_JOC;
            }
            if (eyd3OXAZgV.startsWith("ac-4") || eyd3OXAZgV.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (eyd3OXAZgV.startsWith("dtsc")) {
                return MimeTypes.AUDIO_DTS;
            }
            if (eyd3OXAZgV.startsWith("dtse")) {
                return MimeTypes.AUDIO_DTS_EXPRESS;
            }
            if (eyd3OXAZgV.startsWith("dtsh") || eyd3OXAZgV.startsWith("dtsl")) {
                return MimeTypes.AUDIO_DTS_HD;
            }
            if (eyd3OXAZgV.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (eyd3OXAZgV.startsWith("opus")) {
                return MimeTypes.AUDIO_OPUS;
            }
            if (eyd3OXAZgV.startsWith("vorbis")) {
                return MimeTypes.AUDIO_VORBIS;
            }
            if (eyd3OXAZgV.startsWith("flac")) {
                return MimeTypes.AUDIO_FLAC;
            }
            if (eyd3OXAZgV.startsWith("stpp")) {
                return MimeTypes.APPLICATION_TTML;
            }
            if (eyd3OXAZgV.startsWith("wvtt")) {
                return MimeTypes.TEXT_VTT;
            }
            if (eyd3OXAZgV.contains("cea708")) {
                return MimeTypes.APPLICATION_CEA708;
            }
            if (eyd3OXAZgV.contains("eia608") || eyd3OXAZgV.contains("cea608")) {
                return MimeTypes.APPLICATION_CEA608;
            }
            ArrayList<Object> arrayList = customMimeTypes;
            if (arrayList.size() <= 0) {
                return null;
            }
            C2371HISPj7KHQ7.OooOo00(arrayList.get(0));
            throw null;
        }
    }

    public static boolean cWbN6pumKk(String str) {
        return MimeTypes.BASE_TYPE_AUDIO.equals(BsUTWEAMAI(str));
    }

    public static String eyd3OXAZgV(int i) {
        if (i == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i == 33) {
            return MimeTypes.VIDEO_H264;
        }
        if (i == 35) {
            return MimeTypes.VIDEO_H265;
        }
        if (i == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i) {
            case R.styleable.AppCompatTheme_textAppearanceLargePopupMenu:
            case R.styleable.AppCompatTheme_textAppearanceListItem:
            case R.styleable.AppCompatTheme_textAppearanceListItemSecondary:
            case R.styleable.AppCompatTheme_textAppearanceListItemSmall:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case 103:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return MimeTypes.AUDIO_DTS;
                    case 170:
                    case 171:
                        return MimeTypes.AUDIO_DTS_HD;
                    case 173:
                        return MimeTypes.AUDIO_OPUS;
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }
}
