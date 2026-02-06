package okhttp3.internal.http;

import com.ironsource.d9;
import com.ironsource.qt;
import java.io.IOException;
import java.net.ProtocolException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import okhttp3.Protocol;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

public final class StatusLine {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final int HTTP_CONTINUE = 100;
    public static final int HTTP_MISDIRECTED_REQUEST = 421;
    public static final int HTTP_PERM_REDIRECT = 308;
    public static final int HTTP_TEMP_REDIRECT = 307;
    public final int code;
    @NotNull
    public final String message;
    @NotNull
    public final Protocol protocol;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final StatusLine get(@NotNull Response response) {
            C8255OooO0o0.OooOOO0(response, qt.n);
            return new StatusLine(response.protocol(), response.code(), response.message());
        }

        @NotNull
        public final StatusLine parse(@NotNull String str) throws IOException {
            int i;
            Protocol protocol;
            String str2;
            C8255OooO0o0.OooOOO0(str, "statusLine");
            if (C8337OooOOo0.o0ooOOo(str, "HTTP/1.", false)) {
                i = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException(C8255OooO0o0.OoooOoO(str, "Unexpected status line: "));
                }
                int charAt = str.charAt(7) - '0';
                if (charAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else if (charAt == 1) {
                    protocol = Protocol.HTTP_1_1;
                } else {
                    throw new ProtocolException(C8255OooO0o0.OoooOoO(str, "Unexpected status line: "));
                }
            } else if (C8337OooOOo0.o0ooOOo(str, "ICY ", false)) {
                protocol = Protocol.HTTP_1_0;
                i = 4;
            } else {
                throw new ProtocolException(C8255OooO0o0.OoooOoO(str, "Unexpected status line: "));
            }
            int i2 = i + 3;
            if (str.length() >= i2) {
                try {
                    String substring = str.substring(i, i2);
                    C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    int parseInt = Integer.parseInt(substring);
                    if (str.length() <= i2) {
                        str2 = "";
                    } else if (str.charAt(i2) == ' ') {
                        str2 = str.substring(i + 4);
                        C8255OooO0o0.OooOO0o(str2, "this as java.lang.String).substring(startIndex)");
                    } else {
                        throw new ProtocolException(C8255OooO0o0.OoooOoO(str, "Unexpected status line: "));
                    }
                    return new StatusLine(protocol, parseInt, str2);
                } catch (NumberFormatException unused) {
                    throw new ProtocolException(C8255OooO0o0.OoooOoO(str, "Unexpected status line: "));
                }
            } else {
                throw new ProtocolException(C8255OooO0o0.OoooOoO(str, "Unexpected status line: "));
            }
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public StatusLine(@NotNull Protocol protocol2, int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(protocol2, d9.i.C);
        C8255OooO0o0.OooOOO0(str, "message");
        this.protocol = protocol2;
        this.code = i;
        this.message = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.protocol == Protocol.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.code);
        sb.append(' ');
        sb.append(this.message);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
