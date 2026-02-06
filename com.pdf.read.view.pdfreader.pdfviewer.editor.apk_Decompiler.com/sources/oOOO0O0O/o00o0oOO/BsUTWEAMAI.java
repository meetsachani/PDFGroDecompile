package oOOO0O0O.o00O0OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OO0o.C2255BsUTWEAMAI;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o00OO0o.C2269OyIbF7L6XB;
import oOOO0O0O.o00OO0oO.C2285cWbN6pumKk;
import oOOO0O0O.o00OO0oO.C2286eyd3OXAZgV;

public final class BsUTWEAMAI implements R7N8DF4OVS {
    private final C2255BsUTWEAMAI delegate = new Object();

    public final C2269OyIbF7L6XB HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        String str = wja3o2vx62.OooO0o0;
        if (str != null) {
            int i = wja3o2vx62.OooOo;
            char c = 65535;
            switch (str.hashCode()) {
                case 930165504:
                    if (str.equals(MimeTypes.APPLICATION_MP4CEA608)) {
                        c = 0;
                        break;
                    }
                    break;
                case 1566015601:
                    if (str.equals(MimeTypes.APPLICATION_CEA608)) {
                        c = 1;
                        break;
                    }
                    break;
                case 1566016562:
                    if (str.equals(MimeTypes.APPLICATION_CEA708)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    return new C2286eyd3OXAZgV(str, i);
                case 2:
                    return new C2285cWbN6pumKk(i, wja3o2vx62.OooO0oo);
            }
        }
        if (this.delegate.BsUTWEAMAI(wja3o2vx62)) {
            C2266OooO0oo OooOO0O = this.delegate.OooOO0O(wja3o2vx62);
            return new Wja3o2vx62(OooOO0O.getClass().getSimpleName().concat("Decoder"), OooOO0O);
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public final boolean Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        String str = wja3o2vx62.OooO0o0;
        return this.delegate.BsUTWEAMAI(wja3o2vx62) || Objects.equals(str, MimeTypes.APPLICATION_CEA608) || Objects.equals(str, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(str, MimeTypes.APPLICATION_CEA708);
    }
}
