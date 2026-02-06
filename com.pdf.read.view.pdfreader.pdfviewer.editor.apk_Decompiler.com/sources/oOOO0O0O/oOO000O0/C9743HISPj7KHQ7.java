package oOOO0O0O.oOo000o0;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;

/* renamed from: oOOO0O0O.oOo000o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9743HISPj7KHQ7 {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final String host;
    private final int port;
    private final String scheme;
    private final String url;

    public C9743HISPj7KHQ7(OyIbF7L6XB oyIbF7L6XB) {
        int i;
        String str = (String) oyIbF7L6XB.o0000OOO;
        this.scheme = str;
        this.host = (String) oyIbF7L6XB.o0000OOo;
        int i2 = oyIbF7L6XB.o0000OO;
        if (i2 == -1) {
            if (str.equals("http")) {
                i = 80;
            } else if (str.equals(TournamentShareDialogURIBuilder.scheme)) {
                i = 443;
            } else {
                i2 = -1;
            }
            i2 = i;
        }
        this.port = i2;
        this.url = oyIbF7L6XB.toString();
    }

    public static int HISPj7KHQ7(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public final String Wja3o2vx62() {
        return this.host;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C9743HISPj7KHQ7) && ((C9743HISPj7KHQ7) obj).url.equals(this.url);
    }

    public final int eyd3OXAZgV() {
        return this.port;
    }

    public final int hashCode() {
        return this.url.hashCode();
    }

    public final String toString() {
        return this.url;
    }
}
