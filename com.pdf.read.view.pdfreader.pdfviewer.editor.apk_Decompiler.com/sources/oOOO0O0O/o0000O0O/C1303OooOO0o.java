package oOOO0O0O.o0000o0O;

import android.graphics.Typeface;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.LocaleList;
import android.os.Trace;
import androidx.datastore.core.CorruptionException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000oOo.C1337OooO;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o0000oOo.C1351OooOOOO;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o0000ooO.C1394BsUTWEAMAI;
import oOOO0O0O.o0000ooO.C1396HISPj7KHQ7;
import oOOO0O0O.o000OoOo.C1469OooO0O0;
import oOOO0O0O.o000o0O0.C1599DxDJysLV5r;
import oOOO0O0O.o000o0O0.C1605eyd3OXAZgV;
import oOOO0O0O.o000o0OO.C1626eyd3OXAZgV;
import oOOO0O0O.o000oo0o.OooO0o;
import oOOO0O0O.o000ooo0.C1854Oooo0OO;
import oOOO0O0O.o00O.eyd3OXAZgV;
import oOOO0O0O.o00O00O.C1911OooO0oo;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O0O0.HISPj7KHQ7;
import oOOO0O0O.o00O0O00.C2066OooO0Oo;
import oOOO0O0O.o00O0O00.C2074OooOOoo;
import oOOO0O0O.o00O0O00.C2077OooOo0o;
import oOOO0O0O.o00O0O00.OooO00o;
import oOOO0O0O.o00O0O00.OooO0O0;
import oOOO0O0O.o00O0OO0.C2078OooO0Oo;
import oOOO0O0O.o00O0OO0.C2117Ooooo0o;
import oOOO0O0O.o00O0OoO.C2171OooO00o;
import oOOO0O0O.o00O0OoO.C2181OooOO0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2202Oooo0O0;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0ooo.C2244HISPj7KHQ7;
import oOOO0O0O.o00OO0OO.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0000o0O.OooOO0o  reason: case insensitive filesystem */
public final class C1303OooOO0o implements C1351OooOOOO, C1377OooO0oO, C1394BsUTWEAMAI, C1605eyd3OXAZgV, C1599DxDJysLV5r, C1626eyd3OXAZgV, OooO0o, C1854Oooo0OO, C1911OooO0oo, HISPj7KHQ7, C2074OooOOoo, OooO0O0, C2078OooO0Oo, C2117Ooooo0o, C2171OooO00o, C2186OooOOo, SJowARcXwM {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1303OooOO0o(int i) {
        this.o0000OO0 = i;
    }

    public static Typeface OooO0Oo(String str, C1345OooO0oo oooO0oo, int i) {
        if (!C1342OooO0o.eyd3OXAZgV(i, C1342OooO0o.Normal) || !C8255OooO0o0.OooO0o(oooO0oo, C1345OooO0oo.Normal) || !(str == null || str.length() == 0)) {
            Typeface create = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), oooO0oo.cWbN6pumKk(), C1342OooO0o.eyd3OXAZgV(i, C1342OooO0o.Italic));
            C8255OooO0o0.OooOO0o(create, "create(\n            fami…ontStyle.Italic\n        )");
            return create;
        }
        Typeface typeface = Typeface.DEFAULT;
        C8255OooO0o0.OooOO0o(typeface, "DEFAULT");
        return typeface;
    }

    public static MediaCodec OooO0o0(OooO00o oooO00o) {
        oooO00o.HISPj7KHQ7.getClass();
        String str = oooO00o.HISPj7KHQ7.HISPj7KHQ7;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    private final void OooO0oO() {
    }

    private final void OooOO0(C2203Oooo0OO oooo0OO) {
    }

    public Typeface BsUTWEAMAI(C1337OooO oooO, C1345OooO0oo oooO0oo, int i) {
        C8255OooO0o0.OooOOO0(oooO, "name");
        C8255OooO0o0.OooOOO0(oooO0oo, TtmlNode.ATTR_TTS_FONT_WEIGHT);
        return OooO0Oo(oooO.Wja3o2vx62(), oooO0oo, i);
    }

    public long DxDJysLV5r(long j) {
        return j;
    }

    public boolean HISPj7KHQ7(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && MimeTypes.VIDEO_H264.equals(str2);
    }

    public boolean OooO(Object obj) {
        return ((C1469OooO0O0) obj).BsUTWEAMAI();
    }

    public int OooO00o(Oooo0 oooo0, C1930R7N8DF4OVS r7n8df4ovs, int i) {
        r7n8df4ovs.DxDJysLV5r(4);
        return -4;
    }

    public Typeface OooO0O0(C1345OooO0oo oooO0oo, int i) {
        C8255OooO0o0.OooOOO0(oooO0oo, TtmlNode.ATTR_TTS_FONT_WEIGHT);
        return OooO0Oo((String) null, oooO0oo, i);
    }

    public C2066OooO0Oo OooO0OO(OooO00o oooO00o) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = OooO0o0(oooO00o);
            Trace.beginSection("configureCodec");
            mediaCodec.configure(oooO00o.Wja3o2vx62, oooO00o.DxDJysLV5r, oooO00o.BsUTWEAMAI, 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new C2077OooOo0o(mediaCodec);
        } catch (IOException | RuntimeException e) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, oOOO0O0O.oOOO0OO0.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r3v6, types: [java.lang.Object, oOOO0O0O.oOOO0OO0.Wja3o2vx62] */
    public Wja3o2vx62 OooO0o(androidx.media3.common.Wja3o2vx62 wja3o2vx62) {
        String str = wja3o2vx62.OooO0o0;
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -1354451219:
                    if (str.equals("application/vnd.dvb.ait")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals(MimeTypes.APPLICATION_ID3)) {
                        c = 2;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals(MimeTypes.APPLICATION_EMSG)) {
                        c = 3;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals(MimeTypes.APPLICATION_SCTE35)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return new Object();
                case 1:
                    return new C2244HISPj7KHQ7();
                case 2:
                    return new eyd3OXAZgV((oOOO0O0O.o00O.HISPj7KHQ7) null);
                case 3:
                    return new Object();
                case 4:
                    return new oOOO0O0O.o00OO00O.HISPj7KHQ7();
            }
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public int OooO0oo(Object obj) {
        return ((C1469OooO0O0) obj).DxDJysLV5r();
    }

    public boolean OooOO0O(androidx.media3.common.Wja3o2vx62 wja3o2vx62) {
        String str = wja3o2vx62.OooO0o0;
        return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    public long OyIbF7L6XB(C2187OooOOo0 oooOOo0) {
        return -1;
    }

    public C1396HISPj7KHQ7 R7N8DF4OVS(String str) {
        C8255OooO0o0.OooOOO0(str, "languageTag");
        Locale forLanguageTag = Locale.forLanguageTag(str);
        C8255OooO0o0.OooOO0o(forLanguageTag, "forLanguageTag(languageTag)");
        return new C1396HISPj7KHQ7(forLanguageTag);
    }

    public void SJowARcXwM(C2203Oooo0OO oooo0OO) {
        switch (this.o0000OO0) {
            case 27:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    public List Wja3o2vx62() {
        LocaleList localeList = LocaleList.getDefault();
        C8255OooO0o0.OooOO0o(localeList, "getDefault()");
        ArrayList arrayList = new ArrayList();
        int size = localeList.size();
        for (int i = 0; i < size; i++) {
            Locale locale = localeList.get(i);
            C8255OooO0o0.OooOO0o(locale, "localeList[i]");
            arrayList.add(new C1396HISPj7KHQ7(locale));
        }
        return arrayList;
    }

    public Object cWbN6pumKk(CorruptionException corruptionException) {
        throw corruptionException;
    }

    public C2203Oooo0OO createSeekMap() {
        return new C2202Oooo0O0(C.TIME_UNSET);
    }

    public void endTracks() {
        switch (this.o0000OO0) {
            case 27:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    public boolean eyd3OXAZgV(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    public int getCodecCount() {
        return MediaCodecList.getCodecCount();
    }

    public MediaCodecInfo getCodecInfoAt(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    public boolean isReady() {
        return true;
    }

    public void maybeThrowError() {
    }

    public boolean secureDecodersExplicit() {
        return false;
    }

    public int skipData(long j) {
        return 0;
    }

    public void startSeek(long j) {
    }

    public C2210OoooO00 track(int i, int i2) {
        switch (this.o0000OO0) {
            case 27:
                throw new UnsupportedOperationException();
            default:
                return new C2181OooOO0o();
        }
    }
}
