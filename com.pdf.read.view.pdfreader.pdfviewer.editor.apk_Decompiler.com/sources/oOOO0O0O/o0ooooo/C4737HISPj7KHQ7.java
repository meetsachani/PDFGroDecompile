package oOOO0O0O.o0OoOoO;

import com.fasterxml.jackson.core.Base64Variant;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.dc;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o0OoOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C4737HISPj7KHQ7 {
    public static final Base64Variant DxDJysLV5r;
    public static final Base64Variant HISPj7KHQ7;
    public static final Base64Variant Wja3o2vx62;
    public static final Base64Variant eyd3OXAZgV;

    static {
        Base64Variant base64Variant = new Base64Variant("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, (char) dc.T, 76);
        HISPj7KHQ7 = base64Variant;
        Wja3o2vx62 = new Base64Variant(base64Variant, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        DxDJysLV5r = new Base64Variant(base64Variant, "PEM", true, (char) dc.T, 64);
        StringBuilder sb = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb.setCharAt(sb.indexOf(Marker.ANY_NON_NULL_MARKER), '-');
        sb.setCharAt(sb.indexOf(RemoteSettings.FORWARD_SLASH_STRING), '_');
        eyd3OXAZgV = new Base64Variant("MODIFIED-FOR-URL", sb.toString(), false, 0, Integer.MAX_VALUE);
    }
}
