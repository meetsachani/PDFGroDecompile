package oOOO0O0O.o00OO0o;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OO0oo.C2290OyIbF7L6XB;
import oOOO0O0O.o00OOO0.BsUTWEAMAI;
import oOOO0O0O.o0o0Oo.HISPj7KHQ7;
import oOOO0O0O.o0o0Oo.OooO00o;

/* renamed from: oOOO0O0O.o00OO0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2255BsUTWEAMAI implements C2263OooO0o {
    public final boolean BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        String str = wja3o2vx62.OooO0o0;
        return Objects.equals(str, MimeTypes.TEXT_SSA) || Objects.equals(str, MimeTypes.TEXT_VTT) || Objects.equals(str, MimeTypes.APPLICATION_MP4VTT) || Objects.equals(str, MimeTypes.APPLICATION_SUBRIP) || Objects.equals(str, MimeTypes.APPLICATION_TX3G) || Objects.equals(str, MimeTypes.APPLICATION_PGS) || Objects.equals(str, MimeTypes.APPLICATION_DVBSUBS) || Objects.equals(str, MimeTypes.APPLICATION_TTML);
    }

    public final int OooO0OO(Wja3o2vx62 wja3o2vx62) {
        String str = wja3o2vx62.OooO0o0;
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals(MimeTypes.APPLICATION_PGS)) {
                        c = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals(MimeTypes.APPLICATION_MP4VTT)) {
                        c = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals(MimeTypes.TEXT_VTT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals(MimeTypes.APPLICATION_TX3G)) {
                        c = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals(MimeTypes.TEXT_SSA)) {
                        c = 5;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals(MimeTypes.APPLICATION_SUBRIP)) {
                        c = 6;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals(MimeTypes.APPLICATION_TTML)) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                    return 2;
                case 3:
                    return 1;
                case 4:
                    return 2;
                case 5:
                case 6:
                case 7:
                    return 1;
            }
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Unsupported MIME type: ", str));
    }

    public final C2266OooO0oo OooOO0O(Wja3o2vx62 wja3o2vx62) {
        String str = wja3o2vx62.OooO0o0;
        if (str != null) {
            List list = wja3o2vx62.OooO0oo;
            char c = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals(MimeTypes.APPLICATION_PGS)) {
                        c = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals(MimeTypes.APPLICATION_MP4VTT)) {
                        c = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals(MimeTypes.TEXT_VTT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals(MimeTypes.APPLICATION_TX3G)) {
                        c = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals(MimeTypes.TEXT_SSA)) {
                        c = 5;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals(MimeTypes.APPLICATION_SUBRIP)) {
                        c = 6;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals(MimeTypes.APPLICATION_TTML)) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return new C2290OyIbF7L6XB(list);
                case 1:
                    return new oOOO0O0O.oo0O.Wja3o2vx62();
                case 2:
                    return new HISPj7KHQ7();
                case 3:
                    return new OooO00o();
                case 4:
                    return new oOOO0O0O.o00OOO0O.HISPj7KHQ7(list);
                case 5:
                    return new oOOO0O0O.o00OO.Wja3o2vx62(list);
                case 6:
                    return new oOOO0O0O.o00OOO00.HISPj7KHQ7();
                case 7:
                    return new BsUTWEAMAI();
            }
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Unsupported MIME type: ", str));
    }
}
