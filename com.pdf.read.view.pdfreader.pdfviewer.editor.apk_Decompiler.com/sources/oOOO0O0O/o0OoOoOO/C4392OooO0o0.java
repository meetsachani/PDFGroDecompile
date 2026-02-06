package oOOO0O0O.o0OOoOOO;

import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00OO0O.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOOO.OooO0o0  reason: case insensitive filesystem */
public abstract class C4392OooO0o0 {
    public static final String[] HISPj7KHQ7 = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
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

    public static Id3Frame BsUTWEAMAI(int i, String str, C4643OooOoo0 oooOoo0, boolean z, boolean z2) {
        int R7N8DF4OVS = R7N8DF4OVS(oooOoo0);
        if (z2) {
            R7N8DF4OVS = Math.min(1, R7N8DF4OVS);
        }
        if (R7N8DF4OVS >= 0) {
            return z ? new TextInformationFrame(str, (String) null, Integer.toString(R7N8DF4OVS)) : new CommentFrame(C.LANGUAGE_UNDETERMINED, str, Integer.toString(R7N8DF4OVS));
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Failed to parse uint8 attribute: " + eyd3OXAZgV.Wja3o2vx62(i));
        return null;
    }

    public static TextInformationFrame DxDJysLV5r(int i, String str, C4643OooOoo0 oooOoo0) {
        int OooO00o = oooOoo0.OooO00o();
        if (oooOoo0.OooO00o() == 1684108385) {
            oooOoo0.OooOoo0(8);
            return new TextInformationFrame(str, (String) null, oooOoo0.OooOO0o(OooO00o - 16));
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Failed to parse text attribute: " + eyd3OXAZgV.Wja3o2vx62(i));
        return null;
    }

    public static CommentFrame HISPj7KHQ7(int i, C4643OooOoo0 oooOoo0) {
        int OooO00o = oooOoo0.OooO00o();
        if (oooOoo0.OooO00o() == 1684108385) {
            oooOoo0.OooOoo0(8);
            String OooOO0o = oooOoo0.OooOO0o(OooO00o - 16);
            return new CommentFrame(C.LANGUAGE_UNDETERMINED, OooOO0o, OooOO0o);
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Failed to parse comment attribute: " + eyd3OXAZgV.Wja3o2vx62(i));
        return null;
    }

    public static int R7N8DF4OVS(C4643OooOoo0 oooOoo0) {
        oooOoo0.OooOoo0(4);
        if (oooOoo0.OooO00o() == 1684108385) {
            oooOoo0.OooOoo0(8);
            return oooOoo0.OooOOOo();
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Failed to parse uint8 attribute value");
        return -1;
    }

    public static ApicFrame Wja3o2vx62(C4643OooOoo0 oooOoo0) {
        int OooO00o = oooOoo0.OooO00o();
        if (oooOoo0.OooO00o() == 1684108385) {
            int OooO00o2 = oooOoo0.OooO00o() & 16777215;
            String str = OooO00o2 == 13 ? "image/jpeg" : OooO00o2 == 14 ? "image/png" : null;
            if (str == null) {
                C3038OoooO.OooOO0(OooO00o2, "Unrecognized cover art flags: ", TAG);
                return null;
            }
            oooOoo0.OooOoo0(4);
            int i = OooO00o - 16;
            byte[] bArr = new byte[i];
            oooOoo0.OyIbF7L6XB(bArr, 0, i);
            return new ApicFrame(str, (String) null, 3, bArr);
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Failed to parse cover art attribute");
        return null;
    }

    public static TextInformationFrame eyd3OXAZgV(int i, String str, C4643OooOoo0 oooOoo0) {
        int OooO00o = oooOoo0.OooO00o();
        if (oooOoo0.OooO00o() == 1684108385 && OooO00o >= 22) {
            oooOoo0.OooOoo0(10);
            int OooOo0O = oooOoo0.OooOo0O();
            if (OooOo0O > 0) {
                String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(OooOo0O, "");
                int OooOo0O2 = oooOoo0.OooOo0O();
                if (OooOo0O2 > 0) {
                    cWbN6pumKk = OooOOO0.OyIbF7L6XB(cWbN6pumKk, RemoteSettings.FORWARD_SLASH_STRING, OooOo0O2);
                }
                return new TextInformationFrame(str, (String) null, cWbN6pumKk);
            }
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Failed to parse index/count attribute: " + eyd3OXAZgV.Wja3o2vx62(i));
        return null;
    }
}
