package oOOO0O0O.o00OO0O;

import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.google.common.collect.ImmutableList;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public abstract class OooO {
    private static final int PICTURE_TYPE_FRONT_COVER = 3;
    private static final int SHORT_TYPE_ALBUM = 6384738;
    private static final int SHORT_TYPE_ARTIST = 4280916;
    private static final int SHORT_TYPE_COMMENT = 6516084;
    private static final int SHORT_TYPE_COMPOSER_1 = 6516589;
    private static final int SHORT_TYPE_COMPOSER_2 = 7828084;
    private static final int SHORT_TYPE_ENCODER = 7630703;
    private static final int SHORT_TYPE_GENRE = 6776174;
    private static final int SHORT_TYPE_LYRICS = 7108978;
    private static final int SHORT_TYPE_NAME_1 = 7233901;
    private static final int SHORT_TYPE_NAME_2 = 7631467;
    private static final int SHORT_TYPE_YEAR = 6578553;
    private static final String TAG = "MetadataUtil";
    private static final int TYPE_ALBUM_ARTIST = 1631670868;
    private static final int TYPE_COMPILATION = 1668311404;
    private static final int TYPE_COVER_ART = 1668249202;
    private static final int TYPE_DISK_NUMBER = 1684632427;
    private static final int TYPE_GAPLESS_ALBUM = 1885823344;
    private static final int TYPE_GENRE = 1735291493;
    private static final int TYPE_GROUPING = 6779504;
    private static final int TYPE_INTERNAL = 757935405;
    private static final int TYPE_RATING = 1920233063;
    private static final int TYPE_SORT_ALBUM = 1936679276;
    private static final int TYPE_SORT_ALBUM_ARTIST = 1936679265;
    private static final int TYPE_SORT_ARTIST = 1936679282;
    private static final int TYPE_SORT_COMPOSER = 1936679791;
    private static final int TYPE_SORT_TRACK_NAME = 1936682605;
    private static final int TYPE_TEMPO = 1953329263;
    private static final int TYPE_TOP_BYTE_COPYRIGHT = 169;
    private static final int TYPE_TOP_BYTE_REPLACEMENT = 253;
    private static final int TYPE_TRACK_NUMBER = 1953655662;
    private static final int TYPE_TV_SHOW = 1953919848;
    private static final int TYPE_TV_SORT_SHOW = 1936683886;

    public static Id3Frame BsUTWEAMAI(int i, String str, C1913OooOOOo oooOOOo, boolean z, boolean z2) {
        int DxDJysLV5r = DxDJysLV5r(oooOOOo);
        if (z2) {
            DxDJysLV5r = Math.min(1, DxDJysLV5r);
        }
        if (DxDJysLV5r >= 0) {
            return z ? new TextInformationFrame(str, (String) null, ImmutableList.of(Integer.toString(DxDJysLV5r))) : new CommentFrame(C.LANGUAGE_UNDETERMINED, str, Integer.toString(DxDJysLV5r));
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Failed to parse uint8 attribute: " + eyd3OXAZgV.HISPj7KHQ7(i));
        return null;
    }

    public static int DxDJysLV5r(C1913OooOOOo oooOOOo) {
        int OooO0OO = oooOOOo.OooO0OO();
        if (oooOOOo.OooO0OO() == 1684108385) {
            oooOOOo.OooOooo(8);
            int i = OooO0OO - 16;
            if (i == 1) {
                return oooOOOo.OooOOo();
            }
            if (i == 2) {
                return oooOOOo.OooOo();
            }
            if (i == 3) {
                return oooOOOo.OooOo0();
            }
            if (i == 4 && (oooOOOo.OyIbF7L6XB() & 128) == 0) {
                return oooOOOo.OooOo0O();
            }
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Failed to parse data atom to int");
        return -1;
    }

    public static CommentFrame HISPj7KHQ7(int i, C1913OooOOOo oooOOOo) {
        int OooO0OO = oooOOOo.OooO0OO();
        if (oooOOOo.OooO0OO() == 1684108385) {
            oooOOOo.OooOooo(8);
            String OooOOO = oooOOOo.OooOOO(OooO0OO - 16);
            return new CommentFrame(C.LANGUAGE_UNDETERMINED, OooOOO, OooOOO);
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Failed to parse comment attribute: " + eyd3OXAZgV.HISPj7KHQ7(i));
        return null;
    }

    public static TextInformationFrame R7N8DF4OVS(int i, String str, C1913OooOOOo oooOOOo) {
        int OooO0OO = oooOOOo.OooO0OO();
        if (oooOOOo.OooO0OO() == 1684108385) {
            oooOOOo.OooOooo(8);
            return new TextInformationFrame(str, (String) null, ImmutableList.of(oooOOOo.OooOOO(OooO0OO - 16)));
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Failed to parse text attribute: " + eyd3OXAZgV.HISPj7KHQ7(i));
        return null;
    }

    public static ApicFrame Wja3o2vx62(C1913OooOOOo oooOOOo) {
        int OooO0OO = oooOOOo.OooO0OO();
        if (oooOOOo.OooO0OO() == 1684108385) {
            int OooO0OO2 = oooOOOo.OooO0OO() & 16777215;
            String str = OooO0OO2 == 13 ? "image/jpeg" : OooO0OO2 == 14 ? "image/png" : null;
            if (str == null) {
                C8900eyd3OXAZgV.OooO00o(OooO0OO2, "Unrecognized cover art flags: ", TAG);
                return null;
            }
            oooOOOo.OooOooo(4);
            int i = OooO0OO - 16;
            byte[] bArr = new byte[i];
            oooOOOo.OooO00o(bArr, 0, i);
            return new ApicFrame(str, (String) null, 3, bArr);
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Failed to parse cover art attribute");
        return null;
    }

    public static TextInformationFrame eyd3OXAZgV(int i, String str, C1913OooOOOo oooOOOo) {
        int OooO0OO = oooOOOo.OooO0OO();
        if (oooOOOo.OooO0OO() == 1684108385 && OooO0OO >= 22) {
            oooOOOo.OooOooo(10);
            int OooOo = oooOOOo.OooOo();
            if (OooOo > 0) {
                String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(OooOo, "");
                int OooOo2 = oooOOOo.OooOo();
                if (OooOo2 > 0) {
                    cWbN6pumKk = OooOOO0.OyIbF7L6XB(cWbN6pumKk, RemoteSettings.FORWARD_SLASH_STRING, OooOo2);
                }
                return new TextInformationFrame(str, (String) null, ImmutableList.of(cWbN6pumKk));
            }
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Failed to parse index/count attribute: " + eyd3OXAZgV.HISPj7KHQ7(i));
        return null;
    }
}
