package oOOO0O0O.o00O000;

import android.text.TextUtils;
import com.artifex.sonui.editor.R;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O000.Oooo00O  reason: case insensitive filesystem */
public abstract class C1886Oooo00O {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Pattern MP4A_RFC_6381_CODEC_PATTERN = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
    private static final ArrayList<Object> customMimeTypes = new ArrayList<>();

    public static int BsUTWEAMAI(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (MimeTypes.BASE_TYPE_AUDIO.equals(DxDJysLV5r(str))) {
            return 1;
        }
        if (SJowARcXwM(str)) {
            return 2;
        }
        if (cWbN6pumKk(str)) {
            return 3;
        }
        if (R7N8DF4OVS(str)) {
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

    public static String DxDJysLV5r(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static int HISPj7KHQ7(String str, String str2) {
        Oooo000 eyd3OXAZgV;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    c = 0;
                    break;
                }
                break;
            case -1365340241:
                if (str.equals(MimeTypes.AUDIO_DTS_EXPRESS)) {
                    c = 1;
                    break;
                }
                break;
            case -1095064472:
                if (str.equals(MimeTypes.AUDIO_DTS)) {
                    c = 2;
                    break;
                }
                break;
            case -53558318:
                if (str.equals(MimeTypes.AUDIO_AAC)) {
                    c = 3;
                    break;
                }
                break;
            case 187078296:
                if (str.equals(MimeTypes.AUDIO_AC3)) {
                    c = 4;
                    break;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    c = 5;
                    break;
                }
                break;
            case 550520934:
                if (str.equals("audio/vnd.dts.uhd;profile=p2")) {
                    c = 6;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                    c = 7;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals(MimeTypes.AUDIO_MPEG)) {
                    c = 8;
                    break;
                }
                break;
            case 1504891608:
                if (str.equals(MimeTypes.AUDIO_OPUS)) {
                    c = 9;
                    break;
                }
                break;
            case 1505942594:
                if (str.equals(MimeTypes.AUDIO_DTS_HD)) {
                    c = 10;
                    break;
                }
                break;
            case 1556697186:
                if (str.equals(MimeTypes.AUDIO_TRUEHD)) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 18;
            case 1:
                return 8;
            case 2:
                return 7;
            case 3:
                if (str2 == null || (eyd3OXAZgV = eyd3OXAZgV(str2)) == null) {
                    return 0;
                }
                return eyd3OXAZgV.HISPj7KHQ7();
            case 4:
                return 5;
            case 5:
                return 17;
            case 6:
                return 30;
            case 7:
                return 6;
            case 8:
                return 9;
            case 9:
                return 20;
            case 10:
                return 8;
            case 11:
                return 14;
            default:
                return 0;
        }
    }

    public static String OyIbF7L6XB(String str) {
        if (str == null) {
            return null;
        }
        String eyd3OXAZgV = C5362HISPj7KHQ7.eyd3OXAZgV(str);
        eyd3OXAZgV.getClass();
        char c = 65535;
        switch (eyd3OXAZgV.hashCode()) {
            case -1007807498:
                if (eyd3OXAZgV.equals("audio/x-flac")) {
                    c = 0;
                    break;
                }
                break;
            case -979095690:
                if (eyd3OXAZgV.equals("application/x-mpegurl")) {
                    c = 1;
                    break;
                }
                break;
            case -586683234:
                if (eyd3OXAZgV.equals("audio/x-wav")) {
                    c = 2;
                    break;
                }
                break;
            case -432836268:
                if (eyd3OXAZgV.equals("audio/mpeg-l1")) {
                    c = 3;
                    break;
                }
                break;
            case -432836267:
                if (eyd3OXAZgV.equals("audio/mpeg-l2")) {
                    c = 4;
                    break;
                }
                break;
            case 187090231:
                if (eyd3OXAZgV.equals("audio/mp3")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return MimeTypes.AUDIO_FLAC;
            case 1:
                return MimeTypes.APPLICATION_M3U8;
            case 2:
                return "audio/wav";
            case 3:
                return MimeTypes.AUDIO_MPEG_L1;
            case 4:
                return MimeTypes.AUDIO_MPEG_L2;
            case 5:
                return MimeTypes.AUDIO_MPEG;
            default:
                return eyd3OXAZgV;
        }
    }

    public static boolean R7N8DF4OVS(String str) {
        return "image".equals(DxDJysLV5r(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean SJowARcXwM(String str) {
        return "video".equals(DxDJysLV5r(str));
    }

    public static String Wja3o2vx62(int i) {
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
        if (i == 221) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (i == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i) {
            case R.styleable.AppCompatTheme_textAppearanceLargePopupMenu /*96*/:
            case R.styleable.AppCompatTheme_textAppearanceListItem /*97*/:
            case R.styleable.AppCompatTheme_textAppearanceListItemSecondary /*98*/:
            case R.styleable.AppCompatTheme_textAppearanceListItemSmall /*99*/:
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
            case 108:
                return "image/jpeg";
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

    public static boolean cWbN6pumKk(String str) {
        return "text".equals(DxDJysLV5r(str)) || "application/x-media3-cues".equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    public static Oooo000 eyd3OXAZgV(String str) {
        Matcher matcher = MP4A_RFC_6381_CODEC_PATTERN.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            Integer.parseInt(group, 16);
            return new Oooo000(group2 != null ? Integer.parseInt(group2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
